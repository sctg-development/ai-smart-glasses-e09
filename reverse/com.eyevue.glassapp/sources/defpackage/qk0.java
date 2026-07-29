package defpackage;

import android.view.ViewStructure;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@smd(23)
public final class qk0 {

    @dza
    public static final qk0 a = new qk0();
    public static final int b = 0;

    private qk0() {
    }

    @la4
    @smd(23)
    public final int addChildCount(@dza ViewStructure viewStructure, int i) {
        return viewStructure.addChildCount(i);
    }

    @la4
    @smd(23)
    @k1b
    public final ViewStructure newChild(@dza ViewStructure viewStructure, int i) {
        return viewStructure.newChild(i);
    }

    @la4
    @smd(23)
    public final void setDimens(@dza ViewStructure viewStructure, int i, int i2, int i3, int i4, int i5, int i6) {
        viewStructure.setDimens(i, i2, i3, i4, i5, i6);
    }

    @la4
    @smd(23)
    public final void setId(@dza ViewStructure viewStructure, int i, @k1b String str, @k1b String str2, @k1b String str3) {
        viewStructure.setId(i, str, str2, str3);
    }
}
