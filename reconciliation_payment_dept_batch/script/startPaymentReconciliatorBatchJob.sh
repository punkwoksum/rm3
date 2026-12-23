#!/bin/sh
#
# $Id$
# Shell script to run Payment Reconciliation Job
#
if [ "$#" -ne 2 ]; then
  echo "Usage: $0 [paymentMethodCode] [fiCode]" >&2
  exit 1
fi

# Initialize enviroment
DIR_NAME=`dirname $0`
. ${DIR_NAME}/setEnv.sh > /dev/null

#
# Initialize application path
#
APPLICATION_HOME=${DIR_NAME}/..
APPLICATION_CONFIG_PATH=${APPLICATION_HOME}/config
APPLICATION_LIB_PATH=${APPLICATION_HOME}/lib

#
# Initialize application classpath
#
APPLICATION_CLASSPATH=
for thejar in ${APPLICATION_LIB_PATH}/*.jar
do
  APPLICATION_CLASSPATH=${APPLICATION_CLASSPATH}:${thejar}
done

#
# Setting up CLASSPATH
#
CLASSPATH=${APPLICATION_CLASSPATH}:${APPLICATION_CONFIG_PATH}:${JBOSS_CLIENT}
export CLASSPATH

APP_PROPERTIES_FILE=${APPLICATION_CONFIG_PATH}/paymentrecon_dept_batch.properties
PROGRAM_ID=hk.gov.gcis.rm.reconciliation.payment.departmental.batch.recon.PaymentReconciliatorBatchJob

#
# kill current running process before start a new process
#
PS_GREP_PATTERN="PaymentReconciliatorBatchJob"
ps -ef | grep $PS_GREP_PATTERN | grep -v grep | grep -v $0 | awk {'print $2'} | {
  while read pid; do
    CMD="kill $pid"
    echo $CMD
    $CMD
  done
}

# JAVA_OPTS="-Xms64m -Xmx256m"
JAVA_OPTS="-Xmx128m -Dhk.gov.gcis.rm.common.PROPERTIES_FILEPATH=${PROPERTIES_FILEPATH}"
JAVA="${JAVA_HOME}/bin/java"

echo "==============================================================================="
echo " Runtime Environment "
echo ""
echo " JAVA: ${JAVA} "
echo ""
echo " JAVA_OPTS: ${JAVA_OPTS} "
echo ""
echo " CLASSPATH: ${CLASSPATH} "
echo ""
echo "==============================================================================="

#
# Start program
#
# ${JAVA} ${JAVA_OPTS} ${PROGRAM_ID} ${APP_PROPERTIES_FILE} $* >> ${LOG_FILE} 2>&1
${JAVA} ${JAVA_OPTS} ${PROGRAM_ID} ${APP_PROPERTIES_FILE} $* 
