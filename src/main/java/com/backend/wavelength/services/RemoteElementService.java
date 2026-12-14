package com.backend.wavelength.services;

import com.backend.wavelength.models.Element;

import java.util.List;
import java.util.Optional;

public interface RemoteElementService {
    List<Element> GetRemoteElements ();
    Optional<Element> GetRemoteOneElement (Long id);


}
