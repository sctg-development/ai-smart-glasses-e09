package defpackage;

import android.provider.Settings;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class kmd extends hs0 {
    public kmd(a7c a7cVar) {
        super(a7cVar);
    }

    @Override // defpackage.tr1
    public void request() {
        if (!this.d.shouldRequestWriteSettingsPermission()) {
            finish();
            return;
        }
        if (this.d.getTargetSdkVersion() < 23) {
            this.d.k.add(y6c.g);
            this.d.g.remove(y6c.g);
            finish();
            return;
        }
        if (Settings.System.canWrite(this.d.a)) {
            finish();
            return;
        }
        a7c a7cVar = this.d;
        if (a7cVar.q == null && a7cVar.r == null) {
            finish();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(y6c.g);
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
        this.d.requestWriteSettingsPermissionNow(this);
    }
}
