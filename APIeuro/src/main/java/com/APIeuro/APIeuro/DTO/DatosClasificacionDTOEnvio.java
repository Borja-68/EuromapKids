package com.APIeuro.APIeuro.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosClasificacionDTOEnvio {
    private Integer posicion;
    private String nombreUsuario;
    private String resultado;
    private String tiempo;
}
