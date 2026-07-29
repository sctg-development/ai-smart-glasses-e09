package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class bza extends Error {
    /* JADX WARN: Multi-variable type inference failed */
    public bza() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bza(@dza String str) {
        super(str);
        t08.checkNotNullParameter(str, ax4.h);
    }

    public /* synthetic */ bza(String str, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? "An operation is not implemented." : str);
    }
}
