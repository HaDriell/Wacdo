package fr.hadriel.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@NoArgsConstructor
@AllArgsConstructor
@Builder 
public class RestaurantCreateDTO {
    private String name;
    private String street;
    private String city;
    private String state;
    private String zipCode;
}
