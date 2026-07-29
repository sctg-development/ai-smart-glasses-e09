package com.eyevue.glassapp.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.renderscript.Allocation;
import android.renderscript.Element;
import android.renderscript.RenderScript;
import android.renderscript.ScriptIntrinsicBlur;
import defpackage.f21;
import defpackage.y11;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
public class BlurTransformation extends f21 {
    private int radius;
    private RenderScript rs;

    public BlurTransformation(Context context, int radius) {
        this.rs = RenderScript.create(context);
        this.radius = radius;
    }

    @Override // defpackage.f21
    public Bitmap transform(y11 pool, Bitmap toTransform, int outWidth, int outHeight) {
        Bitmap bitmapCopy = toTransform.copy(Bitmap.Config.ARGB_8888, true);
        Allocation allocationCreateFromBitmap = Allocation.createFromBitmap(this.rs, bitmapCopy, Allocation.MipmapControl.MIPMAP_FULL, 128);
        Allocation allocationCreateTyped = Allocation.createTyped(this.rs, allocationCreateFromBitmap.getType());
        RenderScript renderScript = this.rs;
        ScriptIntrinsicBlur scriptIntrinsicBlurCreate = ScriptIntrinsicBlur.create(renderScript, Element.U8_4(renderScript));
        scriptIntrinsicBlurCreate.setInput(allocationCreateFromBitmap);
        scriptIntrinsicBlurCreate.setRadius(this.radius);
        scriptIntrinsicBlurCreate.forEach(allocationCreateTyped);
        allocationCreateTyped.copyTo(bitmapCopy);
        return bitmapCopy;
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update("blur transformation".getBytes());
    }
}
