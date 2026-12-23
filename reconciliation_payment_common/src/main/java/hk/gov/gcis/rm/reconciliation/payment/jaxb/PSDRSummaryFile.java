package hk.gov.gcis.rm.reconciliation.payment.jaxb;

import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

import hk.gov.gcis.rm.reconciliation.payment.jaxb.adapter.LocalDateTimeAdapter;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;

/**
 * The type Psdr summary file.
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "PSDRSummaryFile")
public class PSDRSummaryFile implements Serializable {

    /**
     * The constant serialVersionUID.
     */
    @Serial
    private static final long serialVersionUID = 7881667384795088887L;

    /**
     * The Batch id.
     */
    @XmlElement(name = "BatchID")
    private String batchID;

    /**
     * The File name.
     */
    @XmlElement(name = "FileName")
    private String fileName;

    /**
     * The Record count.
     */
    @XmlElement(name = "RecordCount")
    private Integer recordCount;

    /**
     * The Export dt.
     */
    @XmlElement(name = "ExportDt")
    @XmlJavaTypeAdapter(LocalDateTimeAdapter.ISO8601.class)
    private Instant exportDt;

    /**
     * The Psdr list.
     */
    @XmlElement(name = "PSDR")
    private final List<PSDR> psdrList = new ArrayList<>();

    /**
     * Sets psdr.
     *
     * @param psdrList the psdr list
     */
    public void setPSDR(List<PSDR> psdrList) {
        this.psdrList.addAll(psdrList);
    }

    /**
     * Gets psdr.
     *
     * @return the psdr
     */
    public List<PSDR> getPSDR() {
        return psdrList;
    }

    public String getBatchID() {
        return batchID;
    }

    public void setBatchID(String batchID) {
        this.batchID = batchID;
    }

    public Instant getExportDt() {
        return exportDt;
    }

    public void setExportDt(Instant exportDt) {
        this.exportDt = exportDt;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public Integer getRecordCount() {
        return recordCount;
    }

    public void setRecordCount(Integer recordCount) {
        this.recordCount = recordCount;
    }
}
