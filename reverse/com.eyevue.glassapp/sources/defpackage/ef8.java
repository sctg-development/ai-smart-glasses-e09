package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
@p9f({"SMAP\nKeyboardOptions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeyboardOptions.kt\nandroidx/compose/foundation/text/KeyboardOptions\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,416:1\n1#2:417\n*E\n"})
public final class ef8 {
    public static final int i = 0;
    public final int a;

    @k1b
    public final Boolean b;
    public final int c;
    public final int d;

    @k1b
    public final zfc e;

    @k1b
    public final Boolean f;

    @k1b
    public final r19 g;

    @dza
    public static final a h = new a(null);

    @dza
    public static final ef8 j = new ef8(0, (Boolean) null, 0, 0, (zfc) null, (Boolean) null, (r19) null, 127, (oo3) null);

    @dza
    public static final ef8 k = new ef8(0, Boolean.FALSE, ff8.b.m1814getPasswordPjHm6EE(), 0, (zfc) null, (Boolean) null, (r19) null, 121, (oo3) null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @edf
        public static /* synthetic */ void getDefault$annotations() {
        }

        @edf
        public static /* synthetic */ void getSecureTextField$foundation_release$annotations() {
        }

        @dza
        public final ef8 getDefault() {
            return ef8.j;
        }

        @dza
        public final ef8 getSecureTextField$foundation_release() {
            return ef8.k;
        }

        private a() {
        }
    }

    public /* synthetic */ ef8(int i2, Boolean bool, int i3, int i4, zfc zfcVar, Boolean bool2, r19 r19Var, oo3 oo3Var) {
        this(i2, bool, i3, i4, zfcVar, bool2, r19Var);
    }

