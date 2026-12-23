-------------------------------------------------------------------------------
/* Sample Data for the table `PR_DEPT_CUTOFF` */
-------------------------------------------------------------------------------
/* It's optional */
DELETE FROM `PR_DEPT_CUTOFF` WHERE APP_ID = 'XXX';
INSERT INTO `PR_DEPT_CUTOFF` VALUES ('XXX','XX',1,'FRI','220000','MON','220000',3, now());
INSERT INTO `PR_DEPT_CUTOFF` VALUES ('XXX','XX',2,'MON','220000','TUE','220000',1, now());
INSERT INTO `PR_DEPT_CUTOFF` VALUES ('XXX','XX',3,'TUE','220000','WED','220000',1, now());
INSERT INTO `PR_DEPT_CUTOFF` VALUES ('XXX','XX',4,'WED','220000','THU','220000',1, now());
INSERT INTO `PR_DEPT_CUTOFF` VALUES ('XXX','XX',5,'THU','220000','FRI','220000',1, now());

-------------------------------------------------------------------------------
/*Sample Data for the table `PR_APP_PROPERTIES` */
-------------------------------------------------------------------------------

DELETE FROM `PR_APP_PROPERTIES` WHERE APP_ID = 'XXX';
INSERT INTO `PR_APP_PROPERTIES` VALUES ('XXX', 'XX', 'RECON_ACTIVE_IND', 'Y', now());  
INSERT INTO `PR_APP_PROPERTIES` VALUES ('XXX', 'XX', 'WS_AUTH_TYPE', 'WSS_X509_CERTIFICATE', now());  
INSERT INTO `PR_APP_PROPERTIES` VALUES ('XXX', 'XX', 'FRIENDLY_KEY_ALIAS', 'XXXXXXXX', now());    
INSERT INTO `PR_APP_PROPERTIES` VALUES ('XXX', 'XX', 'TRUST_KEY_ALIAS', 'XXXXXXXX', now());

INSERT INTO `PR_APP_PROPERTIES` VALUES ('XXX', 'XX', 'PSDR_SCOPES_SENDER_APP_ID', 'XXXXXXXX', now());  
INSERT INTO `PR_APP_PROPERTIES` VALUES ('XXX', 'XX', 'PSDR_SCOPES_SENDER_APP_TYPE', 'PSDR_RECON', now());     
INSERT INTO `PR_APP_PROPERTIES` VALUES ('XXX', 'XX', 'PSDR_SCOPES_RECIPIENT_APP_ID', 'XXXXXXXX', now());     
INSERT INTO `PR_APP_PROPERTIES` VALUES ('XXX', 'XX', 'PSDR_SCOPES_RECIPIENT_APP_TYPE', 'PSDR_RECON', now());           

-------------------------------------------------------------------------------
/*Sample Data for the table `PR_FI` */
-------------------------------------------------------------------------------

DELETE FROM `PR_FI` WHERE FI_CODE = 'BCFP';
INSERT INTO `PR_FI` VALUES ('BCFP','04','BOCFPS',0,now());

-------------------------------------------------------------------------------
/*Sample Data for the table `PR_FI_CUTOFF` */
-------------------------------------------------------------------------------

DELETE FROM `PR_FI_CUTOFF` WHERE FI_CODE = 'BCFP';
INSERT INTO `PR_FI_CUTOFF` VALUES ('BCFP','04',1,'FRI','210000','MON','210000',3, now());
INSERT INTO `PR_FI_CUTOFF` VALUES ('BCFP','04',2,'MON','210000','TUE','210000',1, now());
INSERT INTO `PR_FI_CUTOFF` VALUES ('BCFP','04',3,'TUE','210000','WED','210000',1, now());
INSERT INTO `PR_FI_CUTOFF` VALUES ('BCFP','04',4,'WED','210000','THU','210000',1, now());
INSERT INTO `PR_FI_CUTOFF` VALUES ('BCFP','04',5,'THU','210000','FRI','210000',1, now());

-------------------------------------------------------------------------------
/*Sample Data for the table `PR_MERCHANT_PROPERTIES` */
-------------------------------------------------------------------------------

DELETE FROM `PR_MERCHANT_PROPERTIES` WHERE FI_CODE = 'BCFP';
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCFP','04','B04XXXXXX','RECON_ACTIVE_IND','Y',now());  
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCFP','04','B04XXXXXX','WS_AUTH_TYPE','WSS_X509_CERTIFICATE',now());     
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCFP','04','B04XXXXXX','FRIENDLY_KEY_ALIAS','XXXXXXXX',now());     
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCFP','04','B04XXXXXX','TRUST_KEY_ALIAS','XXXXXXXX',now());    
 
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCFP','04','B04XXXXXX','FI_SCOPES_SENDER_APP_ID','ogcio.scopes.epay002',now());  
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCFP','04','B04XXXXXX','FI_SCOPES_SENDER_APP_TYPE','FI_BCFP_04_RECON',now());     
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCFP','04','B04XXXXXX','FI_SCOPES_RECIPIENT_APP_ID','XXXXXXXX',now());     
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCFP','04','B04XXXXXX','FI_SCOPES_RECIPIENT_APP_TYPE','FI_BCFP_04_RECON',now());                        

INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCFP','04','B04XXXXXX', 'FI_PRIVATE_KEY_PASSPHRASE_ID', 'XXXXXXX', now());  
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCFP','04','B04XXXXXX', 'FI_PRIVATE_KEY_PATH', 'XXXXXXX', now());  
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCFP','04','B04XXXXXX', 'FI_PUBLIC_KEY_CERT_PATH', 'XXXXXXX', now());  

-------------------------------------------------------------------------------
/*Sample Data for the table `PR_MERCHANT` */
-------------------------------------------------------------------------------

DELETE FROM `PR_MERCHANT` WHERE FI_CODE = 'BCFP';
INSERT INTO `PR_MERCHANT` VALUES ('BCFP','04','XXX','XX','HKD','B04XXXXXX',now());

-------------------------------------------------------------------------------
/*Sample Data for the table `PR_PAY_MTD` */
-------------------------------------------------------------------------------

DELETE FROM `PR_PAY_MTD` WHERE FI_CODE = 'BCFP';
INSERT INTO `PR_PAY_MTD` VALUES ('BCFP', '04', 'BOC - FPS', 'P', 0, 0, now());

/*Sample Data for the table PR_COMM_RATE */
-------------------------------------------------------------------------------
/* Please replace XXXX to the real data */
DELETE FROM PR_COMM_RATE WHERE FI_CODE = 'BCFP';
INSERT INTO PR_COMM_RATE (`FI_CODE`,`PAYMENT_MTD_CODE`,`CARD_TYPE`,`EFF_START_DT`,`EFF_END_DT`,`PAYMENT_MTD_NAME`,`COMM_CHARGE_SCHEME`,`COMM_RATE1`,`COMM_RATE2`,`CREATE_DT`,`LAST_UPDATE_DT`) VALUES ('BCFP','04','FPS','2022-01-01','2030-12-31','BOC - FPS','P', XXXX ,0.000000, now(), now()); 