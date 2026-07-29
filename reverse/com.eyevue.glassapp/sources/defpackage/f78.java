package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class f78 {
    public static final int c = 8;

    @k1b
    public final Object a;

    @k1b
    public final Object b;

    public f78(@k1b Object obj, @k1b Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public static /* synthetic */ f78 copy$default(f78 f78Var, Object obj, Object obj2, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = f78Var.a;
        }
        if ((i & 2) != 0) {
            obj2 = f78Var.b;
        }
        return f78Var.copy(obj, obj2);
    }

    private final int hashCodeOf(Object obj) {
        if (obj instanceof Enum) {
            return ((Enum) obj).ordinal();
        }
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    @k1b
    public final Object component1() {
        return this.a;
    }

    @k1b
    public final Object component2() {
        return this.b;
    }

    @dza
    public final f78 copy(@k1b Object obj, @k1b Object obj2) {
        return new f78(obj, obj2);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f78)) {
            return false;
        }
        f78 f78Var = (f78) obj;
        return t08.areEqual(this.a, f78Var.a) && t08.areEqual(this.b, f78Var.b);
    }

    @k1b
    public final Object getLeft() {
        return this.a;
    }

    @k1b
    public final Object getRight() {
        return this.b;
    }

    public int hashCode() {
        return (hashCodeOf(this.a) * 31) + hashCodeOf(this.b);
    }

    @dza
    public String toString() {
        return "JoinedKey(left=" + this.a + ", right=" + this.b + ')';
    }
}
