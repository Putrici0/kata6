package software.ulpgc.kata5.app.orange;

import io.javalin.Javalin;
import software.ulpgc.kata5.app.MovieDeserializer;
import software.ulpgc.kata5.app.RemoteStore;
import software.ulpgc.kata5.architecture.io.Store;
import software.ulpgc.kata5.web.HistogramAdapter;
import software.ulpgc.kata5.web.HistogramController;
import software.ulpgc.kata5.web.HistogramService;

public class Main {

    public static void main(String[] args) {
        Store store = new RemoteStore(MovieDeserializer::fromTsv);
        HistogramService service = new HistogramService(store);
        HistogramAdapter adapter = new HistogramAdapter();

        Javalin app = Javalin.create();
        app.get("/histogram/year", context ->
                new HistogramController(service, adapter).handle(context));

        app.start(8080);
    }
}
