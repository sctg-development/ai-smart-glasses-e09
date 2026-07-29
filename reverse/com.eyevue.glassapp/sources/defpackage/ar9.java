package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nInputTransformation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InputTransformation.kt\nandroidx/compose/foundation/text/input/MaxLengthFilter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,254:1\n1#2:255\n*E\n"})
public final class ar9 implements nr7 {
    public final int b;

    public ar9(int i) {
        this.b = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("maxLength must be at least zero, was " + i).toString());
    }

    private final int component1() {
        return this.b;
    }

    public static /* synthetic */ ar9 copy$default(ar9 ar9Var, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = ar9Var.b;
        }
        return ar9Var.copy(i);
    }

    @Override // defpackage.nr7
    public void applySemantics(@dza dfe dfeVar) {
        afe.setMaxTextLength(dfeVar, this.b);
    }

    @dza
    public final ar9 copy(int i) {
        return new ar9(i);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ar9) && this.b == ((ar9) obj).b;
    }

    public int hashCode() {
        return Integer.hashCode(this.b);
    }

    @dza
    public String toString() {
        return "InputTransformation.maxLength(" + this.b + ')';
    }

    @Override // defpackage.nr7
    public void transformInput(@dza d2g d2gVar) {
        if (d2gVar.getLength() > this.b) {
            d2gVar.revertAllChanges();
        }
    }
}
