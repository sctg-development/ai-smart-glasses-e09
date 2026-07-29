package defpackage;

import android.os.Bundle;
import android.util.Size;
import android.util.SizeF;

/* JADX INFO: loaded from: classes.dex */
@smd(21)
public final class uf1 {

    @dza
    public static final uf1 a = new uf1();

    private uf1() {
    }

    @lb8
    @la4
    public static final void putSize(@dza Bundle bundle, @dza String str, @k1b Size size) {
        bundle.putSize(str, size);
    }

    @lb8
    @la4
    public static final void putSizeF(@dza Bundle bundle, @dza String str, @k1b SizeF sizeF) {
        bundle.putSizeF(str, sizeF);
    }
}
