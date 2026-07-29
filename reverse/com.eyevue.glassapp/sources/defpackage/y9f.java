package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y9f {

    @dza
    public final Object a;
    public final int b;

    public y9f(@dza Object obj, int i) {
        this.a = obj;
        this.b = i;
    }

    public static /* synthetic */ y9f copy$default(y9f y9fVar, Object obj, int i, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            obj = y9fVar.a;
        }
        if ((i2 & 2) != 0) {
            i = y9fVar.b;
        }
        return y9fVar.copy(obj, i);
    }

    @dza
    public final Object component1() {
        return this.a;
    }

    public final int component2() {
        return this.b;
    }

    @dza
    public final y9f copy(@dza Object obj, int i) {
        return new y9f(obj, i);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y9f)) {
            return false;
        }
        y9f y9fVar = (y9f) obj;
        return t08.areEqual(this.a, y9fVar.a) && this.b == y9fVar.b;
    }

    public final int getIndex() {
        return this.b;
    }

    @dza
    public final Object getParentIdentity() {
        return this.a;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + Integer.hashCode(this.b);
    }

    @dza
    public String toString() {
        return "SourceInformationSlotTableGroupIdentity(parentIdentity=" + this.a + ", index=" + this.b + ')';
    }
}
