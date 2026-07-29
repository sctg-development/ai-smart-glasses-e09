package defpackage;

import java.util.Collection;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
@ak7
public final class y67 {
    public final int a;
    public final long b;
    public final Set<fhf.b> c;

    public y67(int i, long j, Set<fhf.b> set) {
        this.a = i;
        this.b = j;
        this.c = ml7.copyOf((Collection) set);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y67.class != obj.getClass()) {
            return false;
        }
        y67 y67Var = (y67) obj;
        return this.a == y67Var.a && this.b == y67Var.b && v3b.equal(this.c, y67Var.c);
    }

    public int hashCode() {
        return v3b.hashCode(Integer.valueOf(this.a), Long.valueOf(this.b), this.c);
    }

    public String toString() {
        return tia.toStringHelper(this).add("maxAttempts", this.a).add("hedgingDelayNanos", this.b).add("nonFatalStatusCodes", this.c).toString();
    }
}
