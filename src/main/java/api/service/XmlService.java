package api.service;

import api.dto.XmlFileDto;
import org.springframework.web.multipart.MultipartFile;
import org.w3c.dom.Document;

import javax.xml.stream.XMLStreamException;
import java.io.InputStream;


public interface XmlService {

    XmlFileDto getAndSaveRequest(MultipartFile xmlFile);

    String getRequest();

    String processGetRequestResult(InputStream xmlInputStream) throws XMLStreamException;
}
