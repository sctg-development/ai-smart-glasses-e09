package com.eyevue.glassapp.view.photo;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.EmbossMaskFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import com.github.chrisbanes.photoview.PhotoView;
import defpackage.ddf;
import defpackage.dza;
import defpackage.f9h;
import defpackage.g32;
import defpackage.gb8;
import defpackage.iv6;
import defpackage.k1b;
import defpackage.kxd;
import defpackage.oo3;
import defpackage.qv4;
import defpackage.sv4;
import defpackage.t08;
import defpackage.vmb;
import defpackage.y6d;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
@ddf(parameters = 0)
public final class AdvancedPhotoView extends PhotoView {
    public static final int u1 = 8;

    @dza
    public a C;

    @dza
    public Matrix F;
    public boolean H;
    public int L;
    public int M;
    public int N;
    public int Q;

    @k1b
    public Bitmap c;
    public float d;
    public boolean e;
    public boolean f;
    public int g1;

    @dza
    public final ColorMatrix h1;

    @dza
    public final Paint i1;

    @dza
    public final Canvas j1;

    @k1b
    public Bitmap k1;
    public int l1;
    public int m1;
    public boolean n1;

    @k1b
    public Bitmap o1;
    public final float p1;
    public final float q1;
    public final int r1;

    @dza
    public final Paint s1;

    @k1b
    public Bitmap t1;

    public enum a {
        RATIO_1_1,
        RATIO_4_3,
        RATIO_3_4,
        RATIO_9_16,
        RATIO_16_9,
        RATIO_2_3,
        RATIO_3_2,
        LANDSCAPE,
        PORTRAIT,
        ORIGINAL,
        FREE;

        public static final /* synthetic */ qv4 N = sv4.enumEntries(values());

