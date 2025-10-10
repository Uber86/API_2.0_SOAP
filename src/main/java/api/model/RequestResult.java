package api.model;

import jakarta.persistence.*;

import java.util.Objects;

/**
 * Класс RequestResult сущность для ответа и сохранения по методу GetRequestResult
 * by Ostrovskiy S.S.
 */
@Entity
@Table(name = "request_results")
public class RequestResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "request_id_portal")
    private String requestIdPortal;

    @Column(name = "request_id_epgU")
    private String requestIdEPGU;

    @Column(name = "request_version")
    private Integer requestVersion;

    @Column(name = "status")
    private String status;

    @Column(name = "message")
    private String message;

    @Column(name = "is_sent")
    private Boolean isSent = false;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "xml_file_id")
    private XmlFile xmlFile;

    @OneToOne(mappedBy = "requestResult", orphanRemoval = true)
    private GetRequestResult getRequestResult;

    public RequestResult() {
    }

    public RequestResult(Long id, String requestIdPortal,
                         String requestIdEPGU, Integer requestVersion,
                         String status, String message, Boolean isSent,
                         XmlFile xmlFile, GetRequestResult getRequestResult) {
        this.id = id;
        this.requestIdPortal = requestIdPortal;
        this.requestIdEPGU = requestIdEPGU;
        this.requestVersion = requestVersion;
        this.status = status;
        this.message = message;
        this.isSent = isSent;
        this.xmlFile = xmlFile;
        this.getRequestResult = getRequestResult;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRequestIdPortal() {
        return requestIdPortal;
    }

    public void setRequestIdPortal(String requestIdPortal) {
        this.requestIdPortal = requestIdPortal;
    }

    public String getRequestIdEPGU() {
        return requestIdEPGU;
    }

    public void setRequestIdEPGU(String requestIdEPGU) {
        this.requestIdEPGU = requestIdEPGU;
    }

    public Integer getRequestVersion() {
        return requestVersion;
    }

    public void setRequestVersion(Integer requestVersion) {
        this.requestVersion = requestVersion;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public XmlFile getXmlFile() {
        return xmlFile;
    }

    public void setXmlFile(XmlFile xmlFile) {
        this.xmlFile = xmlFile;
    }

    public GetRequestResult getGetRequestResult() {
        return getRequestResult;
    }

    public void setGetRequestResult(GetRequestResult getRequestResult) {
        this.getRequestResult = getRequestResult;
    }

    public Boolean getSent() {
        return isSent;
    }

    public void setSent(Boolean sent) {
        isSent = sent;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RequestResult that = (RequestResult) o;
        return Objects.equals(id, that.id) && Objects.equals(requestIdPortal, that.requestIdPortal) && Objects.equals(requestIdEPGU, that.requestIdEPGU) && Objects.equals(requestVersion, that.requestVersion) && Objects.equals(status, that.status) && Objects.equals(message, that.message) && Objects.equals(isSent, that.isSent) && Objects.equals(xmlFile, that.xmlFile) && Objects.equals(getRequestResult, that.getRequestResult);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, requestIdPortal, requestIdEPGU, requestVersion, status, message, isSent, xmlFile, getRequestResult);
    }

    @Override
    public String toString() {
        return "RequestResult{" +
                "id=" + id +
                ", requestIdPortal='" + requestIdPortal + '\'' +
                ", requestIdEPGU='" + requestIdEPGU + '\'' +
                ", requestVersion=" + requestVersion +
                ", status='" + status + '\'' +
                ", message='" + message + '\'' +
                ", isSent=" + isSent +
                ", xmlFile=" + xmlFile +
                ", getRequestResult=" + getRequestResult +
                '}';
    }
}
