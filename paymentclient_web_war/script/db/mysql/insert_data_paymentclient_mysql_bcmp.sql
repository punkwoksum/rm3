/* Sample data to setup FI and payment method */
-- DELETE FROM `PA_POS_PAY_MTD` WHERE FI_CODE = 'BCMP';

INSERT INTO `PA_POS_PAY_MTD` (FI_CODE, PAYMENT_MTD_CODE, PAYMENT_MTD_NAME, REC_TIMEOUT_1, REC_TIMEOUT_2, REC_THRESHOLD, ACTIVE_IND, LAST_UPDATE_DT) 
VALUES (                      'BCMP',  '02',             'BCMP - VC/MC/JC',  0,          0,             0,             'Y',        now());

INSERT INTO `PA_POS_PAY_MTD` (FI_CODE, PAYMENT_MTD_CODE, PAYMENT_MTD_NAME, REC_TIMEOUT_1, REC_TIMEOUT_2, REC_THRESHOLD, ACTIVE_IND, LAST_UPDATE_DT) 
VALUES (                      'BCMP',  '03',             'BCMP - CUP',       0,          0,             0,             'Y',        now());
  
/* Sample data to setup merchant ID of the corresponding FI and payment method for an application ID (with branch code) */
-- DELETE FROM `PA_POS_MERCHANT` WHERE FI_CODE = 'BCMP';

INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'BCMP',  '02',             'XXX',  'XX',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());

INSERT INTO `PA_POS_MERCHANT` (FI_CODE, PAYMENT_MTD_CODE, APP_ID, APP_BRANCH_CODE, CURRENCY_CODE, MAX_PAYMENT_AMT, MIN_PAYMENT_AMT, MAX_REC_DAY, MAX_REC_COUNT, PAYMENT_MTD_START_DT, PAYMENT_MTD_END_DT, LAST_UPDATE_DT)
VALUES (                       'BCMP',  '03',             'XXX',  'XX',            'HKD',         999999999,       1,               1,           999,           now(),                DATE_ADD(now(), INTERVAL 365 DAY), now());