package api.component;

import api.service.XmlService;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * Класс XmlScheduler компонент для автоматического запроса через n-ое количество времени
 * by Ostrovskiy S.S.
 */
@Component
public class XmlScheduler {

    private final XmlService xmlService;
    private final ScheduledExecutorService scheduler;

    private static final Logger logger = LoggerFactory.getLogger(XmlScheduler.class);

    public XmlScheduler(XmlService xmlService, ScheduledExecutorService scheduler) {
        this.xmlService = xmlService;
        this.scheduler = scheduler;
    }

    @PostConstruct
    public void init() {
        executeTask();
        scheduler
                .scheduleAtFixedRate(this::executeTask, 30,
                        30, TimeUnit.MINUTES);
    }

    private void executeTask() {
        String soapXml = xmlService.getRequest();
        logger.info("Автоматически выполнен SOAP-запрос:\n{}", soapXml);
    }
}
