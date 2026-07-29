package com.permissionx.guolindev.request;

import android.app.Dialog;
import android.content.Intent;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.util.Log;
import androidx.fragment.app.Fragment;
import defpackage.a7c;
import defpackage.kya;
import defpackage.l1b;
import defpackage.pxf;
import defpackage.tr1;
import defpackage.u65;
import defpackage.v65;
import defpackage.v8c;
import defpackage.y6c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class InvisibleFragment extends Fragment {
    public static final int C = 4;
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 1;
    public static final int f = 2;
    public static final int m = 3;
    public a7c a;
    public tr1 b;

    private boolean checkForGC() {
        if (this.a != null && this.b != null) {
            return true;
        }
        Log.w("PermissionX", "PermissionBuilder and ChainTask should not be null at this time, so we can do nothing in this case.");
        return false;
    }

    private void onRequestBackgroundLocationPermissionResult() {
        if (checkForGC()) {
            if (v8c.isGranted(getContext(), "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                this.a.k.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                this.a.l.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                this.a.m.remove("android.permission.ACCESS_BACKGROUND_LOCATION");
                this.b.finish();
                return;
            }
            boolean zShouldShowRequestPermissionRationale = shouldShowRequestPermissionRationale("android.permission.ACCESS_BACKGROUND_LOCATION");
            a7c a7cVar = this.a;
            if ((a7cVar.q == null && a7cVar.r == null) || !zShouldShowRequestPermissionRationale) {
                if (a7cVar.s != null && !zShouldShowRequestPermissionRationale) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                    this.a.s.onForwardToSettings(this.b.getForwardScope(), arrayList);
                }
                this.b.finish();
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add("android.permission.ACCESS_BACKGROUND_LOCATION");
            a7c a7cVar2 = this.a;
            v65 v65Var = a7cVar2.r;
            if (v65Var != null) {
                v65Var.onExplainReason(this.b.getExplainScope(), arrayList2, false);
            } else {
                a7cVar2.q.onExplainReason(this.b.getExplainScope(), arrayList2);
            }
            if (this.a.i) {
                return;
            }
            this.b.finish();
        }
    }

    private void onRequestManageExternalStoragePermissionResult() {
        if (Build.VERSION.SDK_INT < 30) {
            this.b.finish();
            return;
        }
        if (Environment.isExternalStorageManager()) {
            this.b.finish();
            return;
        }
        a7c a7cVar = this.a;
        u65 u65Var = a7cVar.q;
        if (u65Var == null && a7cVar.r == null) {
            return;
        }
        v65 v65Var = a7cVar.r;
        if (v65Var != null) {
            v65Var.onExplainReason(this.b.getExplainScope(), Collections.singletonList("android.permission.MANAGE_EXTERNAL_STORAGE"), false);
        } else {
            u65Var.onExplainReason(this.b.getExplainScope(), Collections.singletonList("android.permission.MANAGE_EXTERNAL_STORAGE"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x013c  */
    private void onRequestNormalPermissionsResult(String[] strArr, int[] iArr) {
        if (!checkForGC() || strArr == null || iArr == null || strArr.length != iArr.length) {
            return;
        }
        this.a.k.clear();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < strArr.length; i++) {
            String str = strArr[i];
            if (iArr[i] == 0) {
                this.a.k.add(str);
                this.a.l.remove(str);
                this.a.m.remove(str);
            } else if (shouldShowRequestPermissionRationale(str)) {
                arrayList.add(strArr[i]);
                this.a.l.add(str);
            } else {
                arrayList2.add(strArr[i]);
                this.a.m.add(str);
                this.a.l.remove(str);
            }
        }
        ArrayList<String> arrayList3 = new ArrayList();
        arrayList3.addAll(this.a.l);
        arrayList3.addAll(this.a.m);
        for (String str2 : arrayList3) {
            if (v8c.isGranted(getContext(), str2)) {
                this.a.l.remove(str2);
                this.a.k.add(str2);
            }
        }
        if (this.a.k.size() == this.a.f.size()) {
            this.b.finish();
            return;
        }
        a7c a7cVar = this.a;
        if ((a7cVar.q == null && a7cVar.r == null) || arrayList.isEmpty()) {
            if (this.a.s == null || (arrayList2.isEmpty() && this.a.n.isEmpty())) {
                this.b.finish();
            } else {
                this.a.n.clear();
                this.a.s.onForwardToSettings(this.b.getForwardScope(), new ArrayList(this.a.m));
            }
            this.a.i = false;
        }
        a7c a7cVar2 = this.a;
        v65 v65Var = a7cVar2.r;
        if (v65Var != null) {
            v65Var.onExplainReason(this.b.getExplainScope(), new ArrayList(this.a.l), false);
        } else {
            a7cVar2.q.onExplainReason(this.b.getExplainScope(), new ArrayList(this.a.l));
        }
        this.a.n.addAll(arrayList2);
        if (!this.a.i) {
            this.b.finish();
        }
        this.a.i = false;
    }

    private void onRequestSystemAlertWindowPermissionResult() {
        if (Settings.canDrawOverlays(getContext())) {
            this.b.finish();
            return;
        }
        a7c a7cVar = this.a;
        u65 u65Var = a7cVar.q;
        if (u65Var == null && a7cVar.r == null) {
            return;
        }
        v65 v65Var = a7cVar.r;
        if (v65Var != null) {
            v65Var.onExplainReason(this.b.getExplainScope(), Collections.singletonList(y6c.f), false);
        } else {
            u65Var.onExplainReason(this.b.getExplainScope(), Collections.singletonList(y6c.f));
        }
    }

    private void onRequestWriteSettingsPermissionResult() {
        if (Settings.System.canWrite(getContext())) {
            this.b.finish();
            return;
        }
        a7c a7cVar = this.a;
        u65 u65Var = a7cVar.q;
        if (u65Var == null && a7cVar.r == null) {
            return;
        }
        v65 v65Var = a7cVar.r;
        if (v65Var != null) {
            v65Var.onExplainReason(this.b.getExplainScope(), Collections.singletonList(y6c.g), false);
        } else {
            u65Var.onExplainReason(this.b.getExplainScope(), Collections.singletonList(y6c.g));
        }
    }

    public void a(a7c a7cVar, tr1 tr1Var) {
        this.a = a7cVar;
        this.b = tr1Var;
        requestPermissions(new String[]{"android.permission.ACCESS_BACKGROUND_LOCATION"}, 2);
    }

    public void b(a7c a7cVar, tr1 tr1Var) {
        this.a = a7cVar;
        this.b = tr1Var;
        if (Build.VERSION.SDK_INT < 30 || Environment.isExternalStorageManager()) {
            onRequestManageExternalStoragePermissionResult();
        } else {
            startActivityForResult(new Intent("android.settings.MANAGE_ALL_FILES_ACCESS_PERMISSION"), 4);
        }
    }

    public void c(a7c a7cVar, Set<String> set, tr1 tr1Var) {
        this.a = a7cVar;
        this.b = tr1Var;
        requestPermissions((String[]) set.toArray(new String[0]), 1);
    }

    @pxf(23)
    public void d(a7c a7cVar, tr1 tr1Var) {
        this.a = a7cVar;
        this.b = tr1Var;
        if (Settings.canDrawOverlays(getContext())) {
            onRequestSystemAlertWindowPermissionResult();
        } else {
            startActivityForResult(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION"), 2);
        }
    }

    @pxf(23)
    public void e(a7c a7cVar, tr1 tr1Var) {
        this.a = a7cVar;
        this.b = tr1Var;
        if (Settings.System.canWrite(getContext())) {
            onRequestWriteSettingsPermissionResult();
        } else {
            startActivityForResult(new Intent("android.settings.action.MANAGE_WRITE_SETTINGS"), 3);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, @l1b Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (checkForGC()) {
            if (i == 1) {
                this.b.requestAgain(new ArrayList(this.a.o));
                return;
            }
            if (i == 2) {
                onRequestSystemAlertWindowPermissionResult();
            } else if (i == 3) {
                onRequestWriteSettingsPermissionResult();
            } else {
                if (i != 4) {
                    return;
                }
                onRequestManageExternalStoragePermissionResult();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Dialog dialog;
        super.onDestroy();
        if (checkForGC() && (dialog = this.a.e) != null && dialog.isShowing()) {
            this.a.e.dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, @kya String[] strArr, @kya int[] iArr) {
        if (i == 1) {
            onRequestNormalPermissionsResult(strArr, iArr);
        } else if (i == 2) {
            onRequestBackgroundLocationPermissionResult();
        }
    }
}
