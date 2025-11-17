package com.runready.run_ready.Service;

import com.runready.run_ready.DTO.CalculationDTO;
import org.springframework.stereotype.Service;

@Service
public class CalculationService {

    public CalculationDTO getCalculationData(double feelsLike) {

        CalculationDTO.CalculationDTOBuilder calculationDTOBuilder = CalculationDTO.builder();
        CalculationDTO.InnerTop.InnerTopBuilder innerTopBuilder = CalculationDTO.InnerTop.builder();

        if (feelsLike > 65.0) {
            innerTopBuilder.type("lightweight");
            innerTopBuilder.isShortSleeve(true);

            calculationDTOBuilder.innerTop(innerTopBuilder.build());
            calculationDTOBuilder.bottom("ultra-light shorts");
            calculationDTOBuilder.socks("standard socks");

        } else if (feelsLike > 55.0) {
            innerTopBuilder.type("technical");
            innerTopBuilder.isShortSleeve(true);

            calculationDTOBuilder.innerTop(innerTopBuilder.build());
            calculationDTOBuilder.bottom("standard shorts");
            calculationDTOBuilder.socks("standard socks");
        } else if (feelsLike > 45.0) {
            innerTopBuilder.type("technical");
            innerTopBuilder.isShortSleeve(false);

            calculationDTOBuilder.innerTop(innerTopBuilder.build());
            calculationDTOBuilder.bottom("standard joggers");
            calculationDTOBuilder.socks("standard socks");
        } else if (feelsLike > 35.0) {
            innerTopBuilder.type("technical");
            innerTopBuilder.isShortSleeve(false);

            calculationDTOBuilder.innerTop(innerTopBuilder.build());
            calculationDTOBuilder.outerTop("light running jacket");
            calculationDTOBuilder.bottom("standard joggers");
            calculationDTOBuilder.socks("standard socks");
            calculationDTOBuilder.gloves("light gloves");
        } else if (feelsLike > 25.0) {
            innerTopBuilder.type("thermal");
            innerTopBuilder.isShortSleeve(false);

            calculationDTOBuilder.innerTop(innerTopBuilder.build());
            calculationDTOBuilder.outerTop("insulated running jacket");
            calculationDTOBuilder.bottom("thermal joggers");
            calculationDTOBuilder.socks("wool socks");
            calculationDTOBuilder.gloves("insulated gloves");
            calculationDTOBuilder.ear("ear warmers");

        } else { // less than 25
            innerTopBuilder.type("thermal");
            innerTopBuilder.isShortSleeve(false);

            calculationDTOBuilder.innerTop(innerTopBuilder.build());
            calculationDTOBuilder.outerTop("heavy insulated running jacket");
            calculationDTOBuilder.bottom("fleece-lined joggers");
            calculationDTOBuilder.socks("heavy wool socks");
            calculationDTOBuilder.gloves("heavy insulated gloves");
            calculationDTOBuilder.ear("ear warmers");
            calculationDTOBuilder.neck("neck gaiter");
        }

        return calculationDTOBuilder.build();
    }

}
