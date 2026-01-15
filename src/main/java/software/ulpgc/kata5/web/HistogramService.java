package software.ulpgc.kata5.web;

import software.ulpgc.kata5.architecture.chores.HistogramBuilder;
import software.ulpgc.kata5.architecture.io.Store;
import software.ulpgc.kata5.architecture.model.Movie;
import software.ulpgc.kata5.architecture.viewmodel.Histogram;

public class HistogramService {

    private final Store store;

    public HistogramService(Store store) {
        this.store = store;
    }

    public Histogram histogramByYear(int from, int to) {
        return HistogramBuilder.with(
                store.movies()
                        .filter(movie -> movie.year() >= from)
                        .filter(movie -> movie.year() <= to)
        )
                .title("Films by Year")
                .x("Year")
                .legend("N films")
                .build(Movie::year);
    }
}
