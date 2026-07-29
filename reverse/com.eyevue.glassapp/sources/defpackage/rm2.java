package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nComposers.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Composers.kt\nkotlinx/serialization/json/internal/ComposerWithPrettyPrint\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,104:1\n1#2:105\n*E\n"})
public final class rm2 extends km2 {

    @dza
    public final j78 c;
    public int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rm2(@dza hy7 hy7Var, @dza j78 j78Var) {
        super(hy7Var);
        t08.checkNotNullParameter(hy7Var, "writer");
        t08.checkNotNullParameter(j78Var, "json");
        this.c = j78Var;
    }

    @Override // defpackage.km2
    public void indent() {
        a(true);
        this.d++;
    }

    @Override // defpackage.km2
    public void nextItem() {
        a(false);
        print("\n");
        int i = this.d;
        for (int i2 = 0; i2 < i; i2++) {
            print(this.c.getConfiguration().getPrettyPrintIndent());
        }
    }

    @Override // defpackage.km2
    public void nextItemIfNotFirst() {
        if (getWritingFirst()) {
            a(false);
        } else {
            nextItem();
        }
    }

    @Override // defpackage.km2
    public void space() {
        print(' ');
    }

    @Override // defpackage.km2
    public void unIndent() {
        this.d--;
    }
}
