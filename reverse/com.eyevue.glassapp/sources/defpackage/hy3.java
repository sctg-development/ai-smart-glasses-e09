package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class hy3 implements go4 {
    public static final int c = 0;
    public final int a;
    public final int b;

    public hy3(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.").toString());
        }
    }

    @Override // defpackage.go4
    public void applyTo(@dza mo4 mo4Var) {
        int i = this.a;
        int selectionStart$ui_text_release = 0;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = selectionStart$ui_text_release + 1;
            if (mo4Var.getSelectionStart$ui_text_release() <= i3) {
                selectionStart$ui_text_release = mo4Var.getSelectionStart$ui_text_release();
                break;
            }
            selectionStart$ui_text_release = ho4.isSurrogatePair(mo4Var.get$ui_text_release((mo4Var.getSelectionStart$ui_text_release() - i3) + (-1)), mo4Var.get$ui_text_release(mo4Var.getSelectionStart$ui_text_release() - i3)) ? selectionStart$ui_text_release + 2 : i3;
        }
        int i4 = this.b;
        int length$ui_text_release = 0;
        for (int i5 = 0; i5 < i4; i5++) {
            int i6 = length$ui_text_release + 1;
            if (mo4Var.getSelectionEnd$ui_text_release() + i6 >= mo4Var.getLength$ui_text_release()) {
                length$ui_text_release = mo4Var.getLength$ui_text_release() - mo4Var.getSelectionEnd$ui_text_release();
                break;
            }
            length$ui_text_release = ho4.isSurrogatePair(mo4Var.get$ui_text_release((mo4Var.getSelectionEnd$ui_text_release() + i6) + (-1)), mo4Var.get$ui_text_release(mo4Var.getSelectionEnd$ui_text_release() + i6)) ? length$ui_text_release + 2 : i6;
        }
        mo4Var.delete$ui_text_release(mo4Var.getSelectionEnd$ui_text_release(), mo4Var.getSelectionEnd$ui_text_release() + length$ui_text_release);
        mo4Var.delete$ui_text_release(mo4Var.getSelectionStart$ui_text_release() - selectionStart$ui_text_release, mo4Var.getSelectionStart$ui_text_release());
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hy3)) {
            return false;
        }
        hy3 hy3Var = (hy3) obj;
        return this.a == hy3Var.a && this.b == hy3Var.b;
    }

    public final int getLengthAfterCursor() {
        return this.b;
    }

    public final int getLengthBeforeCursor() {
        return this.a;
    }

    public int hashCode() {
        return (this.a * 31) + this.b;
    }

    @dza
    public String toString() {
        return "DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor=" + this.a + ", lengthAfterCursor=" + this.b + ')';
    }
}
