-------------------------------------------------------------------------------
/* Sample Data for the table `PR_DEPT_CUTOFF` */
-------------------------------------------------------------------------------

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

DELETE FROM `PR_FI` WHERE FI_CODE = 'PPSB';
INSERT INTO `PR_FI` VALUES ('PPSB','01','EPSCO',1,now());

-------------------------------------------------------------------------------
/*Sample Data for the table `PR_FI_CUTOFF` */
-------------------------------------------------------------------------------

DELETE FROM `PR_FI_CUTOFF` WHERE FI_CODE = 'PPSB';
INSERT INTO `PR_FI_CUTOFF` VALUES ('PPSB','01',1,'FRI','180000','MON','180000',3, now());
INSERT INTO `PR_FI_CUTOFF` VALUES ('PPSB','01',2,'MON','180000','TUE','180000',1, now());
INSERT INTO `PR_FI_CUTOFF` VALUES ('PPSB','01',3,'TUE','180000','WED','180000',1, now());
INSERT INTO `PR_FI_CUTOFF` VALUES ('PPSB','01',4,'WED','180000','THU','180000',1, now());
INSERT INTO `PR_FI_CUTOFF` VALUES ('PPSB','01',5,'THU','180000','FRI','180000',1, now());

-------------------------------------------------------------------------------
/*Sample Data for the table `PR_MERCHANT_PROPERTIES` */
-------------------------------------------------------------------------------

DELETE FROM `PR_MERCHANT_PROPERTIES` WHERE FI_CODE = 'PPSB';
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('PPSB','01','P01XXXXXX','RECON_ACTIVE_IND','Y',now());  
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('PPSB','01','P01XXXXXX','WS_AUTH_TYPE','WSS_X509_CERTIFICATE',now());     
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('PPSB','01','P01XXXXXX','FRIENDLY_KEY_ALIAS','XXXXXXXX',now());     
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('PPSB','01','P01XXXXXX','TRUST_KEY_ALIAS','XXXXXXXX',now());    
 
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('PPSB','01','P01XXXXXX','FI_SCOPES_SENDER_APP_ID','ogcio.scopes.epay002',now());  
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('PPSB','01','P01XXXXXX','FI_SCOPES_SENDER_APP_TYPE','FI_PPSB_01_RECON',now());     
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('PPSB','01','P01XXXXXX','FI_SCOPES_RECIPIENT_APP_ID','XXXXXXXX',now());     
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('PPSB','01','P01XXXXXX','FI_SCOPES_RECIPIENT_APP_TYPE','FI_PPSB_01_RECON',now());                        

INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('PPSB','01','P01XXXXXX', 'FI_PRIVATE_KEY_PASSPHRASE_ID', 'XXXXXXX', now());  
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('PPSB','01','P01XXXXXX', 'FI_PRIVATE_KEY_PATH', 'XXXXXXX', now());  
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('PPSB','01','P01XXXXXX', 'FI_PUBLIC_KEY_CERT_PATH', 'XXXXXXX', now());  

-------------------------------------------------------------------------------
/*Sample Data for the table `PR_MERCHANT` */
-------------------------------------------------------------------------------

DELETE FROM `PR_MERCHANT` WHERE FI_CODE = 'PPSB';
INSERT INTO `PR_MERCHANT` VALUES ('PPSB','01','XXX','XX','HKD','P01XXXXXX',now());

-------------------------------------------------------------------------------
/*Sample Data for the table `PR_PAY_MTD` */
-------------------------------------------------------------------------------

DELETE FROM `PR_PAY_MTD` WHERE FI_CODE = 'PPSB';
INSERT INTO `PR_PAY_MTD` VALUES ('PPSB','01','EPSCO - PPS'  ,'F',1.50, 0.00, now());


