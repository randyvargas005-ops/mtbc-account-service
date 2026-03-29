CREATE TABLE ACCOUNT (
                         ID BIGINT AUTO_INCREMENT PRIMARY KEY,
                         CUSTOMER_NAME CHAR(50) NOT NULL,
                         CUSTOMER_MOBILE CHAR(20) NOT NULL,
                         CUSTOMER_EMAIL CHAR(50) NOT NULL,
                         ADDRESS1 CHAR(100) NOT NULL,
                         ADDRESS2 CHAR(100)
);

CREATE UNIQUE INDEX idx_account_email ON ACCOUNT(CUSTOMER_EMAIL);
CREATE INDEX idx_account_mobile ON ACCOUNT(CUSTOMER_MOBILE);

CREATE TABLE CUSTOMER_ACCOUNT (
                                  ID BIGINT AUTO_INCREMENT PRIMARY KEY,
                                  ACCOUNT_NUMBER BIGINT NOT NULL,
                                  ACCOUNT_TYPE VARCHAR(8) NOT NULL,
                                  AVAILABLE_BALANCE DECIMAL(10,2) NOT NULL,
                                  ACCOUNT_ID BIGINT NOT NULL,
                                  CONSTRAINT FK_ACCOUNT FOREIGN KEY (ACCOUNT_ID) REFERENCES ACCOUNT(ID)
);

CREATE INDEX idx_customer_account_account_id ON CUSTOMER_ACCOUNT(ACCOUNT_ID);
CREATE UNIQUE INDEX idx_customer_account_number ON CUSTOMER_ACCOUNT(ACCOUNT_NUMBER);
CREATE INDEX idx_customer_account_type ON CUSTOMER_ACCOUNT(ACCOUNT_TYPE);