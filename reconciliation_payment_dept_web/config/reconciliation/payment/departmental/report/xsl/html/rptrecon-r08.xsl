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
						<td colspan="8">*FI Txn Date Time refers to the payment date time recorded by the payment service provider system. As no payment date time is available from the credit card payment service, settlement date will be used instead.</td>
					</tr>
					<tr>
						<td colspan="8" style="height: 15px">
							<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
						</td>
					</tr>
					<tr>
						<td class="text-center" colspan="8">*** End of Report ***</td>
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
			<td colspan="4">
				<strong>
					<xsl:value-of select="../@rptGenDateTime"/>
				</strong>
			</td>
		</tr>
		<tr>
			<td>
				<strong>Report Name:</strong>
			</td>
			<td colspan="7">
				<strong>
					<xsl:value-of select="../@name"/>
				</strong>
			</td>
		</tr>
		<tr>
			<td colspan="8">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td>
				Merchant ID:
			</td>
			<td colspan="7">
				<xsl:value-of select="MerchantID"/>
			</td>
		</tr>
		<xsl:if test="RefundAckDateFrom != ''">
			<tr>
				<td>
					Refund Ack Date:
				</td>
				<td colspan="7">
					<xsl:value-of select="RefundAckDateFrom"/> to <xsl:value-of select="RefundAckDateTo"/>
				</td>
			</tr>
		</xsl:if>
	</xsl:template>

	<xsl:template match="Result/Summary/Detail">
		<tr>
			<td colspan="8" style="height: 25px">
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
				*FI Txn Date Time
			</td>
			<td>
				Refund Ack Date
			</td>
			<td>
				Refund Amount
			</td>
			<td>
				FI Settlement Date
			</td>
			<td>
				Card Cat
			</td>
			<td>
				BIN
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
		</tr>

		<xsl:for-each select="RefundDetail">
			<tr>
				<td>
					<xsl:value-of select="FILinkKey"/>
				</td>
				<td>
					<xsl:value-of select="FITraceKey"/>
				</td>
				<td>
					<xsl:value-of select="TxDate"/>
				</td>
				<td>
					<xsl:value-of select="RefundAckDate"/>
				</td>
				<td class="text-end">
					<xsl:value-of select="PaymentAmount"/>
				</td>
				<td class="text-center">
					<xsl:value-of select="FIBusDay"/>
				</td>
				<td>
					<xsl:value-of select="CardCat"/>
				</td>
				<td>
					<xsl:value-of select="Bin"/>
				</td>
			</tr>
		</xsl:for-each>

		<xsl:if test="count(.) = 0">
			<tr>
				<td colspan="9" style="height: 15px">
					<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
				</td>
			</tr>
			<tr>
				<td colspan="9">
					<hr/>
				</td>
			</tr>
			<tr>
				<td colspan="2">
					FI Name:
				</td>
				<td colspan="7">
					<xsl:value-of select="../../../Criteria/FIName"/>
				</td>
			</tr>
			<tr>
				<td colspan="2">
					Payment Method Name:
				</td>
				<td colspan="7">
					<xsl:value-of select="PaymentMethodName"/>
				</td>
			</tr>
			<tr>
				<td colspan="2">
					Total Number of Refund Payment Transactions:
				</td>
				<td colspan="7">
					0
				</td>
			</tr>
			<tr>
				<td colspan="2">
					Total Amount of Refund Payment Transactions:
				</td>
				<td colspan="7">
					0.00
				</td>
			</tr>
			<tr>
				<td colspan="2">
					Total Amount of Refund Commission Charge:
				</td>
				<td colspan="7">
					0.00
				</td>
			</tr>

			<tr>
				<td colspan="9">
					<hr/>
				</td>
			</tr>
		</xsl:if>
		<xsl:for-each select=".">
			<tr>
				<td colspan="9" style="height: 15px">
					<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
				</td>
			</tr>
			<tr>
				<td colspan="9">
					<hr/>
				</td>
			</tr>
			<tr>
				<td colspan="2">
					FI Name:
				</td>
				<td colspan="7">
					<xsl:value-of select="../../../Criteria/FIName"/>
				</td>
			</tr>
			<tr>
				<td colspan="2">
					Payment Method Name:
				</td>
				<td colspan="7">
					<xsl:value-of select="PaymentMethodName"/>
				</td>
			</tr>
			<tr>
				<td colspan="2">
					Total Number of Refund Payment Transactions:
				</td>
				<td colspan="7">
					<xsl:value-of select="NumOfTxn"/>
				</td>
			</tr>
			<tr>
				<td colspan="2">
					Total Amount of Refund Payment Transactions:
				</td>
				<td colspan="7">
					<xsl:value-of select="PaymentAmount"/>
				</td>
			</tr>
			<tr>
				<td colspan="2">
					Total Amount of Refund Commission Charge:
				</td>
				<td colspan="7">
					<xsl:value-of select="RefundCommissionCharge"/>
				</td>
			</tr>

			<tr>
				<td colspan="9">
					<hr/>
				</td>
			</tr>
		</xsl:for-each>
	</xsl:template>
	<xsl:template match="Result/Summary">
		<tr>
			<td colspan="9" style="height: 25px">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td colspan="2">
				Grand Total Number of Refund Payment Transactions:
			</td>
			<td colspan="7">
				<xsl:value-of select="@totalNumOfTxn"/>
			</td>
		</tr>
		<tr>
			<td colspan="2">
				Grand Total Amount of Refund Payment Transactions:
			</td>
			<td colspan="7">
				<xsl:value-of select="@totalPaymentAmount"/>
			</td>
		</tr>
		<tr>
			<td colspan="2">
				Grand Total Amount of Refund Commission Charge:
			</td>
			<td colspan="7">
				<xsl:value-of select="@totalRefundCommissionCharge"/>
			</td>
		</tr>
	</xsl:template>
</xsl:stylesheet>
