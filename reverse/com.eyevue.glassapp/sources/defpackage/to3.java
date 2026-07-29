package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class to3 implements jh3 {
    public final SQLiteOpenHelper a;

    public to3(SQLiteOpenHelper sQLiteOpenHelper) {
        this.a = sQLiteOpenHelper;
    }

    @Override // defpackage.jh3
    public SQLiteDatabase getReadableDatabase() {
        return this.a.getReadableDatabase();
    }

    @Override // defpackage.jh3
    public SQLiteDatabase getWritableDatabase() {
        return this.a.getWritableDatabase();
    }
}
