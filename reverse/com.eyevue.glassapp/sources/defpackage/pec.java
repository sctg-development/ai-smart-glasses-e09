package defpackage;

import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes6.dex */
public final class pec extends xy8.h {
    public final bm1 a;
    public final bda b;
    public final hea<?, ?> c;

    public pec(hea<?, ?> heaVar, bda bdaVar, bm1 bm1Var) {
        this.c = (hea) bqc.checkNotNull(heaVar, FirebaseAnalytics.d.v);
        this.b = (bda) bqc.checkNotNull(bdaVar, "headers");
        this.a = (bm1) bqc.checkNotNull(bm1Var, "callOptions");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || pec.class != obj.getClass()) {
            return false;
        }
        pec pecVar = (pec) obj;
        return v3b.equal(this.a, pecVar.a) && v3b.equal(this.b, pecVar.b) && v3b.equal(this.c, pecVar.c);
    }

    @Override // xy8.h
    public bm1 getCallOptions() {
        return this.a;
    }

    @Override // xy8.h
    public bda getHeaders() {
        return this.b;
    }

    @Override // xy8.h
    public hea<?, ?> getMethodDescriptor() {
        return this.c;
    }

    public int hashCode() {
        return v3b.hashCode(this.a, this.b, this.c);
    }

    public final String toString() {
        return "[method=" + this.c + " headers=" + this.b + " callOptions=" + this.a + "]";
    }
}
