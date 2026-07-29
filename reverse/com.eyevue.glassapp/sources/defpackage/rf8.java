package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public abstract class rf8<T> {
    public static final int c = 8;
    public final T a;

    @dza
    public en4 b;

    public /* synthetic */ rf8(Object obj, en4 en4Var, oo3 oo3Var) {
        this(obj, en4Var);
    }

    @dza
    public final en4 getEasing$animation_core_release() {
        return this.b;
    }

    public final T getValue$animation_core_release() {
        return this.a;
    }

    public final void setEasing$animation_core_release(@dza en4 en4Var) {
        this.b = en4Var;
    }

    @dza
    public final <V extends wy> zvb<V, en4> toPair$animation_core_release(@dza gm6<? super T, ? extends V> gm6Var) {
        return rtg.to(gm6Var.invoke(this.a), this.b);
    }

    private rf8(T t, en4 en4Var) {
        this.a = t;
        this.b = en4Var;
    }
}
