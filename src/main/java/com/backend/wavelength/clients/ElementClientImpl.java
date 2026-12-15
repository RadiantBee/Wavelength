package com.backend.wavelength.clients;

import com.backend.wavelength.models.Element;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Component
public class ElementClientImpl implements ElementClient {

    @Value("${element.url}")
    private String element_url;

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public List<Element> GetElements() {
        String url = element_url + "/elements";
        ResponseEntity<List<Element>> response = restTemplate.exchange(
                url, HttpMethod.GET, null,
                new ParameterizedTypeReference<List<Element>>() {});
        return response.getBody();
    }

    @Override
    public Optional<Element> GetOneElement(Long id) {
        String url = element_url + "/elements/" + id;
        try {
            ResponseEntity<Element> response = restTemplate.getForEntity(url, Element.class);
            if (response.getStatusCode() == HttpStatus.OK) {
                return Optional.ofNullable(response.getBody());
            }
            return Optional.empty();
        } catch (HttpClientErrorException.NotFound e) {
            return Optional.empty();
        }
    }

    @Override
    public Optional<Element> CreateElement(Element el) {
        String url = element_url + "/elements";
        HttpEntity<Element> request = new HttpEntity<>(el);
        return Optional.ofNullable(restTemplate.postForObject(url, request, Element.class));
    }
}
