package api.service;

import api.dto.XmlFileDto;
import api.dto.XmlFileRequestDto;
import org.springframework.web.multipart.MultipartFile;
import org.w3c.dom.Document;

import javax.xml.stream.XMLStreamException;
import java.io.InputStream;


public interface XmlService {

    XmlFileRequestDto getAndSaveRequest(MultipartFile xmlFile);

    String getRequest();

    void sendPendingResult();
//    String processGetRequestResult(InputStream xmlInputStream) throws XMLStreamException;
}
