package com.blacmircrosystems.Peso_granja.dto.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class EmailRequest {
    private String to;
    private String subject;
    private String content;
    private String from;
}
