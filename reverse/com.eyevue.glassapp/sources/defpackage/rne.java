package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class rne implements go4 {
    public static final int c = 0;
    public final int a;
    public final int b;

    public rne(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    @Override // defpackage.go4
    public void applyTo(@dza mo4 mo4Var) {
        int iCoerceIn = y6d.coerceIn(this.a, 0, mo4Var.getLength$ui_text_release());
        int iCoerceIn2 = y6d.coerceIn(this.b, 0, mo4Var.getLength$ui_text_release());
        if (iCoerceIn < iCoerceIn2) {
            mo4Var.setSelection$ui_text_release(iCoerceIn, iCoerceIn2);
        } else {
            mo4Var.setSelection$ui_text_release(iCoerceIn2, iCoerceIn);
        }
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rne)) {
            return false;
        }
        rne rneVar = (rne) obj;
        return this.a == rneVar.a && this.b == rneVar.b;
    }

    public final int getEnd() {
        return this.b;
    }

    public final int getStart() {
        return this.a;
    }

    public int hashCode() {
        return (this.a * 31) + this.b;
    }

    @dza
    public String toString() {
        return "SetSelectionCommand(start=" + this.a + ", end=" + this.b + ')';
    }
}
