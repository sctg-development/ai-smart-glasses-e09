package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.style.ReplacementSpan;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nPlaceholderSpan.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlaceholderSpan.android.kt\nandroidx/compose/ui/text/android/style/PlaceholderSpan\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,186:1\n1#2:187\n*E\n"})
public final class jfc extends ReplacementSpan {

    @dza
    public static final a L = new a(null);
    public static final int M = 8;
    public static final int N = 0;
    public static final int Q = 1;
    public static final int X = 2;
    public static final int Y = 3;
    public static final int Z = 4;
    public static final int g1 = 5;
    public static final int h1 = 6;
    public static final int i1 = 0;
    public static final int j1 = 1;
    public static final int k1 = 2;
    public int C;
    public int F;
    public boolean H;
    public final float a;
    public final int b;
    public final float c;
    public final int d;
    public final float e;
    public final int f;
    public Paint.FontMetricsInt m;

    public static final class a {

        /* JADX INFO: renamed from: jfc$a$a, reason: collision with other inner class name */
        @Retention(RetentionPolicy.SOURCE)
        @aqd(mz.SOURCE)
        public @interface InterfaceC0447a {
        }

        @Retention(RetentionPolicy.SOURCE)
        @aqd(mz.SOURCE)
        public @interface b {
        }

        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public jfc(float f, int i, float f2, int i2, float f3, int i3) {
        this.a = f;
        this.b = i;
        this.c = f2;
        this.d = i2;
        this.e = f3;
        this.f = i3;
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(@dza Canvas canvas, @k1b CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, @dza Paint paint) {
    }

    @dza
    public final Paint.FontMetricsInt getFontMetrics() {
        Paint.FontMetricsInt fontMetricsInt = this.m;
        if (fontMetricsInt != null) {
            return fontMetricsInt;
        }
        t08.throwUninitializedPropertyAccessException("fontMetrics");
        return null;
    }

    public final int getHeightPx() {
        if (this.H) {
            return this.F;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
    }

    @Override // android.text.style.ReplacementSpan
    @nrf({"DocumentExceptions"})
    public int getSize(@dza Paint paint, @k1b CharSequence charSequence, int i, int i2, @k1b Paint.FontMetricsInt fontMetricsInt) {
        float f;
        int iCeilToInt;
        this.H = true;
        float textSize = paint.getTextSize();
        this.m = paint.getFontMetricsInt();
        if (getFontMetrics().descent <= getFontMetrics().ascent) {
            throw new IllegalArgumentException("Invalid fontMetrics: line height can not be negative.");
        }
        int i3 = this.b;
        if (i3 == 0) {
            f = this.a * this.e;
        } else {
            if (i3 != 1) {
                throw new IllegalArgumentException("Unsupported unit.");
            }
            f = this.a * textSize;
        }
        this.C = kfc.ceilToInt(f);
        int i4 = this.d;
        if (i4 == 0) {
            iCeilToInt = kfc.ceilToInt(this.c * this.e);
        } else {
            if (i4 != 1) {
                throw new IllegalArgumentException("Unsupported unit.");
            }
            iCeilToInt = kfc.ceilToInt(this.c * textSize);
        }
        this.F = iCeilToInt;
        if (fontMetricsInt != null) {
            fontMetricsInt.ascent = getFontMetrics().ascent;
            fontMetricsInt.descent = getFontMetrics().descent;
            fontMetricsInt.leading = getFontMetrics().leading;
            switch (this.f) {
                case 0:
                    if (fontMetricsInt.ascent > (-getHeightPx())) {
                        fontMetricsInt.ascent = -getHeightPx();
                    }
                    break;
                case 1:
                case 4:
                    if (fontMetricsInt.ascent + getHeightPx() > fontMetricsInt.descent) {
                        fontMetricsInt.descent = fontMetricsInt.ascent + getHeightPx();
                    }
                    break;
                case 2:
                case 5:
                    if (fontMetricsInt.ascent > fontMetricsInt.descent - getHeightPx()) {
                        fontMetricsInt.ascent = fontMetricsInt.descent - getHeightPx();
                    }
                    break;
                case 3:
                case 6:
                    if (fontMetricsInt.descent - fontMetricsInt.ascent < getHeightPx()) {
                        int heightPx = fontMetricsInt.ascent - ((getHeightPx() - (fontMetricsInt.descent - fontMetricsInt.ascent)) / 2);
                        fontMetricsInt.ascent = heightPx;
                        fontMetricsInt.descent = heightPx + getHeightPx();
                    }
                    break;
                default:
                    throw new IllegalArgumentException("Unknown verticalAlign.");
            }
            fontMetricsInt.top = Math.min(getFontMetrics().top, fontMetricsInt.ascent);
            fontMetricsInt.bottom = Math.max(getFontMetrics().bottom, fontMetricsInt.descent);
        }
        return getWidthPx();
    }

    public final int getVerticalAlign() {
        return this.f;
    }

    public final int getWidthPx() {
        if (this.H) {
            return this.C;
        }
        throw new IllegalStateException("PlaceholderSpan is not laid out yet.");
    }
}
