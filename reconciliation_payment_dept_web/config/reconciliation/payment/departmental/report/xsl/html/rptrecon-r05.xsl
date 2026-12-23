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
					<xsl:apply-templates select="Result/Summary/Detail"/>
					<xsl:apply-templates select="Result/Summary"/>
					<tr>
						<td colspan="13">*FI Txn Date Time refers to the payment date time recorded by the payment service provider system. As no payment date time is available from the credit card payment service, settlement date will be used instead.</td>
					</tr>
					<tr>
						<td colspan="9" style="height: 15px">
							<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
						</td>
					</tr>
					<tr>
						<td class="text-center" colspan="12">*** End of Report ***</td>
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
			<td style="width: 10%">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
			<td class="text-end">
				<strong>Rpt Gen. Date:</strong>
			</td>
			<td colspan="9">
				<strong>
					<xsl:value-of select="../@rptGenDateTime"/>
				</strong>
			</td>
		</tr>
		<tr>
			<td>
				<strong>Report Name:</strong>
			</td>
			<td colspan="12">
				<strong>
					<xsl:value-of select="../@name"/>
				</strong>
			</td>
		</tr>
		<tr>
			<td colspan="13">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td>
				Merchant ID:
			</td>
			<td colspan="12">
				<xsl:value-of select="MerchantID"/>
			</td>
		</tr>
		<xsl:if test="TxDateFrom != ''">
			<tr>
				<td>
					Transaction Date:
				</td>
				<td colspan="12">
					<xsl:value-of select="TxDateFrom"/> to <xsl:value-of select="TxDateTo"/>
				</td>
			</tr>
		</xsl:if>
		<xsl:if test="UpdateDateFrom != ''">
			<tr>
				<td>
					Update Date:
				</td>
				<td colspan="12">
					<xsl:value-of select="UpdateDateFrom"/> to <xsl:value-of select="UpdateDateTo"/>
				</td>
			</tr>
		</xsl:if>
		<tr>
			<td>
				Financial Institution:
			</td>
			<td colspan="12">
				<xsl:value-of select="FIName"/>
			</td>
		</tr>
		<tr>
			<td>
				Payment Method:
			</td>
			<td colspan="12">
				<xsl:value-of select="PaymentMethodName"/>
			</td>
		</tr>
		<tr>
			<td colspan="13">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td colspan="13">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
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
				*FI Txn Date Time
			</td>
			<td>
				Update Date Time
			</td>
			<td>
				Payment Amount
			</td>
			<td>
				FI Settlement Date
			</td>
			<td>
				Application Ref No.
			</td>
			<td>
				Refund by BD
			</td>
			<td>
				Commission Included
			</td>
			<td>
				BD Fail
			</td>
			<td>
				PS Fail
			</td>
			<td>
				FI Fail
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
	</xsl:template>
	<xsl:template match="Result/Summary/Detail">
		<xsl:for-each select=".">
			<tr>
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
					<xsl:value-of select="TxDate"/>
				</td>
				<td>
					<xsl:value-of select="UpdateDate"/>
				</td>
				<td class="text-end">
					<xsl:value-of select="PaymentAmount"/>
				</td>
				<td class="text-end">
					<xsl:value-of select="FIBusDay"/>
				</td>
				<td>
					<xsl:value-of select="AppRefNo"/>
				</td>
				<td>
					<xsl:value-of select="RefundByBD"/>
				</td>
				<td>
					<xsl:value-of select="CommissionFlag"/>
				</td>
				<td>
					<xsl:value-of select="BDError"/>
				</td>
				<td>
					<xsl:value-of select="PSError"/>
				</td>
				<td>
					<xsl:value-of select="FIError"/>
				</td>
			</tr>
			<tr>
				<td style="vertical-align: middle">
					Remarks:
				</td>
				<td colspan="12">
					<xsl:value-of select="Remark"/>
				</td>
			</tr>
		</xsl:for-each>
		<tr>
			<td colspan="13">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td colspan="13" style="height: 15px">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
	</xsl:template>
	<xsl:template match="Result/Summary">
		<tr>
			<td colspan="5">
				Number of Erroneous Payment Transactions Updated for this Financial Institution:
			</td>
			<td colspan="8">
				<xsl:value-of select="@numOfErrTxnUpdated"/>
			</td>
		</tr>
		<tr>
			<td colspan="5">
				Total Amount of Erroneous Payment Transactions Updated for this Financial Institution:
			</td>
			<td colspan="8">
				<xsl:value-of select="@errPaymentAmountUpdated"/>
			</td>
		</tr>
		<tr>
			<td colspan="13" style="height: 15px">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
	</xsl:template>
</xsl:stylesheet>
