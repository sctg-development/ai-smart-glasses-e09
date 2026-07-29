package defpackage;

import com.permissionx.guolindev.dialog.RationaleDialogFragment;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class af6 {
    public a7c a;
    public tr1 b;

    public af6(a7c a7cVar, tr1 tr1Var) {
        this.a = a7cVar;
        this.b = tr1Var;
    }

    public void showForwardToSettingsDialog(List<String> list, String str, String str2, String str3) {
        this.a.showHandlePermissionDialog(this.b, false, list, str, str2, str3);
    }

    public void showForwardToSettingsDialog(List<String> list, String str, String str2) {
        showForwardToSettingsDialog(list, str, str2, null);
    }

    public void showForwardToSettingsDialog(@kya c7d c7dVar) {
        this.a.showHandlePermissionDialog(this.b, false, c7dVar);
    }

    public void showForwardToSettingsDialog(@kya RationaleDialogFragment rationaleDialogFragment) {
        this.a.showHandlePermissionDialog(this.b, false, rationaleDialogFragment);
    }
}
