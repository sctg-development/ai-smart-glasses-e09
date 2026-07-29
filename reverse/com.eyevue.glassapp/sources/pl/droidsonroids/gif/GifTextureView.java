package pl.droidsonroids.gif;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Surface;
import android.view.TextureView;
import android.widget.ImageView;
import defpackage.it5;
import defpackage.kya;
import defpackage.l1b;
import defpackage.svg;
import defpackage.yp2;
import java.io.IOException;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes7.dex */
public class GifTextureView extends TextureView {
    public static final ImageView.ScaleType[] m = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    public ImageView.ScaleType a;
    public final Matrix b;
    public f c;
    public c d;
    public float e;
    public e.b f;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ImageView.ScaleType.values().length];
            a = iArr;
            try {
                iArr[ImageView.ScaleType.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ImageView.ScaleType.CENTER_CROP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ImageView.ScaleType.CENTER_INSIDE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ImageView.ScaleType.FIT_CENTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ImageView.ScaleType.FIT_END.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ImageView.ScaleType.FIT_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[ImageView.ScaleType.FIT_XY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[ImageView.ScaleType.MATRIX.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public interface b {
        void onDrawPlaceholder(Canvas canvas);
    }

    public static class c extends Thread implements TextureView.SurfaceTextureListener {
        public final yp2 a;
        public GifInfoHandle b;
        public IOException c;
        public long[] d;
        public final WeakReference<GifTextureView> e;

        public class a implements Runnable {
            public final /* synthetic */ GifTextureView a;

            public a(GifTextureView gifTextureView) {
                this.a = gifTextureView;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.updateTextureViewSize(c.this.b);
            }
        }

        public c(GifTextureView gifTextureView) {
            super("GifRenderThread");
            this.a = new yp2();
            this.b = new GifInfoHandle();
            this.e = new WeakReference<>(gifTextureView);
        }

        public void c(@kya GifTextureView gifTextureView, @l1b b bVar) {
            this.a.b();
            gifTextureView.setSuperSurfaceTextureListener(bVar != null ? new g(bVar) : null);
            this.b.x();
            interrupt();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(@kya SurfaceTexture surfaceTexture, int i, int i2) {
            GifTextureView gifTextureView = this.e.get();
            if (gifTextureView != null) {
                gifTextureView.updateTextureViewSize(this.b);
            }
            this.a.c();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(@kya SurfaceTexture surfaceTexture) {
            this.a.b();
            this.b.x();
            interrupt();
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(@kya SurfaceTexture surfaceTexture, int i, int i2) {
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(@kya SurfaceTexture surfaceTexture) {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                GifTextureView gifTextureView = this.e.get();
                if (gifTextureView == null) {
                    return;
                }
                GifInfoHandle gifInfoHandleC = gifTextureView.c.c();
                this.b = gifInfoHandleC;
                gifInfoHandleC.I((char) 1, gifTextureView.isOpaque());
                if (gifTextureView.f.b >= 0) {
                    this.b.H(gifTextureView.f.b);
                }
                GifTextureView gifTextureView2 = this.e.get();
                if (gifTextureView2 == null) {
                    this.b.y();
                    return;
                }
                gifTextureView2.setSuperSurfaceTextureListener(this);
                boolean zIsAvailable = gifTextureView2.isAvailable();
                this.a.d(zIsAvailable);
                if (zIsAvailable) {
                    gifTextureView2.post(new a(gifTextureView2));
                }
                this.b.J(gifTextureView2.e);
                while (!isInterrupted()) {
                    try {
                        this.a.a();
                        GifTextureView gifTextureView3 = this.e.get();
                        if (gifTextureView3 == null) {
                            break;
                        }
                        SurfaceTexture surfaceTexture = gifTextureView3.getSurfaceTexture();
                        if (surfaceTexture != null) {
                            Surface surface = new Surface(surfaceTexture);
                            try {
                                this.b.a(surface, this.d);
                                surface.release();
                            } catch (Throwable th) {
                                surface.release();
                                throw th;
                            }
                        }
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
                this.b.y();
                this.b = new GifInfoHandle();
            } catch (IOException e) {
                this.c = e;
            }
        }
    }

    public GifTextureView(Context context) {
        super(context);
        this.a = ImageView.ScaleType.FIT_CENTER;
        this.b = new Matrix();
        this.e = 1.0f;
        init(null, 0, 0);
    }

    private void clearSurface() {
        SurfaceTexture surfaceTexture = getSurfaceTexture();
        if (surfaceTexture != null) {
            Surface surface = new Surface(surfaceTexture);
            try {
                surface.unlockCanvasAndPost(surface.lockCanvas(null));
            } finally {
                surface.release();
            }
        }
    }

    private static f findSource(TypedArray typedArray) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(R.styleable.GifTextureView_gifSource, typedValue)) {
            return null;
        }
        if (typedValue.resourceId != 0) {
            String resourceTypeName = typedArray.getResources().getResourceTypeName(typedValue.resourceId);
            if (e.b.contains(resourceTypeName)) {
                return new f.i(typedArray.getResources(), typedValue.resourceId);
            }
            if (!svg.b.e.equals(resourceTypeName)) {
                throw new IllegalArgumentException("Expected string, drawable, mipmap or raw resource type. '" + resourceTypeName + "' is not supported");
            }
        }
        return new f.c(typedArray.getResources().getAssets(), typedValue.string.toString());
    }

    private void init(AttributeSet attributeSet, int i, int i2) {
        if (attributeSet != null) {
            int attributeIntValue = attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "scaleType", -1);
            if (attributeIntValue >= 0) {
                ImageView.ScaleType[] scaleTypeArr = m;
                if (attributeIntValue < scaleTypeArr.length) {
                    this.a = scaleTypeArr[attributeIntValue];
                }
            }
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R.styleable.GifTextureView, i, i2);
            this.c = findSource(typedArrayObtainStyledAttributes);
            super.setOpaque(typedArrayObtainStyledAttributes.getBoolean(R.styleable.GifTextureView_isOpaque, false));
            typedArrayObtainStyledAttributes.recycle();
            this.f = new e.b(this, attributeSet, i, i2);
        } else {
            super.setOpaque(false);
            this.f = new e.b();
        }
        if (isInEditMode()) {
            return;
        }
        c cVar = new c(this);
        this.d = cVar;
        if (this.c != null) {
            cVar.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSuperSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        super.setSurfaceTextureListener(surfaceTextureListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTextureViewSize(GifInfoHandle gifInfoHandle) {
        Matrix matrix = new Matrix();
        float width = getWidth();
        float height = getHeight();
        float fP = gifInfoHandle.p() / width;
        float fI = gifInfoHandle.i() / height;
        RectF rectF = new RectF(0.0f, 0.0f, gifInfoHandle.p(), gifInfoHandle.i());
        RectF rectF2 = new RectF(0.0f, 0.0f, width, height);
        switch (a.a[this.a.ordinal()]) {
            case 1:
                matrix.setScale(fP, fI, width / 2.0f, height / 2.0f);
                break;
            case 2:
                float fMin = 1.0f / Math.min(fP, fI);
                matrix.setScale(fP * fMin, fMin * fI, width / 2.0f, height / 2.0f);
                break;
            case 3:
                float fMin2 = (((float) gifInfoHandle.p()) > width || ((float) gifInfoHandle.i()) > height) ? Math.min(1.0f / fP, 1.0f / fI) : 1.0f;
                matrix.setScale(fP * fMin2, fMin2 * fI, width / 2.0f, height / 2.0f);
                break;
            case 4:
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.CENTER);
                matrix.preScale(fP, fI);
                break;
            case 5:
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.END);
                matrix.preScale(fP, fI);
                break;
            case 6:
                matrix.setRectToRect(rectF, rectF2, Matrix.ScaleToFit.START);
                matrix.preScale(fP, fI);
                break;
            case 7:
                return;
            case 8:
                matrix.set(this.b);
                matrix.preScale(fP, fI);
                break;
        }
        super.setTransform(matrix);
    }

    @l1b
    public IOException getIOException() {
        return this.d.c != null ? this.d.c : GifIOException.a(this.d.b.l());
    }

    public ImageView.ScaleType getScaleType() {
        return this.a;
    }

    @Override // android.view.TextureView
    public TextureView.SurfaceTextureListener getSurfaceTextureListener() {
        return null;
    }

    @Override // android.view.TextureView
    @kya
    public Matrix getTransform(Matrix matrix) {
        if (matrix == null) {
            matrix = new Matrix();
        }
        matrix.set(this.b);
        return matrix;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        this.d.c(this, null);
        super.onDetachedFromWindow();
        SurfaceTexture surfaceTexture = getSurfaceTexture();
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof GifViewSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        GifViewSavedState gifViewSavedState = (GifViewSavedState) parcelable;
        super.onRestoreInstanceState(gifViewSavedState.getSuperState());
        this.d.d = gifViewSavedState.a[0];
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        c cVar = this.d;
        cVar.d = cVar.b.n();
        return new GifViewSavedState(super.onSaveInstanceState(), this.f.a ? this.d.d : null);
    }

    public void setFreezesAnimation(boolean z) {
        this.f.a = z;
    }

    public void setImageMatrix(Matrix matrix) {
        setTransform(matrix);
    }

    public synchronized void setInputSource(@l1b f fVar) {
        setInputSource(fVar, null);
    }

    @Override // android.view.TextureView
    public void setOpaque(boolean z) {
        if (z != isOpaque()) {
            super.setOpaque(z);
            setInputSource(this.c);
        }
    }

    public void setScaleType(@kya ImageView.ScaleType scaleType) {
        this.a = scaleType;
        updateTextureViewSize(this.d.b);
    }

    public void setSpeed(@it5(from = 0.0d, fromInclusive = false) float f) {
        this.e = f;
        this.d.b.J(f);
    }

    @Override // android.view.TextureView
    public void setSurfaceTexture(@kya SurfaceTexture surfaceTexture) {
        throw new UnsupportedOperationException("Changing SurfaceTexture is not supported");
    }

    @Override // android.view.TextureView
    public void setSurfaceTextureListener(TextureView.SurfaceTextureListener surfaceTextureListener) {
        throw new UnsupportedOperationException("Changing SurfaceTextureListener is not supported");
    }

    @Override // android.view.TextureView
    public void setTransform(Matrix matrix) {
        this.b.set(matrix);
        updateTextureViewSize(this.d.b);
    }

    public synchronized void setInputSource(@l1b f fVar, @l1b b bVar) {
        this.d.c(this, bVar);
        try {
            this.d.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        this.c = fVar;
        c cVar = new c(this);
        this.d = cVar;
        if (fVar != null) {
            cVar.start();
        } else {
            clearSurface();
        }
    }

    public GifTextureView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = ImageView.ScaleType.FIT_CENTER;
        this.b = new Matrix();
        this.e = 1.0f;
        init(attributeSet, 0, 0);
    }

    public GifTextureView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.a = ImageView.ScaleType.FIT_CENTER;
        this.b = new Matrix();
        this.e = 1.0f;
        init(attributeSet, i, 0);
    }

    public GifTextureView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.a = ImageView.ScaleType.FIT_CENTER;
        this.b = new Matrix();
        this.e = 1.0f;
        init(attributeSet, i, i2);
    }
}
