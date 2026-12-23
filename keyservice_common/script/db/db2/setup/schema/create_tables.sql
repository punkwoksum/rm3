/*Table schema of Keyservice */

/*Table structure for table password_store */

CREATE TABLE password_store (
  PASSWORD_STORE_ID varchar(40) NOT NULL default '',
  USER_ID varchar(50) NOT NULL default '',
  USAGE_TYPE varchar(100) NOT NULL default '',
  PASSWORD varchar(2000) NOT NULL,
  SIGNATURE varchar(800) NOT NULL default '',
  LAST_UPDATE_DT TIMESTAMP NOT NULL default '1900-01-01 00:00:00',
  PRIMARY KEY  (PASSWORD_STORE_ID)
);

/*Table structure for table key_store_info */

CREATE TABLE key_store_info (
  KEY_STORE_INFO_ID varchar(40) NOT NULL default '',
  STORE_TYPE varchar(20) NOT NULL default '',
  STORE_LOCATION varchar(200) NOT NULL default '',
  PROVIDER varchar(20) default NULL,
  LAST_UPDATE_DT TIMESTAMP NOT NULL default '1900-01-01 00:00:00',
  PRIMARY KEY  (KEY_STORE_INFO_ID)
);

/*Table structure for table key_store_index */

CREATE TABLE key_store_index (
  KEY_STORE_INDEX_ID varchar(40) NOT NULL default '',
  REAL_ALIAS varchar(300) NOT NULL default '',
  FRIENDLY_ALIAS varchar(50) NOT NULL default '',
  VALID_FROM TIMESTAMP NOT NULL default '1900-01-01 00:00:00',
  VALID_TO TIMESTAMP NOT NULL default '1900-01-01 00:00:00',
  KEY_STORE_INFO_ID varchar(40) NOT NULL default '',
  STATUS char(1) NOT NULL default '',
  ISSUER_NAME varchar(2000) default NULL,
  SERIAL_NO varchar(50) default NULL,
  SIGNATURE varchar(800) NOT NULL default '',
  LAST_UPDATE_DT TIMESTAMP NOT NULL default '1900-01-01 00:00:00',
  PRIMARY KEY  (KEY_STORE_INDEX_ID),
  UNIQUE (KEY_STORE_INFO_ID),
  CONSTRAINT FK_KEY_STORE_IDX_1 FOREIGN KEY (KEY_STORE_INFO_ID) REFERENCES key_store_info (KEY_STORE_INFO_ID)
);
