package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class gn0 implements go4 {
    public static final int a = 0;

    @Override // defpackage.go4
    public void applyTo(@dza mo4 mo4Var) {
        if (mo4Var.hasComposition$ui_text_release()) {
            mo4Var.delete$ui_text_release(mo4Var.getCompositionStart$ui_text_release(), mo4Var.getCompositionEnd$ui_text_release());
            return;
        }
        if (mo4Var.getCursor$ui_text_release() != -1) {
            if (mo4Var.getCursor$ui_text_release() == 0) {
                return;
            }
            mo4Var.delete$ui_text_release(oa8.findPrecedingBreak(mo4Var.toString(), mo4Var.getCursor$ui_text_release()), mo4Var.getCursor$ui_text_release());
        } else {
            int selectionStart$ui_text_release = mo4Var.getSelectionStart$ui_text_release();
            int selectionEnd$ui_text_release = mo4Var.getSelectionEnd$ui_text_release();
            mo4Var.setCursor$ui_text_release(mo4Var.getSelectionStart$ui_text_release());
            mo4Var.delete$ui_text_release(selectionStart$ui_text_release, selectionEnd$ui_text_release);
        }
    }

    public boolean equals(@k1b Object obj) {
        return obj instanceof gn0;
    }

    public int hashCode() {
        return sdd.getOrCreateKotlinClass(gn0.class).hashCode();
    }

    @dza
    public String toString() {
        return "BackspaceCommand()";
    }
}
