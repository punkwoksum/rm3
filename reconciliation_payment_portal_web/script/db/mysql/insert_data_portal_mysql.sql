-------------------------------------------------------------------------------
/*Sample Data for the table `PR_APP_PROPERTIES` */
-------------------------------------------------------------------------------

DELETE FROM `PR_APP_PROPERTIES` WHERE APP_ID = 'XXX';
INSERT INTO `PR_APP_PROPERTIES` VALUES ('XXX', 'XX', 'RECON_ACTIVE_IND', 'Y', now());
INSERT INTO `PR_APP_PROPERTIES` VALUES ('XXX', 'XX', 'WS_AUTH_TYPE', 'WSS_X509_CERTIFICATE', now());
INSERT INTO `PR_APP_PROPERTIES` VALUES ('XXX', 'XX', 'FRIENDLY_KEY_ALIAS', 'ogcio.rm.ptl001', now());
INSERT INTO `PR_APP_PROPERTIES` VALUES ('XXX', 'XX', 'TRUST_KEY_ALIAS', 'trust1', now());

INSERT INTO `PR_APP_PROPERTIES` VALUES ('XXX', 'XX', 'PSDR_SCOPES_SENDER_APP_ID', 'ogcio.rm.ptl001', now());
INSERT INTO `PR_APP_PROPERTIES` VALUES ('XXX', 'XX', 'PSDR_SCOPES_SENDER_APP_TYPE', 'PSDR_RECON', now());
INSERT INTO `PR_APP_PROPERTIES` VALUES ('XXX', 'XX', 'PSDR_SCOPES_RECIPIENT_APP_ID', 'ogcio.rm.dept001', now());
INSERT INTO `PR_APP_PROPERTIES` VALUES ('XXX', 'XX', 'PSDR_SCOPES_RECIPIENT_APP_TYPE', 'PSDR_RECON', now());
