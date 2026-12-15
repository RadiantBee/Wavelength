package com.backend.wavelength.clients;

import com.backend.wavelength.models.Element;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

@ExtendWith(MockitoExtension.class)
class ElementClientImplTest {

    private static final String BASE = "http://localhost:8081";

    @Mock
    private RestTemplate restTemplate;

    @InjectMocks
    private ElementClientImpl client;

    private Element element;

    @BeforeEach
    void setUp() {
        ReflectionTestUtils.setField(client, "element_url", BASE);
        element = new Element();   // adjust if Element has no empty constructor
    }

    @Test
    void getOneElementReturnsElementWhenStatusIsOk() {
        when(restTemplate.getForEntity(BASE + "/elements/1", Element.class))
                .thenReturn(ResponseEntity.ok(element));

        Optional<Element> result = client.GetOneElement(1L);

        assertTrue(result.isPresent());
        assertSame(element, result.get());
    }

    @Test
    void getOneElementReturnsEmptyWhenStatusIsNotOk() {
        when(restTemplate.getForEntity(BASE + "/elements/1", Element.class))
                .thenReturn(ResponseEntity.status(HttpStatus.NO_CONTENT).build());

        assertTrue(client.GetOneElement(1L).isEmpty());
    }

    @Test
    void getOneElementReturnsEmptyWhenServerAnswers404() {
        when(restTemplate.getForEntity(BASE + "/elements/99", Element.class))
                .thenThrow(HttpClientErrorException.create(
                        HttpStatus.NOT_FOUND, "Not Found", new HttpHeaders(), new byte[0], null));

        assertTrue(client.GetOneElement(99L).isEmpty());
    }

    @Test
    void createElementReturnsCreatedElement() {
        when(restTemplate.postForObject(eq(BASE + "/elements"), any(HttpEntity.class), eq(Element.class)))
                .thenReturn(element);

        assertTrue(client.CreateElement(element).isPresent());
    }

    @Test
    void createElementReturnsEmptyWhenServerReturnsNoBody() {
        when(restTemplate.postForObject(eq(BASE + "/elements"), any(HttpEntity.class), eq(Element.class)))
                .thenReturn(null);

        assertTrue(client.CreateElement(element).isEmpty());
    }

    @Test
    void getElementsReturnsRealElementObjects() {
        // uses a real RestTemplate so the JSON is really converted
        RestTemplate realRestTemplate = new RestTemplate();
        MockRestServiceServer server = MockRestServiceServer.createServer(realRestTemplate);
        ReflectionTestUtils.setField(client, "restTemplate", realRestTemplate);

        server.expect(requestTo(BASE + "/elements"))
              .andRespond(withSuccess("[{\"id\":1}]", MediaType.APPLICATION_JSON));
        // change the JSON above to fields that exist in your Element class

        assertInstanceOf(Element.class, client.GetElements().get(0));
        server.verify();
    }
}
