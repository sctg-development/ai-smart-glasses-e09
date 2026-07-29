package com.google.firebase;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.ag8;
import defpackage.hq3;
import defpackage.oj2;
import defpackage.pv3;
import defpackage.tqh;
import defpackage.vr8;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class FirebaseCommonRegistrar implements ComponentRegistrar {
    public static final String a = "fire-android";
    public static final String b = "fire-core";
    public static final String c = "device-name";
    public static final String d = "device-model";
    public static final String e = "device-brand";
    public static final String f = "android-target-sdk";
    public static final String g = "android-min-sdk";
    public static final String h = "android-platform";
    public static final String i = "android-installer";
    public static final String j = "kotlin";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$getComponents$0(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$getComponents$1(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        return applicationInfo != null ? String.valueOf(applicationInfo.minSdkVersion) : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$getComponents$2(Context context) {
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.television")) {
            return "tv";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            return "watch";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.automotive")) {
            return "auto";
        }
        return context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") ? "embedded" : "";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String lambda$getComponents$3(Context context) {
        String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
        return installerPackageName != null ? safeValue(installerPackageName) : "";
    }

    private static String safeValue(String str) {
        return str.replace(' ', '_').replace(tqh.j, '_');
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<oj2<?>> getComponents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(pv3.component());
        arrayList.add(hq3.component());
        arrayList.add(vr8.create(a, String.valueOf(Build.VERSION.SDK_INT)));
        arrayList.add(vr8.create(b, BuildConfig.VERSION_NAME));
        arrayList.add(vr8.create(c, safeValue(Build.PRODUCT)));
        arrayList.add(vr8.create(d, safeValue(Build.DEVICE)));
        arrayList.add(vr8.create(e, safeValue(Build.BRAND)));
        arrayList.add(vr8.fromContext(f, new vr8.a() { // from class: hm5
            @Override // vr8.a
            public final String extract(Object obj) {
                return FirebaseCommonRegistrar.lambda$getComponents$0((Context) obj);
            }
        }));
        arrayList.add(vr8.fromContext(g, new vr8.a() { // from class: im5
            @Override // vr8.a
            public final String extract(Object obj) {
                return FirebaseCommonRegistrar.lambda$getComponents$1((Context) obj);
            }
        }));
        arrayList.add(vr8.fromContext(h, new vr8.a() { // from class: jm5
            @Override // vr8.a
            public final String extract(Object obj) {
                return FirebaseCommonRegistrar.lambda$getComponents$2((Context) obj);
            }
        }));
        arrayList.add(vr8.fromContext(i, new vr8.a() { // from class: km5
            @Override // vr8.a
            public final String extract(Object obj) {
                return FirebaseCommonRegistrar.lambda$getComponents$3((Context) obj);
            }
        }));
        String strDetectVersion = ag8.detectVersion();
        if (strDetectVersion != null) {
            arrayList.add(vr8.create(j, strDetectVersion));
        }
        return arrayList;
    }
}
