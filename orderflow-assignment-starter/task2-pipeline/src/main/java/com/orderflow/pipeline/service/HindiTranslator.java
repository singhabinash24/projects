package com.orderflow.pipeline.service;

import java.util.Map;

public class HindiTranslator {

    private static final Map<String, String>
            HINDI = Map.of(
            "CREATE_ORDER",
            "ग्राहक के लिए ऑर्डर बनाने का अनुरोध",

            "CANCEL_ORDER",
            "ग्राहक के लिए ऑर्डर रद्द करने का अनुरोध",

            "UPDATE_ADDRESS",
            "ग्राहक का पता अपडेट करने का अनुरोध"
    );

    public String translate(
            String action) {

        return HINDI.getOrDefault(
                action,
                action);
    }
}