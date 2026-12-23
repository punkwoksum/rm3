/*Table schema of Keyservice */

/*Table structure for table `password_store` */

CREATE TABLE `password_store` (
  `PASSWORD_STORE_ID` varchar(40) NOT NULL default '',
  `USER_ID` varchar(50) NOT NULL default '',
  `USAGE_TYPE` varchar(100) NOT NULL default '',
  `PASSWORD` varchar(2000) NOT NULL,
  `SIGNATURE` varchar(800) NOT NULL default '',
  `LAST_UPDATE_DT` datetime(6) NOT NULL default '0000-00-00 00:00:00',
  PRIMARY KEY  (`PASSWORD_STORE_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Table structure for table `key_store_info` */

CREATE TABLE `key_store_info` (
  `KEY_STORE_INFO_ID` varchar(40) NOT NULL default '',
  `STORE_TYPE` varchar(20) NOT NULL default '',
  `STORE_LOCATION` varchar(200) NOT NULL default '',
  `PROVIDER` varchar(20) default NULL,
  `LAST_UPDATE_DT` datetime(6) NOT NULL default '0000-00-00 00:00:00',
  PRIMARY KEY  (`KEY_STORE_INFO_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

/*Table structure for table `key_store_index` */

CREATE TABLE `key_store_index` (
  `KEY_STORE_INDEX_ID` varchar(40) NOT NULL default '',
  `REAL_ALIAS` varchar(300) NOT NULL default '',
  `FRIENDLY_ALIAS` varchar(50) NOT NULL default '',
  `VALID_FROM` datetime NOT NULL default '0000-00-00 00:00:00',
  `VALID_TO` datetime NOT NULL default '0000-00-00 00:00:00',
  `KEY_STORE_INFO_ID` varchar(40) NOT NULL default '',
  `STATUS` char(1) NOT NULL default '',
  `ISSUER_NAME` varchar(2000) default NULL,
  `SERIAL_NO` varchar(50) default NULL,
  `SIGNATURE` varchar(800) NOT NULL default '',
  `LAST_UPDATE_DT` datetime(6) NOT NULL default '0000-00-00 00:00:00',
  PRIMARY KEY  (`KEY_STORE_INDEX_ID`),
  KEY `FK_KEY_STORE_INDEX_1` (`KEY_STORE_INFO_ID`),
  CONSTRAINT `FK_KEY_STORE_INDEX_1` FOREIGN KEY (`KEY_STORE_INFO_ID`) REFERENCES `key_store_info` (`KEY_STORE_INFO_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;
