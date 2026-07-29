package defpackage;

import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public abstract class hs0 implements tr1 {

    @cb8
    @k1b
    public tr1 a;
    public w65 b;
    public af6 c;

    @dza
    @cb8
    public a7c d;

    public hs0(@dza a7c a7cVar) {
        t08.checkNotNullParameter(a7cVar, "pb");
        this.d = a7cVar;
        this.b = new w65(a7cVar, this);
        this.c = new af6(this.d, this);
        this.b = new w65(this.d, this);
        this.c = new af6(this.d, this);
    }

    @Override // defpackage.tr1
    public void finish() {
        tr1 tr1Var = this.a;
        if (tr1Var != null) {
            tr1Var.request();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.d.l);
        arrayList.addAll(this.d.m);
        arrayList.addAll(this.d.j);
        if (this.d.shouldRequestBackgroundLocationPermission()) {
            if (v8c.isGranted(this.d.getActivity(), "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                this.d.k.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            } else {
                arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            }
        }
        if (this.d.shouldRequestSystemAlertWindowPermission() && this.d.getTargetSdkVersion() >= 23) {
            if (Settings.canDrawOverlays(this.d.getActivity())) {
                this.d.k.add(y6c.f);
            } else {
                arrayList.add(y6c.f);
            }
        }
        if (this.d.shouldRequestWriteSettingsPermission() && this.d.getTargetSdkVersion() >= 23) {
            if (Settings.System.canWrite(this.d.getActivity())) {
                this.d.k.add(y6c.g);
            } else {
                arrayList.add(y6c.g);
            }
        }
        if (this.d.shouldRequestManageExternalStoragePermission()) {
            if (Build.VERSION.SDK_INT < 30 || !Environment.isExternalStorageManager()) {
                arrayList.add("android.permission.MANAGE_EXTERNAL_STORAGE");
            } else {
                this.d.k.add("android.permission.MANAGE_EXTERNAL_STORAGE");
            }
        }
        old oldVar = this.d.p;
        if (oldVar != null) {
            t08.checkNotNull(oldVar);
            oldVar.onResult(arrayList.isEmpty(), new ArrayList(this.d.k), arrayList);
        }
        this.d.removeInvisibleFragment$permissionx_release();
    }

    @Override // defpackage.tr1
    @dza
    public w65 getExplainScope() {
        return this.b;
    }

    @Override // defpackage.tr1
    @dza
    public af6 getForwardScope() {
        return this.c;
    }
}
