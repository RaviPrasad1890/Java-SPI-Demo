package org.example.impl;

import org.example.spi.Translator;

public class FrenchTranslator implements Translator {
    @Override
    public String translate(String text) {
        return "Bonjour! " + text + " (traduit en français)";
    }
}
