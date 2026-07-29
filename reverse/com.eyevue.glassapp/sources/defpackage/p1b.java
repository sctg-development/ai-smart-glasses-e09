package defpackage;

import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes.dex */
@smd(25)
public class p1b extends o1b {
    public p1b(@dza InputConnection inputConnection, @dza gm6<? super m1b, u1h> gm6Var) {
        super(inputConnection, gm6Var);
    }

    @Override // defpackage.n1b, android.view.inputmethod.InputConnection
    public final boolean commitContent(@dza InputContentInfo inputContentInfo, int i, @k1b Bundle bundle) {
        InputConnection inputConnectionB = b();
        if (inputConnectionB != null) {
            return inputConnectionB.commitContent(inputContentInfo, i, bundle);
        }
        return false;
    }
}
