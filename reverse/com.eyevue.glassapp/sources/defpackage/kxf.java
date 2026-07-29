package defpackage;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes4.dex */
public interface kxf<R> extends hs8 {
    public static final int k0 = Integer.MIN_VALUE;

    @l1b
    jld getRequest();

    void getSize(@kya e4f e4fVar);

    void onLoadCleared(@l1b Drawable drawable);

    void onLoadFailed(@l1b Drawable drawable);

    void onLoadStarted(@l1b Drawable drawable);

    void onResourceReady(@kya R r, @l1b jog<? super R> jogVar);

    void removeCallback(@kya e4f e4fVar);

    void setRequest(@l1b jld jldVar);
}
