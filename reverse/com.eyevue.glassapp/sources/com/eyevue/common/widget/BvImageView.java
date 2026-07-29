package com.eyevue.common.widget;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import com.blankj.utilcode.util.f;
import com.bumptech.glide.a;
import com.bumptech.glide.request.RequestOptions;
import com.eyevue.common.R;
import defpackage.cs0;
import defpackage.f9h;
import defpackage.l1b;
import defpackage.mx1;
import defpackage.n9h;
import defpackage.nrf;
import defpackage.qma;
import defpackage.std;
import defpackage.wf4;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
@nrf({"AppCompatCustomView"})
public class BvImageView extends ImageView {
    public static final String m = "BvImageView";
    public boolean a;
    public boolean b;
    public int c;
    public Drawable d;
    public Rect e;
    public final RequestOptions f;

    public BvImageView(Context context) {
        super(context);
        this.a = false;
        this.b = true;
        this.c = 10;
        this.f = new RequestOptions().set(wf4.k, Boolean.TRUE);
        init();
    }

    private GradientDrawable buildDrawable(float radius) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(radius);
        gradientDrawable.setStroke(f9h.dip2px(1), f9h.getColor(R.color.image_stroke_color));
        gradientDrawable.setColor(0);
        return gradientDrawable;
    }

    private void changeLight(ImageView imageview, int brightness) {
        ColorMatrix colorMatrix = new ColorMatrix();
        float f = brightness;
        colorMatrix.set(new float[]{1.0f, 0.0f, 0.0f, 0.0f, f, 0.0f, 1.0f, 0.0f, 0.0f, f, 0.0f, 0.0f, 1.0f, 0.0f, f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        imageview.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    private Context getLoadScopeContext() {
        Context context = getContext();
        return ((context instanceof Activity) && ((Activity) context).isDestroyed()) ? n9h.getAppContext() : context;
    }

    private void init() {
        if (this.a) {
            this.d = buildDrawable(f9h.dip2px(this.c));
        }
    }

    private void initAttributeSet(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.BvImageView);
        this.a = typedArrayObtainStyledAttributes.getBoolean(R.styleable.BvImageView_isShowBorder, false);
        this.c = typedArrayObtainStyledAttributes.getInteger(R.styleable.BvImageView_cornersRadius, this.c);
        typedArrayObtainStyledAttributes.recycle();
    }

    public GradientDrawable buildRandomDrawable() {
        Random random = new Random();
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.argb(255, random.nextInt(256), random.nextInt(256), random.nextInt(256)));
        gradientDrawable.setCornerRadius(f9h.dip2px(this.c));
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        gradientDrawable.setAlpha(30);
        return gradientDrawable;
    }

    public void disablePressSelector(boolean disable) {
        this.b = disable;
    }

    @Override // android.view.View
    public void dispatchSetPressed(boolean pressed) {
        if (this.b) {
            return;
        }
        if (pressed) {
            changeLight(this, -80);
        } else {
            setColorFilter((ColorFilter) null);
        }
        super.dispatchSetPressed(pressed);
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent event) {
        return super.dispatchTouchEvent(event);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.a) {
            if (this.e == null && this.d != null) {
                Rect rect = new Rect(0, 0, getWidth(), getHeight());
                this.e = rect;
                this.d.setBounds(rect);
            }
            Drawable drawable = this.d;
            if (drawable != null) {
                drawable.draw(canvas);
            }
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        return super.onTouchEvent(event);
    }

    public void showFullImg(String url, int defaultImgResId) {
        try {
            a.with(getLoadScopeContext()).load(url).error(defaultImgResId).apply((cs0<?>) this.f).placeholder(defaultImgResId).skipMemoryCache(true).into(this);
        } catch (Exception e) {
            f.e(m, "showFullRoundImg Exception:", e);
        }
    }

    public void showHomeImg(String url) {
        try {
            a.with(getLoadScopeContext()).load(url).centerCrop().apply((cs0<?>) this.f).placeholder(R.drawable.ic_default_icon).skipMemoryCache(true).into(this);
        } catch (Exception e) {
            f.e(m, "showRoundImg Exception:", e);
        }
    }

    public void showImg(String url) {
        try {
            a.with(getLoadScopeContext()).load(url).centerCrop().apply((cs0<?>) this.f).into(this);
        } catch (Exception e) {
            f.e(m, "showRoundImg Exception:", e);
        }
    }

    public void showImgWithRadius(String url, int radius) {
        try {
            a.with(getLoadScopeContext()).load(url).placeholder(R.drawable.dialog_bg).error(R.drawable.dialog_bg).apply((cs0<?>) RequestOptions.bitmapTransform(new qma(new std(f9h.dip2px(radius), 0, std.b.ALL)))).dontAnimate().into(this);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showMusicBg(String url) {
        showMusicBg(url, null);
    }

    public void showRoundHeadImg(String url, int defaultImgResId) {
        try {
            a.with(getLoadScopeContext()).load(url).error(defaultImgResId).apply((cs0<?>) RequestOptions.bitmapTransform(new mx1())).placeholder(defaultImgResId).into(this);
        } catch (Exception e) {
            f.e(m, "showRoundImg Exception:", e);
        }
    }

    public void showRoundImg(String url) {
        try {
            a.with(getLoadScopeContext()).load(url).error(R.drawable.dialog_bg).apply((cs0<?>) RequestOptions.bitmapTransform(new qma(new std(f9h.dip2px(this.c), 0, std.b.ALL)))).placeholder(R.drawable.dialog_bg).into(this);
        } catch (Exception e) {
            f.e(m, "showRoundImg Exception:", e);
        }
    }

    public void showMusicBg(String url, GradientDrawable drawable) {
        try {
            qma qmaVar = new qma(new std(f9h.dip2px(this.c), 0, std.b.ALL));
            if (drawable == null) {
                drawable = buildRandomDrawable();
            }
            a.with(getLoadScopeContext()).load(url).error((Drawable) drawable).apply((cs0<?>) RequestOptions.bitmapTransform(qmaVar)).placeholder(drawable).into(this);
        } catch (Exception e) {
            f.e(m, "showRoundImg Exception:", e);
        }
    }

    public BvImageView(Context context, @l1b AttributeSet attrs) {
        super(context, attrs);
        this.a = false;
        this.b = true;
        this.c = 10;
        this.f = new RequestOptions().set(wf4.k, Boolean.TRUE);
        initAttributeSet(attrs);
        init();
    }

    public void showImg(String url, int defaultImgResId) {
        try {
            a.with(getLoadScopeContext()).load(url).error(defaultImgResId).apply((cs0<?>) RequestOptions.bitmapTransform(new qma(new std(f9h.dip2px(this.c), 0, std.b.ALL)))).placeholder(defaultImgResId).into(this);
        } catch (Exception e) {
            f.e(m, "showRoundImg Exception:", e);
        }
    }

    public BvImageView(Context context, @l1b AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.a = false;
        this.b = true;
        this.c = 10;
        this.f = new RequestOptions().set(wf4.k, Boolean.TRUE);
        initAttributeSet(attrs);
        init();
    }

    public void showImg(String url, int defaultImgResId, int radius) {
        try {
            a.with(getLoadScopeContext()).load(url).error(defaultImgResId).apply((cs0<?>) RequestOptions.bitmapTransform(new qma(new std(f9h.dip2px(radius), 0, std.b.ALL)))).placeholder(defaultImgResId).into(this);
        } catch (Exception e) {
            f.e(m, "showRoundImg Exception:", e);
        }
    }

    public BvImageView(Context context, @l1b AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.a = false;
        this.b = true;
        this.c = 10;
        this.f = new RequestOptions().set(wf4.k, Boolean.TRUE);
        initAttributeSet(attrs);
        init();
    }
}
