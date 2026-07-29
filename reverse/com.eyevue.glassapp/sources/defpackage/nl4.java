package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
@noh(markerClass = {o65.class})
@nxe(version = "1.6")
public enum nl4 {
    NANOSECONDS(TimeUnit.NANOSECONDS),
    MICROSECONDS(TimeUnit.MICROSECONDS),
    MILLISECONDS(TimeUnit.MILLISECONDS),
    SECONDS(TimeUnit.SECONDS),
    MINUTES(TimeUnit.MINUTES),
    HOURS(TimeUnit.HOURS),
    DAYS(TimeUnit.DAYS);

    public static final /* synthetic */ qv4 H = sv4.enumEntries(values());

    @dza
    public final TimeUnit a;

    nl4(TimeUnit timeUnit) {
        this.a = timeUnit;
    }

    @dza
    public static qv4<nl4> getEntries() {
        return H;
    }

    @dza
    public final TimeUnit getTimeUnit$kotlin_stdlib() {
        return this.a;
    }
}
