package defpackage;

import android.text.Layout;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
public final class mtg {
    public static final int A = 3;
    public static final int B = 1;
    public static final int C = 2;
    public static final int D = 3;
    public static final int E = 0;
    public static final int F = 1;
    public static final int G = 1;
    public static final int H = 2;
    public static final int I = 3;
    public static final int J = 4;
    public static final int v = -1;
    public static final float w = Float.MAX_VALUE;
    public static final int x = 0;
    public static final int y = 1;
    public static final int z = 2;

    @l1b
    public String a;
    public int b;
    public boolean c;
    public int d;
    public boolean e;
    public float k;

    @l1b
    public String l;

    @l1b
    public Layout.Alignment o;

    @l1b
    public Layout.Alignment p;

    @l1b
    public b2g r;

    @l1b
    public String t;

    @l1b
    public String u;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public int m = -1;
    public int n = -1;
    public int q = -1;
    public float s = Float.MAX_VALUE;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    @vn1
    public mtg chain(@l1b mtg mtgVar) {
        return inherit(mtgVar, true);
    }

    public int getBackgroundColor() {
        if (this.e) {
            return this.d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    @l1b
    public String getExtent() {
        return this.u;
    }

    public int getFontColor() {
        if (this.c) {
            return this.b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    @l1b
    public String getFontFamily() {
        return this.a;
    }

    public float getFontSize() {
        return this.k;
    }

    public int getFontSizeUnit() {
        return this.j;
    }

    @l1b
    public String getId() {
        return this.l;
    }

    @l1b
    public Layout.Alignment getMultiRowAlign() {
        return this.p;
    }

    @l1b
    public String getOrigin() {
        return this.t;
    }

    public int getRubyPosition() {
        return this.n;
    }

    public int getRubyType() {
        return this.m;
    }

    public float getShearPercentage() {
        return this.s;
    }

    public int getStyle() {
        int i = this.h;
        if (i == -1 && this.i == -1) {
            return -1;
        }
        return (i == 1 ? 1 : 0) | (this.i == 1 ? 2 : 0);
    }

    @l1b
    public Layout.Alignment getTextAlign() {
        return this.o;
    }

    public boolean getTextCombine() {
        return this.q == 1;
    }

    @l1b
    public b2g getTextEmphasis() {
        return this.r;
    }

    public boolean hasBackgroundColor() {
        return this.e;
    }

    public boolean hasFontColor() {
        return this.c;
    }

    @vn1
    public mtg inherit(@l1b mtg mtgVar) {
        return inherit(mtgVar, false);
    }

    public boolean isLinethrough() {
        return this.f == 1;
    }

    public boolean isUnderline() {
        return this.g == 1;
    }

    @vn1
    public mtg setBackgroundColor(int i) {
        this.d = i;
        this.e = true;
        return this;
    }

    @vn1
    public mtg setBold(boolean z2) {
        this.h = z2 ? 1 : 0;
        return this;
    }

    @vn1
    public mtg setExtent(@l1b String str) {
        this.u = str;
        return this;
    }

    @vn1
    public mtg setFontColor(int i) {
        this.b = i;
        this.c = true;
        return this;
    }

    @vn1
    public mtg setFontFamily(@l1b String str) {
        this.a = str;
        return this;
    }

    @vn1
    public mtg setFontSize(float f) {
        this.k = f;
        return this;
    }

    @vn1
    public mtg setFontSizeUnit(int i) {
        this.j = i;
        return this;
    }

    @vn1
    public mtg setId(@l1b String str) {
        this.l = str;
        return this;
    }

    @vn1
    public mtg setItalic(boolean z2) {
        this.i = z2 ? 1 : 0;
        return this;
    }

    @vn1
    public mtg setLinethrough(boolean z2) {
        this.f = z2 ? 1 : 0;
        return this;
    }

    @vn1
    public mtg setMultiRowAlign(@l1b Layout.Alignment alignment) {
        this.p = alignment;
        return this;
    }

    @vn1
    public mtg setOrigin(@l1b String str) {
        this.t = str;
        return this;
    }

    @vn1
    public mtg setRubyPosition(int i) {
        this.n = i;
        return this;
    }

    @vn1
    public mtg setRubyType(int i) {
        this.m = i;
        return this;
    }

    @vn1
    public mtg setShearPercentage(float f) {
        this.s = f;
        return this;
    }

    @vn1
    public mtg setTextAlign(@l1b Layout.Alignment alignment) {
        this.o = alignment;
        return this;
    }

    @vn1
    public mtg setTextCombine(boolean z2) {
        this.q = z2 ? 1 : 0;
        return this;
    }

    @vn1
    public mtg setTextEmphasis(@l1b b2g b2gVar) {
        this.r = b2gVar;
        return this;
    }

    @vn1
    public mtg setUnderline(boolean z2) {
        this.g = z2 ? 1 : 0;
        return this;
    }

    @vn1
    private mtg inherit(@l1b mtg mtgVar, boolean z2) {
        int i;
        Layout.Alignment alignment;
        Layout.Alignment alignment2;
        String str;
        if (mtgVar != null) {
            if (!this.c && mtgVar.c) {
                setFontColor(mtgVar.b);
            }
            if (this.h == -1) {
                this.h = mtgVar.h;
            }
            if (this.i == -1) {
                this.i = mtgVar.i;
            }
            if (this.a == null && (str = mtgVar.a) != null) {
                this.a = str;
            }
            if (this.f == -1) {
                this.f = mtgVar.f;
            }
            if (this.g == -1) {
                this.g = mtgVar.g;
            }
            if (this.n == -1) {
                this.n = mtgVar.n;
            }
            if (this.o == null && (alignment2 = mtgVar.o) != null) {
                this.o = alignment2;
            }
            if (this.p == null && (alignment = mtgVar.p) != null) {
                this.p = alignment;
            }
            if (this.q == -1) {
                this.q = mtgVar.q;
            }
            if (this.j == -1) {
                this.j = mtgVar.j;
                this.k = mtgVar.k;
            }
            if (this.r == null) {
                this.r = mtgVar.r;
            }
            if (this.s == Float.MAX_VALUE) {
                this.s = mtgVar.s;
            }
            if (this.t == null) {
                this.t = mtgVar.t;
            }
            if (this.u == null) {
                this.u = mtgVar.u;
            }
            if (z2 && !this.e && mtgVar.e) {
                setBackgroundColor(mtgVar.d);
            }
            if (z2 && this.m == -1 && (i = mtgVar.m) != -1) {
                this.m = i;
            }
        }
        return this;
    }
}
