package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nRegex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Regex.kt\nkotlin/text/Regex\n+ 2 Regex.kt\nkotlin/text/RegexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,397:1\n22#2,3:398\n1#3:401\n*S KotlinDebug\n*F\n+ 1 Regex.kt\nkotlin/text/Regex\n*L\n103#1:398,3\n*E\n"})
public final class med implements Serializable {

    @dza
    public static final a c = new a(null);

    @dza
    public final Pattern a;

    @k1b
    public Set<? extends sed> b;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int ensureUnicodeCase(int i) {
            return (i & 2) != 0 ? i | 64 : i;
        }

        @dza
        public final String escape(@dza String str) {
            t08.checkNotNullParameter(str, "literal");
            String strQuote = Pattern.quote(str);
            t08.checkNotNullExpressionValue(strQuote, "quote(...)");
            return strQuote;
        }

        @dza
        public final String escapeReplacement(@dza String str) {
            t08.checkNotNullParameter(str, "literal");
            String strQuoteReplacement = Matcher.quoteReplacement(str);
            t08.checkNotNullExpressionValue(strQuoteReplacement, "quoteReplacement(...)");
            return strQuoteReplacement;
        }

        @dza
        public final med fromLiteral(@dza String str) {
            t08.checkNotNullParameter(str, "literal");
            return new med(str, sed.e);
        }

