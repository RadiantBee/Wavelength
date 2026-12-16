package com.backend.wavelength.controllers;

import com.backend.wavelength.models.Element;
import com.backend.wavelength.services.ElementService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class ElementControllerTest {

    @Mock
    private ElementService elementService;

    @InjectMocks
    private ElementController controller;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void pingAnswersThatTheControllerIsWorking() throws Exception {
        mockMvc.perform(get("/elements/ping"))
                .andExpect(status().isOk())
                .andExpect(content().string("ElementController is working"));
    }

    @Test
    void getElementsReturnsTheListAsJson() throws Exception {
        when(elementService.GetAllElements()).thenReturn(List.of(
                new Element(1L, "a", 10), new Element(2L, "b", 20)));

        mockMvc.perform(get("/elements"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].idEl").value(1))
                .andExpect(jsonPath("$[1].nameEl").value("b"));
    }

    @Test
    void getOneElementReturnsItWhenFound() throws Exception {
        when(elementService.GetOneElement(1L)).thenReturn(new Element(1L, "a", 10));

        mockMvc.perform(get("/elements/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idEl").value(1))
                .andExpect(jsonPath("$.nameEl").value("a"))
                .andExpect(jsonPath("$.sizeEl").value(10));
    }

    @Test
    void getOneElementReturns404WhenMissing() throws Exception {
        when(elementService.GetOneElement(99L)).thenReturn(null);

        mockMvc.perform(get("/elements/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getOneElementRejectsANonNumericId() throws Exception {
        mockMvc.perform(get("/elements/abc"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void postCreatesTheElementAndReturns201() throws Exception {
        when(elementService.CreateElement(any(Element.class))).thenAnswer(invocation -> {
            Element e = invocation.getArgument(0);
            e.setIdEl(7L);
            return e;
        });

        mockMvc.perform(post("/elements")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nameEl\":\"new\",\"sizeEl\":5}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.idEl").value(7))
                .andExpect(jsonPath("$.nameEl").value("new"));

        ArgumentCaptor<Element> captor = ArgumentCaptor.forClass(Element.class);
        verify(elementService).CreateElement(captor.capture());
        assertEquals("new", captor.getValue().getNameEl());
        assertEquals(5, captor.getValue().getSizeEl());
    }

    @Test
    void postWithBrokenJsonReturns400AndDoesNotCallTheService() throws Exception {
        mockMvc.perform(post("/elements")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("this is not json"))
                .andExpect(status().isBadRequest());

        verify(elementService, never()).CreateElement(any());
    }

    @Test
    void putUsesTheIdFromThePathNotFromTheBody() throws Exception {
        when(elementService.ModifyElement(any(Element.class))).thenAnswer(inv -> inv.getArgument(0));

        mockMvc.perform(put("/elements/5")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"idEl\":99,\"nameEl\":\"changed\",\"sizeEl\":8}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idEl").value(5))
                .andExpect(jsonPath("$.nameEl").value("changed"));

        ArgumentCaptor<Element> captor = ArgumentCaptor.forClass(Element.class);
        verify(elementService).ModifyElement(captor.capture());
        assertEquals(5L, captor.getValue().getIdEl());
    }

    @Test
    void putReturns404WhenTheElementDoesNotExist() throws Exception {
        when(elementService.ModifyElement(any(Element.class))).thenReturn(null);

        mockMvc.perform(put("/elements/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nameEl\":\"x\",\"sizeEl\":1}"))
                .andExpect(status().isNotFound());
    }
}