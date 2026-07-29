package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class av8<V> {
    public static final int d = 8;
    public final V a;

    @k1b
    public final Object b;

    @k1b
    public final Object c;

    public av8(V v, @k1b Object obj, @k1b Object obj2) {
        this.a = v;
        this.b = obj;
        this.c = obj2;
    }

    public final boolean getHasNext() {
        return this.c != tt4.a;
    }

    public final boolean getHasPrevious() {
        return this.b != tt4.a;
    }

    @k1b
    public final Object getNext() {
        return this.c;
    }

    @k1b
    public final Object getPrevious() {
        return this.b;
    }

    public final V getValue() {
        return this.a;
    }

    @dza
    public final av8<V> withNext(@k1b Object obj) {
        return new av8<>(this.a, this.b, obj);
    }

    @dza
    public final av8<V> withPrevious(@k1b Object obj) {
        return new av8<>(this.a, obj, this.c);
    }

    @dza
    public final av8<V> withValue(V v) {
        return new av8<>(v, this.b, this.c);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public av8(V v) {
        tt4 tt4Var = tt4.a;
        this(v, tt4Var, tt4Var);
    }

    public av8(V v, @k1b Object obj) {
        this(v, obj, tt4.a);
    }
}
