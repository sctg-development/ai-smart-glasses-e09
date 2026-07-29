package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class zs3 extends h6e {

    @dza
    public static final zs3 F = new zs3();

    private zs3() {
        super(wyf.c, wyf.d, wyf.e, wyf.a);
    }

    @Override // defpackage.h6e, defpackage.k05, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.g13
    @dza
    public g13 limitedParallelism(int i, @k1b String str) {
        ft8.checkParallelism(i);
        return i >= wyf.c ? ft8.namedOrThis(this, str) : super.limitedParallelism(i, str);
    }

    public final void shutdown$kotlinx_coroutines_core() {
        super.close();
    }

    @Override // defpackage.g13
    @dza
    public String toString() {
        return "Dispatchers.Default";
    }
}
