package api.controller;

import api.dto.XmlFileDto;
import api.service.XmlService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.xml.stream.XMLStreamException;
import java.io.InputStream;


@RestController
@RequestMapping("/api/request")
public class XmlController {

    private final XmlService service;

    public XmlController(XmlService service) {
        this.service = service;
    }

    @PostMapping(value = "/answer-get-request", consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<XmlFileDto> getRequest(@RequestParam("file") MultipartFile file) {

        return ResponseEntity.ok().body(service.getAndSaveRequest(file));
    }

    @GetMapping(value = "/get-soap-request", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> getSoapRequest() {
        return ResponseEntity.ok(service.getRequest());
    }

    @PostMapping(value = "/get-request-result", consumes = MediaType.APPLICATION_XML_VALUE, produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> getRequestResult(@RequestBody InputStream requestBody) throws XMLStreamException {
        String responseXml = service.processGetRequestResult(requestBody);
        return ResponseEntity.ok(responseXml);
    }
}
