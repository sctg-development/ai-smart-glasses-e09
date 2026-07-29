package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public final class acg<T> {
    public final T a;
    public final long b;
    public final TimeUnit c;

    public acg(@hya T t, long j, @hya TimeUnit timeUnit) {
        this.a = t;
        this.b = j;
        this.c = (TimeUnit) d3b.requireNonNull(timeUnit, "unit is null");
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof acg)) {
            return false;
        }
        acg acgVar = (acg) obj;
        return d3b.equals(this.a, acgVar.a) && this.b == acgVar.b && d3b.equals(this.c, acgVar.c);
    }

    public int hashCode() {
        T t = this.a;
        int iHashCode = t != null ? t.hashCode() : 0;
        long j = this.b;
        return (((iHashCode * 31) + ((int) (j ^ (j >>> 31)))) * 31) + this.c.hashCode();
    }

    public long time() {
        return this.b;
    }

    public String toString() {
        return "Timed[time=" + this.b + ", unit=" + this.c + ", value=" + this.a + "]";
    }

    @hya
    public TimeUnit unit() {
        return this.c;
    }

    @hya
    public T value() {
        return this.a;
    }

    public long time(@hya TimeUnit timeUnit) {
        return timeUnit.convert(this.b, this.c);
    }
}
