package defpackage;

import android.R;

/* JADX INFO: loaded from: classes.dex */
public enum n1g {
    Cut(R.string.cut),
    Copy(R.string.copy),
    Paste(R.string.paste),
    SelectAll(R.string.selectAll);

    public final int a;

    n1g(int i) {
        this.a = i;
    }

    @q8d
    @dza
    @rk2
    public final String resolvedString(@k1b jm2 jm2Var, int i) {
        if (qm2.isTraceInProgress()) {
            qm2.traceEventStart(-309609081, i, -1, "androidx.compose.foundation.text.TextContextMenuItems.resolvedString (ContextMenu.android.kt:89)");
        }
        String strStringResource = ukf.stringResource(this.a, jm2Var, 0);
        if (qm2.isTraceInProgress()) {
            qm2.traceEventEnd();
        }
        return strStringResource;
    }
}
