package api.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Класс GetRequestResult сущность для приема и сохранения xml файлов
 * by Ostrovskiy S.S.
 */
@Entity
@Table(name = "get_request_results")
public class GetRequestResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "message")
    private String message;

    @Column(name = "processing_date")
    private String processingDate;

    @Column(name = "processing_status")
    private String processingStatus;

    @Column(name = "request_id_portal")
    private String requestIdPortal;

    @Column(name = "request_id_epgU")
    private String requestIdEPGU;

    @OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name = "request_result_id")
    private RequestResult requestResult;

    public GetRequestResult() {
    }

    public GetRequestResult(Long id, String message, String processingDate,
                            String processingStatus, String requestIdPortal,
                            String requestIdEPGU, RequestResult requestResult) {
        this.id = id;
        this.message = message;
        this.processingDate = processingDate;
        this.processingStatus = processingStatus;
        this.requestIdPortal = requestIdPortal;
        this.requestIdEPGU = requestIdEPGU;
        this.requestResult = requestResult;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getProcessingDate() {
        return processingDate;
    }

    public void setProcessingDate(String processingDate) {
        this.processingDate = processingDate;
    }

    public String getProcessingStatus() {
        return processingStatus;
    }

    public void setProcessingStatus(String processingStatus) {
        this.processingStatus = processingStatus;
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

    public RequestResult getRequestResult() {
        return requestResult;
    }

    public void setRequestResult(RequestResult requestResult) {
        this.requestResult = requestResult;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        GetRequestResult that = (GetRequestResult) o;
        return Objects.equals(id, that.id) && Objects.equals(message, that.message) && Objects.equals(processingDate, that.processingDate) && Objects.equals(processingStatus, that.processingStatus) && Objects.equals(requestIdPortal, that.requestIdPortal) && Objects.equals(requestIdEPGU, that.requestIdEPGU) && Objects.equals(requestResult, that.requestResult);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, message, processingDate, processingStatus, requestIdPortal, requestIdEPGU, requestResult);
    }

    @Override
    public String toString() {
        return "GetRequestResult{" +
                "id=" + id +
                ", message='" + message + '\'' +
                ", processingDate='" + processingDate + '\'' +
                ", processingStatus='" + processingStatus + '\'' +
                ", requestIdPortal='" + requestIdPortal + '\'' +
                ", requestIdEPGU='" + requestIdEPGU + '\'' +
                ", requestResult=" + requestResult +
                '}';
    }
}
