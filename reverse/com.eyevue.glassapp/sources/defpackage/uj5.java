package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nInputTransformation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputTransformation.kt\nandroidx/compose/foundation/text/input/FilterChain\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,254:1\n1#2:255\n*E\n"})
public final class uj5 implements nr7 {

    @dza
    public final nr7 b;

    @dza
    public final nr7 c;

    public uj5(@dza nr7 nr7Var, @dza nr7 nr7Var2) {
        this.b = nr7Var;
        this.c = nr7Var2;
    }

    @Override // defpackage.nr7
    public void applySemantics(@dza dfe dfeVar) {
        this.b.applySemantics(dfeVar);
        this.c.applySemantics(dfeVar);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || uj5.class != obj.getClass()) {
            return false;
        }
        uj5 uj5Var = (uj5) obj;
        return t08.areEqual(this.b, uj5Var.b) && t08.areEqual(this.c, uj5Var.c) && t08.areEqual(getKeyboardOptions(), uj5Var.getKeyboardOptions());
    }

    @Override // defpackage.nr7
    @k1b
    public ef8 getKeyboardOptions() {
        ef8 ef8VarFillUnspecifiedValuesWith$foundation_release;
        ef8 keyboardOptions = this.c.getKeyboardOptions();
        return (keyboardOptions == null || (ef8VarFillUnspecifiedValuesWith$foundation_release = keyboardOptions.fillUnspecifiedValuesWith$foundation_release(this.b.getKeyboardOptions())) == null) ? this.b.getKeyboardOptions() : ef8VarFillUnspecifiedValuesWith$foundation_release;
    }

    public int hashCode() {
        int iHashCode = ((this.b.hashCode() * 31) + this.c.hashCode()) * 32;
        ef8 keyboardOptions = getKeyboardOptions();
        return iHashCode + (keyboardOptions != null ? keyboardOptions.hashCode() : 0);
    }

    @dza
    public String toString() {
        return this.b + ".then(" + this.c + ')';
    }

    @Override // defpackage.nr7
    public void transformInput(@dza d2g d2gVar) {
        this.b.transformInput(d2gVar);
        this.c.transformInput(d2gVar);
    }
}
