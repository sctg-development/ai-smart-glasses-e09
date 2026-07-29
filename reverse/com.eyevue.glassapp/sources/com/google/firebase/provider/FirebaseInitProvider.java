package com.google.firebase.provider;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import defpackage.jl5;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.xef;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes5.dex */
public class FirebaseInitProvider extends ContentProvider {
    public static final String a = "FirebaseInitProvider";

    @l1b
    public static xef b = xef.now();

    @kya
    public static AtomicBoolean c = new AtomicBoolean(false);

    @mkh
    public static final String d = "com.google.firebase.firebaseinitprovider";

    private static void checkContentProviderAuthority(@kya ProviderInfo providerInfo) {
        Preconditions.checkNotNull(providerInfo, "FirebaseInitProvider ProviderInfo cannot be null.");
        if (d.equals(providerInfo.authority)) {
            throw new IllegalStateException("Incorrect provider authority in manifest. Most likely due to a missing applicationId variable in application's build.gradle.");
        }
    }

    @l1b
    public static xef getStartupTime() {
        return b;
    }

    public static boolean isCurrentlyInitializing() {
        return c.get();
    }

    @Override // android.content.ContentProvider
    public void attachInfo(@kya Context context, @kya ProviderInfo providerInfo) {
        checkContentProviderAuthority(providerInfo);
        super.attachInfo(context, providerInfo);
    }

    @Override // android.content.ContentProvider
    public int delete(@kya Uri uri, @l1b String str, @l1b String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @l1b
    public String getType(@kya Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @l1b
    public Uri insert(@kya Uri uri, @l1b ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        try {
            c.set(true);
            if (jl5.initializeApp(getContext()) == null) {
                Log.i(a, "FirebaseApp initialization unsuccessful");
            } else {
                Log.i(a, "FirebaseApp initialization successful");
            }
            return false;
        } finally {
            c.set(false);
        }
    }

    @Override // android.content.ContentProvider
    @l1b
    public Cursor query(@kya Uri uri, @l1b String[] strArr, @l1b String str, @l1b String[] strArr2, @l1b String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@kya Uri uri, @l1b ContentValues contentValues, @l1b String str, @l1b String[] strArr) {
        return 0;
    }
}
