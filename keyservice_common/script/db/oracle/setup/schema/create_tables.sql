-- Table schema of Keyservice

DROP TABLE PASSWORD_STORE;
DROP TABLE KEY_STORE_INDEX;
DROP TABLE KEY_STORE_INFO;

-------------------------------------------------------------------------------
-- Table structure for table password_store

CREATE TABLE PASSWORD_STORE (
  PASSWORD_STORE_ID varchar2(40) NOT NULL,
  USER_ID varchar2(50) NOT NULL,
  USAGE_TYPE varchar2(100) NOT NULL,
  PASSWORD varchar2(2000) NOT NULL,
  SIGNATURE varchar2(800) NOT NULL,
  LAST_UPDATE_DT timestamp(3) default sysdate NOT NULL,
  PRIMARY KEY (PASSWORD_STORE_ID)
);

-- Table structure for table key_store_info

CREATE TABLE KEY_STORE_INFO (
  KEY_STORE_INFO_ID varchar2(40) NOT NULL,
  STORE_TYPE varchar2(20) NOT NULL,
  STORE_LOCATION varchar2(200) NOT NULL,
  PROVIDER varchar2(20) default NULL,
  LAST_UPDATE_DT timestamp(3) default sysdate NOT NULL,
  PRIMARY KEY (KEY_STORE_INFO_ID)
);

-- Table structure for table key_store_index

CREATE TABLE KEY_STORE_INDEX (
  KEY_STORE_INDEX_ID varchar2(40) NOT NULL,
  REAL_ALIAS varchar2(300) NOT NULL,
  FRIENDLY_ALIAS varchar2(50) NOT NULL,
  VALID_FROM timestamp(3) default sysdate NOT NULL,
  VALID_TO timestamp(3) default sysdate NOT NULL,
  KEY_STORE_INFO_ID varchar2(40) NOT NULL,
  STATUS char(1) NOT NULL,
  ISSUER_NAME varchar2(2000) default NULL,
  SERIAL_NO varchar2(50) default NULL,
  SIGNATURE varchar2(800) NOT NULL,
  LAST_UPDATE_DT timestamp(3) default sysdate NOT NULL,
  PRIMARY KEY (KEY_STORE_INDEX_ID),
  CONSTRAINT FK_KEY_STORE_INDEX_1 FOREIGN KEY (KEY_STORE_INFO_ID) REFERENCES KEY_STORE_INFO (KEY_STORE_INFO_ID)  
);

-------------------------------------------------------------------------------
