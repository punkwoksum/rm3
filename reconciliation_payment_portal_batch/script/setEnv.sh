#!/bin/sh
# *************************************************************************
# This script sets the following variables:
#
# JAVA_HOME  - Location of the version of Java used to start your Java 
#              Program. This variable must point to the root directory of a 
#              JDK/JRE installation. 
#
# PATH       - Adds the JDK/JRE directories to the system path.  
#
# JBOSS_CLIENT - Jboss client path  
#
# PROPERTIES_FILEPATH   - Directory of properties file
# *************************************************************************

# Set JAVA_HOME to java virtual machine you want to run on server side.
JAVA_HOME=/bd-xxx-app/app/openjdk/jdk-17.0.xx/
export JAVA_HOME

# Set PATH 
PATH=${JAVA_HOME}/bin:${PATH} 
export PATH

JBOSS_CLIENT=/bd-xxx-app/portal/jboss-eap-8.0_portal/bin/client/jboss-client.jar
export JBOSS_CLIENT

PROPERTIES_FILEPATH=/bd-xxxxx-app/portal/batch/reconciliation/payment
export PROPERTIES_FILEPATH

