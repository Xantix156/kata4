package software.ulpgc.katas;

import com.google.gson.Gson;
import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;
import software.ulpgc.katas.architecture.ports.Input;
import software.ulpgc.katas.architecture.ports.Output;
import software.ulpgc.katas.architecture.usecases.CalculatePrimeSeriesUseCase;
import software.ulpgc.katas.infrastructure.adapters.ContextInput;
import software.ulpgc.katas.infrastructure.adapters.GsonSeriesSerializer;
import java.util.Map;

public class Main {
    static void main() {
        Javalin.create(c->init(c)).start(8080);

    }

    private static void init(JavalinConfig config) {
        config.routes.get("/prime", c->prime(c));
    }

    private static void prime(Context context) {
        String value = context.queryParam("n");
        int n;
        try {
            n = Integer.parseInt(value);
        } catch (NumberFormatException e) {
            invalidParameter(context);
            return;
        }
        if (n < 0 || n > 1000) {
            invalidParameter(context);
            return;
        }
        Input input = new ContextInput(context);
        Output output = new CalculatePrimeSeriesUseCase(new GsonSeriesSerializer()).execute(input);
        context.contentType("application/json").result(output.result());
    }

    private static void invalidParameter(Context context) {
        context.status(400).contentType("application/json")
                .result(new Gson().toJson(Map.of("error", "El parámetro n debe ser un entero entre 0 y 1000")));
    }
}
