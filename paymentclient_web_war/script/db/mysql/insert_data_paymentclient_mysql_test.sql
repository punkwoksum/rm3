/* Sample data to setup FI and payment method */

DELETE FROM `PA_POS_PAY_MTD`;

INSERT INTO `PA_POS_PAY_MTD` (FI_CODE, PAYMENT_MTD_CODE, PAYMENT_MTD_NAME, REC_TIMEOUT_1, REC_TIMEOUT_2, REC_THRESHOLD, ACTIVE_IND, LAST_UPDATE_DT) 
VALUES (                      'PPSB',  '01',             'EPSCO - PPS',        0,           0,           0,             'Y',        now());

INSERT INTO `PA_POS_PAY_MTD` (FI_CODE, PAYMENT_MTD_CODE, PAYMENT_MTD_NAME, REC_TIMEOUT_1, REC_TIMEOUT_2, REC_THRESHOLD, ACTIVE_IND, LAST_UPDATE_DT) 
VALUES (                      'BOCI',  '02',             'BOC - VI/MC',        0,           0,           0,             'Y',        now());

INSERT INTO `PA_POS_PAY_MTD` (FI_CODE, PAYMENT_MTD_CODE, PAYMENT_MTD_NAME, REC_TIMEOUT_1, REC_TIMEOUT_2, REC_THRESHOLD, ACTIVE_IND, LAST_UPDATE_DT) 
VALUES (                      'BCMP',  '02',             'BCMP - VC/MC/JC',    0,           0,           0,             'Y',        now());

INSERT INTO `PA_POS_PAY_MTD` (FI_CODE, PAYMENT_MTD_CODE, PAYMENT_MTD_NAME, REC_TIMEOUT_1, REC_TIMEOUT_2, REC_THRESHOLD, ACTIVE_IND, LAST_UPDATE_DT) 
VALUES (                      'BCMP',  '03',             'BCMP - CUP',         0,           0,           0,             'Y',        now());

-------------------------------------------------------------------------------

/* Sample data for internal testing (Link to FI) */

DELETE FROM `PA_POS_MERCHANT` WHERE APP_ID = 'PPSB';
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'PPSB',  '01',             'XXX', 'XX',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());

DELETE FROM `PA_POS_MERCHANT` WHERE APP_ID = 'BOCI';
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'BOCI',  '02',             'XXX', 'XX',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());

DELETE FROM `PA_POS_MERCHANT` WHERE APP_ID = 'BCMP';
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'BCMP',  '02',             'XXX', 'XX',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'BCMP',  '03',             'XXX', 'XX',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());

-------------------------------------------------------------------------------

/* Sample data for internal testing (Link to simulator) */

DELETE FROM `PA_POS_MERCHANT` WHERE APP_ID = 'TEST';
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'PPSB',  '01',             'TEST', '00',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());

DELETE FROM `PA_POS_MERCHANT` WHERE APP_ID = 'TBOCI';
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'BOCI',  '02',             'TBOCI', '00',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());

DELETE FROM `PA_POS_MERCHANT` WHERE APP_ID = 'TBCMP';
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'BCMP',  '02',             'TBCMP', '00',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'BCMP',  '03',             'TBCMP', '00',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());

-------------------------------------------------------------------------------

/* SIT/UAT RA001, RA006, RA009 */

DELETE FROM `PA_POS_MERCHANT` WHERE APP_ID = 'RA001';
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'PPSB',  '01',             'RA001','00',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());

DELETE FROM `PA_POS_MERCHANT` WHERE APP_ID = 'RA006';
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'PPSB',  '01',             'RA006','00',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());

DELETE FROM `PA_POS_MERCHANT` WHERE APP_ID = 'RA009';
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'PPSB',  '01',             'RA009','00',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());

-------------------------------------------------------------------------------

/* PAY01, PAY02, PAY03 */

DELETE FROM `PA_POS_MERCHANT` WHERE APP_ID = 'PAY01';
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'PPSB',  '01',             'PAY01','00',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'BOCI',  '02',             'PAY01','00',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'BCMP',  '02',             'PAY01','00',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'BCMP',  '03',             'PAY01','00',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());


DELETE FROM `PA_POS_MERCHANT` WHERE APP_ID = 'PAY02';
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'PPSB',  '01',             'PAY02','00',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'BOCI',  '02',             'PAY02','00',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'BCMP',  '02',             'PAY02','00',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'BCMP',  '03',             'PAY02','00',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());


DELETE FROM `PA_POS_MERCHANT` WHERE APP_ID = 'PAY03';
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'PPSB',  '01',             'PAY03','00',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'BOCI',  '02',             'PAY03','00',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'BCMP',  '02',             'PAY03','00',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());
INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'BCMP',  '03',             'PAY03','00',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());

-------------------------------------------------------------------------------

