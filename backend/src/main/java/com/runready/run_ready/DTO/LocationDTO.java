package com.runready.run_ready.DTO;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.jetbrains.annotations.NotNull;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class LocationDTO {
    private String country;
    private String countryCode;
    private String region;
    private String regionName;
    private String city;
    private String zip;
    @NotNull private Double lat;
    @NotNull private Double lon;
    private String timezone;
}
