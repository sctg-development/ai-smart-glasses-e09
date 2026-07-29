package com.permissionx.guolindev.dialog;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import defpackage.kya;
import defpackage.l1b;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RationaleDialogFragment extends DialogFragment {
    @l1b
    public abstract View getNegativeButton();

    @kya
    public abstract List<String> getPermissionsToRequest();

    @kya
    public abstract View getPositiveButton();

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@l1b Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            dismiss();
        }
    }
}
