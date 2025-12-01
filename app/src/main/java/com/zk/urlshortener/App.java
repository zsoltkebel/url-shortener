package com.zk.urlshortener;

import org.jooq.DSLContext;
import org.jooq.impl.DSL;
import org.postgresql.ds.PGSimpleDataSource;

import com.zk.urlshortener.api.URLController;
import com.zk.urlshortener.database.URLDatabase;
import com.zk.urlshortener.service.URLService;
import com.zk.urlshortener.util.CodeGenerator;

public class App {
    public static void main(String[] args) {
        CodeGenerator generator = new CodeGenerator(CodeGenerator.BASE_64_SHUFFLED_CHARSET);

        // Database
        String url = System.getenv("DATABASE_URL");
        String user = System.getenv("DATABASE_USER");
        String password = System.getenv("DATABASE_PASSWORD");

        PGSimpleDataSource ds = new PGSimpleDataSource();
        ds.setURL(url);
        ds.setUser(user);
        ds.setPassword(password);

        DSLContext ctx = DSL.using(ds, org.jooq.SQLDialect.POSTGRES);
        URLDatabase db = new URLDatabase(ctx);

        URLService service = new URLService(generator, db);
        int port = 8080;
        URLController api = new URLController(service, port);
        api.start(); // starts Spark and registers the routes

        System.out.println("Server running at http://localhost:" + port + "/");
    }
}
