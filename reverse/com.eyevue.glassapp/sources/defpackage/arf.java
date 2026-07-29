package defpackage;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class arf {

    @smd(16)
    @fpd({fpd.a.LIBRARY_GROUP})
    public static final class a {

        @dza
        public static final a a = new a();

        private a() {
        }

        @lb8
        @fpd({fpd.a.LIBRARY_GROUP})
        public static final void cancel(@dza CancellationSignal cancellationSignal) {
            t08.checkNotNullParameter(cancellationSignal, "cancellationSignal");
            cancellationSignal.cancel();
        }

        @lb8
        @dza
        @fpd({fpd.a.LIBRARY_GROUP})
        public static final CancellationSignal createCancellationSignal() {
            return new CancellationSignal();
        }

        @lb8
        @fpd({fpd.a.LIBRARY_GROUP})
        public static final boolean deleteDatabase(@dza File file) {
            t08.checkNotNullParameter(file, "file");
            return SQLiteDatabase.deleteDatabase(file);
        }

        @lb8
        @fpd({fpd.a.LIBRARY_GROUP})
        public static final void disableWriteAheadLogging(@dza SQLiteDatabase sQLiteDatabase) {
            t08.checkNotNullParameter(sQLiteDatabase, "sQLiteDatabase");
            sQLiteDatabase.disableWriteAheadLogging();
        }

        @lb8
        @fpd({fpd.a.LIBRARY_GROUP})
        public static final boolean isWriteAheadLoggingEnabled(@dza SQLiteDatabase sQLiteDatabase) {
            t08.checkNotNullParameter(sQLiteDatabase, "sQLiteDatabase");
            return sQLiteDatabase.isWriteAheadLoggingEnabled();
        }

        @lb8
        @dza
        @fpd({fpd.a.LIBRARY_GROUP})
        public static final Cursor rawQueryWithFactory(@dza SQLiteDatabase sQLiteDatabase, @dza String str, @dza String[] strArr, @k1b String str2, @dza CancellationSignal cancellationSignal, @dza SQLiteDatabase.CursorFactory cursorFactory) {
            t08.checkNotNullParameter(sQLiteDatabase, "sQLiteDatabase");
            t08.checkNotNullParameter(str, "sql");
            t08.checkNotNullParameter(strArr, "selectionArgs");
            t08.checkNotNullParameter(cancellationSignal, "cancellationSignal");
            t08.checkNotNullParameter(cursorFactory, "cursorFactory");
            Cursor cursorRawQueryWithFactory = sQLiteDatabase.rawQueryWithFactory(cursorFactory, str, strArr, str2, cancellationSignal);
            t08.checkNotNullExpressionValue(cursorRawQueryWithFactory, "sQLiteDatabase.rawQueryW…ationSignal\n            )");
            return cursorRawQueryWithFactory;
        }

        @lb8
        @fpd({fpd.a.LIBRARY_GROUP})
        public static final void setForeignKeyConstraintsEnabled(@dza SQLiteDatabase sQLiteDatabase, boolean z) {
            t08.checkNotNullParameter(sQLiteDatabase, "sQLiteDatabase");
            sQLiteDatabase.setForeignKeyConstraintsEnabled(z);
        }

        @lb8
        @fpd({fpd.a.LIBRARY_GROUP})
        public static final void setWriteAheadLoggingEnabled(@dza SQLiteOpenHelper sQLiteOpenHelper, boolean z) {
            t08.checkNotNullParameter(sQLiteOpenHelper, "sQLiteOpenHelper");
            sQLiteOpenHelper.setWriteAheadLoggingEnabled(z);
        }
    }

    @smd(19)
    @fpd({fpd.a.LIBRARY_GROUP})
    public static final class b {

        @dza
        public static final b a = new b();

        private b() {
        }

        @lb8
        @dza
        @fpd({fpd.a.LIBRARY_GROUP})
        public static final Uri getNotificationUri(@dza Cursor cursor) {
            t08.checkNotNullParameter(cursor, "cursor");
            Uri notificationUri = cursor.getNotificationUri();
            t08.checkNotNullExpressionValue(notificationUri, "cursor.notificationUri");
            return notificationUri;
        }

        @lb8
        @fpd({fpd.a.LIBRARY_GROUP})
        public static final boolean isLowRamDevice(@dza ActivityManager activityManager) {
            t08.checkNotNullParameter(activityManager, "activityManager");
            return activityManager.isLowRamDevice();
        }
    }

    @smd(21)
    @fpd({fpd.a.LIBRARY_GROUP})
    public static final class c {

        @dza
        public static final c a = new c();

        private c() {
        }

        @lb8
        @dza
        @fpd({fpd.a.LIBRARY_GROUP})
        public static final File getNoBackupFilesDir(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            File noBackupFilesDir = context.getNoBackupFilesDir();
            t08.checkNotNullExpressionValue(noBackupFilesDir, "context.noBackupFilesDir");
            return noBackupFilesDir;
        }
    }

    @smd(23)
    @fpd({fpd.a.LIBRARY_GROUP})
    public static final class d {

        @dza
        public static final d a = new d();

        private d() {
        }

        @lb8
        @fpd({fpd.a.LIBRARY_GROUP})
        public static final void setExtras(@dza Cursor cursor, @dza Bundle bundle) {
            t08.checkNotNullParameter(cursor, "cursor");
            t08.checkNotNullParameter(bundle, "extras");
            cursor.setExtras(bundle);
        }
    }

    @smd(29)
    @fpd({fpd.a.LIBRARY_GROUP})
    public static final class e {

        @dza
        public static final e a = new e();

        private e() {
        }

        @lb8
        @dza
        @fpd({fpd.a.LIBRARY_GROUP})
        public static final List<Uri> getNotificationUris(@dza Cursor cursor) {
            t08.checkNotNullParameter(cursor, "cursor");
            List<Uri> notificationUris = cursor.getNotificationUris();
            t08.checkNotNull(notificationUris);
            return notificationUris;
        }

        @lb8
        @fpd({fpd.a.LIBRARY_GROUP})
        public static final void setNotificationUris(@dza Cursor cursor, @dza ContentResolver contentResolver, @dza List<? extends Uri> list) {
            t08.checkNotNullParameter(cursor, "cursor");
            t08.checkNotNullParameter(contentResolver, "cr");
            t08.checkNotNullParameter(list, "uris");
            cursor.setNotificationUris(contentResolver, list);
        }
    }

    private arf() {
    }
}
