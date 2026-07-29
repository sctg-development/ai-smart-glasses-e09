package defpackage;

import android.os.Handler;
import android.view.inputmethod.InputConnection;

/* JADX INFO: loaded from: classes.dex */
@smd(24)
public class o1b extends n1b {
    public o1b(@dza InputConnection inputConnection, @dza gm6<? super m1b, u1h> gm6Var) {
        super(inputConnection, gm6Var);
    }

    @Override // defpackage.n1b
    public final void a(@dza InputConnection inputConnection) {
        inputConnection.closeConnection();
    }

    @Override // defpackage.n1b, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i, int i2) {
        InputConnection inputConnectionB = b();
        if (inputConnectionB != null) {
            return inputConnectionB.deleteSurroundingTextInCodePoints(i, i2);
        }
        return false;
    }

    @Override // defpackage.n1b, android.view.inputmethod.InputConnection
    @k1b
    public final Handler getHandler() {
        InputConnection inputConnectionB = b();
        if (inputConnectionB != null) {
            return inputConnectionB.getHandler();
        }
        return null;
    }
}
