package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class c7d extends Dialog {
    public c7d(@kya Context context) {
        super(context);
    }

    @l1b
    public abstract View getNegativeButton();

    @kya
    public abstract List<String> getPermissionsToRequest();

    @kya
    public abstract View getPositiveButton();

    public c7d(@kya Context context, int i) {
        super(context, i);
    }

    public c7d(@kya Context context, boolean z, @l1b DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
    }
}
