package com.draggable.library.extension.glide;

import android.graphics.drawable.Drawable;
import defpackage.dza;
import defpackage.e4f;
import defpackage.jld;
import defpackage.jog;
import defpackage.k1b;
import defpackage.kxf;
import defpackage.t08;
import java.io.File;

/* JADX INFO: loaded from: classes4.dex */
public class FileTarget implements kxf<File> {
    @Override // defpackage.kxf
    @k1b
    public jld getRequest() {
        return null;
    }

    @Override // defpackage.kxf
    public void getSize(@dza e4f e4fVar) {
        t08.checkParameterIsNotNull(e4fVar, "cb");
    }

    @Override // defpackage.hs8
    public void onDestroy() {
    }

    @Override // defpackage.kxf
    public void onLoadCleared(@k1b Drawable drawable) {
    }

    @Override // defpackage.kxf
    public void onLoadFailed(@k1b Drawable drawable) {
    }

    @Override // defpackage.kxf
    public void onLoadStarted(@k1b Drawable drawable) {
    }

    @Override // defpackage.kxf
    public void onResourceReady(@dza File file, @k1b jog<? super File> jogVar) {
        t08.checkParameterIsNotNull(file, "resource");
    }

    @Override // defpackage.hs8
    public void onStart() {
    }

    @Override // defpackage.hs8
    public void onStop() {
    }

    @Override // defpackage.kxf
    public void removeCallback(@dza e4f e4fVar) {
        t08.checkParameterIsNotNull(e4fVar, "cb");
        e4fVar.onSizeReady(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // defpackage.kxf
    public void setRequest(@k1b jld jldVar) {
    }
}
