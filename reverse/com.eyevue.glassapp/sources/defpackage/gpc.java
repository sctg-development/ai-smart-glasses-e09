package defpackage;

import android.os.Build;
import android.os.Trace;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public class gpc implements Spannable {
    public static final char e = '\n';
    public static final Object f = new Object();

    @k07("sLock")
    @kya
    public static Executor m;

    @kya
    public final Spannable a;

    @kya
    public final b b;

    @kya
    public final int[] c;

    @l1b
    public final PrecomputedText d;

    @smd(28)
    public static class a {
        private a() {
        }

        @la4
        public static Spannable a(PrecomputedText precomputedText) {
            return precomputedText;
        }
    }

    public static class c extends FutureTask<gpc> {

        public static class a implements Callable<gpc> {
            public b a;
            public CharSequence b;

            public a(@kya b bVar, @kya CharSequence charSequence) {
                this.a = bVar;
                this.b = charSequence;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public gpc call() throws Exception {
                return gpc.create(this.b, this.a);
            }
        }

        public c(@kya b bVar, @kya CharSequence charSequence) {
            super(new a(bVar, charSequence));
        }
    }

    private gpc(@kya CharSequence charSequence, @kya b bVar, @kya int[] iArr) {
        this.a = new SpannableString(charSequence);
        this.b = bVar;
        this.c = iArr;
        this.d = null;
    }

    @nrf({"WrongConstant"})
    public static gpc create(@kya CharSequence charSequence, @kya b bVar) {
        PrecomputedText.Params params;
        fqc.checkNotNull(charSequence);
        fqc.checkNotNull(bVar);
        try {
            Trace.beginSection("PrecomputedText");
            if (Build.VERSION.SDK_INT >= 29 && (params = bVar.e) != null) {
                return new gpc(PrecomputedText.create(charSequence, params), bVar);
            }
            ArrayList arrayList = new ArrayList();
            int length = charSequence.length();
            int i = 0;
            while (i < length) {
                int iIndexOf = TextUtils.indexOf(charSequence, '\n', i, length);
                i = iIndexOf < 0 ? length : iIndexOf + 1;
                arrayList.add(Integer.valueOf(i));
            }
            int[] iArr = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                iArr[i2] = ((Integer) arrayList.get(i2)).intValue();
            }
            StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), bVar.getTextPaint(), Integer.MAX_VALUE).setBreakStrategy(bVar.getBreakStrategy()).setHyphenationFrequency(bVar.getHyphenationFrequency()).setTextDirection(bVar.getTextDirection()).build();
            return new gpc(charSequence, bVar, iArr);
        } finally {
            Trace.endSection();
        }
    }

    @xzg
    public static Future<gpc> getTextFuture(@kya CharSequence charSequence, @kya b bVar, @l1b Executor executor) {
        c cVar = new c(bVar, charSequence);
        if (executor == null) {
            synchronized (f) {
                try {
                    if (m == null) {
                        m = Executors.newFixedThreadPool(1);
                    }
                    executor = m;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        executor.execute(cVar);
        return cVar;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        return this.a.charAt(i);
    }

    @nu7(from = 0)
    public int getParagraphCount() {
        return Build.VERSION.SDK_INT >= 29 ? this.d.getParagraphCount() : this.c.length;
    }

    @nu7(from = 0)
    public int getParagraphEnd(@nu7(from = 0) int i) {
        fqc.checkArgumentInRange(i, 0, getParagraphCount(), "paraIndex");
        return Build.VERSION.SDK_INT >= 29 ? this.d.getParagraphEnd(i) : this.c[i];
    }

    @nu7(from = 0)
    public int getParagraphStart(@nu7(from = 0) int i) {
        fqc.checkArgumentInRange(i, 0, getParagraphCount(), "paraIndex");
        if (Build.VERSION.SDK_INT >= 29) {
            return this.d.getParagraphStart(i);
        }
        if (i == 0) {
            return 0;
        }
        return this.c[i - 1];
    }

    @kya
    public b getParams() {
        return this.b;
    }

    @smd(28)
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @l1b
    public PrecomputedText getPrecomputedText() {
        if (yoc.a(this.a)) {
            return zoc.a(this.a);
        }
        return null;
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.a.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        return Build.VERSION.SDK_INT >= 29 ? (T[]) this.d.getSpans(i, i2, cls) : (T[]) this.a.getSpans(i, i2, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.a.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        return this.a.nextSpanTransition(i, i2, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.d.removeSpan(obj);
        } else {
            this.a.removeSpan(obj);
        }
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i, int i2, int i3) {
        if (obj instanceof MetricAffectingSpan) {
            throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
        }
        if (Build.VERSION.SDK_INT >= 29) {
            this.d.setSpan(obj, i, i2, i3);
        } else {
            this.a.setSpan(obj, i, i2, i3);
        }
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        return this.a.subSequence(i, i2);
    }

    @Override // java.lang.CharSequence
    @kya
    public String toString() {
        return this.a.toString();
    }

    @smd(28)
    private gpc(@kya PrecomputedText precomputedText, @kya b bVar) {
        this.a = a.a(precomputedText);
        this.b = bVar;
        this.c = null;
        this.d = Build.VERSION.SDK_INT < 29 ? null : precomputedText;
    }

    public static final class b {

        @kya
        public final TextPaint a;

        @l1b
        public final TextDirectionHeuristic b;
        public final int c;
        public final int d;
        public final PrecomputedText.Params e;

        public static class a {

            @kya
            public final TextPaint a;
            public int c = 1;
            public int d = 1;
            public TextDirectionHeuristic b = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public a(@kya TextPaint textPaint) {
                this.a = textPaint;
            }

            @kya
            public b build() {
                return new b(this.a, this.b, this.c, this.d);
            }

            @smd(23)
            public a setBreakStrategy(int i) {
                this.c = i;
                return this;
            }

            @smd(23)
            public a setHyphenationFrequency(int i) {
                this.d = i;
                return this;
            }

            public a setTextDirection(@kya TextDirectionHeuristic textDirectionHeuristic) {
                this.b = textDirectionHeuristic;
                return this;
            }
        }

        public b(@kya TextPaint textPaint, @kya TextDirectionHeuristic textDirectionHeuristic, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.e = ppc.a(textPaint).setBreakStrategy(i).setHyphenationFrequency(i2).setTextDirection(textDirectionHeuristic).build();
            } else {
                this.e = null;
            }
            this.a = textPaint;
            this.b = textDirectionHeuristic;
            this.c = i;
            this.d = i2;
        }

        public boolean equals(@l1b Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return equalsWithoutTextDirection(bVar) && this.b == bVar.getTextDirection();
        }

        @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
        public boolean equalsWithoutTextDirection(@kya b bVar) {
            if (this.c != bVar.getBreakStrategy() || this.d != bVar.getHyphenationFrequency() || this.a.getTextSize() != bVar.getTextPaint().getTextSize() || this.a.getTextScaleX() != bVar.getTextPaint().getTextScaleX() || this.a.getTextSkewX() != bVar.getTextPaint().getTextSkewX() || this.a.getLetterSpacing() != bVar.getTextPaint().getLetterSpacing() || !TextUtils.equals(this.a.getFontFeatureSettings(), bVar.getTextPaint().getFontFeatureSettings()) || this.a.getFlags() != bVar.getTextPaint().getFlags() || !this.a.getTextLocales().equals(bVar.getTextPaint().getTextLocales())) {
                return false;
            }
            if (this.a.getTypeface() == null) {
                return bVar.getTextPaint().getTypeface() == null;
            }
            return this.a.getTypeface().equals(bVar.getTextPaint().getTypeface());
        }

        @smd(23)
        public int getBreakStrategy() {
            return this.c;
        }

        @smd(23)
        public int getHyphenationFrequency() {
            return this.d;
        }

        @l1b
        public TextDirectionHeuristic getTextDirection() {
            return this.b;
        }

        @kya
        public TextPaint getTextPaint() {
            return this.a;
        }

        public int hashCode() {
            return w3b.hash(Float.valueOf(this.a.getTextSize()), Float.valueOf(this.a.getTextScaleX()), Float.valueOf(this.a.getTextSkewX()), Float.valueOf(this.a.getLetterSpacing()), Integer.valueOf(this.a.getFlags()), this.a.getTextLocales(), this.a.getTypeface(), Boolean.valueOf(this.a.isElegantTextHeight()), this.b, Integer.valueOf(this.c), Integer.valueOf(this.d));
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("{");
            sb.append("textSize=" + this.a.getTextSize());
            sb.append(", textScaleX=" + this.a.getTextScaleX());
            sb.append(", textSkewX=" + this.a.getTextSkewX());
            sb.append(", letterSpacing=" + this.a.getLetterSpacing());
            sb.append(", elegantTextHeight=" + this.a.isElegantTextHeight());
            sb.append(", textLocale=" + this.a.getTextLocales());
            sb.append(", typeface=" + this.a.getTypeface());
            sb.append(", variationSettings=" + this.a.getFontVariationSettings());
            sb.append(", textDir=" + this.b);
            sb.append(", breakStrategy=" + this.c);
            sb.append(", hyphenationFrequency=" + this.d);
            sb.append(qqh.e);
            return sb.toString();
        }

        @smd(28)
        public b(@kya PrecomputedText.Params params) {
            this.a = params.getTextPaint();
            this.b = params.getTextDirection();
            this.c = params.getBreakStrategy();
            this.d = params.getHyphenationFrequency();
            this.e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
