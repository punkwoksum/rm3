<?xml version="1.0" encoding="utf-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
	<xsl:output method="html" encoding="utf-8"/>
	<xsl:template match="PaymentReconRpt">
		<html lang="en">
			<head>
				<meta http-equiv="Content-Type" content="text/html;charset=utf-8"/>
				<title>
					<xsl:apply-templates select="@name"/> (<xsl:apply-templates select="@id"/>)
				</title>
				<style>
					body, p, tr, td, th { font-family: courier new, courier; monospace; font-size: 11px; }
					hr { height: 2px; margin: 0; border-width: 1px 0; border-style: solid; border-color: #333; }
					table { border: 0; width: fit-content; }
					td, th { padding-right: .25rem; white-space: nowrap; width: fit-content; }
					.text-center { text-align: center !important; }
					.text-end { text-align: right !important; }
				</style>
			</head>
			<body>
				<table style="min-width: 800px">
					<xsl:apply-templates select="Criteria"/>
				</table>
				<table style="min-width: 800px">
					<xsl:apply-templates select="Result/Summary/BeforeDeptBusDayCutoff"/>
					<xsl:apply-templates select="Result/Summary/WithinDeptBusDayCutoff"/>
					<xsl:apply-templates select="Result/Summary/AfterDeptBusDayCutoff"/>
					<xsl:apply-templates select="Result/Summary"/>
					<tr>
						<td colspan="7">*Txn Date Time refers to the transaction date time recorded by
							departmental system.
						</td>
					</tr>
					<tr>
						<td colspan="9" style="height: 15px">
							<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
						</td>
					</tr>
					<tr>
						<td class="text-center" colspan="7">*** End of Report ***</td>
					</tr>
				</table>
			</body>
		</html>
	</xsl:template>
	<xsl:template match="Criteria">
		<tr>
			<td style="width: 18%">
				<strong>Report ID:</strong>
			</td>
			<td style="width: 18%">
				<strong>
					<xsl:value-of select="../@id"/>
				</strong>
			</td>
			<td style="width: 18%">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
			<td style="width: 18%" class="text-end">
				<strong>Rpt Gen. Date:</strong>
			</td>
			<td>
				<strong>
					<xsl:value-of select="../@rptGenDateTime"/>
				</strong>
			</td>
		</tr>
		<tr>
			<td>
				<strong>Report Name:</strong>
			</td>
			<td colspan="4">
				<strong>
					<xsl:value-of select="../@name"/>
				</strong>
			</td>
		</tr>
		<tr>
			<td colspan="5" style="height: 30px">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
	</xsl:template>
	<xsl:template match="Result/Summary/BeforeDeptBusDayCutoff">
		<tr>
			<td>
				Payment Credit Date:
			</td>
			<td colspan="2">
				<xsl:value-of select="../../../Criteria/PaymentCreditDate"/>
			</td>
			<td colspan="6">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td colspan="9">
				TRANSACTIONS FROM THE DAY BEFORE PREVIOUS DEPARTMENTAL BUSINESS DAY BUT PAYMENT CREDITED IN CURRENT DAY (A)
			</td>
		</tr>
		<tr>
			<td colspan="9" style="height: 16px">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td>
				Merchant ID:
			</td>
			<td colspan="2">
				<xsl:value-of select="../../../Criteria/MerchantID"/>
			</td>
			<td colspan="6">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td>
				Financial Institution:
			</td>
			<td colspan="2">
				<xsl:value-of select="../../../Criteria/FIName"/>
			</td>
			<td colspan="6">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td>
				Payment Method:
			</td>
			<td colspan="2">
				<xsl:value-of select="../../../Criteria/PaymentMethodName"/>
			</td>
			<td colspan="6">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td colspan="9">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td>
				Application Ref No.
			</td>
			<td>
				EGIS Payment ID
			</td>
			<td>
				FI Link Key
			</td>
			<td>
				FI Trace Key
			</td>
			<td>
				LDW operator transaction ID
			</td>
			<td>
				*Txn Date Time
			</td>
			<td>
				Dept Bus Date
			</td>
			<td>
				Payment Amount
			</td>
			<td>
				LDW Gateway Merchant ID
			</td>
		</tr>
		<tr>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
		</tr>
		<xsl:for-each select="Detail">
			<tr>
				<td>
					<xsl:value-of select="AppRefNo"/>
				</td>
				<td>
					<xsl:value-of select="PaymentID"/>
				</td>
				<td>
					<xsl:value-of select="FILinkKey"/>
				</td>
				<td>
					<xsl:value-of select="FITraceKey"/>
				</td>
				<td>
					<xsl:value-of select="LdwOperatorTranId"/>
				</td>
				<td>
					<xsl:value-of select="TxnDateTime"/>
				</td>
				<td>
					<xsl:value-of select="DeptBusDay"/>
				</td>
				<td class="text-end">
					<xsl:value-of select="PaymentAmount"/>
				</td>
				<td>
					<xsl:value-of select="LdwGatewayMrchtID"/>
				</td>
			</tr>
		</xsl:for-each>
		<tr>
			<td colspan="3">
				Total Number of Transactions for this Payment Method:
			</td>
			<td colspan="6">
				<xsl:value-of select="@totalNumOfTxn"/>
			</td>
		</tr>
		<tr>
			<td colspan="3">
				Total Payment Amount for this Payment Method:
			</td>
			<td colspan="6">
				<xsl:value-of select="@totalPaymentAmount"/>
			</td>
		</tr>
		<tr>
			<td colspan="9" style="height: 30px">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
	</xsl:template>
	<xsl:template match="Result/Summary/WithinDeptBusDayCutoff">
		<tr>
			<td>
				Payment Credit Date:
			</td>
			<td colspan="8">
				<xsl:value-of select="../../../Criteria/PaymentCreditDate"/>
			</td>
		</tr>
		<tr>
			<td colspan="9">
				<p>TRANSACTIONS FROM THE PREVIOUS DEPARTMENTAL BUSINESS DAY AND PAYMENT CREDITED IN CURRENT DAY (B)</p>
			</td>
		</tr>
		<tr>
			<td colspan="9" style="height: 16px">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td>
				Merchant ID:
			</td>
			<td colspan="2">
				<xsl:value-of select="../../../Criteria/MerchantID"/>
			</td>
			<td colspan="6">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td>
				Financial Institution:
			</td>
			<td colspan="8">
				<xsl:value-of select="../../../Criteria/FIName"/>
			</td>
		</tr>
		<tr>
			<td>
				Payment Method:
			</td>
			<td colspan="8">
				<xsl:value-of select="../../../Criteria/PaymentMethodName"/>
			</td>
		</tr>
		<tr>
			<td colspan="9">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td>
				Application Ref No.
			</td>
			<td>
				EGIS Payment ID
			</td>
			<td>
				FI Link Key
			</td>
			<td>
				FI Trace Key
			</td>
			<td>
				LDW operator transaction ID
			</td>
			<td>
				*Txn Date Time
			</td>
			<td>
				Dept Bus Date
			</td>
			<td>
				Payment Amount
			</td>
			<td>
				LDW Gateway Merchant ID
			</td>
		</tr>
		<tr>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
		</tr>
		<xsl:for-each select="Detail">
			<tr>
				<td>
					<xsl:value-of select="AppRefNo"/>
				</td>
				<td>
					<xsl:value-of select="PaymentID"/>
				</td>
				<td>
					<xsl:value-of select="FILinkKey"/>
				</td>
				<td>
					<xsl:value-of select="FITraceKey"/>
				</td>
				<td>
					<xsl:value-of select="LdwOperatorTranId"/>
				</td>
				<td>
					<xsl:value-of select="TxnDateTime"/>
				</td>
				<td>
					<xsl:value-of select="DeptBusDay"/>
				</td>
				<td class="text-end">
					<xsl:value-of select="PaymentAmount"/>
				</td>
				<td>
					<xsl:value-of select="LdwGatewayMrchtID"/>
				</td>
			</tr>
		</xsl:for-each>
		<tr>
			<td colspan="3">
				Total Number of Transactions for this Payment Method:
			</td>
			<td colspan="6">
				<xsl:value-of select="@totalNumOfTxn"/>
			</td>
		</tr>
		<tr>
			<td colspan="3">
				Total Payment Amount for this Payment Method:
			</td>
			<td colspan="6">
				<xsl:value-of select="@totalPaymentAmount"/>
			</td>
		</tr>
		<tr>
			<td colspan="9" style="height: 30px">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
	</xsl:template>
	<xsl:template match="Result/Summary/AfterDeptBusDayCutoff">
		<tr>
			<td>
				Payment Credit Date:
			</td>
			<td colspan="2">
				<xsl:value-of select="../../../Criteria/PaymentCreditDate"/>
			</td>
			<td colspan="6">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td colspan="9">
				<p>TRANSACTIONS RECEIVED AFTER PREVIOUS DEPARTMENTAL BUSINESS DAY CUTOFF AND PAYMENT CREDITED IN CURRENT DAY (C)</p>
			</td>
		</tr>
		<tr>
			<td style="height: 16px" colspan="9">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td>
				Merchant ID:
			</td>
			<td colspan="8">
				<xsl:value-of select="../../../Criteria/MerchantID"/>
			</td>
		</tr>
		<tr>
			<td>
				Financial Institution:
			</td>
			<td colspan="8">
				<xsl:value-of select="../../../Criteria/FIName"/>
			</td>
		</tr>
		<tr>
			<td>
				Payment Method:
			</td>
			<td colspan="8">
				<xsl:value-of select="../../../Criteria/PaymentMethodName"/>
			</td>
		</tr>
		<tr>
			<td colspan="9">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td>
				Application Ref No.
			</td>
			<td>
				EGIS Payment ID
			</td>
			<td>
				FI Link Key
			</td>
			<td>
				FI Trace Key
			</td>
			<td>
				LDW operator transaction ID
			</td>
			<td>
				*Txn Date Time
			</td>
			<td>
				Dept Bus Date
			</td>
			<td>
				Payment Amount
			</td>
			<td>
				LDW Gateway Merchant ID
			</td>
		</tr>
		<tr>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
		</tr>
		<xsl:for-each select="Detail">
			<tr>
				<td>
					<xsl:value-of select="AppRefNo"/>
				</td>
				<td>
					<xsl:value-of select="PaymentID"/>
				</td>
				<td>
					<xsl:value-of select="FILinkKey"/>
				</td>
				<td>
					<xsl:value-of select="FITraceKey"/>
				</td>
				<td>
					<xsl:value-of select="LdwOperatorTranId"/>
				</td>
				<td>
					<xsl:value-of select="TxnDateTime"/>
				</td>
				<td>
					<xsl:value-of select="DeptBusDay"/>
				</td>
				<td class="text-end">
					<xsl:value-of select="PaymentAmount"/>
				</td>
				<td>
					<xsl:value-of select="LdwGatewayMrchtID"/>
				</td>
			</tr>
		</xsl:for-each>
		<tr>
			<td colspan="3">
				Total Number of Transactions for this Payment Method:
			</td>
			<td colspan="6">
				<xsl:value-of select="@totalNumOfTxn"/>
			</td>
		</tr>
		<tr>
			<td colspan="3">
				Total Payment Amount for this Payment Method:
			</td>
			<td colspan="6">
				<xsl:value-of select="@totalPaymentAmount"/>
			</td>
		</tr>
		<tr>
			<td colspan="9" style="height: 30px">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
	</xsl:template>
	<xsl:template match="Result/Summary">
		<tr>
			<td colspan="3">
				<p>GRAND TOTAL NUMBER OF TRANSACTIONS:</p>
			</td>
			<td colspan="6">
				<xsl:value-of select="@grandTotalNumOfTxn"/>
			</td>
		</tr>
		<tr>
			<td colspan="3">
				GRAND TOTAL PAYMENT AMOUNT:
			</td>
			<td colspan="6">
				<xsl:value-of select="@grandTotalPaymentAmount"/>
			</td>
		</tr>
		<tr>
			<td colspan="9">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td colspan="9">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
	</xsl:template>
</xsl:stylesheet>
