package api.service.impl;

import api.component.XmlScheduler;
import api.dto.XmlFileDto;
import api.model.XmlFile;
import api.repository.XmlRepository;
import api.service.XmlService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.stream.*;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.*;
import java.util.Optional;

@Service
public class XmlServiceImpl implements XmlService {

    private final XmlRepository repository;

    private static final Logger logger = LoggerFactory.getLogger(XmlServiceImpl.class);

    public XmlServiceImpl(XmlRepository repository) {
        this.repository = repository;
    }

    @Override
    public XmlFileDto getAndSaveRequest(MultipartFile xmlFile) {
        XmlFileDto document = parserMultiInDocument(xmlFile);

        String xmlString = parserDocumentInString(document.getXml());

        XmlFile file = new XmlFile();
        file.setDocument(xmlString);
        repository.save(file);
//        readerXml(xmlString);
//        String parsedContent = readerXml(xmlString);
//        document.setParsedContent(parsedContent);
        return document;

    }

//    private String readerXml(String xmlContent) {
//        StringBuilder sb = new StringBuilder();
//        String currentTag = null;
//        try {
//            XMLStreamReader xmlr = XMLInputFactory.newInstance()
//                    .createXMLStreamReader(new StringReader(xmlContent));
//            while (xmlr.hasNext()) {
//                xmlr.next();
//
//                if (xmlr.isStartElement()) {
//                    currentTag = xmlr.getLocalName();
//                } else if (xmlr.hasText() && xmlr.getText().trim().length() > 0) {
//                    sb.append(currentTag)
//                            .append(": ")
//                            .append(xmlr.getText().trim())
//                            .append("\n");
//                    currentTag = null;
//                }
//            }
//        } catch (XMLStreamException e) {
//            e.printStackTrace();
//            sb.append("Ошибка парсинга XML");
//        }
//        return sb.toString();
//    }

    private XmlFileDto parserMultiInDocument (MultipartFile file) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(file.getInputStream());
            XmlFileDto xmlFileDto = new XmlFileDto();
            xmlFileDto.setXml(document);
            return xmlFileDto;
        } catch (ParserConfigurationException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (SAXException e) {
            throw new RuntimeException(e);
        }
    }

    private String parserDocumentInString(Document document) {
        try{
            TransformerFactory tf = TransformerFactory.newInstance();
            Transformer transformer = tf.newTransformer();
            StringWriter writer = new StringWriter();
            transformer.transform(new DOMSource((Node) document), new StreamResult(writer));
            String xmlString = writer.getBuffer().toString();
            return xmlString;
        } catch (TransformerConfigurationException e) {
            throw new RuntimeException(e);
        } catch (TransformerException e) {
            throw new RuntimeException(e);
        }
    }


    public String getRequest() {
        try {
            StringWriter stringWriter = new StringWriter();
            XMLOutputFactory factory = XMLOutputFactory.newInstance();
            XMLStreamWriter writer = factory.createXMLStreamWriter(stringWriter);

            writer.writeStartDocument("UTF-8", "1.0");
            writer.writeStartElement("soapenv", "Envelope", "http://schemas.xmlsoap.org/soap/envelope/");
            writer.writeNamespace("soapenv", "http://schemas.xmlsoap.org/soap/envelope/");
            writer.writeNamespace("tem", "http://tempuri.org/");

            writer.writeStartElement("soapenv", "Header", "http://schemas.xmlsoap.org/soap/envelope/");
            writer.writeEndElement();

            writer.writeStartElement("soapenv", "Body", "http://schemas.xmlsoap.org/soap/envelope/");
            writer.writeStartElement("tem", "GetRequest", "http://tempuri.org/");
            writer.writeStartElement("tem", "count", "http://tempuri.org/");
            writer.writeCharacters("1");
            writer.writeEndElement();
            writer.writeEndElement();
            writer.writeEndElement();
            writer.writeEndElement();
            writer.flush();
            return stringWriter.toString();
        } catch (XMLStreamException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public String processGetRequestResult(InputStream xmlInputStream) throws XMLStreamException {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document document = builder.parse(xmlInputStream);

            NodeList requests = document.getElementsByTagName("tem:Request");

            for (int i = 0; i < requests.getLength(); i++) {
                Element request = (Element) requests.item(i);
                String requestId = getTagValue("tso:RequestId_Portal", request);
                String status = getTagValue("tso:Status", request);
                String errorDesc = getTagValue("tso:ErrorDescription", request);

                // Обновить заявку в базе
                updateRequestStatus(requestId, status, errorDesc);
            }

            return buildResponseXml("OK", null);

        } catch (Exception e) {
            return buildResponseXml("ERROR", e.getMessage());
        }
    }

    private String getTagValue(String tag, Element element) {
        NodeList nl = element.getElementsByTagName(tag);
        if (nl != null && nl.getLength() > 0) {
            return nl.item(0).getTextContent();
        }
        return null;
    }

    private void updateRequestStatus(String requestId, String status, String errorDesc) {
        Optional<XmlFile> requestOpt = repository.findById(Long.valueOf(requestId));

        if (requestOpt.isPresent()) {
            XmlFile request = requestOpt.get();

            // Пример обновления статуса (замените на реальные поля модели)
            if ("OK".equalsIgnoreCase(status)) {
                // Снимаем статус ожидания, удаляем из очереди и т.д.
                request.setStatus("Processed");
                request.setErrorDescription(null);
            } else if ("ERROR".equalsIgnoreCase(status)) {
                // Фиксируем ошибку
                request.setStatus("Error");
                request.setErrorDescription(errorDesc);
            }

            // Сохраняем изменения в базе
            repository.save(request);
        } else {
            logger.warn("Заявка с ID {} не найдена для обновления статуса", requestId);
            // Можно добавить логику создания новой заявки или выбросить исключение
        }
    }

    private String buildResponseXml(String code, String error) throws XMLStreamException {
        StringWriter writer = new StringWriter();
        XMLOutputFactory factory = XMLOutputFactory.newInstance();
        XMLStreamWriter xmlWriter = factory.createXMLStreamWriter(writer);

        xmlWriter.writeStartDocument("UTF-8", "1.0");
        xmlWriter.writeStartElement("soapenv", "Envelope", "http://schemas.xmlsoap.org/soap/envelope/");
        xmlWriter.writeNamespace("soapenv", "http://schemas.xmlsoap.org/soap/envelope/");
        xmlWriter.writeNamespace("tem", "http://tempuri.org/");

        xmlWriter.writeStartElement("soapenv", "Header", "http://schemas.xmlsoap.org/soap/envelope/");
        xmlWriter.writeEndElement();

        xmlWriter.writeStartElement("soapenv", "Body", "http://schemas.xmlsoap.org/soap/envelope/");
        xmlWriter.writeStartElement("tem", "GetRequestResultResponse", "http://tempuri.org/");

        xmlWriter.writeStartElement("tem", "Result", "http://tempuri.org/");
        xmlWriter.writeStartElement("tem", "ResultCode", "http://tempuri.org/");
        xmlWriter.writeCharacters(code);
        xmlWriter.writeEndElement();

        if ("ERROR".equals(code) && error != null) {
            xmlWriter.writeStartElement("tem", "ErrorDescription", "http://tempuri.org/");
            xmlWriter.writeCharacters(error);
            xmlWriter.writeEndElement();
        }

        xmlWriter.writeEndElement();
        xmlWriter.writeEndElement();
        xmlWriter.writeEndElement();
        xmlWriter.writeEndElement();

        xmlWriter.writeEndDocument();
        xmlWriter.flush();
        xmlWriter.close();

        return writer.toString();
    }
}
