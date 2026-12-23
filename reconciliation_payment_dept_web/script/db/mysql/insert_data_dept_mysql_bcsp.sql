         
-------------------------------------------------------------------------------
/*Sample Data for the table `PR_FI` */
-------------------------------------------------------------------------------

DELETE FROM `PR_FI` WHERE FI_CODE = 'BCSP';
INSERT INTO `PR_FI` VALUES ('BCSP','05','BCSP-LDW',0,now());

-------------------------------------------------------------------------------
/*Sample Data for the table `PR_FI_CUTOFF` */
-------------------------------------------------------------------------------

DELETE FROM `PR_FI_CUTOFF` WHERE FI_CODE = 'BCSP';
INSERT INTO `PR_FI_CUTOFF` VALUES ('BCSP','05',1,'FRI','235959','MON','235959',3, now());
INSERT INTO `PR_FI_CUTOFF` VALUES ('BCSP','05',2,'MON','235959','TUE','235959',1, now());
INSERT INTO `PR_FI_CUTOFF` VALUES ('BCSP','05',3,'TUE','235959','WED','235959',1, now());
INSERT INTO `PR_FI_CUTOFF` VALUES ('BCSP','05',4,'WED','235959','THU','235959',1, now());
INSERT INTO `PR_FI_CUTOFF` VALUES ('BCSP','05',5,'THU','235959','FRI','235959',1, now());

-------------------------------------------------------------------------------
/*Sample Data for the table `PR_MERCHANT_PROPERTIES` */
-------------------------------------------------------------------------------

DELETE FROM `PR_MERCHANT_PROPERTIES` WHERE FI_CODE = 'BCSP';
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCSP','05','017XXXXXX','RECON_ACTIVE_IND','Y',now());  
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCSP','05','017XXXXXX','WS_AUTH_TYPE','WSS_X509_CERTIFICATE',now());     
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCSP','05','017XXXXXX','FRIENDLY_KEY_ALIAS','XXXXXXXX',now());     
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCSP','05','017XXXXXX','TRUST_KEY_ALIAS','XXXXXXXX',now());    
 
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCSP','05','017XXXXXX','FI_SCOPES_SENDER_APP_ID','ogcio.scopes.epay002',now());  
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCSP','05','017XXXXXX','FI_SCOPES_SENDER_APP_TYPE','FI_BCSP_05_RECON',now());     
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCSP','05','017XXXXXX','FI_SCOPES_RECIPIENT_APP_ID','XXXXXXXX',now());     
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCSP','05','017XXXXXX','FI_SCOPES_RECIPIENT_APP_TYPE','FI_BCSP_05_RECON',now());                        

INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCSP','05','017XXXXXX', 'FI_PRIVATE_KEY_PASSPHRASE_ID', 'XXXXXXX', now());  
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCSP','05','017XXXXXX', 'FI_PRIVATE_KEY_PATH', 'XXXXXXX', now());  
INSERT INTO `PR_MERCHANT_PROPERTIES` VALUES ('BCSP','05','017XXXXXX', 'FI_PUBLIC_KEY_CERT_PATH', 'XXXXXXX', now());  

-------------------------------------------------------------------------------
/*Sample Data for the table `PR_MERCHANT` */
-------------------------------------------------------------------------------

DELETE FROM `PR_MERCHANT` WHERE FI_CODE = 'BCSP';
INSERT INTO `PR_MERCHANT` VALUES ('BCSP','05','XXX','XX','HKD','017XXXXXX',now());

-------------------------------------------------------------------------------
/*Sample Data for the table `PR_PAY_MTD` */
-------------------------------------------------------------------------------

DELETE FROM `PR_PAY_MTD` WHERE FI_CODE = 'BCSP';
INSERT INTO `PR_PAY_MTD` VALUES ('BCSP', '05', 'BCSP - LDW', 'P', 0, 0, now());

/*Sample Data for the table PR_COMM_RATE */
-------------------------------------------------------------------------------
/* Please replace XXXX to the real data */
DELETE FROM PR_COMM_RATE WHERE FI_CODE = 'BCSP';
INSERT INTO PR_COMM_RATE (`FI_CODE`,`PAYMENT_MTD_CODE`,`CARD_TYPE`,`EFF_START_DT`,`EFF_END_DT`,`PAYMENT_MTD_NAME`,`COMM_CHARGE_SCHEME`,`COMM_RATE1`,`COMM_RATE2`,`CREATE_DT`,`LAST_UPDATE_DT`) VALUES 
('BCSP','05','ALI','2023-01-01','2030-12-31','BCSP - ALI','P', XXXX ,0.000000, now(), now());
INSERT INTO PR_COMM_RATE (`FI_CODE`,`PAYMENT_MTD_CODE`,`CARD_TYPE`,`EFF_START_DT`,`EFF_END_DT`,`PAYMENT_MTD_NAME`,`COMM_CHARGE_SCHEME`,`COMM_RATE1`,`COMM_RATE2`,`CREATE_DT`,`LAST_UPDATE_DT`) VALUES 
('BCSP','05','WEP','2023-01-01','2030-12-31','BCSP - WEP','P', XXXX ,0.000000, now(), now());
INSERT INTO PR_COMM_RATE (`FI_CODE`,`PAYMENT_MTD_CODE`,`CARD_TYPE`,`EFF_START_DT`,`EFF_END_DT`,`PAYMENT_MTD_NAME`,`COMM_CHARGE_SCHEME`,`COMM_RATE1`,`COMM_RATE2`,`CREATE_DT`,`LAST_UPDATE_DT`) VALUES 
('BCSP','05','UPI','2023-01-01','2030-12-31','BCSP - UPI','P', XXXX ,0.000000, now(), now());