package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@kpd
@noh(markerClass = {l65.class})
@nxe(version = "1.7")
public abstract class pk3<T, R> {
    public /* synthetic */ pk3(oo3 oo3Var) {
        this();
    }

    @k1b
    public abstract Object callRecursive(T t, @dza uy2<? super R> uy2Var);

    @k1b
    public abstract <U, S> Object callRecursive(@dza nk3<U, S> nk3Var, U u, @dza uy2<? super S> uy2Var);

    @qz3(level = uz3.ERROR, message = "'invoke' should not be called from DeepRecursiveScope. Use 'callRecursive' to do recursion in the heap instead of the call stack.", replaceWith = @bkd(expression = "this.callRecursive(value)", imports = {}))
    @dza
    public final Void invoke(@dza nk3<?, ?> nk3Var, @k1b Object obj) {
        t08.checkNotNullParameter(nk3Var, "<this>");
        throw new UnsupportedOperationException("Should not be called from DeepRecursiveScope");
    }

    private pk3() {
    }
}
