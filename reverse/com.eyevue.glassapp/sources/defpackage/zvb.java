package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public final class zvb<A, B> implements Serializable {
    public final A a;
    public final B b;

    public zvb(A a, B b) {
        this.a = a;
        this.b = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ zvb copy$default(zvb zvbVar, Object obj, Object obj2, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = zvbVar.a;
        }
        if ((i & 2) != 0) {
            obj2 = zvbVar.b;
        }
        return zvbVar.copy(obj, obj2);
    }

    public final A component1() {
        return this.a;
    }

    public final B component2() {
        return this.b;
    }

    @dza
    public final zvb<A, B> copy(A a, B b) {
        return new zvb<>(a, b);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zvb)) {
            return false;
        }
        zvb zvbVar = (zvb) obj;
        return t08.areEqual(this.a, zvbVar.a) && t08.areEqual(this.b, zvbVar.b);
    }

    public final A getFirst() {
        return this.a;
    }

    public final B getSecond() {
        return this.b;
    }

    public int hashCode() {
        A a = this.a;
        int iHashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b = this.b;
        return iHashCode + (b != null ? b.hashCode() : 0);
    }

    @dza
    public String toString() {
        return '(' + this.a + ", " + this.b + ')';
    }
}
