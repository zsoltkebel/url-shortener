package com.zk.urlshortener.api;

import static spark.Spark.*;

import com.zk.urlshortener.service.URLService;

public class URLController {

    private final URLService service;
    private final int port;

    public URLController(URLService service, int port) {
        this.service = service;
        this.port = port;
    }

    public void start() {
        port(port);

        get("/health", (req, res) -> "OK");

        post("/shorten", (req, res) -> {
            System.out.println("received post request");
            String url = req.queryParams("url");

            if (url == null || url.isEmpty()) {
                res.status(400);
                return "Missing 'url' parameter";
            }

            return service.shorten(url);
        });

        get("/:code", (req, res) -> {
            System.out.println("received code redirect request");
            String code = req.params(":code");

            try {
                String url = service.resolve(code);
                res.status(302);
                res.redirect(url);
                return null;
            } catch (IllegalArgumentException exception) {
                res.status(404);
                return "Short code not found";
            }
        });

        get("/resolve/:code", (req, res) -> {
            System.out.println("received code resolve request");
            String code = req.params(":code");

            try {
                return service.resolve(code);
            } catch (IllegalArgumentException exception) {
                res.status(404);
                return "Short code not found";
            }
        });
    }
}
