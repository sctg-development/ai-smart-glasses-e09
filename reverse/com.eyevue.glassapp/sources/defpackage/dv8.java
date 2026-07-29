package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class dv8 {
    public static final int c = 8;

    @k1b
    public final Object a;

    @k1b
    public final Object b;

    public dv8(@k1b Object obj, @k1b Object obj2) {
        this.a = obj;
        this.b = obj2;
    }

    public final boolean getHasNext() {
        return this.b != tt4.a;
    }

    public final boolean getHasPrevious() {
        return this.a != tt4.a;
    }

    @k1b
    public final Object getNext() {
        return this.b;
    }

    @k1b
    public final Object getPrevious() {
        return this.a;
    }

    @dza
    public final dv8 withNext(@k1b Object obj) {
        return new dv8(this.a, obj);
    }

    @dza
    public final dv8 withPrevious(@k1b Object obj) {
        return new dv8(obj, this.b);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public dv8() {
        tt4 tt4Var = tt4.a;
        this(tt4Var, tt4Var);
    }

    public dv8(@k1b Object obj) {
        this(obj, tt4.a);
    }
}
