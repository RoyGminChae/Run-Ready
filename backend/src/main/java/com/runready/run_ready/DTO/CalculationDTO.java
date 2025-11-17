package com.runready.run_ready.DTO;

import lombok.*;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CalculationDTO {

    private InnerTop innerTop;
    private String outerTop;
    private String bottom;
    private String socks;
    private String gloves;
    private String ear;
    private String neck;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class InnerTop {
        // thermal, technical, lightweight
        @NotNull private String type;
        @NotNull private Boolean isShortSleeve;
    }

}
