package com.eyevue.glassapp.utils.glide;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import com.bumptech.glide.a;
import defpackage.c21;
import defpackage.ddf;
import defpackage.dza;
import defpackage.ixa;
import defpackage.jnd;
import defpackage.k1b;
import defpackage.lng;
import defpackage.t08;
import defpackage.tu1;
import defpackage.y11;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 0)
public final class MultiRadiusRoundTransform implements lng<Bitmap> {
    public static final int $stable = 8;

    @dza
    private final CornerType cornerType;

    @dza
    private final Paint paint;
    private final float radius;
    private final int viewHeight;
    private final int viewWidth;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[CornerType.values().length];
            try {
                iArr[CornerType.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CornerType.TOP_LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CornerType.TOP_RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CornerType.BOTTOM_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CornerType.BOTTOM_RIGHT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CornerType.TOP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[CornerType.BOTTOM.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[CornerType.LEFT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[CornerType.RIGHT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[CornerType.NONE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public MultiRadiusRoundTransform(float f, @dza CornerType cornerType, int i, int i2) {
        t08.checkNotNullParameter(cornerType, "cornerType");
        this.radius = f;
        this.cornerType = cornerType;
        this.viewWidth = i;
        this.viewHeight = i2;
        this.paint = new Paint(1);
    }

    private final void drawBottomCorners(Canvas canvas, RectF rectF, float f) {
        Path path = new Path();
        path.moveTo(rectF.right, rectF.bottom - f);
        float f2 = rectF.right;
        float f3 = f * 2;
        float f4 = rectF.bottom;
        path.arcTo(f2 - f3, f4 - f3, f2, f4, 0.0f, 90.0f, false);
        path.lineTo(rectF.left + f, rectF.bottom);
        float f5 = rectF.left;
        float f6 = rectF.bottom;
        path.arcTo(f5, f6 - f3, f5 + f3, f6, 90.0f, 90.0f, false);
        path.lineTo(rectF.left, rectF.top);
        path.lineTo(rectF.right, rectF.top);
        path.close();
        canvas.drawPath(path, this.paint);
    }

    private final void drawBottomLeftCorner(Canvas canvas, RectF rectF, float f) {
        Path path = new Path();
        path.moveTo(rectF.left, rectF.bottom - f);
        float f2 = rectF.left;
        float f3 = rectF.bottom;
        float f4 = f * 2;
        path.arcTo(f2, f3 - f4, f2 + f4, f3, 90.0f, 90.0f, false);
        path.lineTo(rectF.left, rectF.top);
        path.lineTo(rectF.right, rectF.top);
        path.lineTo(rectF.right, rectF.bottom);
        path.close();
        canvas.drawPath(path, this.paint);
    }

    private final void drawBottomRightCorner(Canvas canvas, RectF rectF, float f) {
        Path path = new Path();
        path.moveTo(rectF.right, rectF.bottom - f);
        float f2 = rectF.right;
        float f3 = f * 2;
        float f4 = rectF.bottom;
        path.arcTo(f2 - f3, f4 - f3, f2, f4, 0.0f, 90.0f, false);
        path.lineTo(rectF.right, rectF.top);
        path.lineTo(rectF.left, rectF.top);
        path.lineTo(rectF.left, rectF.bottom);
        path.close();
        canvas.drawPath(path, this.paint);
    }

    private final void drawLeftCorners(Canvas canvas, RectF rectF, float f) {
        Path path = new Path();
        path.moveTo(rectF.left, rectF.top + f);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float f4 = f * 2;
        path.arcTo(f2, f3, f2 + f4, f3 + f4, 180.0f, 90.0f, false);
        path.lineTo(rectF.right, rectF.top);
        path.lineTo(rectF.right, rectF.bottom);
        path.lineTo(rectF.left + f, rectF.bottom);
        float f5 = rectF.left;
        float f6 = rectF.bottom;
        path.arcTo(f5, f6 - f4, f5 + f4, f6, 90.0f, 90.0f, false);
        path.close();
        canvas.drawPath(path, this.paint);
    }

    private final void drawRightCorners(Canvas canvas, RectF rectF, float f) {
        Path path = new Path();
        path.moveTo(rectF.right - f, rectF.top);
        float f2 = rectF.right;
        float f3 = f * 2;
        float f4 = rectF.top;
        path.arcTo(f2 - f3, f4, f2, f4 + f3, 270.0f, 90.0f, false);
        path.lineTo(rectF.right, rectF.bottom - f);
        float f5 = rectF.right;
        float f6 = rectF.bottom;
        path.arcTo(f5 - f3, f6 - f3, f5, f6, 0.0f, 90.0f, false);
        path.lineTo(rectF.left, rectF.bottom);
        path.lineTo(rectF.left, rectF.top);
        path.close();
        canvas.drawPath(path, this.paint);
    }

    private final void drawRoundCorners(Canvas canvas, RectF rectF, CornerType cornerType, float f) {
        switch (WhenMappings.$EnumSwitchMapping$0[cornerType.ordinal()]) {
            case 1:
                canvas.drawRoundRect(rectF, f, f, this.paint);
                return;
            case 2:
                drawTopLeftCorner(canvas, rectF, f);
                return;
            case 3:
                drawTopRightCorner(canvas, rectF, f);
                return;
            case 4:
                drawBottomLeftCorner(canvas, rectF, f);
                return;
            case 5:
                drawBottomRightCorner(canvas, rectF, f);
                return;
            case 6:
                drawTopCorners(canvas, rectF, f);
                return;
            case 7:
                drawBottomCorners(canvas, rectF, f);
                return;
            case 8:
                drawLeftCorners(canvas, rectF, f);
                return;
            case 9:
                drawRightCorners(canvas, rectF, f);
                return;
            case 10:
                canvas.drawRect(rectF, this.paint);
                return;
            default:
                throw new ixa();
        }
    }

    private final void drawTopCorners(Canvas canvas, RectF rectF, float f) {
        Path path = new Path();
        path.moveTo(rectF.left, rectF.top + f);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float f4 = f * 2;
        path.arcTo(f2, f3, f2 + f4, f3 + f4, 180.0f, 90.0f, false);
        path.lineTo(rectF.right - f, rectF.top);
        float f5 = rectF.right;
        float f6 = rectF.top;
        path.arcTo(f5 - f4, f6, f5, f6 + f4, 270.0f, 90.0f, false);
        path.lineTo(rectF.right, rectF.bottom);
        path.lineTo(rectF.left, rectF.bottom);
        path.close();
        canvas.drawPath(path, this.paint);
    }

    private final void drawTopLeftCorner(Canvas canvas, RectF rectF, float f) {
        Path path = new Path();
        path.moveTo(rectF.left, rectF.top + f);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float f4 = f * 2;
        path.arcTo(f2, f3, f2 + f4, f3 + f4, 180.0f, 90.0f, false);
        path.lineTo(rectF.right, rectF.top);
        path.lineTo(rectF.right, rectF.bottom);
        path.lineTo(rectF.left, rectF.bottom);
        path.close();
        canvas.drawPath(path, this.paint);
    }

    private final void drawTopRightCorner(Canvas canvas, RectF rectF, float f) {
        Path path = new Path();
        path.moveTo(rectF.right - f, rectF.top);
        float f2 = rectF.right;
        float f3 = f * 2;
        float f4 = rectF.top;
        path.arcTo(f2 - f3, f4, f2, f4 + f3, 270.0f, 90.0f, false);
        path.lineTo(rectF.right, rectF.bottom);
        path.lineTo(rectF.left, rectF.bottom);
        path.lineTo(rectF.left, rectF.top);
        path.close();
        canvas.drawPath(path, this.paint);
    }

    @Override // defpackage.md8
    public boolean equals(@k1b Object obj) {
        if (obj instanceof MultiRadiusRoundTransform) {
            MultiRadiusRoundTransform multiRadiusRoundTransform = (MultiRadiusRoundTransform) obj;
            if (multiRadiusRoundTransform.radius == this.radius && multiRadiusRoundTransform.cornerType == this.cornerType) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.md8
    public int hashCode() {
        return ("MultiRadiusRoundTransform" + this.radius + this.cornerType).hashCode();
    }

    @Override // defpackage.lng
    @dza
    public jnd<Bitmap> transform(@dza Context context, @dza jnd<Bitmap> jndVar, int i, int i2) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(jndVar, "resource");
        y11 bitmapPool = a.get(context).getBitmapPool();
        t08.checkNotNullExpressionValue(bitmapPool, "getBitmapPool(...)");
        Bitmap bitmap = jndVar.get();
        t08.checkNotNullExpressionValue(bitmap, "get(...)");
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, this.viewWidth, this.viewHeight, true);
        t08.checkNotNullExpressionValue(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
        int i3 = this.viewWidth;
        int i4 = this.viewHeight;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap bitmapCreateBitmap = bitmapPool.get(i3, i4, config);
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = Bitmap.createBitmap(this.viewWidth, this.viewHeight, config);
            t08.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        }
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = this.paint;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmapCreateScaledBitmap, tileMode, tileMode));
        drawRoundCorners(canvas, new RectF(0.0f, 0.0f, this.viewWidth, this.viewHeight), this.cornerType, this.radius);
        c21 c21VarObtain = c21.obtain(bitmapCreateBitmap, bitmapPool);
        t08.checkNotNull(c21VarObtain);
        return c21VarObtain;
    }

    @Override // defpackage.md8
    public void updateDiskCacheKey(@dza MessageDigest messageDigest) {
        t08.checkNotNullParameter(messageDigest, "messageDigest");
        byte[] bytes = ("MultiRadiusRoundTransform" + this.radius + this.cornerType).getBytes(tu1.b);
        t08.checkNotNullExpressionValue(bytes, "getBytes(...)");
        messageDigest.update(bytes);
    }
}
