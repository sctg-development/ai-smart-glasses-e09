package defpackage;

import android.os.Build;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class mld extends hs0 {
    public static final String e = "android.permission.ACCESS_BACKGROUND_LOCATION";

    public mld(a7c a7cVar) {
        super(a7cVar);
    }

    @Override // defpackage.tr1
    public void request() {
        if (this.d.shouldRequestBackgroundLocationPermission()) {
            if (Build.VERSION.SDK_INT < 29) {
                this.d.g.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                this.d.j.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            }
            if (v8c.isGranted(this.d.a, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                finish();
                return;
            }
            boolean zIsGranted = v8c.isGranted(this.d.a, y6c.H);
            boolean zIsGranted2 = v8c.isGranted(this.d.a, y6c.I);
            if (zIsGranted || zIsGranted2) {
                a7c a7cVar = this.d;
                if (a7cVar.q == null && a7cVar.r == null) {
                    requestAgain(null);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                a7c a7cVar2 = this.d;
                v65 v65Var = a7cVar2.r;
                if (v65Var != null) {
                    v65Var.onExplainReason(getExplainScope(), arrayList, true);
                    return;
                } else {
                    a7cVar2.q.onExplainReason(getExplainScope(), arrayList);
                    return;
                }
            }
        }
        finish();
    }

    @Override // defpackage.tr1
    public void requestAgain(List<String> list) {
        this.d.requestAccessBackgroundLocationNow(this);
    }
}
