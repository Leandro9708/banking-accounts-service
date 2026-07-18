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

    @NotBlank(message = "name is required")
    @Size(max = 100)
    private String name;

    @NotNull(message = "gender is required")
    private Gender gender;

    @NotNull(message = "age is required")
    @Min(value = 0, message = "age must be between 0 and 150")
    @Max(value = 150, message = "age must be between 0 and 150")
    private Integer age;

    @NotBlank(message = "identification is required")
    @Pattern(regexp = "\\d{7,20}", message = "identification must contain only digits (7-20 characters)")
    private String identification;

    @Size(max = 200)
    private String address;

    @Pattern(regexp = "\\d{7,20}", message = "phone must contain only digits (7-20 characters)")
    @Size(max = 20)
    private String phone;

    @NotBlank(message = "password is required")
    @Size(max = 100)
    private String password;

    @NotNull(message = "status is required")
    private Boolean status;

}
