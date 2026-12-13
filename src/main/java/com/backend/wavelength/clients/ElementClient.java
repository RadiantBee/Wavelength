package com.backend.wavelength.clients;

import com.backend.wavelength.models.Element;

import java.util.List;
import java.util.Optional;

public interface ElementClient {

    List<Element> GetElements ();

    Optional<Element> GetOneElement(Long id);

    Optional<Element> CreateElement (Element el) ;
}
