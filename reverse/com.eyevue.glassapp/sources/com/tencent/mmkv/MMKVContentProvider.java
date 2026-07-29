package com.tencent.mmkv;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import defpackage.gd9;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes5.dex */
public class MMKVContentProvider extends ContentProvider {
    public static final String a = "KEY";
    public static final String b = "KEY_SIZE";
    public static final String c = "KEY_MODE";
    public static final String d = "KEY_CRYPT";
    public static final String e = "mmkvFromAshmemID";
    public static Uri f;

    @l1b
    public static Uri a(Context context) {
        String strQueryAuthority;
        Uri uri = f;
        if (uri != null) {
            return uri;
        }
        if (context == null || (strQueryAuthority = queryAuthority(context)) == null) {
            return null;
        }
        Uri uri2 = Uri.parse("content://" + strQueryAuthority);
        f = uri2;
        return uri2;
    }

    public static String b(@kya Context context, int i) {
        if (i == Process.myPid()) {
            return gd9.getCurrentProcessName(context);
        }
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return "";
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == i) {
                return runningAppProcessInfo.processName;
            }
        }
        return "";
    }

    @kya
    private Bundle mmkvFromAshmemID(String str, int i, int i2, String str2) throws RuntimeException {
        MMKV mmkvMmkvWithAshmemID = MMKV.mmkvWithAshmemID(getContext(), str, i, i2, str2);
        ParcelableMMKV parcelableMMKV = new ParcelableMMKV(mmkvMmkvWithAshmemID);
        Log.i("MMKV", str + " fd = " + mmkvMmkvWithAshmemID.ashmemFD() + ", meta fd = " + mmkvMmkvWithAshmemID.ashmemMetaFD());
        Bundle bundle = new Bundle();
        bundle.putParcelable(a, parcelableMMKV);
        return bundle;
    }

    @l1b
    private static String queryAuthority(Context context) {
        ProviderInfo providerInfo;
        try {
            ComponentName componentName = new ComponentName(context, MMKVContentProvider.class.getName());
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (providerInfo = packageManager.getProviderInfo(componentName, 0)) == null) {
                return null;
            }
            return providerInfo.authority;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // android.content.ContentProvider
    @l1b
    public Bundle call(@kya String str, @l1b String str2, @l1b Bundle bundle) {
        if (str.equals(e) && bundle != null) {
            try {
                return mmkvFromAshmemID(str2, bundle.getInt(b), bundle.getInt(c), bundle.getString(d));
            } catch (Exception e2) {
                Log.e("MMKV", e2.getMessage());
            }
        }
        return null;
    }

    @Override // android.content.ContentProvider
    public int delete(@kya Uri uri, @l1b String str, @l1b String[] strArr) {
        throw new UnsupportedOperationException("Not implement in MMKV");
    }

    @Override // android.content.ContentProvider
    @l1b
    public String getType(@kya Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @l1b
    public Uri insert(@kya Uri uri, @l1b ContentValues contentValues) {
        throw new UnsupportedOperationException("Not implement in MMKV");
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return getContext() != null;
    }

    @Override // android.content.ContentProvider
    @l1b
    public Cursor query(@kya Uri uri, @l1b String[] strArr, @l1b String str, @l1b String[] strArr2, @l1b String str2) {
        throw new UnsupportedOperationException("Not implement in MMKV");
    }

    @Override // android.content.ContentProvider
    public int update(@kya Uri uri, @l1b ContentValues contentValues, @l1b String str, @l1b String[] strArr) {
        throw new UnsupportedOperationException("Not implement in MMKV");
    }
}
