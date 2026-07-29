package defpackage;

import com.permissionx.guolindev.dialog.RationaleDialogFragment;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class w65 {
    public a7c a;
    public tr1 b;

    public w65(a7c a7cVar, tr1 tr1Var) {
        this.a = a7cVar;
        this.b = tr1Var;
    }

    public void showRequestReasonDialog(List<String> list, String str, String str2, String str3) {
        this.a.showHandlePermissionDialog(this.b, true, list, str, str2, str3);
    }

    public void showRequestReasonDialog(List<String> list, String str, String str2) {
        showRequestReasonDialog(list, str, str2, null);
    }

    public void showRequestReasonDialog(@kya c7d c7dVar) {
        this.a.showHandlePermissionDialog(this.b, true, c7dVar);
    }

    public void showRequestReasonDialog(@kya RationaleDialogFragment rationaleDialogFragment) {
        this.a.showHandlePermissionDialog(this.b, true, rationaleDialogFragment);
    }
}
