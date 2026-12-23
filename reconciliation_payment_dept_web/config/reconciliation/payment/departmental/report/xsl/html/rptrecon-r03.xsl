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
					<td colspan="9" style="height: 15px">
						<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
					</td>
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
			<td colspan="5">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td colspan="2">
				Merchant ID:
			</td>
			<td colspan="2">
				<xsl:value-of select="MerchantID"/>
			</td>
			<td>
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td colspan="2">
				Financial Institution Settlement Date:
			</td>
			<td colspan="2">
				<xsl:value-of select="FIBusDayFrom"/> to <xsl:value-of select="FIBusDayTo"/>
			</td>
			<td>
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td colspan="5">
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
		</tr>
		<tr>
			<td>
				FI Name
			</td>
			<td>
				Payment Method Name
			</td>
			<td>
				No. of Transactions
			</td>
			<td>
				Total Payment Amount
			</td>
			<td>
				Commission Charge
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
		</tr>
	</xsl:template>
	<xsl:template match="Result/Summary/Detail">
		<xsl:if test="count(.) = 0">
			<tr>
				<td>
					<xsl:value-of select="../../../Criteria/FIName"/>
				</td>
				<td>
					<xsl:value-of select="PaymentMethodName"/>
				</td>
				<td class="text-end">0</td>
				<td class="text-end">0.00</td>
				<td class="text-end">0.00</td>
			</tr>
		</xsl:if>
		<xsl:for-each select=".">
			<tr>
				<td>
					<xsl:value-of select="FIName"/>
				</td>
				<td>
					<xsl:value-of select="PaymentMethodName"/>
				</td>
				<td class="text-end">
					<xsl:value-of select="NumOfTxn"/>
				</td>
				<td class="text-end">
					<xsl:value-of select="PaymentAmount"/>
				</td>
				<td class="text-end">
					<xsl:value-of select="CommissionCharge"/>
				</td>
			</tr>
		</xsl:for-each>
		<tr>
			<td>
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
			<td>
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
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
	<xsl:template match="Result/Summary">
		<tr>
			<td>
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
			<td>
				<xsl:text disable-output-escaping="yes"><![CDATA[&nbsp;]]></xsl:text>
			</td>
			<td class="text-end">
				<xsl:value-of select="@totalNumOfTxn"/>
			</td>
			<td class="text-end">
				<xsl:value-of select="@totalPaymentAmount"/>
			</td>
			<td class="text-end">
				<xsl:value-of select="@totalCommissionCharge"/>
			</td>
		</tr>
	</xsl:template>
</xsl:stylesheet>
