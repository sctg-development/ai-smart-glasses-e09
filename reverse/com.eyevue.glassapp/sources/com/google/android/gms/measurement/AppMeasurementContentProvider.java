package com.google.android.gms.measurement;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzic;
import defpackage.kya;
import defpackage.l1b;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class AppMeasurementContentProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public void attachInfo(@kya Context context, @kya ProviderInfo providerInfo) {
        super.attachInfo(context, providerInfo);
        if ("com.google.android.gms.measurement.google_measurement_service".equals(providerInfo.authority)) {
            throw new IllegalStateException("Incorrect provider authority in manifest. Most likely due to a missing applicationId variable in application's build.gradle.");
        }
    }

    @Override // android.content.ContentProvider
    public int delete(@kya Uri uri, @l1b String str, @kya String[] strArr) {
        return 0;
    }

    @Override // android.content.ContentProvider
    @l1b
    public String getType(@kya Uri uri) {
        return null;
    }

    @Override // android.content.ContentProvider
    @l1b
    public Uri insert(@kya Uri uri, @kya ContentValues contentValues) {
        return null;
    }

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        Context context = getContext();
        Preconditions.checkNotNull(context);
        zzic.zzy(context, null, null);
        return false;
    }

    @Override // android.content.ContentProvider
    @l1b
    public Cursor query(@kya Uri uri, @kya String[] strArr, @l1b String str, @kya String[] strArr2, @l1b String str2) {
        return null;
    }

    @Override // android.content.ContentProvider
    public int update(@kya Uri uri, @l1b ContentValues contentValues, @l1b String str, @kya String[] strArr) {
        return 0;
    }
}
