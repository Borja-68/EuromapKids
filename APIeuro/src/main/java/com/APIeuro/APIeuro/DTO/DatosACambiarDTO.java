package com.APIeuro.APIeuro.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatosACambiarDTO {

    private String nombreUsuario;
    private String correoUsuario;
    private String idioma;

    private byte[] imagenUsuario;

    private boolean modoOscuro;

    private String contrasenaUsuario;

}
