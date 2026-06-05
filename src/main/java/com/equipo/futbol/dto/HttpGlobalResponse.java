package com.equipo.futbol.dto;

import lombok.Data;

@Data
public class HttpGlobalResponse<T> {

    private String mensaje;
    private T data;
}