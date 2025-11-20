package br.edu.unifg.monitoring.domain.vo;

import java.util.Objects;

/**
 * Value Object that encapsulates a reading value.
 * Ensures invariants (non-null, positive) at construction time.
 */
public final class ReadingValue {

    private final Double value;

    public ReadingValue(Double value) {
        if (value == null) throw new IllegalArgumentException("value must not be null");
        if (value <= 0) throw new IllegalArgumentException("value must be positive");
        this.value = value;
    }

    public Double getValue() {
        return value;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ReadingValue that = (ReadingValue) o;
        return Objects.equals(value, that.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }

    @Override
    public String toString() {
        return "ReadingValue{" + "value=" + value + '}';
    }
}
