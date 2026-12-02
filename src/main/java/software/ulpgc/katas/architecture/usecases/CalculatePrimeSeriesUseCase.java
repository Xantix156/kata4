package software.ulpgc.katas.architecture.usecases;

import software.ulpgc.katas.architecture.UseCase;
import software.ulpgc.katas.architecture.domain.Series;
import software.ulpgc.katas.architecture.ports.Input;
import software.ulpgc.katas.architecture.ports.Output;
import software.ulpgc.katas.architecture.ports.SeriesSerializer;

public class CalculatePrimeSeriesUseCase implements UseCase {
    private final SeriesSerializer serializer;

    public CalculatePrimeSeriesUseCase(SeriesSerializer serializer) {
        this.serializer = serializer;
    }

    @Override
    public Output execute(Input input) {
        Series series = calculate(input.get("n").asInteger());
        return () -> serializer.serialize(series);
    }

    private Series calculate(int n) {
        Series series = new Series();
        int num = 2;

        while (series.size() < n) {
            if (isPrime(num)) {
                series = series.put(num);
            }
            num++;
        }

        return series;
    }

    private boolean isPrime(int number) {
        if (number < 2) return false;

        for (int i = 2; i * i <= number; i++) {
            if (number % i == 0) return false;
        }

        return true;
    }
}
