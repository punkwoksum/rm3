/* Create table script of Recon Payment at Portal System */  

DROP TABLE IF EXISTS `PR_APP_PROPERTIES`; 
DROP TABLE IF EXISTS `PR_PSDR_EXP_LOG`;

/*Table structure for table `PR_APP_PROPERTIES` */

CREATE TABLE PR_APP_PROPERTIES (
  `APP_ID` VARCHAR(8) NOT NULL,
  `APP_BRANCH_CODE` VARCHAR(2) NOT NULL,
  `PROP_KEY`  VARCHAR(100) NOT NULL DEFAULT '',
  `PROP_VALUE` VARCHAR(100) NOT NULL DEFAULT '',
  `LAST_UPDATE_DT` DATETIME(6) NOT NULL DEFAULT '0000-00-00 00:00:00',
  PRIMARY KEY (`APP_ID`, `APP_BRANCH_CODE`, `PROP_KEY`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;


/*Table structure for table `PR_PSDR_EXP_LOG` */

CREATE TABLE `PR_PSDR_EXP_LOG` (
  `BATCH_ID` varchar(40) NOT NULL default '',
  `START_DT` datetime default NULL,
  `END_DT` datetime default NULL,
  `STATUS` varchar(4) NOT NULL default '',
  `RECORD_COUNT` int(11) default NULL,
  `FILE_NAME` varchar(250) default NULL,
  `MESSAGE_GROUP_ID` varchar(40) default NULL,
  `CREATE_DT` datetime default NULL,
  `LAST_UPDATE_DT` DATETIME(6) default NULL,
  PRIMARY KEY  (`BATCH_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;


