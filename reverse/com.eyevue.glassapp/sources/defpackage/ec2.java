package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class ec2 implements go4 {
    public static final int c = 0;

    @dza
    public final iz a;
    public final int b;

    public ec2(@dza iz izVar, int i) {
        this.a = izVar;
        this.b = i;
    }

    @Override // defpackage.go4
    public void applyTo(@dza mo4 mo4Var) {
        if (mo4Var.hasComposition$ui_text_release()) {
            mo4Var.replace$ui_text_release(mo4Var.getCompositionStart$ui_text_release(), mo4Var.getCompositionEnd$ui_text_release(), getText());
        } else {
            mo4Var.replace$ui_text_release(mo4Var.getSelectionStart$ui_text_release(), mo4Var.getSelectionEnd$ui_text_release(), getText());
        }
        int cursor$ui_text_release = mo4Var.getCursor$ui_text_release();
        int i = this.b;
        mo4Var.setCursor$ui_text_release(y6d.coerceIn(i > 0 ? (cursor$ui_text_release + i) - 1 : (cursor$ui_text_release + i) - getText().length(), 0, mo4Var.getLength$ui_text_release()));
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ec2)) {
            return false;
        }
        ec2 ec2Var = (ec2) obj;
        return t08.areEqual(getText(), ec2Var.getText()) && this.b == ec2Var.b;
    }

    @dza
    public final iz getAnnotatedString() {
        return this.a;
    }

    public final int getNewCursorPosition() {
        return this.b;
    }

    @dza
    public final String getText() {
        return this.a.getText();
    }

    public int hashCode() {
        return (getText().hashCode() * 31) + this.b;
    }

    @dza
    public String toString() {
        return "CommitTextCommand(text='" + getText() + "', newCursorPosition=" + this.b + ')';
    }

    public ec2(@dza String str, int i) {
        this(new iz(str, null, null, 6, null), i);
    }
}
