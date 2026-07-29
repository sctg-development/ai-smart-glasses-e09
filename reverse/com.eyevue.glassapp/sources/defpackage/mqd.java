package defpackage;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@ak7
public final class mqd {
    public final int a;
    public final long b;
    public final long c;
    public final double d;

    @i1b
    public final Long e;
    public final Set<fhf.b> f;

    public mqd(int i, long j, long j2, double d, @i1b Long l, @tya Set<fhf.b> set) {
        this.a = i;
        this.b = j;
        this.c = j2;
        this.d = d;
        this.e = l;
        this.f = ml7.copyOf((Collection) set);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof mqd)) {
            return false;
        }
        mqd mqdVar = (mqd) obj;
        return this.a == mqdVar.a && this.b == mqdVar.b && this.c == mqdVar.c && Double.compare(this.d, mqdVar.d) == 0 && v3b.equal(this.e, mqdVar.e) && v3b.equal(this.f, mqdVar.f);
    }

    public int hashCode() {
        return v3b.hashCode(Integer.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c), Double.valueOf(this.d), this.e, this.f);
    }

    public String toString() {
        return tia.toStringHelper(this).add("maxAttempts", this.a).add("initialBackoffNanos", this.b).add("maxBackoffNanos", this.c).add("backoffMultiplier", this.d).add("perAttemptRecvTimeoutNanos", this.e).add("retryableStatusCodes", this.f).toString();
    }
}
