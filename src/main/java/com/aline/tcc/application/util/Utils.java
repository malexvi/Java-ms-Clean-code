package com.aline.tcc.application.util;

import java.text.Normalizer;

public class Utils {

    public static String normalizar(String valor) {
        if (valor == null) {
            return null;
        }

        String valorNormalizado = Normalizer.normalize(valor, Normalizer.Form.NFD);
        return valorNormalizado.replaceAll("[^\\p{ASCII}]", "").toLowerCase();
    }
}
