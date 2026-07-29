package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public final class msg<A, B, C> implements Serializable {
    public final A a;
    public final B b;
    public final C c;

    public msg(A a, B b, C c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ msg copy$default(msg msgVar, Object obj, Object obj2, Object obj3, int i, Object obj4) {
        if ((i & 1) != 0) {
            obj = msgVar.a;
        }
        if ((i & 2) != 0) {
            obj2 = msgVar.b;
        }
        if ((i & 4) != 0) {
            obj3 = msgVar.c;
        }
        return msgVar.copy(obj, obj2, obj3);
    }

    public final A component1() {
        return this.a;
    }

    public final B component2() {
        return this.b;
    }

    public final C component3() {
        return this.c;
    }

    @dza
    public final msg<A, B, C> copy(A a, B b, C c) {
        return new msg<>(a, b, c);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof msg)) {
            return false;
        }
        msg msgVar = (msg) obj;
        return t08.areEqual(this.a, msgVar.a) && t08.areEqual(this.b, msgVar.b) && t08.areEqual(this.c, msgVar.c);
    }

    public final A getFirst() {
        return this.a;
    }

    public final B getSecond() {
        return this.b;
    }

    public final C getThird() {
        return this.c;
    }

    public int hashCode() {
        A a = this.a;
        int iHashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b = this.b;
        int iHashCode2 = (iHashCode + (b == null ? 0 : b.hashCode())) * 31;
        C c = this.c;
        return iHashCode2 + (c != null ? c.hashCode() : 0);
    }

    @dza
    public String toString() {
        return '(' + this.a + ", " + this.b + ", " + this.c + ')';
    }
}
