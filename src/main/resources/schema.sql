DROP TABLE IF EXISTS persistent_logins;
DROP TABLE IF EXISTS authority;
DROP TABLE IF EXISTS product;
DROP TABLE IF EXISTS member;

CREATE TABLE member (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(128) NOT NULL,
    email VARCHAR(256) NOT NULL UNIQUE,
    password VARCHAR(256)
);
CREATE TABLE authority (
   id BIGINT AUTO_INCREMENT PRIMARY KEY,
   authority VARCHAR(256),
   member_id BIGINT,
   FOREIGN KEY(member_id) REFERENCES member(id)
);

CREATE TABLE product (
     id BIGINT AUTO_INCREMENT PRIMARY KEY,
     name VARCHAR(256) NOT NULL,
     description VARCHAR(256),
     member_id BIGINT,
     FOREIGN KEY(member_id) REFERENCES member(id)
);


CREATE TABLE IF NOT EXISTS persistent_logins (
    username VARCHAR(64) PRIMARY KEY,
    token VARCHAR(64) NOT NULL,
    last_used TIMESTAMP NOT NULL
);