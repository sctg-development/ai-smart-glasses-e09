package defpackage;

/* JADX INFO: loaded from: classes.dex */
@edf
public abstract class tga<T> {
    public static final int b = 0;

    @dza
    public final dm6<T> a;

    public /* synthetic */ tga(dm6 dm6Var, oo3 oo3Var) {
        this(dm6Var);
    }

    @dza
    public final dm6<T> getDefaultFactory$ui_release() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private tga(dm6<? extends T> dm6Var) {
        this.a = dm6Var;
    }
}
