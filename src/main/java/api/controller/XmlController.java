package api.controller;

import api.dto.XmlFileDto;
import api.dto.XmlFileRequestDto;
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

    /**
     * Ответ по методу GetRequest
     */
    @PostMapping(value = "/answer-get-request", consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<XmlFileRequestDto> getRequest(@RequestParam("file") MultipartFile file) {

        return ResponseEntity.ok().body(service.getAndSaveRequest(file));
    }

    /**
     * Запрос по методу GetRequest
     */
    @GetMapping(value = "/get-request", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> getSoapRequest() {
        return ResponseEntity.ok(service.getRequest());
    }

    /**
     * Запрос по методу GetRequestResult
     */
    @GetMapping(value = "/get-request-result", produces = MediaType.APPLICATION_XML_VALUE)
    public ResponseEntity<String> sendPendingResults() {
        service.sendPendingResult();
        return ResponseEntity.ok("Запросы на отправку обработаны");
    }
}
