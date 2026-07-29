package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class x13 extends IOException {
    public /* synthetic */ x13(String str, Throwable th, int i, oo3 oo3Var) {
        this(str, (i & 2) != 0 ? null : th);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x13(@dza String str, @k1b Throwable th) {
        super(str, th);
        t08.checkNotNullParameter(str, ax4.h);
    }
}
