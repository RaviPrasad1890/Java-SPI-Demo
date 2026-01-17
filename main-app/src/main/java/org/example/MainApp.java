package org.example;

import org.example.spi.Translator;
import java.util.ServiceLoader;

public class MainApp {
    public static void main(String[] args) {
        // ServiceLoader searches the classpath for implementations
        ServiceLoader<Translator> loader = ServiceLoader.load(Translator.class);

        for (Translator translator : loader) {
            System.out.println(translator.translate("Hello"));
        }
    }
}