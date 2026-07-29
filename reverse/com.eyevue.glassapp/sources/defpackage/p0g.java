package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class p0g extends Exception {
    private static final long serialVersionUID = 31935685163547539L;
    public final TimeUnit a;
    public final long b;

    public p0g(long j, TimeUnit timeUnit) {
        super(String.format("test timed out after %d %s", Long.valueOf(j), timeUnit.name().toLowerCase()));
        this.a = timeUnit;
        this.b = j;
    }

    public TimeUnit getTimeUnit() {
        return this.a;
    }

    public long getTimeout() {
        return this.b;
    }
}
