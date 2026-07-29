package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nJsonElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonElement.kt\nkotlinx/serialization/json/JsonLiteral\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,348:1\n1#2:349\n*E\n"})
public final class y88 extends n98 {
    public final boolean a;

    @k1b
    public final hhe b;

    @dza
    public final String c;

    public /* synthetic */ y88(Object obj, boolean z, hhe hheVar, int i, oo3 oo3Var) {
        this(obj, z, (i & 4) != 0 ? null : hheVar);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || y88.class != obj.getClass()) {
            return false;
        }
        y88 y88Var = (y88) obj;
        return isString() == y88Var.isString() && t08.areEqual(getContent(), y88Var.getContent());
    }

    @k1b
    public final hhe getCoerceToInlineType$kotlinx_serialization_json() {
        return this.b;
    }

    @Override // defpackage.n98
    @dza
    public String getContent() {
        return this.c;
    }

    @lrf
    public int hashCode() {
        return (Boolean.hashCode(isString()) * 31) + getContent().hashCode();
    }

    @Override // defpackage.n98
    public boolean isString() {
        return this.a;
    }

    @Override // defpackage.n98
    @dza
    public String toString() {
        if (!isString()) {
            return getContent();
        }
        StringBuilder sb = new StringBuilder();
        rkf.printQuoted(sb, getContent());
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y88(@dza Object obj, boolean z, @k1b hhe hheVar) {
        super(null);
        t08.checkNotNullParameter(obj, "body");
        this.a = z;
        this.b = hheVar;
        this.c = obj.toString();
        if (hheVar != null && !hheVar.isInline()) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }
}
