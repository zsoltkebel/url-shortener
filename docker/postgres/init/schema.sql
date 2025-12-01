CREATE TABLE urls (
    id BIGSERIAL PRIMARY KEY,
    url TEXT NOT NULL UNIQUE,
    created TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT now(), -- when the short URL was created
    hits BIGINT NOT NULL DEFAULT 0 -- number of times the short URL was loaded
);
