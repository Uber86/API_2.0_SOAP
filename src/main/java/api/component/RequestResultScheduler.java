package api.component;

import api.service.XmlService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class RequestResultScheduler {

    private final XmlService service;

    private static final Logger logger = LoggerFactory.getLogger(RequestResultScheduler.class);

    public RequestResultScheduler(XmlService service) {
        this.service = service;
    }

    @Scheduled(fixedRate = 300000)
    public void checkAndSendPendingResults() {
        service.sendPendingResult();
        logger.info("Автоматически выполнен SOAP-запрос: GetRequestResult");
    }
}
