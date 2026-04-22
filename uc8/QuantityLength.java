public class QuantityLength {

    private final double value;
    private final LengthUnit unit;

    public QuantityLength(double value, LengthUnit unit) {
        if (unit == null || !Double.isFinite(value))
            throw new IllegalArgumentException();
        this.value = value;
        this.unit = unit;
    }

    private double toBase() {
        return unit.convertToBase(value);
    }

    public QuantityLength convertTo(LengthUnit target) {
        double base = toBase();
        return new QuantityLength(target.convertFromBase(base), target);
    }

    public QuantityLength add(QuantityLength other, LengthUnit target) {
        double sum = this.toBase() + other.toBase();
        return new QuantityLength(target.convertFromBase(sum), target);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        QuantityLength other = (QuantityLength) obj;
        return Double.compare(this.toBase(), other.toBase()) == 0;
    }
}
