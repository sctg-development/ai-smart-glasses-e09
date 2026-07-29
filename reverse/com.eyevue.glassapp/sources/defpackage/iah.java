package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class iah {
    public static final int c = 8;

    @dza
    public final String a;

    @k1b
    public final Object b;

    public iah(@dza String str, @k1b Object obj) {
        this.a = str;
        this.b = obj;
    }

    public static /* synthetic */ iah copy$default(iah iahVar, String str, Object obj, int i, Object obj2) {
        if ((i & 1) != 0) {
            str = iahVar.a;
        }
        if ((i & 2) != 0) {
            obj = iahVar.b;
        }
        return iahVar.copy(str, obj);
    }

    @dza
    public final String component1() {
        return this.a;
    }

    @k1b
    public final Object component2() {
        return this.b;
    }

    @dza
    public final iah copy(@dza String str, @k1b Object obj) {
        return new iah(str, obj);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iah)) {
            return false;
        }
        iah iahVar = (iah) obj;
        return t08.areEqual(this.a, iahVar.a) && t08.areEqual(this.b, iahVar.b);
    }

    @dza
    public final String getName() {
        return this.a;
    }

    @k1b
    public final Object getValue() {
        return this.b;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Object obj = this.b;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    @dza
    public String toString() {
        return "ValueElement(name=" + this.a + ", value=" + this.b + ')';
    }
}
