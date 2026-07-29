package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nEditCommand.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditCommand.kt\nandroidx/compose/ui/text/input/DeleteSurroundingTextCommand\n+ 2 MathUtils.kt\nandroidx/compose/ui/text/input/MathUtilsKt\n*L\n1#1,570:1\n23#2,3:571\n32#2,4:574\n*S KotlinDebug\n*F\n+ 1 EditCommand.kt\nandroidx/compose/ui/text/input/DeleteSurroundingTextCommand\n*L\n268#1:571,3\n273#1:574,4\n*E\n"})
public final class gy3 implements go4 {
    public static final int c = 0;
    public final int a;
    public final int b;

    public gy3(int i, int i2) {
        this.a = i;
        this.b = i2;
        if (i < 0 || i2 < 0) {
            throw new IllegalArgumentException(("Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were " + i + " and " + i2 + " respectively.").toString());
        }
    }

    @Override // defpackage.go4
    public void applyTo(@dza mo4 mo4Var) {
        int selectionEnd$ui_text_release = mo4Var.getSelectionEnd$ui_text_release();
        int i = this.b;
        int length$ui_text_release = selectionEnd$ui_text_release + i;
        if (((selectionEnd$ui_text_release ^ length$ui_text_release) & (i ^ length$ui_text_release)) < 0) {
            length$ui_text_release = mo4Var.getLength$ui_text_release();
        }
        mo4Var.delete$ui_text_release(mo4Var.getSelectionEnd$ui_text_release(), Math.min(length$ui_text_release, mo4Var.getLength$ui_text_release()));
        int selectionStart$ui_text_release = mo4Var.getSelectionStart$ui_text_release();
        int i2 = this.a;
        int i3 = selectionStart$ui_text_release - i2;
        if (((selectionStart$ui_text_release ^ i3) & (i2 ^ selectionStart$ui_text_release)) < 0) {
            i3 = 0;
        }
        mo4Var.delete$ui_text_release(Math.max(0, i3), mo4Var.getSelectionStart$ui_text_release());
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gy3)) {
            return false;
        }
        gy3 gy3Var = (gy3) obj;
        return this.a == gy3Var.a && this.b == gy3Var.b;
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
        return "DeleteSurroundingTextCommand(lengthBeforeCursor=" + this.a + ", lengthAfterCursor=" + this.b + ')';
    }
}
