package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class lcg {
    public final long a;
    public final TimeUnit b;
    public final e6e c;

    public lcg(long j, TimeUnit timeUnit, e6e e6eVar) {
        this.a = j;
        this.b = timeUnit;
        this.c = e6eVar;
    }

    public String toString() {
        return "{value=" + this.a + ", timeUnit=" + this.b + '}';
    }
}