        private a() {
        }
    }

    public static final class b implements Serializable {

        @dza
        public static final a c = new a(null);
        private static final long serialVersionUID = 0;

        @dza
        public final String a;
        public final int b;

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            private a() {
            }
        }

        public b(@dza String str, int i) {
            t08.checkNotNullParameter(str, "pattern");
            this.a = str;
            this.b = i;
        }

        private final Object readResolve() {
            Pattern patternCompile = Pattern.compile(this.a, this.b);
            t08.checkNotNullExpressionValue(patternCompile, "compile(...)");
            return new med(patternCompile);
        }

        public final int getFlags() {
            return this.b;
        }

        @dza
        public final String getPattern() {
            return this.a;
        }
    }

    public /* synthetic */ class c extends eo6 implements gm6<mi9, mi9> {
        public static final c a = new c();

        public c() {
            super(1, mi9.class, v85.b, "next()Lkotlin/text/MatchResult;", 0);
        }

        @Override // defpackage.gm6
        public final mi9 invoke(mi9 mi9Var) {
            t08.checkNotNullParameter(mi9Var, "p0");
            return mi9Var.next();
        }
    }

    public static final class d implements gm6<sed, Boolean> {
        public final /* synthetic */ int a;

        public d(int i) {
            this.a = i;
        }

        @Override // defpackage.gm6
        public final Boolean invoke(sed sedVar) {
            sed sedVar2 = sedVar;
            return Boolean.valueOf((this.a & sedVar2.getMask()) == sedVar2.getValue());
        }
    }

    @si3(c = "kotlin.text.Regex$splitToSequence$1", f = "Regex.kt", i = {1, 1, 1}, l = {275, 283, 287}, m = "invokeSuspend", n = {"$this$sequence", "matcher", "splitCount"}, s = {"L$0", "L$1", "I$0"})
    public static final class e extends jpd implements wm6<age<? super String>, uy2<? super u1h>, Object> {
        public Object a;
        public int b;
        public int c;
        public /* synthetic */ Object d;
        public final /* synthetic */ CharSequence f;
        public final /* synthetic */ int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(CharSequence charSequence, int i, uy2<? super e> uy2Var) {
            super(2, uy2Var);
            this.f = charSequence;
            this.m = i;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            e eVar = med.this.new e(this.f, this.m, uy2Var);
            eVar.d = obj;
            return eVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(age<? super String> ageVar, uy2<? super u1h> uy2Var) {
            return ((e) create(ageVar, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0070 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x007b  */
        /* JADX WARN: Code duplicated, block: B:27:0x009c A[RETURN] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x006e -> B:21:0x0071). Please report as a decompilation issue!!! */
        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            age ageVar;
            Matcher matcher;
            int i;
            String string;
            String string2;
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i2 = this.c;
            if (i2 == 0) {
                opd.throwOnFailure(obj);
                age ageVar2 = (age) this.d;
                Matcher matcher2 = med.this.a.matcher(this.f);
                if (this.m != 1 && matcher2.find()) {
                    int iEnd = 0;
                    ageVar = ageVar2;
                    matcher = matcher2;
                    i = 0;
                    string = this.f.subSequence(iEnd, matcher.start()).toString();
                    this.d = ageVar;
                    this.a = matcher;
                    this.b = i;
                    this.c = 2;
                    if (ageVar.yield(string, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    iEnd = matcher.end();
                    i++;
                    if (i != this.m - 1) {
                    }
                    CharSequence charSequence = this.f;
                    string2 = charSequence.subSequence(iEnd, charSequence.length()).toString();
                    this.d = null;
                    this.a = null;
                    this.c = 3;
                    if (ageVar.yield(string2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return u1h.a;
                }
                String string3 = this.f.toString();
                this.c = 1;
                if (ageVar2.yield(string3, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    if (i2 == 2) {
                        i = this.b;
                        Matcher matcher3 = (Matcher) this.a;
                        ageVar = (age) this.d;
                        opd.throwOnFailure(obj);
                        matcher = matcher3;
                        iEnd = matcher.end();
                        i++;
                        if (i != this.m - 1 || !matcher.find()) {
                            CharSequence charSequence2 = this.f;
                            string2 = charSequence2.subSequence(iEnd, charSequence2.length()).toString();
                            this.d = null;
                            this.a = null;
                            this.c = 3;
                            if (ageVar.yield(string2, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        string = this.f.subSequence(iEnd, matcher.start()).toString();
                        this.d = ageVar;
                        this.a = matcher;
                        this.b = i;
                        this.c = 2;
                        if (ageVar.yield(string, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        iEnd = matcher.end();
                        i++;
                        if (i != this.m - 1) {
                        }
                        CharSequence charSequence3 = this.f;
                        string2 = charSequence3.subSequence(iEnd, charSequence3.length()).toString();
                        this.d = null;
                        this.a = null;
                        this.c = 3;
                        if (ageVar.yield(string2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    return u1h.a;
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    @o1d
    public med(@dza Pattern pattern) {
        t08.checkNotNullParameter(pattern, "nativePattern");
        this.a = pattern;
    }

    public static /* synthetic */ mi9 find$default(med medVar, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return medVar.find(charSequence, i);
    }

    public static /* synthetic */ yfe findAll$default(med medVar, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return medVar.findAll(charSequence, i);
    }

    public static /* synthetic */ List split$default(med medVar, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return medVar.split(charSequence, i);
    }

    public static /* synthetic */ yfe splitToSequence$default(med medVar, CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return medVar.splitToSequence(charSequence, i);
    }

    private final Object writeReplace() {
        String strPattern = this.a.pattern();
        t08.checkNotNullExpressionValue(strPattern, "pattern(...)");
        return new b(strPattern, this.a.flags());
    }

    public final boolean containsMatchIn(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "input");
        return this.a.matcher(charSequence).find();
    }

    @k1b
    public final mi9 find(@dza CharSequence charSequence, int i) {
        t08.checkNotNullParameter(charSequence, "input");
        Matcher matcher = this.a.matcher(charSequence);
        t08.checkNotNullExpressionValue(matcher, "matcher(...)");
        return red.findNext(matcher, i, charSequence);
    }

    @dza
    public final yfe<mi9> findAll(@dza final CharSequence charSequence, final int i) {
        t08.checkNotNullParameter(charSequence, "input");
        if (i >= 0 && i <= charSequence.length()) {
            return kge.generateSequence(new dm6() { // from class: led
                @Override // defpackage.dm6
                public final Object invoke() {
                    return this.a.find(charSequence, i);
                }
            }, (gm6) c.a);
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: " + i + ", input length: " + charSequence.length());
    }

    @dza
    public final Set<sed> getOptions() {
        Set set = this.b;
        if (set != null) {
            return set;
        }
        int iFlags = this.a.flags();
        EnumSet enumSetAllOf = EnumSet.allOf(sed.class);
        t08.checkNotNull(enumSetAllOf);
        y82.retainAll(enumSetAllOf, new d(iFlags));
        Set<sed> setUnmodifiableSet = Collections.unmodifiableSet(enumSetAllOf);
        t08.checkNotNullExpressionValue(setUnmodifiableSet, "unmodifiableSet(...)");
        this.b = setUnmodifiableSet;
        return setUnmodifiableSet;
    }

    @dza
    public final String getPattern() {
        String strPattern = this.a.pattern();
        t08.checkNotNullExpressionValue(strPattern, "pattern(...)");
        return strPattern;
    }

    @noh(markerClass = {l65.class})
    @nxe(version = "1.7")
    @k1b
    public final mi9 matchAt(@dza CharSequence charSequence, int i) {
        t08.checkNotNullParameter(charSequence, "input");
        Matcher matcherRegion = this.a.matcher(charSequence).useAnchoringBounds(false).useTransparentBounds(true).region(i, charSequence.length());
        if (!matcherRegion.lookingAt()) {
            return null;
        }
        t08.checkNotNull(matcherRegion);
        return new qi9(matcherRegion, charSequence);
    }

    @k1b
    public final mi9 matchEntire(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "input");
        Matcher matcher = this.a.matcher(charSequence);
        t08.checkNotNullExpressionValue(matcher, "matcher(...)");
        return red.matchEntire(matcher, charSequence);
    }

    public final boolean matches(@dza CharSequence charSequence) {
        t08.checkNotNullParameter(charSequence, "input");
        return this.a.matcher(charSequence).matches();
    }

    @noh(markerClass = {l65.class})
    @nxe(version = "1.7")
    public final boolean matchesAt(@dza CharSequence charSequence, int i) {
        t08.checkNotNullParameter(charSequence, "input");
        return this.a.matcher(charSequence).useAnchoringBounds(false).useTransparentBounds(true).region(i, charSequence.length()).lookingAt();
    }

    @dza
    public final String replace(@dza CharSequence charSequence, @dza String str) {
        t08.checkNotNullParameter(charSequence, "input");
        t08.checkNotNullParameter(str, "replacement");
        String strReplaceAll = this.a.matcher(charSequence).replaceAll(str);
        t08.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    @dza
    public final String replaceFirst(@dza CharSequence charSequence, @dza String str) {
        t08.checkNotNullParameter(charSequence, "input");
        t08.checkNotNullParameter(str, "replacement");
        String strReplaceFirst = this.a.matcher(charSequence).replaceFirst(str);
        t08.checkNotNullExpressionValue(strReplaceFirst, "replaceFirst(...)");
        return strReplaceFirst;
    }

    @dza
    public final List<String> split(@dza CharSequence charSequence, int i) {
        t08.checkNotNullParameter(charSequence, "input");
        zlf.requireNonNegativeLimit(i);
        Matcher matcher = this.a.matcher(charSequence);
        if (i == 1 || !matcher.find()) {
            return s82.listOf(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(i > 0 ? y6d.coerceAtMost(i, 10) : 10);
        int i2 = i - 1;
        int iEnd = 0;
        do {
            arrayList.add(charSequence.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i2 >= 0 && arrayList.size() == i2) {
                break;
            }
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(iEnd, charSequence.length()).toString());
        return arrayList;
    }

    @dza
    @noh(markerClass = {l65.class})
    @nxe(version = "1.6")
    public final yfe<String> splitToSequence(@dza CharSequence charSequence, int i) {
        t08.checkNotNullParameter(charSequence, "input");
        zlf.requireNonNegativeLimit(i);
        return dge.sequence(new e(charSequence, i, null));
    }

    @dza
    public final Pattern toPattern() {
        return this.a;
    }

    @dza
    public String toString() {
        String string = this.a.toString();
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @dza
    public final String replace(@dza CharSequence charSequence, @dza gm6<? super mi9, ? extends CharSequence> gm6Var) {
        t08.checkNotNullParameter(charSequence, "input");
        t08.checkNotNullParameter(gm6Var, "transform");
        int iIntValue = 0;
        mi9 mi9VarFind$default = find$default(this, charSequence, 0, 2, null);
        if (mi9VarFind$default == null) {
            return charSequence.toString();
        }
        int length = charSequence.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append(charSequence, iIntValue, mi9VarFind$default.getRange().getStart().intValue());
            sb.append(gm6Var.invoke(mi9VarFind$default));
            iIntValue = mi9VarFind$default.getRange().getEndInclusive().intValue() + 1;
            mi9VarFind$default = mi9VarFind$default.next();
            if (iIntValue >= length) {
                break;
            }
        } while (mi9VarFind$default != null);
        if (iIntValue < length) {
            sb.append(charSequence, iIntValue, length);
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public med(@dza String str) {
        t08.checkNotNullParameter(str, "pattern");
        Pattern patternCompile = Pattern.compile(str);
        t08.checkNotNullExpressionValue(patternCompile, "compile(...)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public med(@dza String str, @dza sed sedVar) {
        t08.checkNotNullParameter(str, "pattern");
        t08.checkNotNullParameter(sedVar, "option");
        Pattern patternCompile = Pattern.compile(str, c.ensureUnicodeCase(sedVar.getValue()));
        t08.checkNotNullExpressionValue(patternCompile, "compile(...)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public med(@dza String str, @dza Set<? extends sed> set) {
        t08.checkNotNullParameter(str, "pattern");
        t08.checkNotNullParameter(set, "options");
        Pattern patternCompile = Pattern.compile(str, c.ensureUnicodeCase(red.toInt(set)));
        t08.checkNotNullExpressionValue(patternCompile, "compile(...)");
        this(patternCompile);
    }
}
