package com.firma.firma.utils;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class FechaUtils {

    private FechaUtils(){
        
    }

    public static final ZoneId SANTIAGO_ZONE = ZoneId.of("America/Santiago");

    public static LocalDate getFechaActual() {

        ZonedDateTime fechaActualSantiago = ZonedDateTime.now(SANTIAGO_ZONE);
        return fechaActualSantiago.toLocalDate();

    }

}
