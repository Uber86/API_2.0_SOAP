package api.dto;

import java.util.Objects;

public class XmlFileRequestDto {

    private String parsedContent;

    public XmlFileRequestDto() {
    }

    public XmlFileRequestDto(String parsedContent) {
        this.parsedContent = parsedContent;
    }

    public String getParsedContent() {
        return parsedContent;
    }

    public void setParsedContent(String parsedContent) {
        this.parsedContent = parsedContent;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        XmlFileRequestDto that = (XmlFileRequestDto) o;
        return Objects.equals(parsedContent, that.parsedContent);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(parsedContent);
    }

    @Override
    public String toString() {
        return "XmlFileRequestDto{" +
                "parsedContent='" + parsedContent + '\'' +
                '}';
    }
}
