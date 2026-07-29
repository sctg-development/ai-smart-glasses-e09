package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@lrf
public final class nm2 extends km2 {
    public final boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm2(@dza hy7 hy7Var, boolean z) {
        super(hy7Var);
        t08.checkNotNullParameter(hy7Var, "writer");
        this.c = z;
    }

    @Override // defpackage.km2
    public void print(int i) {
        boolean z = this.c;
        String unsignedString = Integer.toUnsignedString(qxg.m4029constructorimpl(i));
        if (z) {
            printQuoted(unsignedString);
        } else {
            print(unsignedString);
        }
    }

    @Override // defpackage.km2
    public void print(long j) {
        boolean z = this.c;
        String unsignedString = Long.toUnsignedString(iyg.m2347constructorimpl(j));
        if (z) {
            printQuoted(unsignedString);
        } else {
            print(unsignedString);
        }
    }

    @Override // defpackage.km2
    public void print(byte b) {
        boolean z = this.c;
        String strM846toStringimpl = axg.m846toStringimpl(axg.m802constructorimpl(b));
        if (z) {
            printQuoted(strM846toStringimpl);
        } else {
            print(strM846toStringimpl);
        }
    }

    @Override // defpackage.km2
    public void print(short s) {
        boolean z = this.c;
        String strM1198toStringimpl = czg.m1198toStringimpl(czg.m1154constructorimpl(s));
        if (z) {
            printQuoted(strM1198toStringimpl);
        } else {
            print(strM1198toStringimpl);
        }
    }
}
