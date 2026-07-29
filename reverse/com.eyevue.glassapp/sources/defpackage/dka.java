package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class dka implements go4 {
    public static final int b = 0;
    public final int a;

    public dka(int i) {
        this.a = i;
    }

    @Override // defpackage.go4
    public void applyTo(@dza mo4 mo4Var) {
        if (mo4Var.getCursor$ui_text_release() == -1) {
            mo4Var.setCursor$ui_text_release(mo4Var.getSelectionStart$ui_text_release());
        }
        int selectionStart$ui_text_release = mo4Var.getSelectionStart$ui_text_release();
        String string = mo4Var.toString();
        int i = this.a;
        int i2 = 0;
        if (i <= 0) {
            int i3 = -i;
            while (i2 < i3) {
                int iFindPrecedingBreak = oa8.findPrecedingBreak(string, selectionStart$ui_text_release);
                if (iFindPrecedingBreak == -1) {
                    break;
                }
                i2++;
                selectionStart$ui_text_release = iFindPrecedingBreak;
            }
        } else {
            while (i2 < i) {
                int iFindFollowingBreak = oa8.findFollowingBreak(string, selectionStart$ui_text_release);
                if (iFindFollowingBreak == -1) {
                    break;
                }
                i2++;
                selectionStart$ui_text_release = iFindFollowingBreak;
            }
        }
        mo4Var.setCursor$ui_text_release(selectionStart$ui_text_release);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dka) && this.a == ((dka) obj).a;
    }

    public final int getAmount() {
        return this.a;
    }

    public int hashCode() {
        return this.a;
    }

    @dza
    public String toString() {
        return "MoveCursorCommand(amount=" + this.a + ')';
    }
}
