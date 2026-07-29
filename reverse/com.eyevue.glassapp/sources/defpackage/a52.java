package defpackage;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class a52 {
    public static final String v0 = "CollapsingTextHelper";
    public static final String w0 = "…";
    public static final float x0 = 0.5f;
    public static final boolean y0 = false;
    public Typeface A;
    public Typeface B;
    public Typeface C;
    public fo1 D;
    public fo1 E;

    @l1b
    public CharSequence G;

    @l1b
    public CharSequence H;
    public boolean I;
    public boolean K;

    @l1b
    public Bitmap L;
    public Paint M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public float R;
    public int S;
    public int[] T;
    public boolean U;

    @kya
    public final TextPaint V;

    @kya
    public final TextPaint W;
    public TimeInterpolator X;
    public TimeInterpolator Y;
    public float Z;
    public final View a;
    public float a0;
    public float b;
    public float b0;
    public boolean c;
    public ColorStateList c0;
    public float d;
    public float d0;
    public float e;
    public float e0;
    public int f;
    public float f0;

    @kya
    public final Rect g;
    public ColorStateList g0;

    @kya
    public final Rect h;
    public float h0;

    @kya
    public final RectF i;
    public float i0;
    public float j0;
    public StaticLayout k0;
    public float l0;
    public float m0;
    public ColorStateList n;
    public float n0;
    public ColorStateList o;
    public CharSequence o0;
    public int p;
    public float q;
    public float r;
    public float s;
    public float t;

    @l1b
    public agf t0;
    public float u;
    public float v;
    public Typeface w;
    public Typeface x;
    public Typeface y;
    public Typeface z;
    public static final boolean u0 = false;

    @kya
    public static final Paint z0 = null;
    public int j = 16;
    public int k = 16;
    public float l = 15.0f;
    public float m = 15.0f;
    public TextUtils.TruncateAt F = TextUtils.TruncateAt.END;
    public boolean J = true;
    public int p0 = 1;
    public float q0 = 0.0f;
    public float r0 = 1.0f;
    public int s0 = zff.o;

    public class a implements fo1.a {
        public a() {
        }

        @Override // fo1.a
        public void apply(Typeface typeface) {
            a52.this.setCollapsedTypeface(typeface);
        }
    }

    public class b implements fo1.a {
        public b() {
        }

        @Override // fo1.a
        public void apply(Typeface typeface) {
            a52.this.setExpandedTypeface(typeface);
        }
    }

    public a52(View view) {
        this.a = view;
        TextPaint textPaint = new TextPaint(129);
        this.V = textPaint;
        this.W = new TextPaint(textPaint);
        this.h = new Rect();
        this.g = new Rect();
        this.i = new RectF();
        this.e = calculateFadeModeThresholdFraction();
        maybeUpdateFontWeightAdjustment(view.getContext().getResources().getConfiguration());
    }

    @m92
    private static int blendARGB(@m92 int i, @m92 int i2, @it5(from = 0.0d, to = 1.0d) float f) {
        float f2 = 1.0f - f;
        return Color.argb(Math.round((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), Math.round((Color.red(i) * f2) + (Color.red(i2) * f)), Math.round((Color.green(i) * f2) + (Color.green(i2) * f)), Math.round((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    private void calculateBaseOffsets(boolean z) {
        StaticLayout staticLayout;
        calculateUsingTextSize(1.0f, z);
        CharSequence charSequence = this.H;
        if (charSequence != null && (staticLayout = this.k0) != null) {
            this.o0 = TextUtils.ellipsize(charSequence, this.V, staticLayout.getWidth(), this.F);
        }
        CharSequence charSequence2 = this.o0;
        float fMeasureTextWidth = 0.0f;
        if (charSequence2 != null) {
            this.l0 = measureTextWidth(this.V, charSequence2);
        } else {
            this.l0 = 0.0f;
        }
        int absoluteGravity = py6.getAbsoluteGravity(this.k, this.I ? 1 : 0);
        int i = absoluteGravity & 112;
        if (i == 48) {
            this.r = this.h.top;
        } else if (i != 80) {
            this.r = this.h.centerY() - ((this.V.descent() - this.V.ascent()) / 2.0f);
        } else {
            this.r = this.h.bottom + this.V.ascent();
        }
        int i2 = absoluteGravity & py6.d;
        if (i2 == 1) {
            this.t = this.h.centerX() - (this.l0 / 2.0f);
        } else if (i2 != 5) {
            this.t = this.h.left;
        } else {
            this.t = this.h.right - this.l0;
        }
        calculateUsingTextSize(0.0f, z);
        StaticLayout staticLayout2 = this.k0;
        float height = staticLayout2 != null ? staticLayout2.getHeight() : 0.0f;
        StaticLayout staticLayout3 = this.k0;
        if (staticLayout3 == null || this.p0 <= 1) {
            CharSequence charSequence3 = this.H;
            if (charSequence3 != null) {
                fMeasureTextWidth = measureTextWidth(this.V, charSequence3);
            }
        } else {
            fMeasureTextWidth = staticLayout3.getWidth();
        }
        StaticLayout staticLayout4 = this.k0;
        this.p = staticLayout4 != null ? staticLayout4.getLineCount() : 0;
        int absoluteGravity2 = py6.getAbsoluteGravity(this.j, this.I ? 1 : 0);
        int i3 = absoluteGravity2 & 112;
        if (i3 == 48) {
            this.q = this.g.top;
        } else if (i3 != 80) {
            this.q = this.g.centerY() - (height / 2.0f);
        } else {
            this.q = (this.g.bottom - height) + this.V.descent();
        }
        int i4 = absoluteGravity2 & py6.d;
        if (i4 == 1) {
            this.s = this.g.centerX() - (fMeasureTextWidth / 2.0f);
        } else if (i4 != 5) {
            this.s = this.g.left;
        } else {
            this.s = this.g.right - fMeasureTextWidth;
        }
        clearTexture();
        setInterpolatedTextSize(this.b);
    }

    private void calculateCurrentOffsets() {
        calculateOffsets(this.b);
    }

    private float calculateFadeModeTextAlpha(@it5(from = 0.0d, to = 1.0d) float f) {
        float f2 = this.e;
        return f <= f2 ? qy.lerp(1.0f, 0.0f, this.d, f2, f) : qy.lerp(0.0f, 1.0f, f2, 1.0f, f);
    }

    private float calculateFadeModeThresholdFraction() {
        float f = this.d;
        return f + ((1.0f - f) * 0.5f);
    }

    private boolean calculateIsRtl(@kya CharSequence charSequence) {
        boolean zIsDefaultIsRtl = isDefaultIsRtl();
        return this.J ? isTextDirectionHeuristicsIsRtl(charSequence, zIsDefaultIsRtl) : zIsDefaultIsRtl;
    }

    private void calculateOffsets(float f) {
        float f2;
        interpolateBounds(f);
        if (!this.c) {
            this.u = lerp(this.s, this.t, f, this.X);
            this.v = lerp(this.q, this.r, f, this.X);
            setInterpolatedTextSize(f);
            f2 = f;
        } else if (f < this.e) {
            this.u = this.s;
            this.v = this.q;
            setInterpolatedTextSize(0.0f);
            f2 = 0.0f;
        } else {
            this.u = this.t;
            this.v = this.r - Math.max(0, this.f);
            setInterpolatedTextSize(1.0f);
            f2 = 1.0f;
        }
        TimeInterpolator timeInterpolator = qy.b;
        setCollapsedTextBlend(1.0f - lerp(0.0f, 1.0f, 1.0f - f, timeInterpolator));
        setExpandedTextBlend(lerp(1.0f, 0.0f, f, timeInterpolator));
        if (this.o != this.n) {
            this.V.setColor(blendARGB(getCurrentExpandedTextColor(), getCurrentCollapsedTextColor(), f2));
        } else {
            this.V.setColor(getCurrentCollapsedTextColor());
        }
        float f3 = this.h0;
        float f4 = this.i0;
        if (f3 != f4) {
            this.V.setLetterSpacing(lerp(f4, f3, f, timeInterpolator));
        } else {
            this.V.setLetterSpacing(f3);
        }
        this.P = lerp(this.d0, this.Z, f, null);
        this.Q = lerp(this.e0, this.a0, f, null);
        this.R = lerp(this.f0, this.b0, f, null);
        int iBlendARGB = blendARGB(getCurrentColor(this.g0), getCurrentColor(this.c0), f);
        this.S = iBlendARGB;
        this.V.setShadowLayer(this.P, this.Q, this.R, iBlendARGB);
        if (this.c) {
            this.V.setAlpha((int) (calculateFadeModeTextAlpha(f) * this.V.getAlpha()));
        }
        vfh.postInvalidateOnAnimation(this.a);
    }

    private void calculateUsingTextSize(float f) {
        calculateUsingTextSize(f, false);
    }

    private void clearTexture() {
        Bitmap bitmap = this.L;
        if (bitmap != null) {
            bitmap.recycle();
            this.L = null;
        }
    }

    private StaticLayout createStaticLayout(int i, float f, boolean z) {
        StaticLayout staticLayoutBuild;
        try {
            staticLayoutBuild = zff.obtain(this.G, this.V, (int) f).setEllipsize(this.F).setIsRtl(z).setAlignment(i == 1 ? Layout.Alignment.ALIGN_NORMAL : getMultilineTextLayoutAlignment()).setIncludePad(false).setMaxLines(i).setLineSpacing(this.q0, this.r0).setHyphenationFrequency(this.s0).setStaticLayoutBuilderConfigurer(this.t0).build();
        } catch (zff.a e) {
            Log.e(v0, e.getCause().getMessage(), e);
            staticLayoutBuild = null;
        }
        return (StaticLayout) fqc.checkNotNull(staticLayoutBuild);
    }

    private void drawMultilineTransition(@kya Canvas canvas, float f, float f2) {
        int alpha = this.V.getAlpha();
        canvas.translate(f, f2);
        if (!this.c) {
            this.V.setAlpha((int) (this.n0 * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.V;
                textPaint.setShadowLayer(this.P, this.Q, this.R, ej9.compositeARGBWithAlpha(this.S, textPaint.getAlpha()));
            }
            this.k0.draw(canvas);
        }
        if (!this.c) {
            this.V.setAlpha((int) (this.m0 * alpha));
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            TextPaint textPaint2 = this.V;
            textPaint2.setShadowLayer(this.P, this.Q, this.R, ej9.compositeARGBWithAlpha(this.S, textPaint2.getAlpha()));
        }
        int lineBaseline = this.k0.getLineBaseline(0);
        CharSequence charSequence = this.o0;
        float f3 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f3, this.V);
        if (i >= 31) {
            this.V.setShadowLayer(this.P, this.Q, this.R, this.S);
        }
        if (this.c) {
            return;
        }
        String strTrim = this.o0.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.V.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.k0.getLineEnd(0), str.length()), 0.0f, f3, (Paint) this.V);
    }

    private void ensureExpandedTexture() {
        if (this.L != null || this.g.isEmpty() || TextUtils.isEmpty(this.H)) {
            return;
        }
        calculateOffsets(0.0f);
        int width = this.k0.getWidth();
        int height = this.k0.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        this.L = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        this.k0.draw(new Canvas(this.L));
        if (this.M == null) {
            this.M = new Paint(3);
        }
    }

    private float getCollapsedTextLeftBound(int i, int i2) {
        if (i2 == 17 || (i2 & 7) == 1) {
            return (i / 2.0f) - (this.l0 / 2.0f);
        }
        if ((i2 & py6.c) == 8388613 || (i2 & 5) == 5) {
            return this.I ? this.h.left : this.h.right - this.l0;
        }
        return this.I ? this.h.right - this.l0 : this.h.left;
    }

    private float getCollapsedTextRightBound(@kya RectF rectF, int i, int i2) {
        if (i2 == 17 || (i2 & 7) == 1) {
            return (i / 2.0f) + (this.l0 / 2.0f);
        }
        if ((i2 & py6.c) == 8388613 || (i2 & 5) == 5) {
            return this.I ? rectF.left + this.l0 : this.h.right;
        }
        return this.I ? this.h.right : rectF.left + this.l0;
    }

    @m92
    private int getCurrentColor(@l1b ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.T;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    @m92
    private int getCurrentExpandedTextColor() {
        return getCurrentColor(this.n);
    }

    private Layout.Alignment getMultilineTextLayoutAlignment() {
        int absoluteGravity = py6.getAbsoluteGravity(this.j, this.I ? 1 : 0) & 7;
        if (absoluteGravity == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (absoluteGravity != 5) {
            return this.I ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return this.I ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
    }

    private void getTextPaintCollapsed(@kya TextPaint textPaint) {
        textPaint.setTextSize(this.m);
        textPaint.setTypeface(this.w);
        textPaint.setLetterSpacing(this.h0);
    }

    private void getTextPaintExpanded(@kya TextPaint textPaint) {
        textPaint.setTextSize(this.l);
        textPaint.setTypeface(this.z);
        textPaint.setLetterSpacing(this.i0);
    }

    private void interpolateBounds(float f) {
        if (this.c) {
            this.i.set(f < this.e ? this.g : this.h);
            return;
        }
        this.i.left = lerp(this.g.left, this.h.left, f, this.X);
        this.i.top = lerp(this.q, this.r, f, this.X);
        this.i.right = lerp(this.g.right, this.h.right, f, this.X);
        this.i.bottom = lerp(this.g.bottom, this.h.bottom, f, this.X);
    }

    private static boolean isClose(float f, float f2) {
        return Math.abs(f - f2) < 1.0E-5f;
    }

    private boolean isDefaultIsRtl() {
        return vfh.getLayoutDirection(this.a) == 1;
    }

    private boolean isTextDirectionHeuristicsIsRtl(@kya CharSequence charSequence, boolean z) {
        return (z ? w1g.d : w1g.c).isRtl(charSequence, 0, charSequence.length());
    }

    private static float lerp(float f, float f2, float f3, @l1b TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return qy.lerp(f, f2, f3);
    }

    private float measureTextWidth(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    private static boolean rectEquals(@kya Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }

    private void setCollapsedTextBlend(float f) {
        this.m0 = f;
        vfh.postInvalidateOnAnimation(this.a);
    }

    private boolean setCollapsedTypefaceInternal(Typeface typeface) {
        fo1 fo1Var = this.E;
        if (fo1Var != null) {
            fo1Var.cancel();
        }
        if (this.y == typeface) {
            return false;
        }
        this.y = typeface;
        Typeface typefaceMaybeCopyWithFontWeightAdjustment = nwg.maybeCopyWithFontWeightAdjustment(this.a.getContext().getResources().getConfiguration(), typeface);
        this.x = typefaceMaybeCopyWithFontWeightAdjustment;
        if (typefaceMaybeCopyWithFontWeightAdjustment == null) {
            typefaceMaybeCopyWithFontWeightAdjustment = this.y;
        }
        this.w = typefaceMaybeCopyWithFontWeightAdjustment;
        return true;
    }

    private void setExpandedTextBlend(float f) {
        this.n0 = f;
        vfh.postInvalidateOnAnimation(this.a);
    }

    private boolean setExpandedTypefaceInternal(Typeface typeface) {
        fo1 fo1Var = this.D;
        if (fo1Var != null) {
            fo1Var.cancel();
        }
        if (this.B == typeface) {
            return false;
        }
        this.B = typeface;
        Typeface typefaceMaybeCopyWithFontWeightAdjustment = nwg.maybeCopyWithFontWeightAdjustment(this.a.getContext().getResources().getConfiguration(), typeface);
        this.A = typefaceMaybeCopyWithFontWeightAdjustment;
        if (typefaceMaybeCopyWithFontWeightAdjustment == null) {
            typefaceMaybeCopyWithFontWeightAdjustment = this.B;
        }
        this.z = typefaceMaybeCopyWithFontWeightAdjustment;
        return true;
    }

    private void setInterpolatedTextSize(float f) {
        calculateUsingTextSize(f);
        boolean z = u0 && this.N != 1.0f;
        this.K = z;
        if (z) {
            ensureExpandedTexture();
        }
        vfh.postInvalidateOnAnimation(this.a);
    }

    private boolean shouldDrawMultiline() {
        return this.p0 > 1 && (!this.I || this.c) && !this.K;
    }

    public void draw(@kya Canvas canvas) {
        int iSave = canvas.save();
        if (this.H == null || this.i.width() <= 0.0f || this.i.height() <= 0.0f) {
            return;
        }
        this.V.setTextSize(this.O);
        float f = this.u;
        float f2 = this.v;
        boolean z = this.K && this.L != null;
        float f3 = this.N;
        if (f3 != 1.0f && !this.c) {
            canvas.scale(f3, f3, f, f2);
        }
        if (z) {
            canvas.drawBitmap(this.L, f, f2, this.M);
            canvas.restoreToCount(iSave);
            return;
        }
        if (!shouldDrawMultiline() || (this.c && this.b <= this.e)) {
            canvas.translate(f, f2);
            this.k0.draw(canvas);
        } else {
            drawMultilineTransition(canvas, this.u - this.k0.getLineStart(0), f2);
        }
        canvas.restoreToCount(iSave);
    }

    public void getCollapsedTextActualBounds(@kya RectF rectF, int i, int i2) {
        this.I = calculateIsRtl(this.G);
        rectF.left = Math.max(getCollapsedTextLeftBound(i, i2), this.h.left);
        rectF.top = this.h.top;
        rectF.right = Math.min(getCollapsedTextRightBound(rectF, i, i2), this.h.right);
        rectF.bottom = this.h.top + getCollapsedTextHeight();
    }

    public ColorStateList getCollapsedTextColor() {
        return this.o;
    }

    public int getCollapsedTextGravity() {
        return this.k;
    }

    public float getCollapsedTextHeight() {
        getTextPaintCollapsed(this.W);
        return -this.W.ascent();
    }

    public float getCollapsedTextSize() {
        return this.m;
    }

    public Typeface getCollapsedTypeface() {
        Typeface typeface = this.w;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    @m92
    public int getCurrentCollapsedTextColor() {
        return getCurrentColor(this.o);
    }

    public int getExpandedLineCount() {
        return this.p;
    }

    public ColorStateList getExpandedTextColor() {
        return this.n;
    }

    public float getExpandedTextFullHeight() {
        getTextPaintExpanded(this.W);
        return (-this.W.ascent()) + this.W.descent();
    }

    public int getExpandedTextGravity() {
        return this.j;
    }

    public float getExpandedTextHeight() {
        getTextPaintExpanded(this.W);
        return -this.W.ascent();
    }

    public float getExpandedTextSize() {
        return this.l;
    }

    public Typeface getExpandedTypeface() {
        Typeface typeface = this.z;
        return typeface != null ? typeface : Typeface.DEFAULT;
    }

    public float getExpansionFraction() {
        return this.b;
    }

    public float getFadeModeThresholdFraction() {
        return this.e;
    }

    @smd(23)
    public int getHyphenationFrequency() {
        return this.s0;
    }

    public int getLineCount() {
        StaticLayout staticLayout = this.k0;
        if (staticLayout != null) {
            return staticLayout.getLineCount();
        }
        return 0;
    }

    @smd(23)
    public float getLineSpacingAdd() {
        return this.k0.getSpacingAdd();
    }

    @smd(23)
    public float getLineSpacingMultiplier() {
        return this.k0.getSpacingMultiplier();
    }

    public int getMaxLines() {
        return this.p0;
    }

    @l1b
    public TimeInterpolator getPositionInterpolator() {
        return this.X;
    }

    @l1b
    public CharSequence getText() {
        return this.G;
    }

    @kya
    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.F;
    }

    public boolean isRtlTextDirectionHeuristicsEnabled() {
        return this.J;
    }

    public final boolean isStateful() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2 = this.o;
        return (colorStateList2 != null && colorStateList2.isStateful()) || ((colorStateList = this.n) != null && colorStateList.isStateful());
    }

    public void maybeUpdateFontWeightAdjustment(@kya Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.y;
            if (typeface != null) {
                this.x = nwg.maybeCopyWithFontWeightAdjustment(configuration, typeface);
            }
            Typeface typeface2 = this.B;
            if (typeface2 != null) {
                this.A = nwg.maybeCopyWithFontWeightAdjustment(configuration, typeface2);
            }
            Typeface typeface3 = this.x;
            if (typeface3 == null) {
                typeface3 = this.y;
            }
            this.w = typeface3;
            Typeface typeface4 = this.A;
            if (typeface4 == null) {
                typeface4 = this.B;
            }
            this.z = typeface4;
            recalculate(true);
        }
    }

    public void recalculate() {
        recalculate(false);
    }

    public void setCollapsedAndExpandedTextColor(@l1b ColorStateList colorStateList) {
        if (this.o == colorStateList && this.n == colorStateList) {
            return;
        }
        this.o = colorStateList;
        this.n = colorStateList;
        recalculate();
    }

    public void setCollapsedBounds(int i, int i2, int i3, int i4) {
        if (rectEquals(this.h, i, i2, i3, i4)) {
            return;
        }
        this.h.set(i, i2, i3, i4);
        this.U = true;
    }

    public void setCollapsedTextAppearance(int i) {
        g1g g1gVar = new g1g(this.a.getContext(), i);
        if (g1gVar.getTextColor() != null) {
            this.o = g1gVar.getTextColor();
        }
        if (g1gVar.getTextSize() != 0.0f) {
            this.m = g1gVar.getTextSize();
        }
        ColorStateList colorStateList = g1gVar.c;
        if (colorStateList != null) {
            this.c0 = colorStateList;
        }
        this.a0 = g1gVar.h;
        this.b0 = g1gVar.i;
        this.Z = g1gVar.j;
        this.h0 = g1gVar.l;
        fo1 fo1Var = this.E;
        if (fo1Var != null) {
            fo1Var.cancel();
        }
        this.E = new fo1(new a(), g1gVar.getFallbackFont());
        g1gVar.getFontAsync(this.a.getContext(), this.E);
        recalculate();
    }

    public void setCollapsedTextColor(ColorStateList colorStateList) {
        if (this.o != colorStateList) {
            this.o = colorStateList;
            recalculate();
        }
    }

    public void setCollapsedTextGravity(int i) {
        if (this.k != i) {
            this.k = i;
            recalculate();
        }
    }

    public void setCollapsedTextSize(float f) {
        if (this.m != f) {
            this.m = f;
            recalculate();
        }
    }

    public void setCollapsedTypeface(Typeface typeface) {
        if (setCollapsedTypefaceInternal(typeface)) {
            recalculate();
        }
    }

    public void setCurrentOffsetY(int i) {
        this.f = i;
    }

    public void setExpandedBounds(int i, int i2, int i3, int i4) {
        if (rectEquals(this.g, i, i2, i3, i4)) {
            return;
        }
        this.g.set(i, i2, i3, i4);
        this.U = true;
    }

    public void setExpandedLetterSpacing(float f) {
        if (this.i0 != f) {
            this.i0 = f;
            recalculate();
        }
    }

    public void setExpandedTextAppearance(int i) {
        g1g g1gVar = new g1g(this.a.getContext(), i);
        if (g1gVar.getTextColor() != null) {
            this.n = g1gVar.getTextColor();
        }
        if (g1gVar.getTextSize() != 0.0f) {
            this.l = g1gVar.getTextSize();
        }
        ColorStateList colorStateList = g1gVar.c;
        if (colorStateList != null) {
            this.g0 = colorStateList;
        }
        this.e0 = g1gVar.h;
        this.f0 = g1gVar.i;
        this.d0 = g1gVar.j;
        this.i0 = g1gVar.l;
        fo1 fo1Var = this.D;
        if (fo1Var != null) {
            fo1Var.cancel();
        }
        this.D = new fo1(new b(), g1gVar.getFallbackFont());
        g1gVar.getFontAsync(this.a.getContext(), this.D);
        recalculate();
    }

    public void setExpandedTextColor(ColorStateList colorStateList) {
        if (this.n != colorStateList) {
            this.n = colorStateList;
            recalculate();
        }
    }

    public void setExpandedTextGravity(int i) {
        if (this.j != i) {
            this.j = i;
            recalculate();
        }
    }

    public void setExpandedTextSize(float f) {
        if (this.l != f) {
            this.l = f;
            recalculate();
        }
    }

    public void setExpandedTypeface(Typeface typeface) {
        if (setExpandedTypefaceInternal(typeface)) {
            recalculate();
        }
    }

    public void setExpansionFraction(float f) {
        float fClamp = hq9.clamp(f, 0.0f, 1.0f);
        if (fClamp != this.b) {
            this.b = fClamp;
            calculateCurrentOffsets();
        }
    }

    public void setFadeModeEnabled(boolean z) {
        this.c = z;
    }

    public void setFadeModeStartFraction(float f) {
        this.d = f;
        this.e = calculateFadeModeThresholdFraction();
    }

    @smd(23)
    public void setHyphenationFrequency(int i) {
        this.s0 = i;
    }

    @smd(23)
    public void setLineSpacingAdd(float f) {
        this.q0 = f;
    }

    @smd(23)
    public void setLineSpacingMultiplier(@it5(from = 0.0d) float f) {
        this.r0 = f;
    }

    public void setMaxLines(int i) {
        if (i != this.p0) {
            this.p0 = i;
            clearTexture();
            recalculate();
        }
    }

    public void setPositionInterpolator(TimeInterpolator timeInterpolator) {
        this.X = timeInterpolator;
        recalculate();
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z) {
        this.J = z;
    }

    public final boolean setState(int[] iArr) {
        this.T = iArr;
        if (!isStateful()) {
            return false;
        }
        recalculate();
        return true;
    }

    @smd(23)
    public void setStaticLayoutBuilderConfigurer(@l1b agf agfVar) {
        if (this.t0 != agfVar) {
            this.t0 = agfVar;
            recalculate(true);
        }
    }

    public void setText(@l1b CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.G, charSequence)) {
            this.G = charSequence;
            this.H = null;
            clearTexture();
            recalculate();
        }
    }

    public void setTextSizeInterpolator(TimeInterpolator timeInterpolator) {
        this.Y = timeInterpolator;
        recalculate();
    }

    public void setTitleTextEllipsize(@kya TextUtils.TruncateAt truncateAt) {
        this.F = truncateAt;
        recalculate();
    }

    public void setTypefaces(Typeface typeface) {
        boolean collapsedTypefaceInternal = setCollapsedTypefaceInternal(typeface);
        boolean expandedTypefaceInternal = setExpandedTypefaceInternal(typeface);
        if (collapsedTypefaceInternal || expandedTypefaceInternal) {
            recalculate();
        }
    }

    private void calculateUsingTextSize(float f, boolean z) {
        float f2;
        float f3;
        Typeface typeface;
        if (this.G == null) {
            return;
        }
        float fWidth = this.h.width();
        float fWidth2 = this.g.width();
        if (isClose(f, 1.0f)) {
            f2 = this.m;
            f3 = this.h0;
            this.N = 1.0f;
            typeface = this.w;
        } else {
            float f4 = this.l;
            float f5 = this.i0;
            Typeface typeface2 = this.z;
            if (isClose(f, 0.0f)) {
                this.N = 1.0f;
            } else {
                this.N = lerp(this.l, this.m, f, this.Y) / this.l;
            }
            float f6 = this.m / this.l;
            fWidth = (!z && fWidth2 * f6 > fWidth) ? Math.min(fWidth / f6, fWidth2) : fWidth2;
            f2 = f4;
            f3 = f5;
            typeface = typeface2;
        }
        boolean z2 = false;
        if (fWidth > 0.0f) {
            boolean z3 = this.O != f2;
            boolean z4 = this.j0 != f3;
            boolean z5 = this.C != typeface;
            StaticLayout staticLayout = this.k0;
            boolean z6 = z3 || z4 || (staticLayout != null && (fWidth > ((float) staticLayout.getWidth()) ? 1 : (fWidth == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z5 || this.U;
            this.O = f2;
            this.j0 = f3;
            this.C = typeface;
            this.U = false;
            this.V.setLinearText(this.N != 1.0f);
            z2 = z6;
        }
        if (this.H == null || z2) {
            this.V.setTextSize(this.O);
            this.V.setTypeface(this.C);
            this.V.setLetterSpacing(this.j0);
            this.I = calculateIsRtl(this.G);
            StaticLayout staticLayoutCreateStaticLayout = createStaticLayout(shouldDrawMultiline() ? this.p0 : 1, fWidth, this.I);
            this.k0 = staticLayoutCreateStaticLayout;
            this.H = staticLayoutCreateStaticLayout.getText();
        }
    }

    public void recalculate(boolean z) {
        if ((this.a.getHeight() <= 0 || this.a.getWidth() <= 0) && !z) {
            return;
        }
        calculateBaseOffsets(z);
        calculateCurrentOffsets();
    }

    public void setCollapsedBounds(@kya Rect rect) {
        setCollapsedBounds(rect.left, rect.top, rect.right, rect.bottom);
    }

    public void setExpandedBounds(@kya Rect rect) {
        setExpandedBounds(rect.left, rect.top, rect.right, rect.bottom);
    }
}
