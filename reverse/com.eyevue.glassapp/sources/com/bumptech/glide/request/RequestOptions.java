package com.bumptech.glide.request;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Priority;
import defpackage.cs0;
import defpackage.it5;
import defpackage.kya;
import defpackage.l1b;
import defpackage.lng;
import defpackage.md8;
import defpackage.nu7;
import defpackage.oj3;
import defpackage.q74;
import defpackage.ui4;
import defpackage.vf4;
import defpackage.vv1;
import defpackage.ypb;

/* JADX INFO: loaded from: classes4.dex */
public class RequestOptions extends cs0<RequestOptions> {

    @l1b
    public static RequestOptions K1;

    @l1b
    public static RequestOptions L1;

    @l1b
    public static RequestOptions M1;

    @l1b
    public static RequestOptions N1;

    @l1b
    public static RequestOptions O1;

    @l1b
    public static RequestOptions P1;

    @l1b
    public static RequestOptions Q1;

    @l1b
    public static RequestOptions R1;

    @vv1
    @kya
    public static RequestOptions bitmapTransform(@kya lng<Bitmap> lngVar) {
        return new RequestOptions().transform(lngVar);
    }

    @vv1
    @kya
    public static RequestOptions centerCropTransform() {
        if (O1 == null) {
            O1 = new RequestOptions().centerCrop().autoClone();
        }
        return O1;
    }

    @vv1
    @kya
    public static RequestOptions centerInsideTransform() {
        if (N1 == null) {
            N1 = new RequestOptions().centerInside().autoClone();
        }
        return N1;
    }

    @vv1
    @kya
    public static RequestOptions circleCropTransform() {
        if (P1 == null) {
            P1 = new RequestOptions().circleCrop().autoClone();
        }
        return P1;
    }

    @vv1
    @kya
    public static RequestOptions decodeTypeOf(@kya Class<?> cls) {
        return new RequestOptions().decode(cls);
    }

    @vv1
    @kya
    public static RequestOptions diskCacheStrategyOf(@kya q74 q74Var) {
        return new RequestOptions().diskCacheStrategy(q74Var);
    }

    @vv1
    @kya
    public static RequestOptions downsampleOf(@kya vf4 vf4Var) {
        return new RequestOptions().downsample(vf4Var);
    }

    @vv1
    @kya
    public static RequestOptions encodeFormatOf(@kya Bitmap.CompressFormat compressFormat) {
        return new RequestOptions().encodeFormat(compressFormat);
    }

    @vv1
    @kya
    public static RequestOptions encodeQualityOf(@nu7(from = 0, to = 100) int i) {
        return new RequestOptions().encodeQuality(i);
    }

    @vv1
    @kya
    public static RequestOptions errorOf(@l1b Drawable drawable) {
        return new RequestOptions().error(drawable);
    }

    @vv1
    @kya
    public static RequestOptions fitCenterTransform() {
        if (M1 == null) {
            M1 = new RequestOptions().fitCenter().autoClone();
        }
        return M1;
    }

    @vv1
    @kya
    public static RequestOptions formatOf(@kya oj3 oj3Var) {
        return new RequestOptions().format(oj3Var);
    }

    @vv1
    @kya
    public static RequestOptions frameOf(@nu7(from = 0) long j) {
        return new RequestOptions().frame(j);
    }

    @vv1
    @kya
    public static RequestOptions noAnimation() {
        if (R1 == null) {
            R1 = new RequestOptions().dontAnimate().autoClone();
        }
        return R1;
    }

    @vv1
    @kya
    public static RequestOptions noTransformation() {
        if (Q1 == null) {
            Q1 = new RequestOptions().dontTransform().autoClone();
        }
        return Q1;
    }

    @vv1
    @kya
    public static <T> RequestOptions option(@kya ypb<T> ypbVar, @kya T t) {
        return new RequestOptions().set(ypbVar, t);
    }

    @vv1
    @kya
    public static RequestOptions overrideOf(int i, int i2) {
        return new RequestOptions().override(i, i2);
    }

    @vv1
    @kya
    public static RequestOptions placeholderOf(@l1b Drawable drawable) {
        return new RequestOptions().placeholder(drawable);
    }

    @vv1
    @kya
    public static RequestOptions priorityOf(@kya Priority priority) {
        return new RequestOptions().priority(priority);
    }

    @vv1
    @kya
    public static RequestOptions signatureOf(@kya md8 md8Var) {
        return new RequestOptions().signature(md8Var);
    }

    @vv1
    @kya
    public static RequestOptions sizeMultiplierOf(@it5(from = 0.0d, to = 1.0d) float f) {
        return new RequestOptions().sizeMultiplier(f);
    }

    @vv1
    @kya
    public static RequestOptions skipMemoryCacheOf(boolean z) {
        if (z) {
            if (K1 == null) {
                K1 = new RequestOptions().skipMemoryCache(true).autoClone();
            }
            return K1;
        }
        if (L1 == null) {
            L1 = new RequestOptions().skipMemoryCache(false).autoClone();
        }
        return L1;
    }

    @vv1
    @kya
    public static RequestOptions timeoutOf(@nu7(from = 0) int i) {
        return new RequestOptions().timeout(i);
    }

    @vv1
    @kya
    public static RequestOptions errorOf(@ui4 int i) {
        return new RequestOptions().error(i);
    }

    @vv1
    @kya
    public static RequestOptions overrideOf(int i) {
        return overrideOf(i, i);
    }

    @vv1
    @kya
    public static RequestOptions placeholderOf(@ui4 int i) {
        return new RequestOptions().placeholder(i);
    }
}
