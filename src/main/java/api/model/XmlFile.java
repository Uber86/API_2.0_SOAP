package api.model;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;


import java.util.Objects;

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

    public XmlFile() {
    }

    public XmlFile(Long id, String document, User user) {
        this.id = id;
        this.document = document;
        this.user = user;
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

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        XmlFile xmlFile = (XmlFile) o;
        return Objects.equals(id, xmlFile.id) && Objects.equals(document, xmlFile.document) && Objects.equals(user, xmlFile.user);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, document, user);
    }

    @Override
    public String toString() {
        return "XmlFile{" +
                "id=" + id +
                ", document=" + document +
                ", user=" + user +
                '}';
    }
}