    /* JADX INFO: renamed from: copy-3m2b7yw$default, reason: not valid java name */
    public static /* synthetic */ ef8 m1662copy3m2b7yw$default(ef8 ef8Var, int i2, boolean z, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = ef8Var.a;
        }
        if ((i5 & 2) != 0) {
            z = ef8Var.getAutoCorrectOrDefault();
        }
        if ((i5 & 4) != 0) {
            i3 = ef8Var.c;
        }
        if ((i5 & 8) != 0) {
            i4 = ef8Var.d;
        }
        return ef8Var.m1668copy3m2b7yw(i2, z, i3, i4);
    }

    /* JADX INFO: renamed from: copy-INvB4aQ$default, reason: not valid java name */
    public static /* synthetic */ ef8 m1663copyINvB4aQ$default(ef8 ef8Var, int i2, Boolean bool, int i3, int i4, zfc zfcVar, Boolean bool2, r19 r19Var, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = ef8Var.a;
        }
        if ((i5 & 2) != 0) {
            bool = ef8Var.b;
        }
        Boolean bool3 = bool;
        if ((i5 & 4) != 0) {
            i3 = ef8Var.c;
        }
        int i6 = i3;
        if ((i5 & 8) != 0) {
            i4 = ef8Var.d;
        }
        int i7 = i4;
        if ((i5 & 16) != 0) {
            zfcVar = ef8Var.e;
        }
        return ef8Var.m1669copyINvB4aQ(i2, bool3, i6, i7, zfcVar, (i5 & 32) != 0 ? null : bool2, (i5 & 64) != 0 ? null : r19Var);
    }

    /* JADX INFO: renamed from: copy-ij11fho$default, reason: not valid java name */
    public static /* synthetic */ ef8 m1665copyij11fho$default(ef8 ef8Var, int i2, boolean z, int i3, int i4, zfc zfcVar, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = ef8Var.a;
        }
        if ((i5 & 2) != 0) {
            z = ef8Var.getAutoCorrectOrDefault();
        }
        boolean z2 = z;
        if ((i5 & 4) != 0) {
            i3 = ef8Var.c;
        }
        int i6 = i3;
        if ((i5 & 8) != 0) {
            i4 = ef8Var.d;
        }
        int i7 = i4;
        if ((i5 & 16) != 0) {
            zfcVar = ef8Var.e;
        }
        return ef8Var.m1671copyij11fho(i2, z2, i6, i7, zfcVar);
    }

    @qz3(level = uz3.WARNING, message = "Please use the autoCorrectEnabled property.")
    public static /* synthetic */ void getAutoCorrect$annotations() {
    }

    private final boolean getAutoCorrectOrDefault() {
        Boolean bool = this.b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX INFO: renamed from: getCapitalizationOrDefault-IUNYP9k, reason: not valid java name */
    private final int m1666getCapitalizationOrDefaultIUNYP9k() {
        df8 df8VarM1304boximpl = df8.m1304boximpl(this.a);
        int iM1310unboximpl = df8VarM1304boximpl.m1310unboximpl();
        df8.a aVar = df8.b;
        if (df8.m1307equalsimpl0(iM1310unboximpl, aVar.m1319getUnspecifiedIUNYP9k())) {
            df8VarM1304boximpl = null;
        }
        return df8VarM1304boximpl != null ? df8VarM1304boximpl.m1310unboximpl() : aVar.m1317getNoneIUNYP9k();
    }

    private final r19 getHintLocalesOrDefault() {
        r19 r19Var = this.g;
        return r19Var == null ? r19.c.getEmpty() : r19Var;
    }

    /* JADX INFO: renamed from: getKeyboardTypeOrDefault-PjHm6EE, reason: not valid java name */
    private final int m1667getKeyboardTypeOrDefaultPjHm6EE() {
        ff8 ff8VarM1792boximpl = ff8.m1792boximpl(this.c);
        int iM1798unboximpl = ff8VarM1792boximpl.m1798unboximpl();
        ff8.a aVar = ff8.b;
        if (ff8.m1795equalsimpl0(iM1798unboximpl, aVar.m1817getUnspecifiedPjHm6EE())) {
            ff8VarM1792boximpl = null;
        }
        return ff8VarM1792boximpl != null ? ff8VarM1792boximpl.m1798unboximpl() : aVar.m1816getTextPjHm6EE();
    }

    @qz3(level = uz3.HIDDEN, message = "Included for binary compatibility. Use showKeyboardOnFocus.")
    public static /* synthetic */ void getShouldShowKeyboardOnFocus$annotations() {
    }

    private final boolean isCompletelyUnspecified() {
        return df8.m1307equalsimpl0(this.a, df8.b.m1319getUnspecifiedIUNYP9k()) && this.b == null && ff8.m1795equalsimpl0(this.c, ff8.b.m1817getUnspecifiedPjHm6EE()) && sj7.m4345equalsimpl0(this.d, sj7.b.m4366getUnspecifiedeUduSuo()) && this.e == null && this.f == null && this.g == null;
    }

    public static /* synthetic */ tj7 toImeOptions$foundation_release$default(ef8 ef8Var, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = tj7.h.getDefault().getSingleLine();
        }
        return ef8Var.toImeOptions$foundation_release(z);
    }

    @qz3(level = uz3.HIDDEN, message = "Please use the new copy function that takes optional platformImeOptions parameter.")
    /* JADX INFO: renamed from: copy-3m2b7yw, reason: not valid java name */
    public final /* synthetic */ ef8 m1668copy3m2b7yw(int i2, boolean z, int i3, int i4) {
        return new ef8(i2, Boolean.valueOf(z), i3, i4, this.e, this.f, this.g, (oo3) null);
    }

    @dza
    /* JADX INFO: renamed from: copy-INvB4aQ, reason: not valid java name */
    public final ef8 m1669copyINvB4aQ(int i2, @k1b Boolean bool, int i3, int i4, @k1b zfc zfcVar, @k1b Boolean bool2, @k1b r19 r19Var) {
        return new ef8(i2, bool, i3, i4, zfcVar, bool2, r19Var, (oo3) null);
    }

    @qz3(level = uz3.HIDDEN, message = "Maintained for binary compatibility")
    /* JADX INFO: renamed from: copy-ij11fho, reason: not valid java name */
    public final /* synthetic */ ef8 m1671copyij11fho(int i2, boolean z, int i3, int i4, zfc zfcVar) {
        return new ef8(i2, Boolean.valueOf(z), i3, i4, zfcVar, this.f, this.g, (oo3) null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ef8)) {
            return false;
        }
        ef8 ef8Var = (ef8) obj;
        return df8.m1307equalsimpl0(this.a, ef8Var.a) && t08.areEqual(this.b, ef8Var.b) && ff8.m1795equalsimpl0(this.c, ef8Var.c) && sj7.m4345equalsimpl0(this.d, ef8Var.d) && t08.areEqual(this.e, ef8Var.e) && t08.areEqual(this.f, ef8Var.f) && t08.areEqual(this.g, ef8Var.g);
    }

    @dza
    @edf
    public final ef8 fillUnspecifiedValuesWith$foundation_release(@k1b ef8 ef8Var) {
        if (ef8Var == null || ef8Var.isCompletelyUnspecified() || t08.areEqual(ef8Var, this)) {
            return this;
        }
        if (isCompletelyUnspecified()) {
            return ef8Var;
        }
        df8 df8VarM1304boximpl = df8.m1304boximpl(this.a);
        if (df8.m1307equalsimpl0(df8VarM1304boximpl.m1310unboximpl(), df8.b.m1319getUnspecifiedIUNYP9k())) {
            df8VarM1304boximpl = null;
        }
        int iM1310unboximpl = df8VarM1304boximpl != null ? df8VarM1304boximpl.m1310unboximpl() : ef8Var.a;
        Boolean bool = this.b;
        if (bool == null) {
            bool = ef8Var.b;
        }
        Boolean bool2 = bool;
        ff8 ff8VarM1792boximpl = ff8.m1792boximpl(this.c);
        if (ff8.m1795equalsimpl0(ff8VarM1792boximpl.m1798unboximpl(), ff8.b.m1817getUnspecifiedPjHm6EE())) {
            ff8VarM1792boximpl = null;
        }
        int iM1798unboximpl = ff8VarM1792boximpl != null ? ff8VarM1792boximpl.m1798unboximpl() : ef8Var.c;
        sj7 sj7VarM4342boximpl = sj7.m4342boximpl(this.d);
        sj7 sj7Var = sj7.m4345equalsimpl0(sj7VarM4342boximpl.m4348unboximpl(), sj7.b.m4366getUnspecifiedeUduSuo()) ? null : sj7VarM4342boximpl;
        int iM4348unboximpl = sj7Var != null ? sj7Var.m4348unboximpl() : ef8Var.d;
        zfc zfcVar = this.e;
        if (zfcVar == null) {
            zfcVar = ef8Var.e;
        }
        zfc zfcVar2 = zfcVar;
        Boolean bool3 = this.f;
        if (bool3 == null) {
            bool3 = ef8Var.f;
        }
        Boolean bool4 = bool3;
        r19 r19Var = this.g;
        return new ef8(iM1310unboximpl, bool2, iM1798unboximpl, iM4348unboximpl, zfcVar2, bool4, r19Var == null ? ef8Var.g : r19Var, (oo3) null);
    }

    public final boolean getAutoCorrect() {
        return getAutoCorrectOrDefault();
    }

    @k1b
    public final Boolean getAutoCorrectEnabled() {
        return this.b;
    }

    /* JADX INFO: renamed from: getCapitalization-IUNYP9k, reason: not valid java name */
    public final int m1672getCapitalizationIUNYP9k() {
        return this.a;
    }

    @k1b
    public final r19 getHintLocales() {
        return this.g;
    }

    /* JADX INFO: renamed from: getImeAction-eUduSuo, reason: not valid java name */
    public final int m1673getImeActioneUduSuo() {
        return this.d;
    }

    /* JADX INFO: renamed from: getImeActionOrDefault-eUduSuo$foundation_release, reason: not valid java name */
    public final int m1674getImeActionOrDefaulteUduSuo$foundation_release() {
        sj7 sj7VarM4342boximpl = sj7.m4342boximpl(this.d);
        int iM4348unboximpl = sj7VarM4342boximpl.m4348unboximpl();
        sj7.a aVar = sj7.b;
        if (sj7.m4345equalsimpl0(iM4348unboximpl, aVar.m4366getUnspecifiedeUduSuo())) {
            sj7VarM4342boximpl = null;
        }
        return sj7VarM4342boximpl != null ? sj7VarM4342boximpl.m4348unboximpl() : aVar.m4358getDefaulteUduSuo();
    }

    /* JADX INFO: renamed from: getKeyboardType-PjHm6EE, reason: not valid java name */
    public final int m1675getKeyboardTypePjHm6EE() {
        return this.c;
    }

    @k1b
    public final zfc getPlatformImeOptions() {
        return this.e;
    }

    public final /* synthetic */ boolean getShouldShowKeyboardOnFocus() {
        Boolean bool = this.f;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @k1b
    public final Boolean getShowKeyboardOnFocus() {
        return this.f;
    }

    public final boolean getShowKeyboardOnFocusOrDefault$foundation_release() {
        Boolean bool = this.f;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public int hashCode() {
        int iM1308hashCodeimpl = df8.m1308hashCodeimpl(this.a) * 31;
        Boolean bool = this.b;
        int iHashCode = (((((iM1308hashCodeimpl + (bool != null ? bool.hashCode() : 0)) * 31) + ff8.m1796hashCodeimpl(this.c)) * 31) + sj7.m4346hashCodeimpl(this.d)) * 31;
        zfc zfcVar = this.e;
        int iHashCode2 = (iHashCode + (zfcVar != null ? zfcVar.hashCode() : 0)) * 31;
        Boolean bool2 = this.f;
        int iHashCode3 = (iHashCode2 + (bool2 != null ? bool2.hashCode() : 0)) * 31;
        r19 r19Var = this.g;
        return iHashCode3 + (r19Var != null ? r19Var.hashCode() : 0);
    }

    @dza
    public final ef8 merge(@k1b ef8 ef8Var) {
        ef8 ef8VarFillUnspecifiedValuesWith$foundation_release;
        return (ef8Var == null || (ef8VarFillUnspecifiedValuesWith$foundation_release = ef8Var.fillUnspecifiedValuesWith$foundation_release(this)) == null) ? this : ef8VarFillUnspecifiedValuesWith$foundation_release;
    }

    @dza
    public final tj7 toImeOptions$foundation_release(boolean z) {
        return new tj7(z, m1666getCapitalizationOrDefaultIUNYP9k(), getAutoCorrectOrDefault(), m1667getKeyboardTypeOrDefaultPjHm6EE(), m1674getImeActionOrDefaulteUduSuo$foundation_release(), this.e, getHintLocalesOrDefault(), (oo3) null);
    }

    @dza
    public String toString() {
        return "KeyboardOptions(capitalization=" + ((Object) df8.m1309toStringimpl(this.a)) + ", autoCorrectEnabled=" + this.b + ", keyboardType=" + ((Object) ff8.m1797toStringimpl(this.c)) + ", imeAction=" + ((Object) sj7.m4347toStringimpl(this.d)) + ", platformImeOptions=" + this.e + "showKeyboardOnFocus=" + this.f + ", hintLocales=" + this.g + ')';
    }

    @qz3(level = uz3.HIDDEN, message = "Please use the new constructor that takes optional platformImeOptions parameter.")
    public /* synthetic */ ef8(int i2, boolean z, int i3, int i4, oo3 oo3Var) {
        this(i2, z, i3, i4);
    }

    @qz3(level = uz3.HIDDEN, message = "Please use the copy function that takes an autoCorrectEnabled parameter.", replaceWith = @bkd(expression = "copy(capitalization = capitalization, autoCorrectEnabled = autoCorrect, keyboardType = keyboardType, imeAction = imeAction,platformImeOptions = platformImeOptions, showKeyboardOnFocus = showKeyboardOnFocus ?: true,hintLocales = hintLocales)", imports = {}))
    /* JADX INFO: renamed from: copy-INvB4aQ, reason: not valid java name */
    public final /* synthetic */ ef8 m1670copyINvB4aQ(int i2, boolean z, int i3, int i4, zfc zfcVar, Boolean bool, r19 r19Var) {
        return new ef8(i2, Boolean.valueOf(z), i3, i4, zfcVar, bool, r19Var, (oo3) null);
    }

    @qz3(level = uz3.HIDDEN, message = "Maintained for binary compat")
    public /* synthetic */ ef8(int i2, boolean z, int i3, int i4, zfc zfcVar, oo3 oo3Var) {
        this(i2, z, i3, i4, zfcVar);
    }

    @qz3(level = uz3.WARNING, message = "Please use the new constructor that takes optional autoCorrectEnabled parameter.", replaceWith = @bkd(expression = "KeyboardOptions(capitalization = capitalization, autoCorrectEnabled = autoCorrect, keyboardType = keyboardType, imeAction = imeAction,platformImeOptions = platformImeOptions, showKeyboardOnFocus = showKeyboardOnFocus,hintLocales = hintLocales)", imports = {}))
    public /* synthetic */ ef8(int i2, boolean z, int i3, int i4, zfc zfcVar, Boolean bool, r19 r19Var, oo3 oo3Var) {
        this(i2, z, i3, i4, zfcVar, bool, r19Var);
    }

    private ef8(int i2, Boolean bool, int i3, int i4, zfc zfcVar, Boolean bool2, r19 r19Var) {
        this.a = i2;
        this.b = bool;
        this.c = i3;
        this.d = i4;
        this.e = zfcVar;
        this.f = bool2;
        this.g = r19Var;
    }

    /* JADX INFO: renamed from: copy-INvB4aQ$default, reason: not valid java name */
    public static /* synthetic */ ef8 m1664copyINvB4aQ$default(ef8 ef8Var, int i2, boolean z, int i3, int i4, zfc zfcVar, Boolean bool, r19 r19Var, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = ef8Var.a;
        }
        if ((i5 & 2) != 0) {
            z = ef8Var.getAutoCorrectOrDefault();
        }
        boolean z2 = z;
        if ((i5 & 4) != 0) {
            i3 = ef8Var.c;
        }
        int i6 = i3;
        if ((i5 & 8) != 0) {
            i4 = ef8Var.d;
        }
        int i7 = i4;
        if ((i5 & 16) != 0) {
            zfcVar = ef8Var.e;
        }
        zfc zfcVar2 = zfcVar;
        if ((i5 & 32) != 0) {
            bool = Boolean.valueOf(ef8Var.getShowKeyboardOnFocusOrDefault$foundation_release());
        }
        Boolean bool2 = bool;
        if ((i5 & 64) != 0) {
            r19Var = ef8Var.g;
        }
        return ef8Var.m1670copyINvB4aQ(i2, z2, i6, i7, zfcVar2, bool2, r19Var);
    }

    public /* synthetic */ ef8(int i2, Boolean bool, int i3, int i4, zfc zfcVar, Boolean bool2, r19 r19Var, int i5, oo3 oo3Var) {
        this((i5 & 1) != 0 ? df8.b.m1319getUnspecifiedIUNYP9k() : i2, (i5 & 2) != 0 ? null : bool, (i5 & 4) != 0 ? ff8.b.m1817getUnspecifiedPjHm6EE() : i3, (i5 & 8) != 0 ? sj7.b.m4366getUnspecifiedeUduSuo() : i4, (i5 & 16) != 0 ? null : zfcVar, (i5 & 32) != 0 ? null : bool2, (i5 & 64) == 0 ? r19Var : null, (oo3) null);
    }

    public /* synthetic */ ef8(int i2, boolean z, int i3, int i4, zfc zfcVar, Boolean bool, r19 r19Var, int i5, oo3 oo3Var) {
        this((i5 & 1) != 0 ? df8.b.m1319getUnspecifiedIUNYP9k() : i2, z, (i5 & 4) != 0 ? ff8.b.m1817getUnspecifiedPjHm6EE() : i3, (i5 & 8) != 0 ? sj7.b.m4366getUnspecifiedeUduSuo() : i4, (i5 & 16) != 0 ? null : zfcVar, (i5 & 32) != 0 ? null : bool, (i5 & 64) != 0 ? null : r19Var, (oo3) null);
    }

    private ef8(int i2, boolean z, int i3, int i4, zfc zfcVar, Boolean bool, r19 r19Var) {
        this(i2, Boolean.valueOf(z), i3, i4, zfcVar, bool, r19Var, (oo3) null);
    }

    public /* synthetic */ ef8(int i2, boolean z, int i3, int i4, int i5, oo3 oo3Var) {
        this((i5 & 1) != 0 ? df8.b.m1319getUnspecifiedIUNYP9k() : i2, (i5 & 2) != 0 ? j.getAutoCorrectOrDefault() : z, (i5 & 4) != 0 ? ff8.b.m1817getUnspecifiedPjHm6EE() : i3, (i5 & 8) != 0 ? sj7.b.m4358getDefaulteUduSuo() : i4, (oo3) null);
    }

    private ef8(int i2, boolean z, int i3, int i4) {
        this(i2, Boolean.valueOf(z), i3, i4, (zfc) null, (Boolean) null, (r19) null, 96, (oo3) null);
    }

    public /* synthetic */ ef8(int i2, boolean z, int i3, int i4, zfc zfcVar, int i5, oo3 oo3Var) {
        this((i5 & 1) != 0 ? df8.b.m1317getNoneIUNYP9k() : i2, (i5 & 2) != 0 ? j.getAutoCorrectOrDefault() : z, (i5 & 4) != 0 ? ff8.b.m1816getTextPjHm6EE() : i3, (i5 & 8) != 0 ? sj7.b.m4358getDefaulteUduSuo() : i4, (i5 & 16) != 0 ? null : zfcVar, (oo3) null);
    }

    private ef8(int i2, boolean z, int i3, int i4, zfc zfcVar) {
        this(i2, Boolean.valueOf(z), i3, i4, zfcVar, Boolean.valueOf(j.getShowKeyboardOnFocusOrDefault$foundation_release()), (r19) null, 64, (oo3) null);
    }
}
