package software.ulpgc.katas;

import io.javalin.Javalin;
import io.javalin.config.JavalinConfig;
import io.javalin.http.Context;
import software.ulpgc.katas.architecture.ports.Input;
import software.ulpgc.katas.architecture.ports.Output;
import software.ulpgc.katas.architecture.usecases.CalculatePrimeSeriesUseCase;
import software.ulpgc.katas.infrastructure.adapters.ContextInput;
import software.ulpgc.katas.infrastructure.adapters.GsonSeriesSerializer;

public class Main {
    static void main() {
        Javalin.create(c->init(c)).start(8080);

    }

    private static void init(JavalinConfig config) {
        config.routes.get("/prime", c->prime(c));
    }

    private static void prime(Context context) {
        Input input = new ContextInput(context);
        Output output = new CalculatePrimeSeriesUseCase(new GsonSeriesSerializer()).execute(input);
        context.result(output.result());
    }

}
