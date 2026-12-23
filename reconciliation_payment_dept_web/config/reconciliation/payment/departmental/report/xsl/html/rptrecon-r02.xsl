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
				<table style="min-width: 900px">
					<xsl:apply-templates select="Criteria"/>
					<xsl:apply-templates select="Result/CurrentDateCredited/BeforeDeptBusDayCutoff"/>
					<xsl:apply-templates select="Result/CurrentDateCredited/WithinDeptBusDayCutoff"/>
					<xsl:apply-templates select="Result/CurrentDateCredited/AfterDeptBusDayCutoff"/>
					<xsl:apply-templates select="Result/CurrentDateCredited/ErroneousPayment"/>
					<xsl:apply-templates select="Result/CurrentDateCredited"/>
					<xsl:apply-templates select="Result/PrevDateCredited/WithinDeptBusDayCutoff"/>
					<xsl:apply-templates select="Result/PaymentNotCredited/WithinDeptBusDayCutoff"/>
					<tr>
						<td class="text-center" colspan="6">*** End of Report ***</td>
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
			<td>
				<strong>
					<xsl:value-of select="../@id"/>
				</strong>
			</td>
			<td class="text-end">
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
			<td colspan="3">
				<strong>
					<xsl:value-of select="../@name"/>
				</strong>
			</td>
		</tr>
		<tr>
			<td colspan="4" style="height: 20px">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td>
				Merchant ID:
			</td>
			<td colspan="3">
				<xsl:value-of select="MerchantID"/>
			</td>
		</tr>
		<tr>
			<td>
				Financial Institution:
			</td>
			<td colspan="3">
				<xsl:value-of select="FIName"/>
			</td>
		</tr>
		<tr>
			<td>
				Payment Method:
			</td>
			<td colspan="3">
				<xsl:value-of select="PaymentMethodName"/>
			</td>
		</tr>
		<tr>
			<td>
				Payment Credit Date:
			</td>
			<td colspan="3">
				<xsl:value-of select="PaymentCreditDate"/>
			</td>
		</tr>
		<tr>
			<td colspan="2">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
			<td class="text-end">No. of Transactions</td>
			<td class="text-end">Payment Amount</td>
		</tr>
		<tr>
			<td colspan="2"/>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
		</tr>
	</xsl:template>
	<xsl:template match="Result/CurrentDateCredited/BeforeDeptBusDayCutoff">
		<tr>
			<td colspan="2">
				TRANSACTIONS FROM THE DAY BEFORE PREVIOUS DEPARTMENTAL BUSINESS DAY
			</td>
			<td class="text-end">
				<xsl:value-of select="@totalNumOfTxn"/>
			</td>
			<td class="text-end">
				<xsl:value-of select="@totalPaymentAmount"/>
			</td>
		</tr>
		<tr>
			<td colspan="4">BUT PAYMENT CREDITED IN CURRENT DAY (A)</td>
		</tr>
		<tr>
			<td colspan="4" style="height: 20px">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
	</xsl:template>
	<xsl:template match="Result/CurrentDateCredited/WithinDeptBusDayCutoff">
		<tr>
			<td colspan="2">
				<p>TRANSACTIONS FROM THE PREVIOUS DEPARTMENTAL BUSINESS DAY AND PAYMENT</p>
			</td>
			<td class="text-end">
				<xsl:value-of select="@totalNumOfTxn"/>
			</td>
			<td class="text-end">
				<xsl:value-of select="@totalPaymentAmount"/>
			</td>
		</tr>
		<tr>
			<td colspan="4">CREDITED IN CURRENT DAY (B)</td>
		</tr>
		<tr>
			<td colspan="4" style="height: 20px">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
	</xsl:template>
	<xsl:template match="Result/CurrentDateCredited/AfterDeptBusDayCutoff">
		<tr>
			<td colspan="2">TRANSACTIONS RECEIVED AFTER PREVIOUS DEPARTMENTAL BUSINESS DAY CUTOFF</td>
			<td class="text-end">
				<xsl:value-of select="@totalNumOfTxn"/>
			</td>
			<td class="text-end">
				<xsl:value-of select="@totalPaymentAmount"/>
			</td>
		</tr>
		<tr>
			<td colspan="4">AND PAYMENT CREDITED IN CURRENT DAY (C)</td>
		</tr>
		<tr>
			<td colspan="4" style="height: 20px">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
	</xsl:template>
	<xsl:template match="Result/CurrentDateCredited/ErroneousPayment">
		<tr>
			<td colspan="2">
				ERRONEOUS PAYMENT (D)
			</td>
			<td class="text-end">
				<xsl:value-of select="@totalNumOfTxn"/>
			</td>
			<td class="text-end">
				<xsl:value-of select="@totalPaymentAmount"/>
			</td>
		</tr>
		<tr>
			<td colspan="4">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td colspan="2">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
			<td>
				<hr/>
			</td>
			<td>
				<hr/>
			</td>
		</tr>
	</xsl:template>
	<xsl:template match="Result/CurrentDateCredited">
		<tr>
			<td colspan="2" class="text-end">
				CURRENT DAY CREDITED PAYMENT
			</td>
			<td class="text-end">
				<xsl:value-of select="@grandTotalNumOfTxn"/>
			</td>
			<td class="text-end">
				<xsl:value-of select="@grandTotalPaymentAmount"/>
			</td>
		</tr>
		<tr>
			<td colspan="4" style="height: 20px">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
	</xsl:template>
	<xsl:template match="Result/PrevDateCredited/WithinDeptBusDayCutoff">
		<tr>
			<td colspan="2">
				TRANSACTIONS FROM THE PREVIOUS DEPARTMENTAL BUSINESS DAY (OR DELAYED<br/>
			</td>
			<td class="text-end">
				<xsl:value-of select="@totalNumOfTxn"/>
			</td>
			<td class="text-end">
				<xsl:value-of select="@totalPaymentAmount"/>
			</td>
		</tr>
		<tr>
			<td colspan="4">TRANSACTIONS) AND PAYMENT ALREADY CREDITED IN PREVIOUS DAY (E)</td>
		</tr>
		<tr>
			<td colspan="4" style="height: 20px">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
	</xsl:template>
	<xsl:template match="Result/PaymentNotCredited/WithinDeptBusDayCutoff">
		<tr>
			<td colspan="2">TRANSACTIONS FROM THE PREVIOUS DEPARTMENTAL BUSINESS DAY BUT PAYMENT</td>
			<td class="text-end">
				<xsl:value-of select="@totalNumOfTxn"/>
			</td>
			<td class="text-end">
				<xsl:value-of select="@totalPaymentAmount"/>
			</td>
		</tr>
		<tr>
			<td colspan="4">NOT YET CREDITED (F)</td>
		</tr>
		<td colspan="4" style="height: 15px">
			<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
		</td>
	</xsl:template>
</xsl:stylesheet>
