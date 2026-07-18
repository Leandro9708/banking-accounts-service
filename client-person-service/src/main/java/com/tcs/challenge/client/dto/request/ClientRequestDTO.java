package com.tcs.challenge.client.dto.request;

import com.tcs.challenge.client.model.Gender;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClientRequestDTO {

    @NotBlank(message = "nombre es requerido")
    @Size(max = 100)
    private String name;

    @NotNull(message = "género es requerido")
    private Gender gender;

    @NotNull(message = "edad es requerida")
    @Min(value = 0, message = "la edad debe estar entre 0 y 150")
    @Max(value = 150, message = "la edad debe estar entre 0 y 150")
    private Integer age;

    @NotBlank(message = "identificación es requerida")
    @Pattern(regexp = "\\d{7,20}", message = "la identificación debe contener solo dígitos (7-20 caracteres)")
    private String identification;

    @Size(max = 200)
    private String address;

    @Pattern(regexp = "\\d{7,20}", message = "el teléfono debe contener solo dígitos (7-20 caracteres)")
    @Size(max = 20)
    private String phone;

    @NotBlank(message = "contraseña es requerida")
    @Size(max = 100)
    private String password;

    @NotNull(message = "estado es requerido")
    private Boolean status;

}
