package defpackage;

import android.provider.Settings;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class gmd extends hs0 {
    public gmd(a7c a7cVar) {
        super(a7cVar);
    }

    @Override // defpackage.tr1
    public void request() {
        if (!this.d.shouldRequestSystemAlertWindowPermission()) {
            finish();
            return;
        }
        if (this.d.getTargetSdkVersion() < 23) {
            this.d.k.add(y6c.f);
            this.d.g.remove(y6c.f);
            finish();
            return;
        }
        if (Settings.canDrawOverlays(this.d.a)) {
            finish();
            return;
        }
        a7c a7cVar = this.d;
        if (a7cVar.q == null && a7cVar.r == null) {
            finish();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(y6c.f);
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
        this.d.requestSystemAlertWindowPermissionNow(this);
    }
}
