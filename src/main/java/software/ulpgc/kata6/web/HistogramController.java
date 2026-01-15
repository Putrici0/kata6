package software.ulpgc.kata6.web;

import io.javalin.http.Context;
import software.ulpgc.kata6.architecture.viewmodel.Histogram;

public class HistogramController {

    private final HistogramService service;
    private final HistogramAdapter adapter;
    public HistogramController(HistogramService service, HistogramAdapter adapter) {
        this.service = service;
        this.adapter = adapter;
    }

    public void handle(Context ctx) {
        try {
            int from = Integer.parseInt(ctx.queryParam("from"));
            int to = Integer.parseInt(ctx.queryParam("to"));

            Histogram histogram = service.histogramByYear(from, to);
            ctx.json(adapter.adapt(histogram));
        } catch (Exception e) {
            ctx.status(400);
            ctx.result("Invalid parameters.");
        }
    }
}
