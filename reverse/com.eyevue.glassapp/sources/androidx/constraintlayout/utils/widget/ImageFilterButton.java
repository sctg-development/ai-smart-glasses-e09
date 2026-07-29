package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.R;
import defpackage.r20;
import defpackage.smd;

/* JADX INFO: loaded from: classes.dex */
public class ImageFilterButton extends AppCompatImageButton {
    public Path C;
    public ViewOutlineProvider F;
    public RectF H;
    public Drawable[] L;
    public LayerDrawable M;
    public boolean N;
    public Drawable Q;
    public ImageFilterView.c d;
    public float e;
    public float f;
    public Drawable g1;
    public float h1;
    public float i1;
    public float j1;
    public float k1;
    public float m;

    public class a extends ViewOutlineProvider {
        public a() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            int width = ImageFilterButton.this.getWidth();
            int height = ImageFilterButton.this.getHeight();
            outline.setRoundRect(0, 0, width, height, (Math.min(width, height) * ImageFilterButton.this.f) / 2.0f);
        }
    }

    public class b extends ViewOutlineProvider {
        public b() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            outline.setRoundRect(0, 0, ImageFilterButton.this.getWidth(), ImageFilterButton.this.getHeight(), ImageFilterButton.this.m);
        }
    }

    public ImageFilterButton(Context context) {
        super(context);
        this.d = new ImageFilterView.c();
        this.e = 0.0f;
        this.f = 0.0f;
        this.m = Float.NaN;
        this.L = new Drawable[2];
        this.N = true;
        this.Q = null;
        this.g1 = null;
        this.h1 = Float.NaN;
        this.i1 = Float.NaN;
        this.j1 = Float.NaN;
        this.k1 = Float.NaN;
        init(context, null);
    }

    private void init(Context context, AttributeSet attrs) {
        setPadding(0, 0, 0, 0);
        if (attrs != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.ImageFilterView);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            this.Q = typedArrayObtainStyledAttributes.getDrawable(R.styleable.ImageFilterView_altSrc);
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ImageFilterView_crossfade) {
                    this.e = typedArrayObtainStyledAttributes.getFloat(index, 0.0f);
                } else if (index == R.styleable.ImageFilterView_warmth) {
                    setWarmth(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R.styleable.ImageFilterView_saturation) {
                    setSaturation(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R.styleable.ImageFilterView_contrast) {
                    setContrast(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R.styleable.ImageFilterView_round) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, 0.0f));
                } else if (index == R.styleable.ImageFilterView_roundPercent) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, 0.0f));
                } else if (index == R.styleable.ImageFilterView_overlay) {
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.N));
                } else if (index == R.styleable.ImageFilterView_imagePanX) {
                    setImagePanX(typedArrayObtainStyledAttributes.getFloat(index, this.h1));
                } else if (index == R.styleable.ImageFilterView_imagePanY) {
                    setImagePanY(typedArrayObtainStyledAttributes.getFloat(index, this.i1));
                } else if (index == R.styleable.ImageFilterView_imageRotate) {
                    setImageRotate(typedArrayObtainStyledAttributes.getFloat(index, this.k1));
                } else if (index == R.styleable.ImageFilterView_imageZoom) {
                    setImageZoom(typedArrayObtainStyledAttributes.getFloat(index, this.j1));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.g1 = drawable;
            if (this.Q == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.g1 = drawable2;
                if (drawable2 != null) {
                    Drawable[] drawableArr = this.L;
                    Drawable drawableMutate = drawable2.mutate();
                    this.g1 = drawableMutate;
                    drawableArr[0] = drawableMutate;
                    return;
                }
                return;
            }
            Drawable[] drawableArr2 = this.L;
            Drawable drawableMutate2 = getDrawable().mutate();
            this.g1 = drawableMutate2;
            drawableArr2[0] = drawableMutate2;
            this.L[1] = this.Q.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(this.L);
            this.M = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.e * 255.0f));
            if (!this.N) {
                this.M.getDrawable(0).setAlpha((int) ((1.0f - this.e) * 255.0f));
            }
            super.setImageDrawable(this.M);
        }
    }

    private void setMatrix() {
        if (Float.isNaN(this.h1) && Float.isNaN(this.i1) && Float.isNaN(this.j1) && Float.isNaN(this.k1)) {
            return;
        }
        float f = Float.isNaN(this.h1) ? 0.0f : this.h1;
        float f2 = Float.isNaN(this.i1) ? 0.0f : this.i1;
        float f3 = Float.isNaN(this.j1) ? 1.0f : this.j1;
        float f4 = Float.isNaN(this.k1) ? 0.0f : this.k1;
        Matrix matrix = new Matrix();
        matrix.reset();
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float width = getWidth();
        float height = getHeight();
        float f5 = f3 * (intrinsicWidth * height < intrinsicHeight * width ? width / intrinsicWidth : height / intrinsicHeight);
        matrix.postScale(f5, f5);
        float f6 = intrinsicWidth * f5;
        float f7 = f5 * intrinsicHeight;
        matrix.postTranslate((((f * (width - f6)) + width) - f6) * 0.5f, (((f2 * (height - f7)) + height) - f7) * 0.5f);
        matrix.postRotate(f4, width / 2.0f, height / 2.0f);
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    private void setOverlay(boolean overlay) {
        this.N = overlay;
    }

    private void updateViewMatrix() {
        if (Float.isNaN(this.h1) && Float.isNaN(this.i1) && Float.isNaN(this.j1) && Float.isNaN(this.k1)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            setMatrix();
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public float getContrast() {
        return this.d.f;
    }

    public float getCrossfade() {
        return this.e;
    }

    public float getImagePanX() {
        return this.h1;
    }

    public float getImagePanY() {
        return this.i1;
    }

    public float getImageRotate() {
        return this.k1;
    }

    public float getImageZoom() {
        return this.j1;
    }

    public float getRound() {
        return this.m;
    }

    public float getRoundPercent() {
        return this.f;
    }

    public float getSaturation() {
        return this.d.e;
    }

    public float getWarmth() {
        return this.d.g;
    }

    @Override // android.view.View
    public void layout(int l, int t, int r, int b2) {
        super.layout(l, t, r, b2);
        setMatrix();
    }

    public void setAltImageResource(int resId) {
        Drawable drawableMutate = r20.getDrawable(getContext(), resId).mutate();
        this.Q = drawableMutate;
        Drawable[] drawableArr = this.L;
        drawableArr[0] = this.g1;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(this.L);
        this.M = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.e);
    }

    public void setBrightness(float brightness) {
        ImageFilterView.c cVar = this.d;
        cVar.d = brightness;
        cVar.a(this);
    }

    public void setContrast(float contrast) {
        ImageFilterView.c cVar = this.d;
        cVar.f = contrast;
        cVar.a(this);
    }

    public void setCrossfade(float crossfade) {
        this.e = crossfade;
        if (this.L != null) {
            if (!this.N) {
                this.M.getDrawable(0).setAlpha((int) ((1.0f - this.e) * 255.0f));
            }
            this.M.getDrawable(1).setAlpha((int) (this.e * 255.0f));
            super.setImageDrawable(this.M);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.Q == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.g1 = drawableMutate;
        Drawable[] drawableArr = this.L;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.Q;
        LayerDrawable layerDrawable = new LayerDrawable(this.L);
        this.M = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.e);
    }

    public void setImagePanX(float pan) {
        this.h1 = pan;
        updateViewMatrix();
    }

    public void setImagePanY(float pan) {
        this.i1 = pan;
        updateViewMatrix();
    }

    @Override // androidx.appcompat.widget.AppCompatImageButton, android.widget.ImageView
    public void setImageResource(int resId) {
        if (this.Q == null) {
            super.setImageResource(resId);
            return;
        }
        Drawable drawableMutate = r20.getDrawable(getContext(), resId).mutate();
        this.g1 = drawableMutate;
        Drawable[] drawableArr = this.L;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.Q;
        LayerDrawable layerDrawable = new LayerDrawable(this.L);
        this.M = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.e);
    }

    public void setImageRotate(float rotation) {
        this.k1 = rotation;
        updateViewMatrix();
    }

    public void setImageZoom(float zoom) {
        this.j1 = zoom;
        updateViewMatrix();
    }

    @smd(21)
    public void setRound(float round) {
        if (Float.isNaN(round)) {
            this.m = round;
            float f = this.f;
            this.f = -1.0f;
            setRoundPercent(f);
            return;
        }
        boolean z = this.m != round;
        this.m = round;
        if (round != 0.0f) {
            if (this.C == null) {
                this.C = new Path();
            }
            if (this.H == null) {
                this.H = new RectF();
            }
            if (this.F == null) {
                b bVar = new b();
                this.F = bVar;
                setOutlineProvider(bVar);
            }
            setClipToOutline(true);
            this.H.set(0.0f, 0.0f, getWidth(), getHeight());
            this.C.reset();
            Path path = this.C;
            RectF rectF = this.H;
            float f2 = this.m;
            path.addRoundRect(rectF, f2, f2, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    @smd(21)
    public void setRoundPercent(float round) {
        boolean z = this.f != round;
        this.f = round;
        if (round != 0.0f) {
            if (this.C == null) {
                this.C = new Path();
            }
            if (this.H == null) {
                this.H = new RectF();
            }
            if (this.F == null) {
                a aVar = new a();
                this.F = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f) / 2.0f;
            this.H.set(0.0f, 0.0f, width, height);
            this.C.reset();
            this.C.addRoundRect(this.H, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z) {
            invalidateOutline();
        }
    }

    public void setSaturation(float saturation) {
        ImageFilterView.c cVar = this.d;
        cVar.e = saturation;
        cVar.a(this);
    }

    public void setWarmth(float warmth) {
        ImageFilterView.c cVar = this.d;
        cVar.g = warmth;
        cVar.a(this);
    }

    public ImageFilterButton(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.d = new ImageFilterView.c();
        this.e = 0.0f;
        this.f = 0.0f;
        this.m = Float.NaN;
        this.L = new Drawable[2];
        this.N = true;
        this.Q = null;
        this.g1 = null;
        this.h1 = Float.NaN;
        this.i1 = Float.NaN;
        this.j1 = Float.NaN;
        this.k1 = Float.NaN;
        init(context, attrs);
    }

    public ImageFilterButton(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.d = new ImageFilterView.c();
        this.e = 0.0f;
        this.f = 0.0f;
        this.m = Float.NaN;
        this.L = new Drawable[2];
        this.N = true;
        this.Q = null;
        this.g1 = null;
        this.h1 = Float.NaN;
        this.i1 = Float.NaN;
        this.j1 = Float.NaN;
        this.k1 = Float.NaN;
        init(context, attrs);
    }
}
