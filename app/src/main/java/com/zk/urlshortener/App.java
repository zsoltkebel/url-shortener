package com.zk.urlshortener;

import com.zk.urlshortener.api.URLController;
import com.zk.urlshortener.database.URLDatabase;
import com.zk.urlshortener.service.URLService;
import com.zk.urlshortener.util.CodeGenerator;

public class App {
    public static void main(String[] args) {
        CodeGenerator generator = new CodeGenerator(CodeGenerator.BASE_64_SHUFFLED_CHARSET);
        URLDatabase db = new URLDatabase();
        URLService service = new URLService(generator, db);
        int port = 8080;
        URLController api = new URLController(service, port);
        api.start(); // starts Spark and registers the routes

        System.out.println("Server running at http://localhost:" + port + "/");
    }
}
