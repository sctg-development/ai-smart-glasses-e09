package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class p78 {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    @dza
    public final String g;
    public final boolean h;
    public final boolean i;

    @dza
    public final String j;
    public final boolean k;
    public final boolean l;

    @k1b
    public final e98 m;
    public final boolean n;
    public final boolean o;
    public final boolean p;

    @dza
    public qy1 q;

    public p78() {
        this(false, false, false, false, false, false, null, false, false, null, false, false, null, false, false, false, null, 131071, null);
    }

    @j65
    public static /* synthetic */ void getAllowComments$annotations() {
    }

    @j65
    public static /* synthetic */ void getAllowTrailingComma$annotations() {
    }

    @j65
    public static /* synthetic */ void getClassDiscriminatorMode$annotations() {
    }

    @j65
    public static /* synthetic */ void getDecodeEnumsCaseInsensitive$annotations() {
    }

    @j65
    public static /* synthetic */ void getNamingStrategy$annotations() {
    }

    @j65
    public static /* synthetic */ void getPrettyPrintIndent$annotations() {
    }

    public final boolean getAllowComments() {
        return this.p;
    }

    public final boolean getAllowSpecialFloatingPointValues() {
        return this.k;
    }

    public final boolean getAllowStructuredMapKeys() {
        return this.d;
    }

    public final boolean getAllowTrailingComma() {
        return this.o;
    }

    @dza
    public final String getClassDiscriminator() {
        return this.j;
    }

    @dza
    public final qy1 getClassDiscriminatorMode() {
        return this.q;
    }

    public final boolean getCoerceInputValues() {
        return this.h;
    }

    public final boolean getDecodeEnumsCaseInsensitive() {
        return this.n;
    }

    public final boolean getEncodeDefaults() {
        return this.a;
    }

    public final boolean getExplicitNulls() {
        return this.f;
    }

    public final boolean getIgnoreUnknownKeys() {
        return this.b;
    }

    @k1b
    public final e98 getNamingStrategy() {
        return this.m;
    }

    public final boolean getPrettyPrint() {
        return this.e;
    }

    @dza
    public final String getPrettyPrintIndent() {
        return this.g;
    }

    public final boolean getUseAlternativeNames() {
        return this.l;
    }

    public final boolean getUseArrayPolymorphism() {
        return this.i;
    }

    public final boolean isLenient() {
        return this.c;
    }

    @qz3(level = uz3.ERROR, message = "JsonConfiguration is not meant to be mutable, and will be made read-only in a future release. The `Json(from = ...) {}` copy builder should be used instead.")
    public final void setClassDiscriminatorMode(@dza qy1 qy1Var) {
        t08.checkNotNullParameter(qy1Var, "<set-?>");
        this.q = qy1Var;
    }

    @dza
    public String toString() {
        return "JsonConfiguration(encodeDefaults=" + this.a + ", ignoreUnknownKeys=" + this.b + ", isLenient=" + this.c + ", allowStructuredMapKeys=" + this.d + ", prettyPrint=" + this.e + ", explicitNulls=" + this.f + ", prettyPrintIndent='" + this.g + "', coerceInputValues=" + this.h + ", useArrayPolymorphism=" + this.i + ", classDiscriminator='" + this.j + "', allowSpecialFloatingPointValues=" + this.k + ", useAlternativeNames=" + this.l + ", namingStrategy=" + this.m + ", decodeEnumsCaseInsensitive=" + this.n + ", allowTrailingComma=" + this.o + ", allowComments=" + this.p + ", classDiscriminatorMode=" + this.q + ')';
    }

    public p78(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, @dza String str, boolean z7, boolean z8, @dza String str2, boolean z9, boolean z10, @k1b e98 e98Var, boolean z11, boolean z12, boolean z13, @dza qy1 qy1Var) {
        t08.checkNotNullParameter(str, "prettyPrintIndent");
        t08.checkNotNullParameter(str2, "classDiscriminator");
        t08.checkNotNullParameter(qy1Var, "classDiscriminatorMode");
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = str;
        this.h = z7;
        this.i = z8;
        this.j = str2;
        this.k = z9;
        this.l = z10;
        this.m = e98Var;
        this.n = z11;
        this.o = z12;
        this.p = z13;
        this.q = qy1Var;
    }

    public /* synthetic */ p78(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, String str, boolean z7, boolean z8, String str2, boolean z9, boolean z10, e98 e98Var, boolean z11, boolean z12, boolean z13, qy1 qy1Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, (i & 8) != 0 ? false : z4, (i & 16) != 0 ? false : z5, (i & 32) != 0 ? true : z6, (i & 64) != 0 ? x88.a : str, (i & 128) != 0 ? false : z7, (i & 256) != 0 ? false : z8, (i & 512) != 0 ? "type" : str2, (i & 1024) != 0 ? false : z9, (i & 2048) == 0 ? z10 : true, (i & 4096) != 0 ? null : e98Var, (i & 8192) != 0 ? false : z11, (i & 16384) != 0 ? false : z12, (i & 32768) != 0 ? false : z13, (i & 65536) != 0 ? qy1.POLYMORPHIC : qy1Var);
    }
}
