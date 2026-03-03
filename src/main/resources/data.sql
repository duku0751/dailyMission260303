-- UserDetailsService Customization
INSERT INTO member(name, email, password) VALUES('홍길동','GildongDong@google.com'
                                                , '$2a$12$dNWe1TqNKJfYOtdCLvd2L.MXMi7qgHGVn.LM35KfsFFrKvCYFZfKG');
INSERT INTO member(name, email, password) VALUES( '임꺽정', 'KkeokJeong@google.com'
                                                ,'$2a$10$dUqwwKRf5nUGTAn823PIKO0c1e5ZNDRHZeLzBzqPkiXcGmY3ZlYm2');
INSERT INTO member(name, email, password) VALUES( '전우치', 'JeonUchi@google.com'
                                                , '$2a$12$rC8yRn9Lfzd7L78WRgS9iOqkcpvub9Y1S82gLIQ62mRQSw1j7C3jS');
INSERT INTO member(name, email, password) VALUES( '장길산', 'GilSan@google.com'
    ,'$2a$14$HPX9BdxgacmQAJknoPQBeuh1pXsh/6i62JiBicaM2BzqnFPL0IZdK');

INSERT INTO authority(authority, member_id) VALUES('ROLE_USER', 1);
INSERT INTO authority(authority, member_id) VALUES('ROLE_ADMIN', 1);
INSERT INTO authority(authority, member_id) VALUES('ROLE_USER', 2);
INSERT INTO authority(authority, member_id) VALUES('ROLE_MANAGER', 2);
INSERT INTO authority(authority, member_id) VALUES('ROLE_USER', 3);
INSERT INTO authority(authority, member_id) VALUES('ROLE_USER', 4);

INSERT INTO product(name, description, member_id) VALUES('제품1', '제품1 설명', 1);
INSERT INTO product(name, description, member_id) VALUES('제품2', '제품2 설명', 1);
INSERT INTO product(name, description, member_id) VALUES('제품3', '제품3 설명', 2);
INSERT INTO product(name, description, member_id) VALUES('제품4', '제품4 설명', 2);
INSERT INTO product(name, description, member_id) VALUES('제품5', '제품5 설명', 3);


