public class ConverterService {
    public double convert (double value, MeasurementUnit from, MeasurementUnit to) {
        if (from.getType() != to.getType()) {
            throw new IllegalArgumentException("Cannot convert " + from.getType() + " -> " + to.getType());
        }

        double result = from.toBase(value);
        return to.fromBase(result);
    }
}
