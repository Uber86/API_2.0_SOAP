package api.dto;


import org.w3c.dom.Document;

import java.util.Objects;

public class XmlFileDto {

    private Document xml;


    public XmlFileDto() {
    }

    public XmlFileDto(Document xml) {
        this.xml = xml;
    }

    public Document getXml() {
        return xml;
    }

    public void setXml(Document xml) {
        this.xml = xml;
    }


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        XmlFileDto that = (XmlFileDto) o;
        return Objects.equals(xml, that.xml);
    }

    @Override
    public int hashCode() {
        return Objects.hash(xml);
    }

    @Override
    public String toString() {
        return "XmlFileDto{" +
                "xml=" + xml +
                '}';
    }
}
