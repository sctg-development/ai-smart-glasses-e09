package defpackage;

import android.os.Build;
import android.os.Environment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class yld extends hs0 {
    public static final String e = "android.permission.MANAGE_EXTERNAL_STORAGE";

    public yld(a7c a7cVar) {
        super(a7cVar);
    }

    @Override // defpackage.tr1
    public void request() {
        if (!this.d.shouldRequestManageExternalStoragePermission() || Build.VERSION.SDK_INT < 30) {
            finish();
            return;
        }
        if (Environment.isExternalStorageManager()) {
            finish();
            return;
        }
        a7c a7cVar = this.d;
        if (a7cVar.q == null && a7cVar.r == null) {
            finish();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("android.permission.MANAGE_EXTERNAL_STORAGE");
        a7c a7cVar2 = this.d;
        v65 v65Var = a7cVar2.r;
        if (v65Var != null) {
            v65Var.onExplainReason(getExplainScope(), arrayList, true);
        } else {
            a7cVar2.q.onExplainReason(getExplainScope(), arrayList);
        }
    }

    @Override // defpackage.tr1
    public void requestAgain(List<String> list) {
        this.d.requestManageExternalStoragePermissionNow(this);
    }
}
