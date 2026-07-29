package com.hjq.permissions;

import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import defpackage.bnb;
import defpackage.bw;
import defpackage.c7c;
import defpackage.c8c;
import defpackage.cnb;
import defpackage.g8c;
import defpackage.jef;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nt;
import defpackage.r8c;
import defpackage.z6c;
import defpackage.zmb;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class XXPermissions {
    public static final int e = 1025;
    public static bnb f;
    public static Boolean g;

    @kya
    public final List<String> a = new ArrayList();

    @l1b
    public final Context b;

    @l1b
    public bnb c;

    @l1b
    public Boolean d;

    public static class a implements bnb {
    }

    private XXPermissions(@l1b Context context) {
        this.b = context;
    }

    public static boolean containsSpecial(@kya String... strArr) {
        return containsSpecial(r8c.b(strArr));
    }

    public static List<String> getDenied(@kya Context context, @kya String... strArr) {
        return getDenied(context, r8c.b(strArr));
    }

    public static bnb getInterceptor() {
        if (f == null) {
            f = new a();
        }
        return f;
    }

    private boolean isCheckMode(@kya Context context) {
        if (this.d == null) {
            if (g == null) {
                g = Boolean.valueOf(r8c.p(context));
            }
            this.d = g;
        }
        return this.d.booleanValue();
    }

    public static boolean isDoNotAskAgainPermissions(@kya Activity activity, @kya String... strArr) {
        return isDoNotAskAgainPermissions(activity, r8c.b(strArr));
    }

    public static boolean isGranted(@kya Context context, @kya String... strArr) {
        return isGranted(context, r8c.b(strArr));
    }

    public static boolean isSpecial(@kya String str) {
        return z6c.l(str);
    }

    public static void setCheckMode(boolean z) {
        g = Boolean.valueOf(z);
    }

    public static void setInterceptor(bnb bnbVar) {
        f = bnbVar;
    }

    public static void startPermissionActivity(@kya Context context) {
        startPermissionActivity(context, new ArrayList(0));
    }

    public static XXPermissions with(@kya Context context) {
        return new XXPermissions(context);
    }

    public XXPermissions interceptor(@l1b bnb bnbVar) {
        this.c = bnbVar;
        return this;
    }

    public XXPermissions permission(@l1b String str) {
        if (str == null || r8c.g(this.a, str)) {
            return this;
        }
        this.a.add(str);
        return this;
    }

    public void request(@l1b zmb zmbVar) {
        if (this.b == null) {
            return;
        }
        if (this.c == null) {
            this.c = getInterceptor();
        }
        Context context = this.b;
        bnb bnbVar = this.c;
        ArrayList arrayList = new ArrayList(this.a);
        boolean zIsCheckMode = isCheckMode(context);
        Activity activityJ = r8c.j(context);
        if (c7c.a(activityJ, zIsCheckMode) && c7c.j(arrayList, zIsCheckMode)) {
            if (zIsCheckMode) {
                nt ntVarL = r8c.l(context);
                c7c.g(context, arrayList);
                c7c.m(context, arrayList, ntVarL);
                c7c.b(arrayList);
                c7c.c(arrayList);
                c7c.k(activityJ, arrayList, ntVarL);
                c7c.i(arrayList, ntVarL);
                c7c.h(arrayList, ntVarL);
                c7c.l(arrayList);
                c7c.n(context, arrayList);
                c7c.f(context, arrayList, ntVarL);
            }
            c7c.o(arrayList);
            if (!z6c.k(context, arrayList)) {
                bnbVar.launchPermissionRequest(activityJ, arrayList, zmbVar);
            } else {
                bnbVar.grantedPermissionRequest(activityJ, arrayList, arrayList, true, zmbVar);
                bnbVar.finishPermissionRequest(activityJ, arrayList, true, zmbVar);
            }
        }
    }

    public boolean revokeOnKill() {
        Context context = this.b;
        if (context == null) {
            return false;
        }
        List<String> list = this.a;
        if (list.isEmpty() || !bw.f()) {
            return false;
        }
        try {
            if (list.size() == 1) {
                context.revokeSelfPermissionOnKill(list.get(0));
            } else {
                context.revokeSelfPermissionsOnKill(list);
            }
            return true;
        } catch (IllegalArgumentException e2) {
            if (isCheckMode(context)) {
                throw e2;
            }
            e2.printStackTrace();
            return false;
        }
    }

    public XXPermissions unchecked() {
        this.d = Boolean.FALSE;
        return this;
    }

    public static boolean containsSpecial(@kya List<String> list) {
        return z6c.a(list);
    }

    public static List<String> getDenied(@kya Context context, @kya String[]... strArr) {
        return getDenied(context, r8c.c(strArr));
    }

    public static boolean isDoNotAskAgainPermissions(@kya Activity activity, @kya String[]... strArr) {
        return isDoNotAskAgainPermissions(activity, r8c.c(strArr));
    }

    public static boolean isGranted(@kya Context context, @kya String[]... strArr) {
        return isGranted(context, r8c.c(strArr));
    }

    public static void startPermissionActivity(@kya Context context, @kya String... strArr) {
        startPermissionActivity(context, r8c.b(strArr));
    }

    public static XXPermissions with(@kya Fragment fragment) {
        return with(fragment.getActivity());
    }

    public static List<String> getDenied(@kya Context context, @kya List<String> list) {
        return z6c.b(context, list);
    }

    public static boolean isDoNotAskAgainPermissions(@kya Activity activity, @kya List<String> list) {
        return z6c.i(activity, list);
    }

    public static boolean isGranted(@kya Context context, @kya List<String> list) {
        return z6c.k(context, list);
    }

    public static void startPermissionActivity(@kya Context context, @kya String[]... strArr) {
        startPermissionActivity(context, r8c.c(strArr));
    }

    public static XXPermissions with(@kya androidx.fragment.app.Fragment fragment) {
        return with(fragment.getActivity());
    }

    public XXPermissions permission(@l1b String... strArr) {
        return permission(r8c.b(strArr));
    }

    public static void startPermissionActivity(@kya Context context, @kya List<String> list) {
        Activity activityJ = r8c.j(context);
        if (activityJ != null) {
            startPermissionActivity(activityJ, list);
            return;
        }
        Intent intentN = r8c.n(context, list);
        if (!(context instanceof Activity)) {
            intentN.addFlags(268435456);
        }
        jef.g(context, intentN);
    }

    public XXPermissions permission(@l1b String[]... strArr) {
        return permission(r8c.c(strArr));
    }

    public XXPermissions permission(@l1b List<String> list) {
        if (list != null && !list.isEmpty()) {
            for (String str : list) {
                if (!r8c.g(this.a, str)) {
                    this.a.add(str);
                }
            }
        }
        return this;
    }

    public static void startPermissionActivity(@kya Activity activity) {
        startPermissionActivity(activity, (List<String>) new ArrayList(0));
    }

    public static void startPermissionActivity(@kya Activity activity, @kya String... strArr) {
        startPermissionActivity(activity, (List<String>) r8c.b(strArr));
    }

    public static void startPermissionActivity(@kya Activity activity, @kya String[]... strArr) {
        startPermissionActivity(activity, (List<String>) r8c.c(strArr));
    }

    public static void startPermissionActivity(@kya Activity activity, @kya List<String> list) {
        startPermissionActivity(activity, list, 1025);
    }

    public static void startPermissionActivity(@kya Activity activity, @kya List<String> list, int i) {
        jef.j(activity, r8c.n(activity, list), i);
    }

    public static void startPermissionActivity(@kya Activity activity, @kya String str, @l1b cnb cnbVar) {
        startPermissionActivity(activity, r8c.b(str), cnbVar);
    }

    public static void startPermissionActivity(@kya Activity activity, @kya String[] strArr, @l1b cnb cnbVar) {
        startPermissionActivity(activity, r8c.c(strArr), cnbVar);
    }

    public static void startPermissionActivity(@kya Activity activity, @kya List<String> list, @l1b cnb cnbVar) {
        if (list.isEmpty()) {
            jef.e(activity, c8c.b(activity));
        } else {
            g8c.launch(activity, list, cnbVar);
        }
    }

    public static void startPermissionActivity(@kya Fragment fragment) {
        startPermissionActivity(fragment, new ArrayList(0));
    }

    public static void startPermissionActivity(@kya Fragment fragment, @kya String... strArr) {
        startPermissionActivity(fragment, r8c.b(strArr));
    }

    public static void startPermissionActivity(@kya Fragment fragment, @kya String[]... strArr) {
        startPermissionActivity(fragment, r8c.c(strArr));
    }

    public static void startPermissionActivity(@kya Fragment fragment, @kya List<String> list) {
        startPermissionActivity(fragment, list, 1025);
    }

    public static void startPermissionActivity(@kya Fragment fragment, @kya List<String> list, int i) {
        Activity activity = fragment.getActivity();
        if (activity == null) {
            return;
        }
        if (list.isEmpty()) {
            jef.f(fragment, c8c.b(activity));
        } else {
            jef.k(fragment, r8c.n(activity, list), i);
        }
    }

    public static void startPermissionActivity(@kya Fragment fragment, @kya String str, @l1b cnb cnbVar) {
        startPermissionActivity(fragment, r8c.b(str), cnbVar);
    }

    public static void startPermissionActivity(@kya Fragment fragment, @kya String[] strArr, @l1b cnb cnbVar) {
        startPermissionActivity(fragment, r8c.c(strArr), cnbVar);
    }

    public static void startPermissionActivity(@kya Fragment fragment, @kya List<String> list, @l1b cnb cnbVar) {
        Activity activity = fragment.getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        if (bw.i() && activity.isDestroyed()) {
            return;
        }
        if (list.isEmpty()) {
            jef.f(fragment, c8c.b(activity));
        } else {
            g8c.launch(activity, list, cnbVar);
        }
    }

    public static void startPermissionActivity(@kya androidx.fragment.app.Fragment fragment) {
        startPermissionActivity(fragment, new ArrayList());
    }

    public static void startPermissionActivity(@kya androidx.fragment.app.Fragment fragment, @kya String... strArr) {
        startPermissionActivity(fragment, r8c.b(strArr));
    }

    public static void startPermissionActivity(@kya androidx.fragment.app.Fragment fragment, @kya String[]... strArr) {
        startPermissionActivity(fragment, r8c.c(strArr));
    }

    public static void startPermissionActivity(@kya androidx.fragment.app.Fragment fragment, @kya List<String> list) {
        startPermissionActivity(fragment, list, 1025);
    }

    public static void startPermissionActivity(@kya androidx.fragment.app.Fragment fragment, @kya List<String> list, int i) {
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return;
        }
        if (list.isEmpty()) {
            jef.h(fragment, c8c.b(activity));
        } else {
            jef.l(fragment, r8c.n(activity, list), i);
        }
    }

    public static void startPermissionActivity(@kya androidx.fragment.app.Fragment fragment, @kya String str, @l1b cnb cnbVar) {
        startPermissionActivity(fragment, r8c.b(str), cnbVar);
    }

    public static void startPermissionActivity(@kya androidx.fragment.app.Fragment fragment, @kya String[] strArr, @l1b cnb cnbVar) {
        startPermissionActivity(fragment, r8c.c(strArr), cnbVar);
    }

    public static void startPermissionActivity(@kya androidx.fragment.app.Fragment fragment, @kya List<String> list, @l1b cnb cnbVar) {
        FragmentActivity activity = fragment.getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        if (bw.i() && activity.isDestroyed()) {
            return;
        }
        if (list.isEmpty()) {
            jef.h(fragment, c8c.b(activity));
        } else {
            g8c.launch(activity, list, cnbVar);
        }
    }
}
