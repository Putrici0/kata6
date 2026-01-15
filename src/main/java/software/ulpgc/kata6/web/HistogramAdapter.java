package software.ulpgc.kata6.web;

import software.ulpgc.kata6.architecture.viewmodel.Histogram;

import java.util.HashMap;
import java.util.Map;

public class HistogramAdapter {

    public HistogramDto adapt(Histogram histogram) {
        Map<Integer, Integer> data = new HashMap<>();
        for (int bin : histogram) {
            data.put(bin,histogram.count(bin));
        }
        return new HistogramDto(
                histogram.title(),
                histogram.x(),
                histogram.legend(),
                data
        );
    }
}
