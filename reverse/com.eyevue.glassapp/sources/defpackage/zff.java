package defpackage;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class zff {
    public static final int o = 1;
    public static final float p = 0.0f;
    public static final float q = 1.0f;
    public static final String r = "android.text.TextDirectionHeuristic";
    public static final String s = "android.text.TextDirectionHeuristics";
    public static final String t = "LTR";
    public static final String u = "RTL";
    public static boolean v;

    @l1b
    public static Constructor<StaticLayout> w;

    @l1b
    public static Object x;
    public CharSequence a;
    public final TextPaint b;
    public final int c;
    public int e;
    public boolean l;

    @l1b
    public agf n;
    public int d = 0;
    public Layout.Alignment f = Layout.Alignment.ALIGN_NORMAL;
    public int g = Integer.MAX_VALUE;
    public float h = 0.0f;
    public float i = 1.0f;
    public int j = o;
    public boolean k = true;

    @l1b
    public TextUtils.TruncateAt m = null;

    public static class a extends Exception {
        public a(Throwable th) {
            super("Error thrown initializing StaticLayout " + th.getMessage(), th);
        }
    }

    private zff(CharSequence charSequence, TextPaint textPaint, int i) {
        this.a = charSequence;
        this.b = textPaint;
        this.c = i;
        this.e = charSequence.length();
    }

    private void createConstructorWithReflection() throws a {
        if (v) {
            return;
        }
        try {
            x = this.l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
            Class cls = Integer.TYPE;
            Class cls2 = Float.TYPE;
            Constructor<StaticLayout> declaredConstructor = StaticLayout.class.getDeclaredConstructor(CharSequence.class, cls, cls, TextPaint.class, cls, Layout.Alignment.class, TextDirectionHeuristic.class, cls2, cls2, Boolean.TYPE, TextUtils.TruncateAt.class, cls, cls);
            w = declaredConstructor;
            declaredConstructor.setAccessible(true);
            v = true;
        } catch (Exception e) {
            throw new a(e);
        }
    }

    @kya
    public static zff obtain(@kya CharSequence charSequence, @kya TextPaint textPaint, @nu7(from = 0) int i) {
        return new zff(charSequence, textPaint, i);
    }

    public StaticLayout build() throws a {
        if (this.a == null) {
            this.a = "";
        }
        int iMax = Math.max(0, this.c);
        CharSequence charSequenceEllipsize = this.a;
        if (this.g == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, this.b, iMax, this.m);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.e);
        this.e = iMin;
        if (this.l && this.g == 1) {
            this.f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, this.d, iMin, this.b, iMax);
        builderObtain.setAlignment(this.f);
        builderObtain.setIncludePad(this.k);
        builderObtain.setTextDirection(this.l ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.m;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.g);
        float f = this.h;
        if (f != 0.0f || this.i != 1.0f) {
            builderObtain.setLineSpacing(f, this.i);
        }
        if (this.g > 1) {
            builderObtain.setHyphenationFrequency(this.j);
        }
        agf agfVar = this.n;
        if (agfVar != null) {
            agfVar.configure(builderObtain);
        }
        return builderObtain.build();
    }

    @vn1
    @kya
    public zff setAlignment(@kya Layout.Alignment alignment) {
        this.f = alignment;
        return this;
    }

    @vn1
    @kya
    public zff setEllipsize(@l1b TextUtils.TruncateAt truncateAt) {
        this.m = truncateAt;
        return this;
    }

    @vn1
    @kya
    public zff setEnd(@nu7(from = 0) int i) {
        this.e = i;
        return this;
    }

    @vn1
    @kya
    public zff setHyphenationFrequency(int i) {
        this.j = i;
        return this;
    }

    @vn1
    @kya
    public zff setIncludePad(boolean z) {
        this.k = z;
        return this;
    }

    public zff setIsRtl(boolean z) {
        this.l = z;
        return this;
    }

    @vn1
    @kya
    public zff setLineSpacing(float f, float f2) {
        this.h = f;
        this.i = f2;
        return this;
    }

    @vn1
    @kya
    public zff setMaxLines(@nu7(from = 0) int i) {
        this.g = i;
        return this;
    }

    @vn1
    @kya
    public zff setStart(@nu7(from = 0) int i) {
        this.d = i;
        return this;
    }

    @vn1
    @kya
    public zff setStaticLayoutBuilderConfigurer(@l1b agf agfVar) {
        this.n = agfVar;
        return this;
    }
}
