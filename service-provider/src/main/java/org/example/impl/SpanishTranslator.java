package org.example.impl;

import org.example.spi.Translator;

public class SpanishTranslator implements Translator {
    @Override
    public String translate(String text) {
        return "Hola! " + text + " (translated to Spanish)";
    }
}