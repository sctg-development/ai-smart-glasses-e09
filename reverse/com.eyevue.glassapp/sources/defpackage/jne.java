package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class jne implements go4 {
    public static final int c = 0;

    @dza
    public final iz a;
    public final int b;

    public jne(@dza iz izVar, int i) {
        this.a = izVar;
        this.b = i;
    }

    @Override // defpackage.go4
    public void applyTo(@dza mo4 mo4Var) {
        if (mo4Var.hasComposition$ui_text_release()) {
            int compositionStart$ui_text_release = mo4Var.getCompositionStart$ui_text_release();
            mo4Var.replace$ui_text_release(mo4Var.getCompositionStart$ui_text_release(), mo4Var.getCompositionEnd$ui_text_release(), getText());
            if (getText().length() > 0) {
                mo4Var.setComposition$ui_text_release(compositionStart$ui_text_release, getText().length() + compositionStart$ui_text_release);
            }
        } else {
            int selectionStart$ui_text_release = mo4Var.getSelectionStart$ui_text_release();
            mo4Var.replace$ui_text_release(mo4Var.getSelectionStart$ui_text_release(), mo4Var.getSelectionEnd$ui_text_release(), getText());
            if (getText().length() > 0) {
                mo4Var.setComposition$ui_text_release(selectionStart$ui_text_release, getText().length() + selectionStart$ui_text_release);
            }
        }
        int cursor$ui_text_release = mo4Var.getCursor$ui_text_release();
        int i = this.b;
        mo4Var.setCursor$ui_text_release(y6d.coerceIn(i > 0 ? (cursor$ui_text_release + i) - 1 : (cursor$ui_text_release + i) - getText().length(), 0, mo4Var.getLength$ui_text_release()));
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jne)) {
            return false;
        }
        jne jneVar = (jne) obj;
        return t08.areEqual(getText(), jneVar.getText()) && this.b == jneVar.b;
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
        return "SetComposingTextCommand(text='" + getText() + "', newCursorPosition=" + this.b + ')';
    }

    public jne(@dza String str, int i) {
        this(new iz(str, null, null, 6, null), i);
    }
}