        @dza
        public static qv4<a> getEntries() {
            return N;
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.RATIO_1_1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.RATIO_4_3.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.RATIO_3_4.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.RATIO_9_16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[a.PORTRAIT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[a.RATIO_16_9.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[a.LANDSCAPE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[a.RATIO_2_3.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[a.RATIO_3_2.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public AdvancedPhotoView(@dza Context context) {
        this(context, null, 0, 6, null);
        t08.checkNotNullParameter(context, "context");
    }

    private final void applyBitmapTransforms() {
        boolean z;
        a aVar;
        Bitmap bitmap = this.c;
        if (bitmap == null) {
            return;
        }
        Bitmap bitmapRotateBitmap = rotateBitmap(bitmap, this.d);
        if (!this.f || (aVar = this.C) == a.ORIGINAL || aVar == a.FREE) {
            z = false;
        } else {
            float ratioValue = getRatioValue(aVar);
            int width = bitmapRotateBitmap.getWidth();
            int height = bitmapRotateBitmap.getHeight();
            Rect rect = new Rect(0, 0, width, height);
            if (ratioValue != 1.0f) {
                int i = (int) (width / ratioValue);
                if (i > height) {
                    int i2 = (width - ((int) (height * ratioValue))) / 2;
                    rect.set(i2, 0, width - i2, height);
                } else {
                    int i3 = (height - i) / 2;
                    rect.set(0, i3, width, height - i3);
                }
            } else if (width > height) {
                int i4 = (width - height) / 2;
                rect.set(i4, 0, width - i4, height);
            } else {
                int i5 = (height - width) / 2;
                rect.set(0, i5, width, height - i5);
            }
            bitmapRotateBitmap = Bitmap.createBitmap(bitmapRotateBitmap, rect.left, rect.top, rect.width(), rect.height());
            z = true;
        }
        Matrix matrix = new Matrix();
        if (this.e) {
            matrix.postScale(-1.0f, 1.0f, bitmapRotateBitmap.getWidth() / 2.0f, bitmapRotateBitmap.getHeight() / 2.0f);
        }
        Bitmap bitmapCreateBitmap = this.e ? Bitmap.createBitmap(bitmapRotateBitmap, 0, 0, bitmapRotateBitmap.getWidth(), bitmapRotateBitmap.getHeight(), matrix, true) : bitmapRotateBitmap;
        t08.checkNotNull(bitmapCreateBitmap);
        if (z && !t08.areEqual(bitmapCreateBitmap, bitmapRotateBitmap)) {
            bitmapRotateBitmap.recycle();
        }
        getAttacher().setZoomable(false);
        if (this.C != a.FREE || this.t1 == null) {
            super.setImageDrawable(new BitmapDrawable(getResources(), bitmapCreateBitmap));
        } else {
            super.setImageDrawable(new BitmapDrawable(getResources(), this.t1));
        }
        getAttacher().update();
        getAttacher().setZoomable(true);
    }

    private final void applyEffects(Canvas canvas, Bitmap bitmap) {
        int iSaveLayer = canvas.saveLayer(new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight()), null);
        try {
            updateColorMatrix();
            this.i1.setColorFilter(new ColorMatrixColorFilter(this.h1));
            if (this.g1 != 0) {
                applySharpnessEffect(canvas, bitmap);
            } else {
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.i1);
            }
        } finally {
            canvas.restoreToCount(iSaveLayer);
        }
    }

    private final Bitmap applyMirrorAndRotationToBitmap(Bitmap bitmap) {
        a aVar;
        RectF rectF;
        if (!isRotationMirrorRatio() && !isAnyEffectsTransform()) {
            return bitmap;
        }
        Bitmap bitmap2 = this.t1;
        if (bitmap2 != null) {
            t08.checkNotNull(bitmap2);
            return bitmap2;
        }
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        RectF rectF2 = new RectF(0.0f, 0.0f, width, height);
        if (this.f && (aVar = this.C) != a.ORIGINAL && aVar != a.FREE) {
            float ratioValue = getRatioValue(aVar);
            if (width / height > ratioValue) {
                float f = (width - (ratioValue * height)) / 2.0f;
                rectF = new RectF(f, 0.0f, width - f, height);
            } else {
                float f2 = (height - (width / ratioValue)) / 2.0f;
                rectF = new RectF(0.0f, f2, width, height - f2);
            }
            rectF2 = rectF;
        }
        int iWidth = (int) rectF2.width();
        int iHeight = (int) rectF2.height();
        float f3 = this.d;
        float f4 = 180;
        int i = f3 % f4 == 90.0f ? iHeight : iWidth;
        int i2 = f3 % f4 == 90.0f ? iWidth : iHeight;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        t08.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Matrix matrix = new Matrix();
        matrix.postTranslate(-rectF2.left, -rectF2.top);
        if (this.e) {
            matrix.postScale(-1.0f, 1.0f, iWidth / 2.0f, iHeight / 2.0f);
        }
        float f5 = this.d;
        if (f5 != 0.0f) {
            matrix.postRotate(f5, iWidth / 2.0f, iHeight / 2.0f);
        }
        if (this.d % f4 == 90.0f) {
            matrix.postTranslate((i - iWidth) / 2.0f, (i2 - iHeight) / 2.0f);
        }
        Paint paint = new Paint(7);
        if (isAnyEffectsTransform()) {
            updateColorMatrix();
            paint.setColorFilter(new ColorMatrixColorFilter(this.h1));
        }
        canvas.drawBitmap(bitmap, matrix, paint);
        if (this.g1 != 0) {
            Paint paint2 = new Paint(paint);
            paint2.setMaskFilter(createEmbossFilter(this.g1));
            if (this.g1 > 0) {
                paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.OVERLAY));
                paint2.setAlpha(y6d.coerceIn((int) (this.g1 * 1.5f), 50, 200));
                canvas.drawBitmap(bitmap, matrix, paint2);
            } else {
                canvas.drawBitmap(bitmap, matrix, paint2);
            }
        }
        return bitmapCreateBitmap;
    }

    private final void applySharpnessEffect(Canvas canvas, Bitmap bitmap) {
        EmbossMaskFilter embossMaskFilterCreateEmbossFilter = createEmbossFilter(this.g1);
        if (this.g1 <= 0) {
            Paint paint = new Paint();
            paint.setMaskFilter(embossMaskFilterCreateEmbossFilter);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
        } else {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.i1);
            Paint paint2 = new Paint();
            paint2.setMaskFilter(embossMaskFilterCreateEmbossFilter);
            paint2.setAlpha(y6d.coerceIn((int) (this.g1 * 1.5f), 50, 200));
            paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.OVERLAY));
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint2);
        }
    }

    private final EmbossMaskFilter createEmbossFilter(int i) {
        float fAbs = Math.abs(i) / 100.0f;
        if (i > 0) {
            if (fAbs < 0.3f) {
                return new EmbossMaskFilter(new float[]{1.0f, 1.0f, 0.5f}, 0.3f, 4.0f, 1.5f);
            }
            return fAbs < 0.7f ? new EmbossMaskFilter(new float[]{1.0f, 1.0f, 1.0f}, 0.4f, 3.0f, 2.0f) : new EmbossMaskFilter(new float[]{1.0f, 1.0f, 1.0f}, 0.5f, 2.0f, 3.0f);
        }
        if (fAbs < 0.3f) {
            return new EmbossMaskFilter(new float[]{0.2f, 0.2f, 0.2f}, 0.6f, 5.0f, 0.8f);
        }
        return fAbs < 0.7f ? new EmbossMaskFilter(new float[]{0.1f, 0.1f, 0.1f}, 0.7f, 8.0f, 0.5f) : new EmbossMaskFilter(new float[]{0.05f, 0.05f, 0.05f}, 0.8f, 12.0f, 0.3f);
    }

    private final void drawWatermark(Canvas canvas) {
        RectF displayRect;
        Bitmap bitmap = this.o1;
        if (bitmap == null || (displayRect = getDisplayRect()) == null) {
            return;
        }
        float fWidth = displayRect.width();
        float fHeight = displayRect.height();
        if (fWidth <= 0.0f || fHeight <= 0.0f) {
            return;
        }
        float f = fWidth / this.p1;
        float f2 = f / this.q1;
        int iDip2Px = f9h.dip2Px(getContext(), this.r1);
        float f3 = displayRect.left + ((fWidth - f) / 2.0f);
        float f4 = (displayRect.bottom - iDip2Px) - f2;
        canvas.drawBitmap(bitmap, (Rect) null, new RectF(f3, f4, f + f3, f2 + f4), this.s1);
    }

    private final Bitmap drawableToBitmap(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
        t08.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private final void ensureTempBitmap(int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        Bitmap bitmap = this.k1;
        if (bitmap != null && this.l1 == i && this.m1 == i2) {
            return;
        }
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        this.k1 = bitmapCreateBitmap;
        this.l1 = i;
        this.m1 = i2;
        this.j1.setBitmap(bitmapCreateBitmap);
    }

    private final float getRatioValue(a aVar) {
        switch (b.a[aVar.ordinal()]) {
            case 1:
                return 1.0f;
            case 2:
                return 1.3333334f;
            case 3:
                return 0.75f;
            case 4:
            case 5:
                return 0.5625f;
            case 6:
            case 7:
                return 1.7777778f;
            case 8:
                return 0.6666667f;
            case 9:
                return 1.5f;
            default:
                return 0.0f;
        }
    }

    private final void updateColorMatrix() {
        this.h1.reset();
        int i = this.N;
        if (i != 0) {
            this.h1.setSaturation(y6d.coerceAtLeast((i / 100.0f) + 1.0f, 0.0f));
        }
        int i2 = this.M;
        if (i2 != 0) {
            float f = (i2 / 100.0f) + 1.0f;
            float f2 = (1 - f) * 0.5f * 255;
            this.h1.postConcat(new ColorMatrix(new float[]{f, 0.0f, 0.0f, 0.0f, f2, 0.0f, f, 0.0f, 0.0f, f2, 0.0f, 0.0f, f, 0.0f, f2, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
        }
        int i3 = this.L + this.Q;
        if (i3 != 0) {
            float f3 = (int) (i3 * 2.55f);
            this.h1.postConcat(new ColorMatrix(new float[]{1.0f, 0.0f, 0.0f, 0.0f, f3, 0.0f, 1.0f, 0.0f, 0.0f, f3, 0.0f, 0.0f, 1.0f, 0.0f, f3, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f}));
        }
    }

    @dza
    public final Matrix calculateCropMatrix(@dza RectF rectF, @dza RectF rectF2) {
        t08.checkNotNullParameter(rectF, "cropRect");
        t08.checkNotNullParameter(rectF2, "displayRect");
        Matrix matrix = new Matrix();
        float fWidth = rectF.width();
        float fHeight = rectF.height();
        float fWidth2 = rectF2.width() / fWidth;
        float fHeight2 = rectF2.height() / fHeight;
        float f = (-rectF.left) * fWidth2;
        float f2 = (-rectF.top) * fHeight2;
        matrix.postScale(fWidth2, fHeight2);
        matrix.postTranslate(f, f2);
        return matrix;
    }

    public final void cropToRatio(@dza a aVar) {
        t08.checkNotNullParameter(aVar, "ratioType");
        boolean z = (aVar == a.ORIGINAL || aVar == a.FREE) ? false : true;
        this.f = z;
        this.C = aVar;
        if (!z) {
            this.t1 = null;
        }
        applyBitmapTransforms();
    }

    public final int getBrightness() {
        return this.L;
    }

    public final int getContrast() {
        return this.M;
    }

    @k1b
    public final Bitmap getCurrentBitmap() {
        Bitmap bitmap;
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        if (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) {
            return null;
        }
        return bitmap;
    }

    @dza
    public final a getCurrentRatio() {
        return this.C;
    }

    public final float getCurrentRotation() {
        return this.d;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    /* JADX WARN: Code duplicated, block: B:35:0x0076  */
    /* JADX WARN: Code duplicated, block: B:56:0x007c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @k1b
    public final Bitmap getDealBitmap(@dza Uri uri, boolean z) {
        File file;
        InputStream inputStreamOpenInputStream;
        t08.checkNotNullParameter(uri, "sourceUri");
        if (z) {
            Bitmap currentBitmap = getCurrentBitmap();
            if (currentBitmap == null) {
                return null;
            }
            return applyMirrorAndRotationToBitmap(currentBitmap);
        }
        String scheme = uri.getScheme();
        if (scheme == null) {
            file = new File(uri.toString());
            if (file.exists()) {
                inputStreamOpenInputStream = new FileInputStream(file);
            } else {
                try {
                    inputStreamOpenInputStream = getContext().getContentResolver().openInputStream(uri);
                } catch (Exception unused) {
                    return null;
                }
            }
        } else {
            int iHashCode = scheme.hashCode();
            if (iHashCode != 3143036) {
                if (iHashCode == 951530617 && scheme.equals("content")) {
                    try {
                        inputStreamOpenInputStream = getContext().getContentResolver().openInputStream(uri);
                    } catch (Exception unused2) {
                        return null;
                    }
                } else {
                    file = new File(uri.toString());
                    if (file.exists()) {
                        inputStreamOpenInputStream = new FileInputStream(file);
                    } else {
                        inputStreamOpenInputStream = getContext().getContentResolver().openInputStream(uri);
                    }
                }
            } else if (scheme.equals("file")) {
                String path = uri.getPath();
                if (path == null) {
                    return null;
                }
                File file2 = new File(path);
                if (!file2.exists() || !file2.canRead()) {
                    return null;
                }
                inputStreamOpenInputStream = new FileInputStream(file2);
            } else {
                file = new File(uri.toString());
                if (file.exists()) {
                    inputStreamOpenInputStream = new FileInputStream(file);
                } else {
                    inputStreamOpenInputStream = getContext().getContentResolver().openInputStream(uri);
                }
            }
        }
        if (inputStreamOpenInputStream == null) {
            return null;
        }
        try {
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream);
            Bitmap bitmapApplyMirrorAndRotationToBitmap = bitmapDecodeStream != null ? applyMirrorAndRotationToBitmap(bitmapDecodeStream) : null;
            g32.closeFinally(inputStreamOpenInputStream, null);
            return bitmapApplyMirrorAndRotationToBitmap;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(inputStreamOpenInputStream, th);
                throw th2;
            }
        }
    }

    public final int getExposure() {
        return this.Q;
    }

    @dza
    public final Matrix getMFreeRatioMatrix() {
        return this.F;
    }

    public final int getSaturation() {
        return this.N;
    }

    public final int getSharpness() {
        return this.g1;
    }

    public final boolean isAnyEffectsTransform() {
        return (this.L == 0 && this.M == 0 && this.N == 0 && this.Q == 0 && this.g1 == 0) ? false : true;
    }

    public final boolean isMirrored() {
        return this.e;
    }

    public final boolean isRatio() {
        return this.f;
    }

    public final boolean isRotationMirrorRatio() {
        return this.d != 0.0f || this.e || this.f || this.t1 != null;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Bitmap bitmap = this.k1;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.k1 = null;
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(@dza Canvas canvas) {
        t08.checkNotNullParameter(canvas, "canvas");
        if (getDrawable() == null) {
            super.onDraw(canvas);
            return;
        }
        if (this.L == 0 && this.M == 0 && this.N == 0 && this.Q == 0 && this.g1 == 0) {
            super.onDraw(canvas);
        } else {
            ensureTempBitmap(canvas.getWidth(), canvas.getHeight());
            Bitmap bitmap = this.k1;
            if (bitmap != null) {
                bitmap.eraseColor(0);
                this.j1.setBitmap(bitmap);
                super.onDraw(this.j1);
                applyEffects(canvas, bitmap);
            } else {
                super.onDraw(canvas);
            }
        }
        if (!this.n1 || this.o1 == null) {
            return;
        }
        drawWatermark(canvas);
    }

    public final void resetAllTransform() {
        resetRotationMirrorRatio();
        resetEffects();
    }

    public final void resetEffects() {
        if (isAnyEffectsTransform()) {
            this.L = 0;
            this.M = 0;
            this.N = 0;
            this.Q = 0;
            this.g1 = 0;
            invalidate();
        }
    }

    public final void resetRotationMirrorRatio() {
        this.d = 0.0f;
        this.e = false;
        this.f = false;
        this.C = a.ORIGINAL;
        this.F = new Matrix();
        applyBitmapTransforms();
    }

    @dza
    public final Bitmap rotateBitmap(@dza Bitmap bitmap, float f) {
        t08.checkNotNullParameter(bitmap, "bitmap");
        if (f % 360 == 0.0f) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        matrix.postRotate(f);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
        t08.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    public final void setAdvanceDisplayMatrix(@dza Matrix matrix) {
        t08.checkNotNullParameter(matrix, "finalRectangle");
        this.F = matrix;
        this.f = true;
        applyBitmapTransforms();
    }

    public final void setAdvancedMirror(boolean z) {
        this.e = z;
        applyBitmapTransforms();
    }

    public final void setAdvancedRotation(float f) {
        this.d = f % 360;
        applyBitmapTransforms();
    }

    public final void setAllEffects(int i, int i2, int i3, int i4, int i5) {
        this.L = i;
        this.M = i2;
        this.N = i3;
        this.Q = i4;
        this.g1 = i5;
        invalidate();
    }

    public final void setBrightness(int i) {
        this.L = i;
    }

    public final void setBrightnessValue(int i) {
        this.L = i;
        invalidate();
    }

    public final void setContrast(int i) {
        this.M = i;
    }

    public final void setContrastValue(int i) {
        this.M = i;
        invalidate();
    }

    public final void setCurrentRatio(@dza a aVar) {
        t08.checkNotNullParameter(aVar, "<set-?>");
        this.C = aVar;
    }

    public final void setCurrentRotation(float f) {
        this.d = f;
    }

    public final void setExposure(int i) {
        this.Q = i;
    }

    public final void setExposureValue(int i) {
        this.Q = i;
        invalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageBitmap(@k1b Bitmap bitmap) {
        this.c = bitmap;
        super.setImageBitmap(bitmap);
    }

    @Override // com.github.chrisbanes.photoview.PhotoView, androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(@k1b Drawable drawable) {
        this.c = drawableToBitmap(drawable);
        super.setImageDrawable(drawable);
    }

    @Override // com.github.chrisbanes.photoview.PhotoView, androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i) {
        this.c = drawableToBitmap(getContext().getDrawable(i));
        super.setImageResource(i);
    }

    @Override // com.github.chrisbanes.photoview.PhotoView, androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageURI(@k1b Uri uri) {
        super.setImageURI(uri);
    }

    public final void setMFreeRatioMatrix(@dza Matrix matrix) {
        t08.checkNotNullParameter(matrix, "<set-?>");
        this.F = matrix;
    }

    public final void setMirrored(boolean z) {
        this.e = z;
    }

    public final void setRatio(boolean z) {
        this.f = z;
    }

    public final void setRatioFreeBitmap(@dza Bitmap bitmap) {
        t08.checkNotNullParameter(bitmap, "bitmap");
        this.t1 = bitmap;
        applyBitmapTransforms();
    }

    public final void setSaturation(int i) {
        this.N = i;
    }

    public final void setSaturationValue(int i) {
        this.N = i;
        invalidate();
    }

    public final void setSharpness(int i) {
        this.g1 = i;
    }

    public final void setSharpnessValue(int i) {
        this.g1 = i;
        invalidate();
    }

    public final void setWatermarkBitmap(@k1b Bitmap bitmap) {
        this.o1 = bitmap;
        invalidate();
    }

    public final void setWatermarkResource(int i) {
        try {
            this.o1 = BitmapFactory.decodeResource(getResources(), i);
            invalidate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void setWatermarkVisible(boolean z) {
        if (kxd.getInstance().getBoolean(iv6.q, false)) {
            this.n1 = z;
            invalidate();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public AdvancedPhotoView(@dza Context context, @k1b AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        t08.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ AdvancedPhotoView(Context context, AttributeSet attributeSet, int i, int i2, oo3 oo3Var) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @gb8
    public AdvancedPhotoView(@dza Context context, @k1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        t08.checkNotNullParameter(context, "context");
        this.C = a.ORIGINAL;
        this.F = new Matrix();
        this.h1 = new ColorMatrix();
        Paint paint = new Paint();
        paint.setFilterBitmap(true);
        paint.setDither(true);
        this.i1 = paint;
        this.j1 = new Canvas();
        this.p1 = 6.85f;
        this.q1 = 3.44f;
        this.r1 = 4;
        this.s1 = new Paint(3);
        setOnMatrixChangeListener(new vmb() { // from class: ci
            @Override // defpackage.vmb
            public final void onMatrixChanged(RectF rectF) {
                this.a.H;
            }
        });
    }
}
