package androidx.startup;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import defpackage.kya;
import defpackage.l1b;
import defpackage.vef;

/* JADX INFO: loaded from: classes3.dex */
public class InitializationProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final int delete(@kya Uri uri, @l1b String str, @l1b String[] strArr) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    @l1b
    public final String getType(@kya Uri uri) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    @l1b
    public final Uri insert(@kya Uri uri, @l1b ContentValues contentValues) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Context context = getContext();
        if (context == null) {
            throw new vef("Context cannot be null");
        }
        if (context.getApplicationContext() == null) {
            return true;
        }
        a.getInstance(context).a();
        return true;
    }

    @Override // android.content.ContentProvider
    @l1b
    public final Cursor query(@kya Uri uri, @l1b String[] strArr, @l1b String str, @l1b String[] strArr2, @l1b String str2) {
        throw new IllegalStateException("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final int update(@kya Uri uri, @l1b ContentValues contentValues, @l1b String str, @l1b String[] strArr) {
        throw new IllegalStateException("Not allowed.");
    }
}
