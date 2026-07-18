package com.tcs.challenge.client.event;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClientEventDTO {

    private String eventType;
    private String clientId;
    private String name;
    private String identification;

}
