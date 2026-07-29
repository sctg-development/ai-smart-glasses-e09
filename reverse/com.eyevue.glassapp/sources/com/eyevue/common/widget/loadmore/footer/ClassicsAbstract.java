package com.eyevue.common.widget.loadmore.footer;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.eyevue.common.widget.loadmore.footer.ClassicsAbstract;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import defpackage.ba2;
import defpackage.eed;
import defpackage.fed;
import defpackage.gx2;
import defpackage.kya;
import defpackage.m92;
import defpackage.obf;
import defpackage.p5f;
import defpackage.rvb;
import defpackage.ui4;
import defpackage.zdd;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ClassicsAbstract<T extends ClassicsAbstract<?>> extends SimpleComponent implements zdd {
    public rvb C;
    public rvb F;
    public boolean H;
    public boolean L;
    public int M;
    public int N;
    public int Q;
    public TextView d;
    public ImageView e;
    public ImageView f;
    public int g1;
    public int h1;
    public eed m;

    public ClassicsAbstract(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.N = 500;
        this.Q = 20;
        this.g1 = 20;
        this.h1 = 0;
        this.b = obf.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public T a() {
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageView imageView = this.e;
        ImageView imageView2 = this.f;
        imageView.animate().cancel();
        imageView2.animate().cancel();
        Object drawable = this.f.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.zdd
    public int onFinish(@kya fed refreshLayout, boolean success) {
        ImageView imageView = this.f;
        Object drawable = imageView.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        } else {
            imageView.animate().rotation(0.0f).setDuration(0L);
        }
        imageView.setVisibility(8);
        return this.N;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.zdd
    public void onInitialized(@kya eed kernel, int height, int maxDragHeight) {
        this.m = kernel;
        kernel.requestDrawBackgroundFor(this, this.M);
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (this.h1 == 0) {
            this.Q = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            this.g1 = paddingBottom;
            if (this.Q == 0 || paddingBottom == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int iDp2px = this.Q;
                if (iDp2px == 0) {
                    iDp2px = p5f.dp2px(20.0f);
                }
                this.Q = iDp2px;
                int iDp2px2 = this.g1;
                if (iDp2px2 == 0) {
                    iDp2px2 = p5f.dp2px(20.0f);
                }
                this.g1 = iDp2px2;
                setPadding(paddingLeft, this.Q, paddingRight, iDp2px2);
            }
            setClipToPadding(false);
        }
        if (View.MeasureSpec.getMode(heightMeasureSpec) == 1073741824) {
            int size = View.MeasureSpec.getSize(heightMeasureSpec);
            int i = this.h1;
            if (size < i) {
                int i2 = (size - i) / 2;
                setPadding(getPaddingLeft(), i2, getPaddingRight(), i2);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.Q, getPaddingRight(), this.g1);
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (this.h1 == 0) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                int measuredHeight = getChildAt(i3).getMeasuredHeight();
                if (this.h1 < measuredHeight) {
                    this.h1 = measuredHeight;
                }
            }
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.zdd
    public void onReleased(@kya fed refreshLayout, int height, int maxDragHeight) {
        onStartAnimator(refreshLayout, height, maxDragHeight);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.zdd
    public void onStartAnimator(@kya fed refreshLayout, int height, int maxDragHeight) {
        ImageView imageView = this.f;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Object drawable = this.f.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000L);
            }
        }
    }

    public T setAccentColor(@m92 int i) {
        this.H = true;
        this.d.setTextColor(i);
        rvb rvbVar = this.C;
        if (rvbVar != null) {
            rvbVar.setColor(i);
            this.e.invalidateDrawable(this.C);
        }
        rvb rvbVar2 = this.F;
        if (rvbVar2 != null) {
            rvbVar2.setColor(i);
            this.f.invalidateDrawable(this.F);
        }
        return (T) a();
    }

    public T setAccentColorId(@ba2 int i) {
        setAccentColor(gx2.getColor(getContext(), i));
        return (T) a();
    }

    public T setArrowBitmap(Bitmap bitmap) {
        this.C = null;
        this.e.setImageBitmap(bitmap);
        return (T) a();
    }

    public T setArrowDrawable(Drawable drawable) {
        this.C = null;
        this.e.setImageDrawable(drawable);
        return (T) a();
    }

    public T setArrowResource(@ui4 int i) {
        this.C = null;
        this.e.setImageResource(i);
        return (T) a();
    }

    public T setDrawableArrowSize(float f) {
        ImageView imageView = this.e;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int iDp2px = p5f.dp2px(f);
        layoutParams.width = iDp2px;
        layoutParams.height = iDp2px;
        imageView.setLayoutParams(layoutParams);
        return (T) a();
    }

    public T setDrawableArrowSizePx(int i) {
        ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        this.e.setLayoutParams(layoutParams);
        return (T) a();
    }

    public T setDrawableMarginRight(float f) {
        ImageView imageView = this.e;
        ImageView imageView2 = this.f;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) imageView2.getLayoutParams();
        int iDp2px = p5f.dp2px(f);
        marginLayoutParams2.rightMargin = iDp2px;
        marginLayoutParams.rightMargin = iDp2px;
        imageView.setLayoutParams(marginLayoutParams);
        imageView2.setLayoutParams(marginLayoutParams2);
        return (T) a();
    }

    public T setDrawableMarginRightPx(int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f.getLayoutParams();
        marginLayoutParams2.rightMargin = i;
        marginLayoutParams.rightMargin = i;
        this.e.setLayoutParams(marginLayoutParams);
        this.f.setLayoutParams(marginLayoutParams2);
        return (T) a();
    }

    public T setDrawableProgressSize(float f) {
        ImageView imageView = this.f;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        int iDp2px = p5f.dp2px(f);
        layoutParams.width = iDp2px;
        layoutParams.height = iDp2px;
        imageView.setLayoutParams(layoutParams);
        return (T) a();
    }

    public T setDrawableProgressSizePx(int i) {
        ViewGroup.LayoutParams layoutParams = this.f.getLayoutParams();
        layoutParams.width = i;
        layoutParams.height = i;
        this.f.setLayoutParams(layoutParams);
        return (T) a();
    }

    public T setDrawableSize(float f) {
        ImageView imageView = this.e;
        ImageView imageView2 = this.f;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
        int iDp2px = p5f.dp2px(f);
        layoutParams2.width = iDp2px;
        layoutParams.width = iDp2px;
        int iDp2px2 = p5f.dp2px(f);
        layoutParams2.height = iDp2px2;
        layoutParams.height = iDp2px2;
        imageView.setLayoutParams(layoutParams);
        imageView2.setLayoutParams(layoutParams2);
        return (T) a();
    }

    public T setDrawableSizePx(int i) {
        ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
        ViewGroup.LayoutParams layoutParams2 = this.f.getLayoutParams();
        layoutParams2.width = i;
        layoutParams.width = i;
        layoutParams2.height = i;
        layoutParams.height = i;
        this.e.setLayoutParams(layoutParams);
        this.f.setLayoutParams(layoutParams2);
        return (T) a();
    }

    public T setFinishDuration(int i) {
        this.N = i;
        return (T) a();
    }

    public T setPrimaryColor(@m92 int i) {
        this.L = true;
        this.M = i;
        eed eedVar = this.m;
        if (eedVar != null) {
            eedVar.requestDrawBackgroundFor(this, i);
        }
        return (T) a();
    }

    public T setPrimaryColorId(@ba2 int i) {
        setPrimaryColor(gx2.getColor(getContext(), i));
        return (T) a();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, defpackage.zdd
    public void setPrimaryColors(@m92 int... colors) {
        if (colors.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && !this.L) {
                setPrimaryColor(colors[0]);
                this.L = false;
            }
            if (this.H) {
                return;
            }
            if (colors.length > 1) {
                setAccentColor(colors[1]);
            }
            this.H = false;
        }
    }

    public T setProgressBitmap(Bitmap bitmap) {
        this.F = null;
        this.f.setImageBitmap(bitmap);
        return (T) a();
    }

    public T setProgressDrawable(Drawable drawable) {
        this.F = null;
        this.f.setImageDrawable(drawable);
        return (T) a();
    }

    public T setProgressResource(@ui4 int i) {
        this.F = null;
        this.f.setImageResource(i);
        return (T) a();
    }

    public T setSpinnerStyle(obf obfVar) {
        this.b = obfVar;
        return (T) a();
    }

    public T setTextSizeTitle(float f) {
        this.d.setTextSize(f);
        eed eedVar = this.m;
        if (eedVar != null) {
            eedVar.requestRemeasureHeightFor(this);
        }
        return (T) a();
    }

    public T setTextSizeTitle(int i, float f) {
        this.d.setTextSize(i, f);
        eed eedVar = this.m;
        if (eedVar != null) {
            eedVar.requestRemeasureHeightFor(this);
        }
        return (T) a();
    }
}
