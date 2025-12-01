package com.zk.urlshortener.database;

import org.jooq.DSLContext;

import com.zk.urlshortener.jooq.tables.records.UrlsRecord;

import static com.zk.urlshortener.jooq.tables.Urls.URLS;

public class URLDatabase {

    private final DSLContext ctx;

    public URLDatabase(DSLContext ctx) {
        this.ctx = ctx;
    }

    public long insertOrFind(String url) {
        // Atomic check-and-insert
        UrlsRecord record = ctx.insertInto(URLS)
                .set(URLS.URL, url)
                .onConflict(URLS.URL)
                .doNothing()
                .returning()
                .fetchOne();

        if (record == null) {
            // Conflict occurred, URL already exists; fetch its ID
            record = ctx.selectFrom(URLS)
                    .where(URLS.URL.eq(url))
                    .fetchOne();
        }

        return record.getId();
    }

    public String find(long id) {
        UrlsRecord record = ctx.selectFrom(URLS)
                .where(URLS.ID.eq(id))
                .fetchOne();

        if (record == null)
            return null;
        return record.getUrl();
    }
}