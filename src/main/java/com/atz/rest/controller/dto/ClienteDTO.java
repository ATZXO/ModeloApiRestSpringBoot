package com.atz.rest.controller.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ClienteDTO {
    //Los DTO son para transferir datos que podemos necesitar en la vista, pero evitando mostrar datos sensibles
    private Long id;
    private String nombre;
    private String apellido;
    private Integer edad;
}
