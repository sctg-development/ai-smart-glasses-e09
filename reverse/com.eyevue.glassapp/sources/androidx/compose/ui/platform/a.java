package androidx.compose.ui.platform;

import android.graphics.Rect;
import defpackage.d5g;
import defpackage.ddf;
import defpackage.dza;
import defpackage.hnd;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.see;
import defpackage.t08;
import defpackage.y6d;
import java.text.BreakIterator;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class a {
    public static final int a = 0;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.a$a, reason: collision with other inner class name */
    @ddf(parameters = 0)
    public static abstract class AbstractC0105a implements f {
        public static final int c = 8;
        public String a;

        @dza
        public final int[] b = new int[2];

        @k1b
        public final int[] a(int i, int i2) {
            if (i < 0 || i2 < 0 || i == i2) {
                return null;
            }
            int[] iArr = this.b;
            iArr[0] = i;
            iArr[1] = i2;
            return iArr;
        }

        @dza
        public final String b() {
            String str = this.a;
            if (str != null) {
                return str;
            }
            t08.throwUninitializedPropertyAccessException("text");
            return null;
        }

        public final void c(@dza String str) {
            this.a = str;
        }

        public void initialize(@dza String str) {
            c(str);
        }
    }

    @ddf(parameters = 0)
    public static class b extends AbstractC0105a {

        @dza
        public static final C0106a e = new C0106a(null);
        public static final int f = 8;

        @k1b
        public static b g;
        public BreakIterator d;

        /* JADX INFO: renamed from: androidx.compose.ui.platform.a$b$a, reason: collision with other inner class name */
        public static final class C0106a {
            public /* synthetic */ C0106a(oo3 oo3Var) {
                this();
            }

            @dza
            public final b getInstance(@dza Locale locale) {
                if (b.g == null) {
                    b.g = new b(locale, null);
                }
                b bVar = b.g;
                t08.checkNotNull(bVar, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator");
                return bVar;
            }

            private C0106a() {
            }
        }

        public /* synthetic */ b(Locale locale, oo3 oo3Var) {
            this(locale);
        }

        private final void onLocaleChanged(Locale locale) {
            this.d = BreakIterator.getCharacterInstance(locale);
        }

        @Override // androidx.compose.ui.platform.a.f
        @k1b
        public int[] following(int i) {
            int length = b().length();
            if (length <= 0 || i >= length) {
                return null;
            }
            if (i < 0) {
                i = 0;
            }
            do {
                BreakIterator breakIterator = this.d;
                if (breakIterator == null) {
                    t08.throwUninitializedPropertyAccessException("impl");
                    breakIterator = null;
                }
                if (breakIterator.isBoundary(i)) {
                    BreakIterator breakIterator2 = this.d;
                    if (breakIterator2 == null) {
                        t08.throwUninitializedPropertyAccessException("impl");
                        breakIterator2 = null;
                    }
                    int iFollowing = breakIterator2.following(i);
                    if (iFollowing == -1) {
                        return null;
                    }
                    return a(i, iFollowing);
                }
                BreakIterator breakIterator3 = this.d;
                if (breakIterator3 == null) {
                    t08.throwUninitializedPropertyAccessException("impl");
                    breakIterator3 = null;
                }
                i = breakIterator3.following(i);
            } while (i != -1);
            return null;
        }

        @Override // androidx.compose.ui.platform.a.AbstractC0105a
        public void initialize(@dza String str) {
            super.initialize(str);
            BreakIterator breakIterator = this.d;
            if (breakIterator == null) {
                t08.throwUninitializedPropertyAccessException("impl");
                breakIterator = null;
            }
            breakIterator.setText(str);
        }

        @Override // androidx.compose.ui.platform.a.f
        @k1b
        public int[] preceding(int i) {
            int length = b().length();
            if (length <= 0 || i <= 0) {
                return null;
            }
            if (i > length) {
                i = length;
            }
            do {
                BreakIterator breakIterator = this.d;
                if (breakIterator == null) {
                    t08.throwUninitializedPropertyAccessException("impl");
                    breakIterator = null;
                }
                if (breakIterator.isBoundary(i)) {
                    BreakIterator breakIterator2 = this.d;
                    if (breakIterator2 == null) {
                        t08.throwUninitializedPropertyAccessException("impl");
                        breakIterator2 = null;
                    }
                    int iPreceding = breakIterator2.preceding(i);
                    if (iPreceding == -1) {
                        return null;
                    }
                    return a(iPreceding, i);
                }
                BreakIterator breakIterator3 = this.d;
                if (breakIterator3 == null) {
                    t08.throwUninitializedPropertyAccessException("impl");
                    breakIterator3 = null;
                }
                i = breakIterator3.preceding(i);
            } while (i != -1);
            return null;
        }

        private b(Locale locale) {
            onLocaleChanged(locale);
        }
    }

    @ddf(parameters = 0)
    public static final class c extends AbstractC0105a {

        @k1b
        public static c g;
        public d5g d;

        @dza
        public static final C0107a e = new C0107a(null);
        public static final int f = 8;

        @dza
        public static final hnd h = hnd.Rtl;

        @dza
        public static final hnd i = hnd.Ltr;

        /* JADX INFO: renamed from: androidx.compose.ui.platform.a$c$a, reason: collision with other inner class name */
        public static final class C0107a {
            public /* synthetic */ C0107a(oo3 oo3Var) {
                this();
            }

            @dza
            public final c getInstance() {
                if (c.g == null) {
                    c.g = new c(null);
                }
                c cVar = c.g;
                t08.checkNotNull(cVar, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator");
                return cVar;
            }

            private C0107a() {
            }
        }

        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        private final int getLineEdgeIndex(int i2, hnd hndVar) {
            d5g d5gVar = this.d;
            d5g d5gVar2 = null;
            if (d5gVar == null) {
                t08.throwUninitializedPropertyAccessException("layoutResult");
                d5gVar = null;
            }
            int lineStart = d5gVar.getLineStart(i2);
            d5g d5gVar3 = this.d;
            if (d5gVar3 == null) {
                t08.throwUninitializedPropertyAccessException("layoutResult");
                d5gVar3 = null;
            }
            if (hndVar != d5gVar3.getParagraphDirection(lineStart)) {
                d5g d5gVar4 = this.d;
                if (d5gVar4 == null) {
                    t08.throwUninitializedPropertyAccessException("layoutResult");
                } else {
                    d5gVar2 = d5gVar4;
                }
                return d5gVar2.getLineStart(i2);
            }
            d5g d5gVar5 = this.d;
            if (d5gVar5 == null) {
                t08.throwUninitializedPropertyAccessException("layoutResult");
                d5gVar5 = null;
            }
            return d5g.getLineEnd$default(d5gVar5, i2, false, 2, null) - 1;
        }

        @Override // androidx.compose.ui.platform.a.f
        @k1b
        public int[] following(int i2) {
            int lineForOffset;
            if (b().length() <= 0 || i2 >= b().length()) {
                return null;
            }
            if (i2 < 0) {
                d5g d5gVar = this.d;
                if (d5gVar == null) {
                    t08.throwUninitializedPropertyAccessException("layoutResult");
                    d5gVar = null;
                }
                lineForOffset = d5gVar.getLineForOffset(0);
            } else {
                d5g d5gVar2 = this.d;
                if (d5gVar2 == null) {
                    t08.throwUninitializedPropertyAccessException("layoutResult");
                    d5gVar2 = null;
                }
                int lineForOffset2 = d5gVar2.getLineForOffset(i2);
                lineForOffset = getLineEdgeIndex(lineForOffset2, h) == i2 ? lineForOffset2 : lineForOffset2 + 1;
            }
            d5g d5gVar3 = this.d;
            if (d5gVar3 == null) {
                t08.throwUninitializedPropertyAccessException("layoutResult");
                d5gVar3 = null;
            }
            if (lineForOffset >= d5gVar3.getLineCount()) {
                return null;
            }
            return a(getLineEdgeIndex(lineForOffset, h), getLineEdgeIndex(lineForOffset, i) + 1);
        }

        public final void initialize(@dza String str, @dza d5g d5gVar) {
            c(str);
            this.d = d5gVar;
        }

        @Override // androidx.compose.ui.platform.a.f
        @k1b
        public int[] preceding(int i2) {
            int lineForOffset;
            if (b().length() <= 0 || i2 <= 0) {
                return null;
            }
            if (i2 > b().length()) {
                d5g d5gVar = this.d;
                if (d5gVar == null) {
                    t08.throwUninitializedPropertyAccessException("layoutResult");
                    d5gVar = null;
                }
                lineForOffset = d5gVar.getLineForOffset(b().length());
            } else {
                d5g d5gVar2 = this.d;
                if (d5gVar2 == null) {
                    t08.throwUninitializedPropertyAccessException("layoutResult");
                    d5gVar2 = null;
                }
                int lineForOffset2 = d5gVar2.getLineForOffset(i2);
                lineForOffset = getLineEdgeIndex(lineForOffset2, i) + 1 == i2 ? lineForOffset2 : lineForOffset2 - 1;
            }
            if (lineForOffset < 0) {
                return null;
            }
            return a(getLineEdgeIndex(lineForOffset, h), getLineEdgeIndex(lineForOffset, i) + 1);
        }

        private c() {
        }
    }

    @p9f({"SMAP\nAccessibilityIterators.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AccessibilityIterators.android.kt\nandroidx/compose/ui/platform/AccessibilityIterators$PageTextSegmentIterator\n+ 2 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,533:1\n26#2:534\n26#2:535\n*S KotlinDebug\n*F\n+ 1 AccessibilityIterators.android.kt\nandroidx/compose/ui/platform/AccessibilityIterators$PageTextSegmentIterator\n*L\n460#1:534\n494#1:535\n*E\n"})
    @ddf(parameters = 0)
    public static final class d extends AbstractC0105a {

        @k1b
        public static d i;
        public d5g d;
        public see e;

        @dza
        public Rect f;

        @dza
        public static final C0108a g = new C0108a(null);
        public static final int h = 8;

        @dza
        public static final hnd j = hnd.Rtl;

        @dza
        public static final hnd k = hnd.Ltr;

        /* JADX INFO: renamed from: androidx.compose.ui.platform.a$d$a, reason: collision with other inner class name */
        public static final class C0108a {
            public /* synthetic */ C0108a(oo3 oo3Var) {
                this();
            }

            @dza
            public final d getInstance() {
                if (d.i == null) {
                    d.i = new d(null);
                }
                d dVar = d.i;
                t08.checkNotNull(dVar, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator");
                return dVar;
            }

            private C0108a() {
            }
        }

        public /* synthetic */ d(oo3 oo3Var) {
            this();
        }

        private final int getLineEdgeIndex(int i2, hnd hndVar) {
            d5g d5gVar = this.d;
            d5g d5gVar2 = null;
            if (d5gVar == null) {
                t08.throwUninitializedPropertyAccessException("layoutResult");
                d5gVar = null;
            }
            int lineStart = d5gVar.getLineStart(i2);
            d5g d5gVar3 = this.d;
            if (d5gVar3 == null) {
                t08.throwUninitializedPropertyAccessException("layoutResult");
                d5gVar3 = null;
            }
            if (hndVar != d5gVar3.getParagraphDirection(lineStart)) {
                d5g d5gVar4 = this.d;
                if (d5gVar4 == null) {
                    t08.throwUninitializedPropertyAccessException("layoutResult");
                } else {
                    d5gVar2 = d5gVar4;
                }
                return d5gVar2.getLineStart(i2);
            }
            d5g d5gVar5 = this.d;
            if (d5gVar5 == null) {
                t08.throwUninitializedPropertyAccessException("layoutResult");
                d5gVar5 = null;
            }
            return d5g.getLineEnd$default(d5gVar5, i2, false, 2, null) - 1;
        }

        @Override // androidx.compose.ui.platform.a.f
        @k1b
        public int[] following(int i2) {
            int lineCount;
            d5g d5gVar = null;
            if (b().length() <= 0 || i2 >= b().length()) {
                return null;
            }
            try {
                see seeVar = this.e;
                if (seeVar == null) {
                    t08.throwUninitializedPropertyAccessException("node");
                    seeVar = null;
                }
                int iRound = Math.round(seeVar.getBoundsInRoot().getHeight());
                int iCoerceAtLeast = y6d.coerceAtLeast(0, i2);
                d5g d5gVar2 = this.d;
                if (d5gVar2 == null) {
                    t08.throwUninitializedPropertyAccessException("layoutResult");
                    d5gVar2 = null;
                }
                int lineForOffset = d5gVar2.getLineForOffset(iCoerceAtLeast);
                d5g d5gVar3 = this.d;
                if (d5gVar3 == null) {
                    t08.throwUninitializedPropertyAccessException("layoutResult");
                    d5gVar3 = null;
                }
                float lineTop = d5gVar3.getLineTop(lineForOffset) + iRound;
                d5g d5gVar4 = this.d;
                if (d5gVar4 == null) {
                    t08.throwUninitializedPropertyAccessException("layoutResult");
                    d5gVar4 = null;
                }
                d5g d5gVar5 = this.d;
                if (d5gVar5 == null) {
                    t08.throwUninitializedPropertyAccessException("layoutResult");
                    d5gVar5 = null;
                }
                if (lineTop < d5gVar4.getLineTop(d5gVar5.getLineCount() - 1)) {
                    d5g d5gVar6 = this.d;
                    if (d5gVar6 == null) {
                        t08.throwUninitializedPropertyAccessException("layoutResult");
                    } else {
                        d5gVar = d5gVar6;
                    }
                    lineCount = d5gVar.getLineForVerticalPosition(lineTop);
                } else {
                    d5g d5gVar7 = this.d;
                    if (d5gVar7 == null) {
                        t08.throwUninitializedPropertyAccessException("layoutResult");
                    } else {
                        d5gVar = d5gVar7;
                    }
                    lineCount = d5gVar.getLineCount();
                }
                return a(iCoerceAtLeast, getLineEdgeIndex(lineCount - 1, k) + 1);
            } catch (IllegalStateException unused) {
                return null;
            }
        }

        public final void initialize(@dza String str, @dza d5g d5gVar, @dza see seeVar) {
            c(str);
            this.d = d5gVar;
            this.e = seeVar;
        }

        @Override // androidx.compose.ui.platform.a.f
        @k1b
        public int[] preceding(int i2) {
            int lineForVerticalPosition;
            d5g d5gVar = null;
            if (b().length() <= 0 || i2 <= 0) {
                return null;
            }
            try {
                see seeVar = this.e;
                if (seeVar == null) {
                    t08.throwUninitializedPropertyAccessException("node");
                    seeVar = null;
                }
                int iRound = Math.round(seeVar.getBoundsInRoot().getHeight());
                int iCoerceAtMost = y6d.coerceAtMost(b().length(), i2);
                d5g d5gVar2 = this.d;
                if (d5gVar2 == null) {
                    t08.throwUninitializedPropertyAccessException("layoutResult");
                    d5gVar2 = null;
                }
                int lineForOffset = d5gVar2.getLineForOffset(iCoerceAtMost);
                d5g d5gVar3 = this.d;
                if (d5gVar3 == null) {
                    t08.throwUninitializedPropertyAccessException("layoutResult");
                    d5gVar3 = null;
                }
                float lineTop = d5gVar3.getLineTop(lineForOffset) - iRound;
                if (lineTop > 0.0f) {
                    d5g d5gVar4 = this.d;
                    if (d5gVar4 == null) {
                        t08.throwUninitializedPropertyAccessException("layoutResult");
                    } else {
                        d5gVar = d5gVar4;
                    }
                    lineForVerticalPosition = d5gVar.getLineForVerticalPosition(lineTop);
                } else {
                    lineForVerticalPosition = 0;
                }
                if (iCoerceAtMost == b().length() && lineForVerticalPosition < lineForOffset) {
                    lineForVerticalPosition++;
                }
                return a(getLineEdgeIndex(lineForVerticalPosition, j), iCoerceAtMost);
            } catch (IllegalStateException unused) {
                return null;
            }
        }

        private d() {
            this.f = new Rect();
        }
    }

    @ddf(parameters = 1)
    public static final class e extends AbstractC0105a {

        @dza
        public static final C0109a d = new C0109a(null);
        public static final int e = 0;

        @k1b
        public static e f;

        /* JADX INFO: renamed from: androidx.compose.ui.platform.a$e$a, reason: collision with other inner class name */
        public static final class C0109a {
            public /* synthetic */ C0109a(oo3 oo3Var) {
                this();
            }

            @dza
            public final e getInstance() {
                if (e.f == null) {
                    e.f = new e(null);
                }
                e eVar = e.f;
                t08.checkNotNull(eVar, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator");
                return eVar;
            }

            private C0109a() {
            }
        }

        public /* synthetic */ e(oo3 oo3Var) {
            this();
        }

        private final boolean isEndBoundary(int i) {
            return i > 0 && b().charAt(i + (-1)) != '\n' && (i == b().length() || b().charAt(i) == '\n');
        }

        private final boolean isStartBoundary(int i) {
            return b().charAt(i) != '\n' && (i == 0 || b().charAt(i - 1) == '\n');
        }

        @Override // androidx.compose.ui.platform.a.f
        @k1b
        public int[] following(int i) {
            int length = b().length();
            if (length <= 0 || i >= length) {
                return null;
            }
            if (i < 0) {
                i = 0;
            }
            while (i < length && b().charAt(i) == '\n' && !isStartBoundary(i)) {
                i++;
            }
            if (i >= length) {
                return null;
            }
            int i2 = i + 1;
            while (i2 < length && !isEndBoundary(i2)) {
                i2++;
            }
            return a(i, i2);
        }

        @Override // androidx.compose.ui.platform.a.f
        @k1b
        public int[] preceding(int i) {
            int length = b().length();
            if (length <= 0 || i <= 0) {
                return null;
            }
            if (i > length) {
                i = length;
            }
            while (i > 0 && b().charAt(i - 1) == '\n' && !isEndBoundary(i)) {
                i--;
            }
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            while (i2 > 0 && !isStartBoundary(i2)) {
                i2--;
            }
            return a(i2, i);
        }

        private e() {
        }
    }

    public interface f {
        @k1b
        int[] following(int i);

        @k1b
        int[] preceding(int i);
    }

    @ddf(parameters = 0)
    public static final class g extends AbstractC0105a {

        @dza
        public static final C0110a e = new C0110a(null);
        public static final int f = 8;

        @k1b
        public static g g;
        public BreakIterator d;

        /* JADX INFO: renamed from: androidx.compose.ui.platform.a$g$a, reason: collision with other inner class name */
        public static final class C0110a {
            public /* synthetic */ C0110a(oo3 oo3Var) {
                this();
            }

            @dza
            public final g getInstance(@dza Locale locale) {
                if (g.g == null) {
                    g.g = new g(locale, null);
                }
                g gVar = g.g;
                t08.checkNotNull(gVar, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator");
                return gVar;
            }

            private C0110a() {
            }
        }

        public /* synthetic */ g(Locale locale, oo3 oo3Var) {
            this(locale);
        }

        private final boolean isEndBoundary(int i) {
            return i > 0 && isLetterOrDigit(i + (-1)) && (i == b().length() || !isLetterOrDigit(i));
        }

        private final boolean isLetterOrDigit(int i) {
            if (i < 0 || i >= b().length()) {
                return false;
            }
            return Character.isLetterOrDigit(b().codePointAt(i));
        }

        private final boolean isStartBoundary(int i) {
            return isLetterOrDigit(i) && (i == 0 || !isLetterOrDigit(i - 1));
        }

        private final void onLocaleChanged(Locale locale) {
            this.d = BreakIterator.getWordInstance(locale);
        }

        @Override // androidx.compose.ui.platform.a.f
        @k1b
        public int[] following(int i) {
            if (b().length() <= 0 || i >= b().length()) {
                return null;
            }
            if (i < 0) {
                i = 0;
            }
            while (!isLetterOrDigit(i) && !isStartBoundary(i)) {
                BreakIterator breakIterator = this.d;
                if (breakIterator == null) {
                    t08.throwUninitializedPropertyAccessException("impl");
                    breakIterator = null;
                }
                i = breakIterator.following(i);
                if (i == -1) {
                    return null;
                }
            }
            BreakIterator breakIterator2 = this.d;
            if (breakIterator2 == null) {
                t08.throwUninitializedPropertyAccessException("impl");
                breakIterator2 = null;
            }
            int iFollowing = breakIterator2.following(i);
            if (iFollowing == -1 || !isEndBoundary(iFollowing)) {
                return null;
            }
            return a(i, iFollowing);
        }

        @Override // androidx.compose.ui.platform.a.AbstractC0105a
        public void initialize(@dza String str) {
            super.initialize(str);
            BreakIterator breakIterator = this.d;
            if (breakIterator == null) {
                t08.throwUninitializedPropertyAccessException("impl");
                breakIterator = null;
            }
            breakIterator.setText(str);
        }

        @Override // androidx.compose.ui.platform.a.f
        @k1b
        public int[] preceding(int i) {
            int length = b().length();
            if (length <= 0 || i <= 0) {
                return null;
            }
            if (i > length) {
                i = length;
            }
            while (i > 0 && !isLetterOrDigit(i - 1) && !isEndBoundary(i)) {
                BreakIterator breakIterator = this.d;
                if (breakIterator == null) {
                    t08.throwUninitializedPropertyAccessException("impl");
                    breakIterator = null;
                }
                i = breakIterator.preceding(i);
                if (i == -1) {
                    return null;
                }
            }
            BreakIterator breakIterator2 = this.d;
            if (breakIterator2 == null) {
                t08.throwUninitializedPropertyAccessException("impl");
                breakIterator2 = null;
            }
            int iPreceding = breakIterator2.preceding(i);
            if (iPreceding == -1 || !isStartBoundary(iPreceding)) {
                return null;
            }
            return a(iPreceding, i);
        }

        private g(Locale locale) {
            onLocaleChanged(locale);
        }
    }
}
