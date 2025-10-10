package api.model;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;


import java.util.Objects;

/**
 * Класс XmlFile сущность для приема и сохранения xml файлов
 * by Ostrovskiy S.S.
 */
@Entity
@Table(name = "xml_files")
public class XmlFile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Lob
    @Column(columnDefinition = "xml")
    @JdbcTypeCode(SqlTypes.SQLXML)
    private String document;

    @ManyToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @OneToOne(mappedBy = "xmlFile", cascade = CascadeType.ALL, orphanRemoval = true)
    private RequestResult requestResult;

    public XmlFile() {
    }

    public XmlFile(Long id, String document, User user, RequestResult requestResult) {
        this.id = id;
        this.document = document;
        this.user = user;
        this.requestResult = requestResult;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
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
        XmlFile file = (XmlFile) o;
        return Objects.equals(id, file.id) && Objects.equals(document, file.document) && Objects.equals(user, file.user) && Objects.equals(requestResult, file.requestResult);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, document, user, requestResult);
    }

    @Override
    public String toString() {
        return "XmlFile{" +
                "id=" + id +
                ", document='" + document + '\'' +
                ", user=" + user +
                ", requestResult=" + requestResult +
                '}';
    }
}
