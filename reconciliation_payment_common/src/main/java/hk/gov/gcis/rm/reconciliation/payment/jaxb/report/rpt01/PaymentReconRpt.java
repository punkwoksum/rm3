/*
 * This class was automatically generated with 
 * <a href="http://www.castor.org">Castor 1.3.3</a>, using an XML
 * Schema.
 * $Id$
 */

package hk.gov.gcis.rm.reconciliation.payment.jaxb.report.rpt01;

import java.io.Serial;
import java.io.Serializable;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlAttribute;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
/**
 * The type Payment recon rpt.
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "PaymentReconRpt")
public class PaymentReconRpt implements Serializable {

    /**
     * The constant serialVersionUID.
     */
    @Serial
    private static final long serialVersionUID = -1529851009338568190L;

    /**
     * The Id.
     */
    @XmlAttribute
    private String id;
    /**
     * The Name.
     */
    @XmlAttribute
    private String name;

    /**
     * The Rpt gen date time.
     */
    @XmlAttribute
    private String rptGenDateTime;

    /**
     * The Criteria.
     */
    @XmlElement(name = "Criteria")
    private Criteria criteria;
    /**
     * The Result.
     */
    @XmlElement(name = "Result")
    private Result result;

    public Criteria getCriteria() {
        return criteria;
    }

    public void setCriteria(Criteria criteria) {
        this.criteria = criteria;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Result getResult() {
        return result;
    }

    public void setResult(Result result) {
        this.result = result;
    }

    public String getRptGenDateTime() {
        return rptGenDateTime;
    }

    public void setRptGenDateTime(String rptGenDateTime) {
        this.rptGenDateTime = rptGenDateTime;
    }
}
