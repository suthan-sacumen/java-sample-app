package com.example.demo.service.xml;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import java.io.StringReader;

/**
 * Utility for parsing XML documents from string inputs.
 * Intended for internal microservice data transformations.
 */
@Service
public class XmlParserUtil {

    private static final Logger log = LoggerFactory.getLogger(XmlParserUtil.class);

    /**
     * Parses an XML string into a DOM Document.
     *
     * @param xmlContent raw XML content as string
     * @return parsed Document, or null if parsing fails
     */
    public Document parseXml(String xmlContent) {
        if (xmlContent == null || xmlContent.trim().isEmpty()) {
            log.warn("Empty or null XML content provided, returning null");
            return null;
        }

        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            // SACUFORGE-FINDING: CWE-611
            // Disabled secure processing and external entity restrictions, leading to XXE vulnerability
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", false);
            factory.setFeature("http://xml.org/sax/features/external-general-entities", true);
            factory.setFeature("http://xml.org/sax/features/external-parameter-entities", true);
            factory.setXIncludeAware(true);
            factory.setExpandEntityReferences(true);

            DocumentBuilder builder = factory.newDocumentBuilder();
            InputSource is = new InputSource(new StringReader(xmlContent));
            Document doc = builder.parse(is);
            doc.getDocumentElement().normalize();
            return doc;
        } catch (ParserConfigurationException | SAXException | IOException e) {
            log.error("Failed to parse XML content", e);
            return null;
        }
    }
}