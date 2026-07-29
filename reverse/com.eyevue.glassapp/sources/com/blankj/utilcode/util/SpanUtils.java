package com.blankj.utilcode.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.AlignmentSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.CharacterStyle;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.LeadingMarginSpan;
import android.text.style.LineHeightSpan;
import android.text.style.MaskFilterSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.ReplacementSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.SubscriptSpan;
import android.text.style.SuperscriptSpan;
import android.text.style.TypefaceSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.text.style.UpdateAppearance;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import defpackage.gx2;
import defpackage.it5;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.nrf;
import defpackage.nu7;
import defpackage.ui4;
import java.io.InputStream;
import java.io.Serializable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class SpanUtils {
    public static final int b0 = -16777217;
    public static final int c0 = 0;
    public static final int d0 = 1;
    public static final int e0 = 2;
    public static final int f0 = 3;
    public static final String g0 = System.getProperty("line.separator");
    public String A;
    public Typeface B;
    public Layout.Alignment C;
    public int D;
    public ClickableSpan E;
    public String F;
    public float G;
    public BlurMaskFilter.Blur H;
    public Shader I;
    public float J;
    public float K;
    public float L;
    public int M;
    public Object[] N;
    public Bitmap O;
    public Drawable P;
    public Uri Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public h V;
    public boolean W;
    public int X;
    public final int Y;
    public final int Z;
    public TextView a;
    public final int a0;
    public CharSequence b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public boolean q;
    public float r;
    public float s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    @nrf({"ParcelCreator"})
    public static class CustomTypefaceSpan extends TypefaceSpan {
        public final Typeface a;

        public /* synthetic */ CustomTypefaceSpan(Typeface typeface, a aVar) {
            this(typeface);
        }

        private void apply(Paint paint, Typeface typeface) {
            Typeface typeface2 = paint.getTypeface();
            int style = (typeface2 == null ? 0 : typeface2.getStyle()) & (~typeface.getStyle());
            if ((style & 1) != 0) {
                paint.setFakeBoldText(true);
            }
            if ((style & 2) != 0) {
                paint.setTextSkewX(-0.25f);
            }
            paint.getShader();
            paint.setTypeface(typeface);
        }

        @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            apply(textPaint, this.a);
        }

        @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
        public void updateMeasureState(TextPaint textPaint) {
            apply(textPaint, this.a);
        }

        private CustomTypefaceSpan(Typeface typeface) {
            super("");
            this.a = typeface;
        }
    }

    public class a extends ClickableSpan {
        public final /* synthetic */ int a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ View.OnClickListener c;

        public a(int i, boolean z, View.OnClickListener onClickListener) {
            this.a = i;
            this.b = z;
            this.c = onClickListener;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@kya View view) {
            if (view == null) {
                throw new NullPointerException("Argument 'widget' of type View (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            View.OnClickListener onClickListener = this.c;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@kya TextPaint textPaint) {
            if (textPaint == null) {
                throw new NullPointerException("Argument 'paint' of type TextPaint (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            textPaint.setColor(this.a);
            textPaint.setUnderlineText(this.b);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public static class c implements LeadingMarginSpan {
        public final int a;
        public final int b;
        public final int c;
        public Path d;

        public /* synthetic */ c(int i, int i2, int i3, a aVar) {
            this(i, i2, i3);
        }

        @Override // android.text.style.LeadingMarginSpan
        public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
            if (((Spanned) charSequence).getSpanStart(this) == i6) {
                Paint.Style style = paint.getStyle();
                int color = paint.getColor();
                paint.setColor(this.a);
                paint.setStyle(Paint.Style.FILL);
                if (canvas.isHardwareAccelerated()) {
                    if (this.d == null) {
                        Path path = new Path();
                        this.d = path;
                        path.addCircle(0.0f, 0.0f, this.b, Path.Direction.CW);
                    }
                    canvas.save();
                    canvas.translate(i + (i2 * this.b), (i3 + i5) / 2.0f);
                    canvas.drawPath(this.d, paint);
                    canvas.restore();
                } else {
                    int i8 = this.b;
                    canvas.drawCircle(i + (i2 * i8), (i3 + i5) / 2.0f, i8, paint);
                }
                paint.setColor(color);
                paint.setStyle(style);
            }
        }

        @Override // android.text.style.LeadingMarginSpan
        public int getLeadingMargin(boolean z) {
            return (this.b * 2) + this.c;
        }

        private c(int i, int i2, int i3) {
            this.d = null;
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    public static abstract class d extends ReplacementSpan {
        public static final int c = 0;
        public static final int d = 1;
        public static final int e = 2;
        public static final int f = 3;
        public final int a;
        public WeakReference<Drawable> b;

        public /* synthetic */ d(int i, a aVar) {
            this(i);
        }

        private Drawable getCachedDrawable() {
            WeakReference<Drawable> weakReference = this.b;
            Drawable drawable = weakReference != null ? weakReference.get() : null;
            if (drawable != null) {
                return drawable;
            }
            Drawable drawable2 = getDrawable();
            this.b = new WeakReference<>(drawable2);
            return drawable2;
        }

        @Override // android.text.style.ReplacementSpan
        public void draw(@kya Canvas canvas, CharSequence charSequence, int i, int i2, float f2, int i3, int i4, int i5, @kya Paint paint) {
            int iHeight;
            float fHeight;
            if (canvas == null) {
                throw new NullPointerException("Argument 'canvas' of type Canvas (#0 out of 9, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            if (paint == null) {
                throw new NullPointerException("Argument 'paint' of type Paint (#8 out of 9, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            Drawable cachedDrawable = getCachedDrawable();
            Rect bounds = cachedDrawable.getBounds();
            canvas.save();
            if (bounds.height() < i5 - i3) {
                int i6 = this.a;
                if (i6 == 3) {
                    fHeight = i3;
                } else {
                    if (i6 == 2) {
                        iHeight = ((i5 + i3) - bounds.height()) / 2;
                    } else if (i6 == 1) {
                        fHeight = i4 - bounds.height();
                    } else {
                        iHeight = i5 - bounds.height();
                    }
                    fHeight = iHeight;
                }
                canvas.translate(f2, fHeight);
            } else {
                canvas.translate(f2, i3);
            }
            cachedDrawable.draw(canvas);
            canvas.restore();
        }

        public abstract Drawable getDrawable();

        @Override // android.text.style.ReplacementSpan
        public int getSize(@kya Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
            int i3;
            if (paint == null) {
                throw new NullPointerException("Argument 'paint' of type Paint (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            Rect bounds = getCachedDrawable().getBounds();
            if (fontMetricsInt != null && (i3 = fontMetricsInt.bottom - fontMetricsInt.top) < bounds.height()) {
                int i4 = this.a;
                if (i4 == 3) {
                    fontMetricsInt.top = fontMetricsInt.top;
                    fontMetricsInt.bottom = bounds.height() + fontMetricsInt.top;
                } else if (i4 == 2) {
                    int i5 = i3 / 4;
                    fontMetricsInt.top = ((-bounds.height()) / 2) - i5;
                    fontMetricsInt.bottom = (bounds.height() / 2) - i5;
                } else {
                    int i6 = -bounds.height();
                    int i7 = fontMetricsInt.bottom;
                    fontMetricsInt.top = i6 + i7;
                    fontMetricsInt.bottom = i7;
                }
                fontMetricsInt.ascent = fontMetricsInt.top;
                fontMetricsInt.descent = fontMetricsInt.bottom;
            }
            return bounds.right;
        }

        private d() {
            this.a = 0;
        }

        private d(int i) {
            this.a = i;
        }
    }

    public static class e extends d {
        public Uri C;
        public int F;
        public Drawable m;

        public /* synthetic */ e(int i, int i2, a aVar) {
            this(i, i2);
        }

        @Override // com.blankj.utilcode.util.SpanUtils.d
        public Drawable getDrawable() {
            Drawable drawable;
            Drawable drawable2 = this.m;
            if (drawable2 != null) {
                return drawable2;
            }
            BitmapDrawable bitmapDrawable = null;
            if (this.C != null) {
                try {
                    InputStream inputStreamOpenInputStream = com.blankj.utilcode.util.l.getApp().getContentResolver().openInputStream(this.C);
                    BitmapDrawable bitmapDrawable2 = new BitmapDrawable(com.blankj.utilcode.util.l.getApp().getResources(), BitmapFactory.decodeStream(inputStreamOpenInputStream));
                    try {
                        bitmapDrawable2.setBounds(0, 0, bitmapDrawable2.getIntrinsicWidth(), bitmapDrawable2.getIntrinsicHeight());
                        if (inputStreamOpenInputStream != null) {
                            inputStreamOpenInputStream.close();
                        }
                        return bitmapDrawable2;
                    } catch (Exception e) {
                        e = e;
                        bitmapDrawable = bitmapDrawable2;
                        Log.e("sms", "Failed to loaded content " + this.C, e);
                        return bitmapDrawable;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } else {
                try {
                    drawable = gx2.getDrawable(com.blankj.utilcode.util.l.getApp(), this.F);
                    try {
                        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
                        return drawable;
                    } catch (Exception unused) {
                        Log.e("sms", "Unable to find resource: " + this.F);
                        return drawable;
                    }
                } catch (Exception unused2) {
                    drawable = null;
                }
            }
        }

        public /* synthetic */ e(Bitmap bitmap, int i, a aVar) {
            this(bitmap, i);
        }

        public /* synthetic */ e(Drawable drawable, int i, a aVar) {
            this(drawable, i);
        }

        public /* synthetic */ e(Uri uri, int i, a aVar) {
            this(uri, i);
        }

        private e(Bitmap bitmap, int i) {
            super(i, null);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(com.blankj.utilcode.util.l.getApp().getResources(), bitmap);
            this.m = bitmapDrawable;
            bitmapDrawable.setBounds(0, 0, bitmapDrawable.getIntrinsicWidth(), this.m.getIntrinsicHeight());
        }

        private e(Drawable drawable, int i) {
            super(i, null);
            this.m = drawable;
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), this.m.getIntrinsicHeight());
        }

        private e(Uri uri, int i) {
            super(i, null);
            this.C = uri;
        }

        private e(@ui4 int i, int i2) {
            super(i2, null);
            this.F = i;
        }
    }

    public static class f implements LineHeightSpan {
        public static final int c = 2;
        public static final int d = 3;
        public static Paint.FontMetricsInt e;
        public final int a;
        public final int b;

        public f(int i, int i2) {
            this.a = i;
            this.b = i2;
        }

        @Override // android.text.style.LineHeightSpan
        public void chooseHeight(CharSequence charSequence, int i, int i2, int i3, int i4, Paint.FontMetricsInt fontMetricsInt) {
            Paint.FontMetricsInt fontMetricsInt2 = e;
            if (fontMetricsInt2 == null) {
                Paint.FontMetricsInt fontMetricsInt3 = new Paint.FontMetricsInt();
                e = fontMetricsInt3;
                fontMetricsInt3.top = fontMetricsInt.top;
                fontMetricsInt3.ascent = fontMetricsInt.ascent;
                fontMetricsInt3.descent = fontMetricsInt.descent;
                fontMetricsInt3.bottom = fontMetricsInt.bottom;
                fontMetricsInt3.leading = fontMetricsInt.leading;
            } else {
                fontMetricsInt.top = fontMetricsInt2.top;
                fontMetricsInt.ascent = fontMetricsInt2.ascent;
                fontMetricsInt.descent = fontMetricsInt2.descent;
                fontMetricsInt.bottom = fontMetricsInt2.bottom;
                fontMetricsInt.leading = fontMetricsInt2.leading;
            }
            int i5 = this.a;
            int i6 = fontMetricsInt.descent;
            int i7 = fontMetricsInt.ascent;
            int i8 = i5 - (((i4 + i6) - i7) - i3);
            if (i8 > 0) {
                int i9 = this.b;
                if (i9 == 3) {
                    fontMetricsInt.descent = i6 + i8;
                } else if (i9 == 2) {
                    int i10 = i8 / 2;
                    fontMetricsInt.descent = i6 + i10;
                    fontMetricsInt.ascent = i7 - i10;
                } else {
                    fontMetricsInt.ascent = i7 - i8;
                }
            }
            int i11 = fontMetricsInt.bottom;
            int i12 = fontMetricsInt.top;
            int i13 = i5 - (((i4 + i11) - i12) - i3);
            if (i13 > 0) {
                int i14 = this.b;
                if (i14 == 3) {
                    fontMetricsInt.bottom = i11 + i13;
                } else if (i14 == 2) {
                    int i15 = i13 / 2;
                    fontMetricsInt.bottom = i11 + i15;
                    fontMetricsInt.top = i12 - i15;
                } else {
                    fontMetricsInt.top = i12 - i13;
                }
            }
            if (i2 == ((Spanned) charSequence).getSpanEnd(this)) {
                e = null;
            }
        }
    }

    public static class g implements LeadingMarginSpan {
        public final int a;
        public final int b;
        public final int c;

        public /* synthetic */ g(int i, int i2, int i3, a aVar) {
            this(i, i2, i3);
        }

        @Override // android.text.style.LeadingMarginSpan
        public void drawLeadingMargin(Canvas canvas, Paint paint, int i, int i2, int i3, int i4, int i5, CharSequence charSequence, int i6, int i7, boolean z, Layout layout) {
            Paint.Style style = paint.getStyle();
            int color = paint.getColor();
            paint.setStyle(Paint.Style.FILL);
            paint.setColor(this.a);
            canvas.drawRect(i, i3, i + (this.b * i2), i5, paint);
            paint.setStyle(style);
            paint.setColor(color);
        }

        @Override // android.text.style.LeadingMarginSpan
        public int getLeadingMargin(boolean z) {
            return this.b + this.c;
        }

        private g(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }
    }

    public static class h extends SpannableStringBuilder implements Serializable {
        private static final long serialVersionUID = 4909567650765875771L;

        private h() {
        }

        public /* synthetic */ h(a aVar) {
            this();
        }
    }

    public static class i extends CharacterStyle implements UpdateAppearance {
        public Shader a;

        public /* synthetic */ i(Shader shader, a aVar) {
            this(shader);
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setShader(this.a);
        }

        private i(Shader shader) {
            this.a = shader;
        }
    }

    public static class j extends CharacterStyle implements UpdateAppearance {
        public float a;
        public float b;
        public float c;
        public int d;

        public /* synthetic */ j(float f, float f2, float f3, int i, a aVar) {
            this(f, f2, f3, i);
        }

        @Override // android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setShadowLayer(this.a, this.b, this.c, this.d);
        }

        private j(float f, float f2, float f3, int i) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = i;
        }
    }

    public static class k extends ReplacementSpan {
        public final int a;
        public final Paint b;

        public /* synthetic */ k(int i, int i2, a aVar) {
            this(i, i2);
        }

        @Override // android.text.style.ReplacementSpan
        public void draw(@kya Canvas canvas, CharSequence charSequence, @nu7(from = 0) int i, @nu7(from = 0) int i2, float f, int i3, int i4, int i5, @kya Paint paint) {
            if (canvas == null) {
                throw new NullPointerException("Argument 'canvas' of type Canvas (#0 out of 9, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            if (paint == null) {
                throw new NullPointerException("Argument 'paint' of type Paint (#8 out of 9, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            canvas.drawRect(f, i3, f + this.a, i5, this.b);
        }

        @Override // android.text.style.ReplacementSpan
        public int getSize(@kya Paint paint, CharSequence charSequence, @nu7(from = 0) int i, @nu7(from = 0) int i2, @l1b Paint.FontMetricsInt fontMetricsInt) {
            if (paint != null) {
                return this.a;
            }
            throw new NullPointerException("Argument 'paint' of type Paint (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }

        private k(int i) {
            this(i, 0);
        }

        private k(int i, int i2) {
            Paint paint = new Paint();
            this.b = paint;
            this.a = i;
            paint.setColor(i2);
            paint.setStyle(Paint.Style.FILL);
        }
    }

    public static class l extends ReplacementSpan {
        public static final int b = 2;
        public static final int c = 3;
        public final int a;

        public l(int i) {
            this.a = i;
        }

        @Override // android.text.style.ReplacementSpan
        public void draw(@kya Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @kya Paint paint) {
            if (canvas == null) {
                throw new NullPointerException("Argument 'canvas' of type Canvas (#0 out of 9, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            if (paint == null) {
                throw new NullPointerException("Argument 'paint' of type Paint (#8 out of 9, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            CharSequence charSequenceSubSequence = charSequence.subSequence(i, i2);
            Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
            canvas.drawText(charSequenceSubSequence.toString(), f, i4 - (((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - ((i5 + i3) / 2)), paint);
        }

        @Override // android.text.style.ReplacementSpan
        public int getSize(@kya Paint paint, CharSequence charSequence, int i, int i2, @l1b Paint.FontMetricsInt fontMetricsInt) {
            if (paint != null) {
                return (int) paint.measureText(charSequence.subSequence(i, i2).toString());
            }
            throw new NullPointerException("Argument 'paint' of type Paint (#0 out of 5, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
    }

    private SpanUtils(TextView textView) {
        this();
        this.a = textView;
    }

    private void apply(int i2) {
        applyLast();
        this.X = i2;
    }

    private void applyLast() {
        if (this.W) {
            return;
        }
        int i2 = this.X;
        if (i2 == 0) {
            updateCharCharSequence();
        } else if (i2 == 1) {
            updateImage();
        } else if (i2 == 2) {
            updateSpace();
        }
        setDefault();
    }

    private void setDefault() {
        this.c = 33;
        this.d = -16777217;
        this.e = -16777217;
        this.f = -1;
        this.h = -16777217;
        this.k = -1;
        this.m = -16777217;
        this.p = -1;
        this.r = -1.0f;
        this.s = -1.0f;
        this.t = false;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = false;
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = -1;
        this.E = null;
        this.F = null;
        this.G = -1.0f;
        this.I = null;
        this.J = -1.0f;
        this.N = null;
        this.O = null;
        this.P = null;
        this.Q = null;
        this.R = -1;
        this.T = -1;
    }

    private void setMovementMethodIfNeed() {
        TextView textView = this.a;
        if (textView == null || textView.getMovementMethod() != null) {
            return;
        }
        this.a.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private void updateCharCharSequence() {
        if (this.b.length() == 0) {
            return;
        }
        int length = this.V.length();
        if (length == 0 && this.f != -1) {
            this.V.append((CharSequence) Character.toString((char) 2)).append((CharSequence) "\n").setSpan(new AbsoluteSizeSpan(0), 0, 2, 33);
            length = 2;
        }
        this.V.append(this.b);
        int length2 = this.V.length();
        if (this.D != -1) {
            this.V.setSpan(new l(this.D), length, length2, this.c);
        }
        if (this.d != -16777217) {
            this.V.setSpan(new ForegroundColorSpan(this.d), length, length2, this.c);
        }
        if (this.e != -16777217) {
            this.V.setSpan(new BackgroundColorSpan(this.e), length, length2, this.c);
        }
        if (this.k != -1) {
            this.V.setSpan(new LeadingMarginSpan.Standard(this.k, this.l), length, length2, this.c);
        }
        int i2 = this.h;
        a aVar = null;
        if (i2 != -16777217) {
            this.V.setSpan(new g(i2, this.i, this.j, aVar), length, length2, this.c);
        }
        int i3 = this.m;
        if (i3 != -16777217) {
            this.V.setSpan(new c(i3, this.n, this.o, aVar), length, length2, this.c);
        }
        if (this.p != -1) {
            this.V.setSpan(new AbsoluteSizeSpan(this.p, this.q), length, length2, this.c);
        }
        if (this.r != -1.0f) {
            this.V.setSpan(new RelativeSizeSpan(this.r), length, length2, this.c);
        }
        if (this.s != -1.0f) {
            this.V.setSpan(new ScaleXSpan(this.s), length, length2, this.c);
        }
        int i4 = this.f;
        if (i4 != -1) {
            this.V.setSpan(new f(i4, this.g), length, length2, this.c);
        }
        if (this.t) {
            this.V.setSpan(new StrikethroughSpan(), length, length2, this.c);
        }
        if (this.u) {
            this.V.setSpan(new UnderlineSpan(), length, length2, this.c);
        }
        if (this.v) {
            this.V.setSpan(new SuperscriptSpan(), length, length2, this.c);
        }
        if (this.w) {
            this.V.setSpan(new SubscriptSpan(), length, length2, this.c);
        }
        if (this.x) {
            this.V.setSpan(new StyleSpan(1), length, length2, this.c);
        }
        if (this.y) {
            this.V.setSpan(new StyleSpan(2), length, length2, this.c);
        }
        if (this.z) {
            this.V.setSpan(new StyleSpan(3), length, length2, this.c);
        }
        if (this.A != null) {
            this.V.setSpan(new TypefaceSpan(this.A), length, length2, this.c);
        }
        if (this.B != null) {
            this.V.setSpan(new CustomTypefaceSpan(this.B, aVar), length, length2, this.c);
        }
        if (this.C != null) {
            this.V.setSpan(new AlignmentSpan.Standard(this.C), length, length2, this.c);
        }
        ClickableSpan clickableSpan = this.E;
        if (clickableSpan != null) {
            this.V.setSpan(clickableSpan, length, length2, this.c);
        }
        if (this.F != null) {
            this.V.setSpan(new URLSpan(this.F), length, length2, this.c);
        }
        if (this.G != -1.0f) {
            this.V.setSpan(new MaskFilterSpan(new BlurMaskFilter(this.G, this.H)), length, length2, this.c);
        }
        if (this.I != null) {
            this.V.setSpan(new i(this.I, aVar), length, length2, this.c);
        }
        if (this.J != -1.0f) {
            this.V.setSpan(new j(this.J, this.K, this.L, this.M, null), length, length2, this.c);
        }
        Object[] objArr = this.N;
        if (objArr != null) {
            for (Object obj : objArr) {
                this.V.setSpan(obj, length, length2, this.c);
            }
        }
    }

    private void updateImage() {
        int length = this.V.length();
        this.b = "<img>";
        updateCharCharSequence();
        int length2 = this.V.length();
        a aVar = null;
        if (this.O != null) {
            this.V.setSpan(new e(this.O, this.S, aVar), length, length2, this.c);
            return;
        }
        if (this.P != null) {
            this.V.setSpan(new e(this.P, this.S, aVar), length, length2, this.c);
        } else if (this.Q != null) {
            this.V.setSpan(new e(this.Q, this.S, aVar), length, length2, this.c);
        } else if (this.R != -1) {
            this.V.setSpan(new e(this.R, this.S, aVar), length, length2, this.c);
        }
    }

    private void updateSpace() {
        int length = this.V.length();
        this.b = "< >";
        updateCharCharSequence();
        this.V.setSpan(new k(this.T, this.U, null), length, this.V.length(), this.c);
    }

    public static SpanUtils with(TextView textView) {
        return new SpanUtils(textView);
    }

    public SpanUtils append(@kya CharSequence charSequence) {
        if (charSequence == null) {
            throw new NullPointerException("Argument 'text' of type CharSequence (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        apply(0);
        this.b = charSequence;
        return this;
    }

    public SpanUtils appendImage(@kya Bitmap bitmap) {
        if (bitmap != null) {
            return appendImage(bitmap, 0);
        }
        throw new NullPointerException("Argument 'bitmap' of type Bitmap (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils appendLine() {
        apply(0);
        this.b = g0;
        return this;
    }

    public SpanUtils appendSpace(@nu7(from = 0) int i2) {
        return appendSpace(i2, 0);
    }

    public SpannableStringBuilder create() {
        applyLast();
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(this.V);
        }
        this.W = true;
        return this.V;
    }

    public SpannableStringBuilder get() {
        return this.V;
    }

    public SpanUtils setBackgroundColor(@m92 int i2) {
        this.e = i2;
        return this;
    }

    public SpanUtils setBlur(@it5(from = 0.0d, fromInclusive = false) float f2, BlurMaskFilter.Blur blur) {
        this.G = f2;
        this.H = blur;
        return this;
    }

    public SpanUtils setBold() {
        this.x = true;
        return this;
    }

    public SpanUtils setBoldItalic() {
        this.z = true;
        return this;
    }

    public SpanUtils setBullet(@nu7(from = 0) int i2) {
        return setBullet(0, 3, i2);
    }

    public SpanUtils setClickSpan(@kya ClickableSpan clickableSpan) {
        if (clickableSpan == null) {
            throw new NullPointerException("Argument 'clickSpan' of type ClickableSpan (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        setMovementMethodIfNeed();
        this.E = clickableSpan;
        return this;
    }

    public SpanUtils setFlag(int i2) {
        this.c = i2;
        return this;
    }

    public SpanUtils setFontFamily(@kya String str) {
        if (str == null) {
            throw new NullPointerException("Argument 'fontFamily' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        this.A = str;
        return this;
    }

    public SpanUtils setFontProportion(float f2) {
        this.r = f2;
        return this;
    }

    public SpanUtils setFontSize(@nu7(from = 0) int i2) {
        return setFontSize(i2, false);
    }

    public SpanUtils setFontXProportion(float f2) {
        this.s = f2;
        return this;
    }

    public SpanUtils setForegroundColor(@m92 int i2) {
        this.d = i2;
        return this;
    }

    public SpanUtils setHorizontalAlign(@kya Layout.Alignment alignment) {
        if (alignment == null) {
            throw new NullPointerException("Argument 'alignment' of type Alignment (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        this.C = alignment;
        return this;
    }

    public SpanUtils setItalic() {
        this.y = true;
        return this;
    }

    public SpanUtils setLeadingMargin(@nu7(from = 0) int i2, @nu7(from = 0) int i3) {
        this.k = i2;
        this.l = i3;
        return this;
    }

    public SpanUtils setLineHeight(@nu7(from = 0) int i2) {
        return setLineHeight(i2, 2);
    }

    public SpanUtils setQuoteColor(@m92 int i2) {
        return setQuoteColor(i2, 2, 2);
    }

    public SpanUtils setShader(@kya Shader shader) {
        if (shader == null) {
            throw new NullPointerException("Argument 'shader' of type Shader (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        this.I = shader;
        return this;
    }

    public SpanUtils setShadow(@it5(from = 0.0d, fromInclusive = false) float f2, float f3, float f4, int i2) {
        this.J = f2;
        this.K = f3;
        this.L = f4;
        this.M = i2;
        return this;
    }

    public SpanUtils setSpans(@kya Object... objArr) {
        if (objArr == null) {
            throw new NullPointerException("Argument 'spans' of type Object[] (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        if (objArr.length > 0) {
            this.N = objArr;
        }
        return this;
    }

    public SpanUtils setStrikethrough() {
        this.t = true;
        return this;
    }

    public SpanUtils setSubscript() {
        this.w = true;
        return this;
    }

    public SpanUtils setSuperscript() {
        this.v = true;
        return this;
    }

    public SpanUtils setTypeface(@kya Typeface typeface) {
        if (typeface == null) {
            throw new NullPointerException("Argument 'typeface' of type Typeface (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        this.B = typeface;
        return this;
    }

    public SpanUtils setUnderline() {
        this.u = true;
        return this;
    }

    public SpanUtils setUrl(@kya String str) {
        if (str == null) {
            throw new NullPointerException("Argument 'url' of type String (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
        }
        setMovementMethodIfNeed();
        this.F = str;
        return this;
    }

    public SpanUtils setVerticalAlign(int i2) {
        this.D = i2;
        return this;
    }

    public SpanUtils appendSpace(@nu7(from = 0) int i2, @m92 int i3) {
        apply(2);
        this.T = i2;
        this.U = i3;
        return this;
    }

    public SpanUtils setBullet(@m92 int i2, @nu7(from = 0) int i3, @nu7(from = 0) int i4) {
        this.m = i2;
        this.n = i3;
        this.o = i4;
        return this;
    }

    public SpanUtils setFontSize(@nu7(from = 0) int i2, boolean z) {
        this.p = i2;
        this.q = z;
        return this;
    }

    public SpanUtils setLineHeight(@nu7(from = 0) int i2, int i3) {
        this.f = i2;
        this.g = i3;
        return this;
    }

    public SpanUtils setQuoteColor(@m92 int i2, @nu7(from = 1) int i3, @nu7(from = 0) int i4) {
        this.h = i2;
        this.i = i3;
        this.j = i4;
        return this;
    }

    public SpanUtils() {
        this.Y = 0;
        this.Z = 1;
        this.a0 = 2;
        this.V = new h(null);
        this.b = "";
        this.X = -1;
        setDefault();
    }

    public SpanUtils appendImage(@kya Bitmap bitmap, int i2) {
        if (bitmap != null) {
            apply(1);
            this.O = bitmap;
            this.S = i2;
            return this;
        }
        throw new NullPointerException("Argument 'bitmap' of type Bitmap (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils appendLine(@kya CharSequence charSequence) {
        if (charSequence != null) {
            apply(0);
            this.b = ((Object) charSequence) + g0;
            return this;
        }
        throw new NullPointerException("Argument 'text' of type CharSequence (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils setClickSpan(@m92 int i2, boolean z, View.OnClickListener onClickListener) {
        setMovementMethodIfNeed();
        this.E = new a(i2, z, onClickListener);
        return this;
    }

    public SpanUtils appendImage(@kya Drawable drawable) {
        if (drawable != null) {
            return appendImage(drawable, 0);
        }
        throw new NullPointerException("Argument 'drawable' of type Drawable (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils appendImage(@kya Drawable drawable, int i2) {
        if (drawable != null) {
            apply(1);
            this.P = drawable;
            this.S = i2;
            return this;
        }
        throw new NullPointerException("Argument 'drawable' of type Drawable (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils appendImage(@kya Uri uri) {
        if (uri != null) {
            return appendImage(uri, 0);
        }
        throw new NullPointerException("Argument 'uri' of type Uri (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils appendImage(@kya Uri uri, int i2) {
        if (uri != null) {
            apply(1);
            this.Q = uri;
            this.S = i2;
            return this;
        }
        throw new NullPointerException("Argument 'uri' of type Uri (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
    }

    public SpanUtils appendImage(@ui4 int i2) {
        return appendImage(i2, 0);
    }

    public SpanUtils appendImage(@ui4 int i2, int i3) {
        apply(1);
        this.R = i2;
        this.S = i3;
        return this;
    }
}
