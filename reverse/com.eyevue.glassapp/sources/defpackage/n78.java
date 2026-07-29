package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nJson.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Json.kt\nkotlinx/serialization/json/JsonBuilder\n+ 2 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,684:1\n1069#2,2:685\n*S KotlinDebug\n*F\n+ 1 Json.kt\nkotlinx/serialization/json/JsonBuilder\n*L\n647#1:685,2\n*E\n"})
public final class n78 {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;

    @dza
    public String f;
    public boolean g;

    @dza
    public String h;

    @dza
    public qy1 i;
    public boolean j;

    @k1b
    public e98 k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;

    @dza
    public pje r;

    public n78(@dza j78 j78Var) {
        t08.checkNotNullParameter(j78Var, "json");
        this.a = j78Var.getConfiguration().getEncodeDefaults();
        this.b = j78Var.getConfiguration().getExplicitNulls();
        this.c = j78Var.getConfiguration().getIgnoreUnknownKeys();
        this.d = j78Var.getConfiguration().isLenient();
        this.e = j78Var.getConfiguration().getPrettyPrint();
        this.f = j78Var.getConfiguration().getPrettyPrintIndent();
        this.g = j78Var.getConfiguration().getCoerceInputValues();
        this.h = j78Var.getConfiguration().getClassDiscriminator();
        this.i = j78Var.getConfiguration().getClassDiscriminatorMode();
        this.j = j78Var.getConfiguration().getUseAlternativeNames();
        this.k = j78Var.getConfiguration().getNamingStrategy();
        this.l = j78Var.getConfiguration().getDecodeEnumsCaseInsensitive();
        this.m = j78Var.getConfiguration().getAllowTrailingComma();
        this.n = j78Var.getConfiguration().getAllowComments();
        this.o = j78Var.getConfiguration().getAllowSpecialFloatingPointValues();
        this.p = j78Var.getConfiguration().getAllowStructuredMapKeys();
        this.q = j78Var.getConfiguration().getUseArrayPolymorphism();
        this.r = j78Var.getSerializersModule();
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

    @dza
    public final p78 build$kotlinx_serialization_json() {
        if (this.q) {
            if (!t08.areEqual(this.h, "type")) {
                throw new IllegalArgumentException("Class discriminator should not be specified when array polymorphism is specified");
            }
            if (this.i != qy1.POLYMORPHIC) {
                throw new IllegalArgumentException("useArrayPolymorphism option can only be used if classDiscriminatorMode in a default POLYMORPHIC state.");
            }
        }
        if (this.e) {
            if (!t08.areEqual(this.f, x88.a)) {
                String str = this.f;
                for (int i = 0; i < str.length(); i++) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                        throw new IllegalArgumentException(("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had " + this.f).toString());
                    }
                }
            }
        } else if (!t08.areEqual(this.f, x88.a)) {
            throw new IllegalArgumentException("Indent should not be specified when default printing mode is used");
        }
        return new p78(this.a, this.c, this.d, this.p, this.e, this.b, this.f, this.g, this.q, this.h, this.o, this.j, this.k, this.l, this.m, this.n, this.i);
    }

    public final boolean getAllowComments() {
        return this.n;
    }

    public final boolean getAllowSpecialFloatingPointValues() {
        return this.o;
    }

    public final boolean getAllowStructuredMapKeys() {
        return this.p;
    }

    public final boolean getAllowTrailingComma() {
        return this.m;
    }

    @dza
    public final String getClassDiscriminator() {
        return this.h;
    }

    @dza
    public final qy1 getClassDiscriminatorMode() {
        return this.i;
    }

    public final boolean getCoerceInputValues() {
        return this.g;
    }

    public final boolean getDecodeEnumsCaseInsensitive() {
        return this.l;
    }

    public final boolean getEncodeDefaults() {
        return this.a;
    }

    public final boolean getExplicitNulls() {
        return this.b;
    }

    public final boolean getIgnoreUnknownKeys() {
        return this.c;
    }

    @k1b
    public final e98 getNamingStrategy() {
        return this.k;
    }

    public final boolean getPrettyPrint() {
        return this.e;
    }

    @dza
    public final String getPrettyPrintIndent() {
        return this.f;
    }

    @dza
    public final pje getSerializersModule() {
        return this.r;
    }

    public final boolean getUseAlternativeNames() {
        return this.j;
    }

    public final boolean getUseArrayPolymorphism() {
        return this.q;
    }

    public final boolean isLenient() {
        return this.d;
    }

    public final void setAllowComments(boolean z) {
        this.n = z;
    }

    public final void setAllowSpecialFloatingPointValues(boolean z) {
        this.o = z;
    }

    public final void setAllowStructuredMapKeys(boolean z) {
        this.p = z;
    }

    public final void setAllowTrailingComma(boolean z) {
        this.m = z;
    }

    public final void setClassDiscriminator(@dza String str) {
        t08.checkNotNullParameter(str, "<set-?>");
        this.h = str;
    }

    public final void setClassDiscriminatorMode(@dza qy1 qy1Var) {
        t08.checkNotNullParameter(qy1Var, "<set-?>");
        this.i = qy1Var;
    }

    public final void setCoerceInputValues(boolean z) {
        this.g = z;
    }

    public final void setDecodeEnumsCaseInsensitive(boolean z) {
        this.l = z;
    }

    public final void setEncodeDefaults(boolean z) {
        this.a = z;
    }

    public final void setExplicitNulls(boolean z) {
        this.b = z;
    }

    public final void setIgnoreUnknownKeys(boolean z) {
        this.c = z;
    }

    public final void setLenient(boolean z) {
        this.d = z;
    }

    public final void setNamingStrategy(@k1b e98 e98Var) {
        this.k = e98Var;
    }

    public final void setPrettyPrint(boolean z) {
        this.e = z;
    }

    public final void setPrettyPrintIndent(@dza String str) {
        t08.checkNotNullParameter(str, "<set-?>");
        this.f = str;
    }

    public final void setSerializersModule(@dza pje pjeVar) {
        t08.checkNotNullParameter(pjeVar, "<set-?>");
        this.r = pjeVar;
    }

    public final void setUseAlternativeNames(boolean z) {
        this.j = z;
    }

    public final void setUseArrayPolymorphism(boolean z) {
        this.q = z;
    }
}
