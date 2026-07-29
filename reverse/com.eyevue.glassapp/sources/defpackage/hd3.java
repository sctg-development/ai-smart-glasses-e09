package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class hd3<T> implements kxf<T> {
    public final int a;
    public final int b;

    @l1b
    public jld c;

    public hd3() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // defpackage.kxf
    @l1b
    public final jld getRequest() {
        return this.c;
    }

    @Override // defpackage.kxf
    public final void getSize(@kya e4f e4fVar) {
        e4fVar.onSizeReady(this.a, this.b);
    }

    @Override // defpackage.hs8
    public void onDestroy() {
    }

    @Override // defpackage.kxf
    public void onLoadFailed(@l1b Drawable drawable) {
    }

    @Override // defpackage.kxf
    public void onLoadStarted(@l1b Drawable drawable) {
    }

    @Override // defpackage.hs8
    public void onStart() {
    }

    @Override // defpackage.hs8
    public void onStop() {
    }

    @Override // defpackage.kxf
    public final void removeCallback(@kya e4f e4fVar) {
    }

    @Override // defpackage.kxf
    public final void setRequest(@l1b jld jldVar) {
        this.c = jldVar;
    }

    public hd3(int i, int i2) {
        if (z8h.isValidDimensions(i, i2)) {
            this.a = i;
            this.b = i2;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
    }
}
