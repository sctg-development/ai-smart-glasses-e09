package defpackage;

import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class bcg<T> {
    public final T a;
    public final long b;
    public final TimeUnit c;

    public bcg(@iya T value, long time, @iya TimeUnit unit) {
        Objects.requireNonNull(value, "value is null");
        this.a = value;
        this.b = time;
        Objects.requireNonNull(unit, "unit is null");
        this.c = unit;
    }

    public boolean equals(Object other) {
        if (!(other instanceof bcg)) {
            return false;
        }
        bcg bcgVar = (bcg) other;
        return Objects.equals(this.a, bcgVar.a) && this.b == bcgVar.b && Objects.equals(this.c, bcgVar.c);
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        long j = this.b;
        return ((iHashCode + ((int) (j ^ (j >>> 31)))) * 31) + this.c.hashCode();
    }

    public long time() {
        return this.b;
    }

    public String toString() {
        return "Timed[time=" + this.b + ", unit=" + this.c + ", value=" + this.a + "]";
    }

    @iya
    public TimeUnit unit() {
        return this.c;
    }

    @iya
    public T value() {
        return this.a;
    }

    public long time(@iya TimeUnit unit) {
        return unit.convert(this.b, this.c);
    }
}
