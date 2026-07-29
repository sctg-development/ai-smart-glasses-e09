package com.blankj.utilcode.util;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.util.Pair;
import android.view.MotionEvent;
import defpackage.d7c;
import defpackage.gx2;
import defpackage.kya;
import defpackage.l1b;
import defpackage.pxf;
import defpackage.smd;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class h {
    public static h m;
    public static f n;
    public static f o;
    public String[] a;
    public c b;
    public d c;
    public g d;
    public f e;
    public b f;
    public InterfaceC0228h g;
    public Set<String> h;
    public List<String> i;
    public List<String> j;
    public List<String> k;
    public List<String> l;

    public class a implements d.a {
        public final /* synthetic */ Runnable a;
        public final /* synthetic */ UtilsTransActivity b;

        public a(Runnable runnable, UtilsTransActivity utilsTransActivity) {
            this.a = runnable;
            this.b = utilsTransActivity;
        }

        @Override // com.blankj.utilcode.util.h.d.a
        public void again(boolean z) {
            if (!z) {
                this.b.finish();
                h.this.requestCallback();
                return;
            }
            h.this.k = new ArrayList();
            h.this.l = new ArrayList();
            this.a.run();
        }
    }

    public interface b {
        void onDenied(@kya List<String> list, @kya List<String> list2);

        void onGranted(@kya List<String> list);
    }

    public interface c {

        public interface a {
            void start(boolean z);
        }

        void explain(@kya UtilsTransActivity utilsTransActivity, @kya List<String> list, @kya a aVar);
    }

    public interface d {

        public interface a {
            void again(boolean z);
        }

        void rationale(@kya UtilsTransActivity utilsTransActivity, @kya a aVar);
    }

    @smd(api = 23)
    public static final class e extends UtilsTransActivity.a {
        public static final String a = "TYPE";
        public static final int b = 1;
        public static final int c = 2;
        public static final int d = 3;
        public static int e = -1;
        public static e f = new e();

        public static class a implements l.b<Intent> {
            public final /* synthetic */ int a;

            public a(int i) {
                this.a = i;
            }

            @Override // com.blankj.utilcode.util.l.b
            public void accept(Intent intent) {
                intent.putExtra("TYPE", this.a);
            }
        }

        public class b implements c.a {
            public final /* synthetic */ UtilsTransActivity a;

            public b(UtilsTransActivity utilsTransActivity) {
                this.a = utilsTransActivity;
            }

            @Override // com.blankj.utilcode.util.h.c.a
            public void start(boolean z) {
                if (z) {
                    e.this.requestPermissions(this.a);
                } else {
                    this.a.finish();
                }
            }
        }

        public class c implements Runnable {
            public final /* synthetic */ UtilsTransActivity a;

            public c(UtilsTransActivity utilsTransActivity) {
                this.a = utilsTransActivity;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.requestPermissions((String[]) h.m.i.toArray(new String[0]), 1);
            }
        }

        private void checkRequestCallback(int i) {
            if (i == 2) {
                if (h.n == null) {
                    return;
                }
                if (h.isGrantedWriteSettings()) {
                    h.n.onGranted();
                } else {
                    h.n.onDenied();
                }
                f unused = h.n = null;
                return;
            }
            if (i != 3 || h.o == null) {
                return;
            }
            if (h.isGrantedDrawOverlays()) {
                h.o.onGranted();
            } else {
                h.o.onDenied();
            }
            f unused2 = h.o = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void requestPermissions(UtilsTransActivity utilsTransActivity) {
            if (h.m.shouldRationale(utilsTransActivity, new c(utilsTransActivity))) {
                return;
            }
            utilsTransActivity.requestPermissions((String[]) h.m.i.toArray(new String[0]), 1);
        }

        public static void start(int i) {
            UtilsTransActivity.start(new a(i), f);
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.a
        public boolean dispatchTouchEvent(@kya UtilsTransActivity utilsTransActivity, MotionEvent motionEvent) {
            if (utilsTransActivity == null) {
                throw new NullPointerException("Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            utilsTransActivity.finish();
            return true;
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.a
        public void onActivityResult(@kya UtilsTransActivity utilsTransActivity, int i, int i2, Intent intent) {
            if (utilsTransActivity == null) {
                throw new NullPointerException("Argument 'activity' of type UtilsTransActivity (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            utilsTransActivity.finish();
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.a
        public void onCreated(@kya UtilsTransActivity utilsTransActivity, @l1b Bundle bundle) {
            if (utilsTransActivity == null) {
                throw new NullPointerException("Argument 'activity' of type UtilsTransActivity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            utilsTransActivity.getWindow().addFlags(262160);
            int intExtra = utilsTransActivity.getIntent().getIntExtra("TYPE", -1);
            if (intExtra != 1) {
                if (intExtra == 2) {
                    e = 2;
                    h.startWriteSettingsActivity(utilsTransActivity, 2);
                    return;
                } else if (intExtra == 3) {
                    e = 3;
                    h.startOverlayPermissionActivity(utilsTransActivity, 3);
                    return;
                } else {
                    utilsTransActivity.finish();
                    Log.e("PermissionUtils", "type is wrong.");
                    return;
                }
            }
            if (h.m == null) {
                Log.e("PermissionUtils", "sInstance is null.");
                utilsTransActivity.finish();
                return;
            }
            if (h.m.i == null) {
                Log.e("PermissionUtils", "mPermissionsRequest is null.");
                utilsTransActivity.finish();
                return;
            }
            if (h.m.i.size() <= 0) {
                Log.e("PermissionUtils", "mPermissionsRequest's size is no more than 0.");
                utilsTransActivity.finish();
                return;
            }
            if (h.m.g != null) {
                h.m.g.onActivityCreate(utilsTransActivity);
            }
            if (h.m.b == null) {
                requestPermissions(utilsTransActivity);
            } else {
                h.m.b.explain(utilsTransActivity, h.m.i, new b(utilsTransActivity));
                h.m.b = null;
            }
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.a
        public void onDestroy(@kya UtilsTransActivity utilsTransActivity) {
            if (utilsTransActivity == null) {
                throw new NullPointerException("Argument 'activity' of type UtilsTransActivity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            int i = e;
            if (i != -1) {
                checkRequestCallback(i);
                e = -1;
            }
            super.onDestroy(utilsTransActivity);
        }

        @Override // com.blankj.utilcode.util.UtilsTransActivity.a
        public void onRequestPermissionsResult(@kya UtilsTransActivity utilsTransActivity, int i, @kya String[] strArr, @kya int[] iArr) {
            if (utilsTransActivity == null) {
                throw new NullPointerException("Argument 'activity' of type UtilsTransActivity (#0 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            if (strArr == null) {
                throw new NullPointerException("Argument 'permissions' of type String[] (#2 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            if (iArr == null) {
                throw new NullPointerException("Argument 'grantResults' of type int[] (#3 out of 4, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
            utilsTransActivity.finish();
            if (h.m == null || h.m.i == null) {
                return;
            }
            h.m.onRequestPermissionsResult(utilsTransActivity);
        }
    }

    public interface f {
        void onDenied();

        void onGranted();
    }

    public interface g {
        void callback(boolean z, @kya List<String> list, @kya List<String> list2, @kya List<String> list3);
    }

    /* JADX INFO: renamed from: com.blankj.utilcode.util.h$h, reason: collision with other inner class name */
    public interface InterfaceC0228h {
        void onActivityCreate(@kya Activity activity);
    }

    private h(String... strArr) {
        this.a = strArr;
        m = this;
    }

    public static List<String> getPermissions() {
        return getPermissions(l.getApp().getPackageName());
    }

    private void getPermissionsStatus(Activity activity) {
        for (String str : this.i) {
            if (isGranted(str)) {
                this.j.add(str);
            } else {
                this.k.add(str);
                if (!activity.shouldShowRequestPermissionRationale(str)) {
                    this.l.add(str);
                }
            }
        }
    }

    private static Pair<List<String>, List<String>> getRequestAndDeniedPermissions(String... strArr) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<String> permissions2 = getPermissions();
        for (String str : strArr) {
            boolean z = false;
            for (String str2 : d7c.getPermissions(str)) {
                if (permissions2.contains(str2)) {
                    arrayList.add(str2);
                    z = true;
                }
            }
            if (!z) {
                arrayList2.add(str);
                Log.e("PermissionUtils", "U should add the permission of " + str + " in manifest.");
            }
        }
        return Pair.create(arrayList, arrayList2);
    }

    public static boolean isGranted(String... strArr) {
        Pair<List<String>, List<String>> requestAndDeniedPermissions = getRequestAndDeniedPermissions(strArr);
        if (!((List) requestAndDeniedPermissions.second).isEmpty()) {
            return false;
        }
        Iterator it = ((List) requestAndDeniedPermissions.first).iterator();
        while (it.hasNext()) {
            if (!isGranted((String) it.next())) {
                return false;
            }
        }
        return true;
    }

    @smd(api = 23)
    public static boolean isGrantedDrawOverlays() {
        return Settings.canDrawOverlays(l.getApp());
    }

    @smd(api = 23)
    public static boolean isGrantedWriteSettings() {
        return Settings.System.canWrite(l.getApp());
    }

    public static void launchAppDetailsSettings() {
        Intent intentW = n.W(l.getApp().getPackageName(), true);
        if (n.w0(intentW)) {
            l.getApp().startActivity(intentW);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRequestPermissionsResult(Activity activity) {
        getPermissionsStatus(activity);
        requestCallback();
    }

    public static h permission(String... strArr) {
        return new h(strArr);
    }

    public static h permissionGroup(String... strArr) {
        return permission(strArr);
    }

    private void rationalInner(UtilsTransActivity utilsTransActivity, Runnable runnable) {
        getPermissionsStatus(utilsTransActivity);
        this.c.rationale(utilsTransActivity, new a(runnable, utilsTransActivity));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void requestCallback() {
        g gVar = this.d;
        if (gVar != null) {
            gVar.callback(this.k.isEmpty(), this.j, this.l, this.k);
            this.d = null;
        }
        if (this.e != null) {
            if (this.k.isEmpty()) {
                this.e.onGranted();
            } else {
                this.e.onDenied();
            }
            this.e = null;
        }
        if (this.f != null) {
            if (this.i.size() == 0 || this.j.size() > 0) {
                this.f.onGranted(this.j);
            }
            if (!this.k.isEmpty()) {
                this.f.onDenied(this.l, this.k);
            }
            this.f = null;
        }
        this.c = null;
        this.g = null;
    }

    @smd(api = 23)
    public static void requestDrawOverlays(f fVar) {
        if (!isGrantedDrawOverlays()) {
            o = fVar;
            e.start(3);
        } else if (fVar != null) {
            fVar.onGranted();
        }
    }

    @smd(api = 23)
    public static void requestWriteSettings(f fVar) {
        if (!isGrantedWriteSettings()) {
            n = fVar;
            e.start(2);
        } else if (fVar != null) {
            fVar.onGranted();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @smd(api = 23)
    public boolean shouldRationale(UtilsTransActivity utilsTransActivity, Runnable runnable) {
        boolean z = false;
        if (this.c != null) {
            Iterator<String> it = this.i.iterator();
            while (it.hasNext()) {
                if (utilsTransActivity.shouldShowRequestPermissionRationale(it.next())) {
                    rationalInner(utilsTransActivity, runnable);
                    z = true;
                    break;
                }
            }
            this.c = null;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @pxf(23)
    public static void startOverlayPermissionActivity(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION");
        intent.setData(Uri.parse("package:" + l.getApp().getPackageName()));
        if (n.w0(intent)) {
            activity.startActivityForResult(intent, i);
        } else {
            launchAppDetailsSettings();
        }
    }

    @smd(api = 23)
    private void startPermissionActivity() {
        e.start(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @pxf(23)
    public static void startWriteSettingsActivity(Activity activity, int i) {
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + l.getApp().getPackageName()));
        if (n.w0(intent)) {
            activity.startActivityForResult(intent, i);
        } else {
            launchAppDetailsSettings();
        }
    }

    public h callback(g gVar) {
        this.d = gVar;
        return this;
    }

    public h explain(c cVar) {
        this.b = cVar;
        return this;
    }

    public h rationale(d dVar) {
        this.c = dVar;
        return this;
    }

    public void request() {
        String[] strArr = this.a;
        if (strArr == null || strArr.length <= 0) {
            Log.w("PermissionUtils", "No permissions to request.");
            return;
        }
        this.h = new LinkedHashSet();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new ArrayList();
        Pair<List<String>, List<String>> requestAndDeniedPermissions = getRequestAndDeniedPermissions(this.a);
        this.h.addAll((Collection) requestAndDeniedPermissions.first);
        this.k.addAll((Collection) requestAndDeniedPermissions.second);
        for (String str : this.h) {
            if (isGranted(str)) {
                this.j.add(str);
            } else {
                this.i.add(str);
            }
        }
        if (this.i.isEmpty()) {
            requestCallback();
        } else {
            startPermissionActivity();
        }
    }

    public h theme(InterfaceC0228h interfaceC0228h) {
        this.g = interfaceC0228h;
        return this;
    }

    public static List<String> getPermissions(String str) {
        try {
            String[] strArr = l.getApp().getPackageManager().getPackageInfo(str, 4096).requestedPermissions;
            return strArr == null ? Collections.emptyList() : Arrays.asList(strArr);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return Collections.emptyList();
        }
    }

    public h callback(f fVar) {
        this.e = fVar;
        return this;
    }

    public h callback(b bVar) {
        this.f = bVar;
        return this;
    }

    private static boolean isGranted(String str) {
        return gx2.checkSelfPermission(l.getApp(), str) == 0;
    }
}
