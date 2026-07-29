package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public abstract class gs0<Z> implements kxf<Z> {
    private jld request;

    @Override // defpackage.kxf
    @l1b
    public jld getRequest() {
        return this.request;
    }

    @Override // defpackage.hs8
    public void onDestroy() {
    }

    @Override // defpackage.kxf
    public void onLoadCleared(@l1b Drawable drawable) {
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
    public void setRequest(@l1b jld jldVar) {
        this.request = jldVar;
    }
}
