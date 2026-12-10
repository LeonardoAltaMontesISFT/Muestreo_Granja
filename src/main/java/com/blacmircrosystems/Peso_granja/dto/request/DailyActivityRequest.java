package com.blacmircrosystems.Peso_granja.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter@Setter
@NoArgsConstructor@AllArgsConstructor
public class DailyActivityRequest {
    private String title;
    private String description;
    private  Long idVeterinarian;
    private Long idfarmManager;

}
