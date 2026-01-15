package software.ulpgc.kata5.web;

import java.util.Map;

public record HistogramDto(
        String title,
        String x,
        String legend,
        Map<Integer, Integer> data
) {}
