package com.liulishuo.okdownload;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nrf;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

/* JADX INFO: loaded from: classes5.dex */
public class OkDownloadProvider extends ContentProvider {

    @SuppressFBWarnings({"ST"})
    @nrf({"StaticFieldLeak"})
    public static Context a;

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
        a = getContext();
        return true;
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
