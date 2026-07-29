package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@lrf
public final class mm2 extends km2 {
    public final boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mm2(@dza hy7 hy7Var, boolean z) {
        super(hy7Var);
        t08.checkNotNullParameter(hy7Var, "writer");
        this.c = z;
    }

    @Override // defpackage.km2
    public void printQuoted(@dza String str) {
        t08.checkNotNullParameter(str, "value");
        if (this.c) {
            super.printQuoted(str);
        } else {
            super.print(str);
        }
    }
}
