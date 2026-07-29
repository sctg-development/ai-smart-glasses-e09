package defpackage;

import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes.dex */
@smd(25)
public final class h00 {

    @dza
    public static final h00 a = new h00();

    private h00() {
    }

    @la4
    public final boolean commitContent(@dza InputConnection inputConnection, @dza InputContentInfo inputContentInfo, int i, @k1b Bundle bundle) {
        return inputConnection.commitContent(inputContentInfo, i, bundle);
    }
}
