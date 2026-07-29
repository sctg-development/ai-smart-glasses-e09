package androidx.appcompat.app;

import android.app.Dialog;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import defpackage.fpd;
import defpackage.i20;
import defpackage.kya;
import defpackage.l1b;
import defpackage.zj8;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatDialogFragment extends DialogFragment {
    public AppCompatDialogFragment() {
    }

    @Override // androidx.fragment.app.DialogFragment
    @kya
    public Dialog onCreateDialog(@l1b Bundle bundle) {
        return new i20(getContext(), getTheme());
    }

    @Override // androidx.fragment.app.DialogFragment
    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public void setupDialog(@kya Dialog dialog, int i) {
        if (!(dialog instanceof i20)) {
            super.setupDialog(dialog, i);
            return;
        }
        i20 i20Var = (i20) dialog;
        if (i != 1 && i != 2) {
            if (i != 3) {
                return;
            } else {
                dialog.getWindow().addFlags(24);
            }
        }
        i20Var.supportRequestWindowFeature(1);
    }

    public AppCompatDialogFragment(@zj8 int i) {
        super(i);
    }
}
