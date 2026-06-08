package com.orderflow.pipeline;

import com.orderflow.pipeline.service.HindiTranslator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class HindiTranslatorTest {

    @Test
    void shouldTranslateCreateOrder() {

        HindiTranslator translator =
                new HindiTranslator();

        String result =
                translator.translate(
                        "CREATE_ORDER");

        assertTrue(
                result.contains(
                        "ऑर्डर"));
    }
}