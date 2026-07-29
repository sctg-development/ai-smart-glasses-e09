package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class yq6 extends CancellationException {
    public static final int a = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public yq6() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public yq6(@k1b String str) {
        super(str);
    }

    public /* synthetic */ yq6(String str, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : str);
    }
}
