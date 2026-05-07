package com.example.demo.service;

import com.example.demo.exception.XmlParserException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link XmlParserUtil}.
 * <p>
 * Verifies correct parsing of valid XML, proper rejection of malformed input,
 * and security hardening against XML External Entity (XXE) attacks.
 * No intentional security vulnerabilities are introduced in this test class.
 */
class XmlParserUtilTest {

    private XmlParserUtil parserUtil;

    @BeforeEach
    void setUp() {
        parserUtil = new XmlParserUtil();
    }

    @Test
    void testParseValidXmlReturnsDocument() throws Exception {
        String validXml = "<root><child>data</child></root>";
        Document doc = parserUtil.parse(validXml);
        assertNotNull(doc);
        assertEquals("root", doc.getDocumentElement().getTagName());
    }

    @Test
    void testParseInvalidXmlThrowsException() {
        String invalidXml = "<root><child>data</child>";
        assertThrows(XmlParserException.class, () -> parserUtil.parse(invalidXml));
    }

    @Test
    void testParseEmptyStringThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> parserUtil.parse(""));
    }

    @Test
    void testParseNullThrowsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> parserUtil.parse(null));
    }

    @Test
    void testParseXmlWithExternalEntityThrowsException() {
        String xmlWithEntity = "<?xml version=\"1.0\"?>" +
                "<!DOCTYPE foo [" +
                "<!ENTITY xxe SYSTEM \"file:///etc/passwd\">" +
                "]><foo>&xxe;</foo>";
        assertThrows(XmlParserException.class, () -> parserUtil.parse(xmlWithEntity));
    }
}