package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.Build;
import android.os.CancellationSignal;
import android.text.TextUtils;
import android.util.Pair;
import androidx.lifecycle.x;
import com.google.android.gms.actions.SearchIntents;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class hk6 implements brf {

    @dza
    public static final b b = new b(null);

    @dza
    public static final String[] c = {"", " OR ROLLBACK ", " OR ABORT ", " OR FAIL ", " OR IGNORE ", " OR REPLACE "};

    @dza
    public static final String[] d = new String[0];

    @dza
    public final SQLiteDatabase a;

    @smd(30)
    public static final class a {

        @dza
        public static final a a = new a();

        private a() {
        }

        @la4
        public final void execPerConnectionSQL(@dza SQLiteDatabase sQLiteDatabase, @dza String str, @k1b Object[] objArr) {
            t08.checkNotNullParameter(sQLiteDatabase, "sQLiteDatabase");
            t08.checkNotNullParameter(str, "sql");
            sQLiteDatabase.execPerConnectionSQL(str, objArr);
        }
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        private b() {
        }
    }

    public static final class c extends ah8 implements en6<SQLiteDatabase, SQLiteCursorDriver, String, SQLiteQuery, SQLiteCursor> {
        public final /* synthetic */ erf a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(erf erfVar) {
            super(4);
            this.a = erfVar;
        }

        @Override // defpackage.en6
        @dza
        public final SQLiteCursor invoke(@k1b SQLiteDatabase sQLiteDatabase, @k1b SQLiteCursorDriver sQLiteCursorDriver, @k1b String str, @k1b SQLiteQuery sQLiteQuery) {
            erf erfVar = this.a;
            t08.checkNotNull(sQLiteQuery);
            erfVar.bindTo(new lk6(sQLiteQuery));
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }
    }

    public hk6(@dza SQLiteDatabase sQLiteDatabase) {
        t08.checkNotNullParameter(sQLiteDatabase, "delegate");
        this.a = sQLiteDatabase;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Cursor query$lambda$0(en6 en6Var, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        t08.checkNotNullParameter(en6Var, "$tmp0");
        return (Cursor) en6Var.invoke(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Cursor query$lambda$1(erf erfVar, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
        t08.checkNotNullParameter(erfVar, "$query");
        t08.checkNotNull(sQLiteQuery);
        erfVar.bindTo(new lk6(sQLiteQuery));
        return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
    }

    @Override // defpackage.brf
    public void beginTransaction() {
        this.a.beginTransaction();
    }

    @Override // defpackage.brf
    public void beginTransactionNonExclusive() {
        this.a.beginTransactionNonExclusive();
    }

    @Override // defpackage.brf
    public void beginTransactionWithListener(@dza SQLiteTransactionListener sQLiteTransactionListener) {
        t08.checkNotNullParameter(sQLiteTransactionListener, "transactionListener");
        this.a.beginTransactionWithListener(sQLiteTransactionListener);
    }

    @Override // defpackage.brf
    public void beginTransactionWithListenerNonExclusive(@dza SQLiteTransactionListener sQLiteTransactionListener) {
        t08.checkNotNullParameter(sQLiteTransactionListener, "transactionListener");
        this.a.beginTransactionWithListenerNonExclusive(sQLiteTransactionListener);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // defpackage.brf
    @dza
    public grf compileStatement(@dza String str) {
        t08.checkNotNullParameter(str, "sql");
        SQLiteStatement sQLiteStatementCompileStatement = this.a.compileStatement(str);
        t08.checkNotNullExpressionValue(sQLiteStatementCompileStatement, "delegate.compileStatement(sql)");
        return new mk6(sQLiteStatementCompileStatement);
    }

    @Override // defpackage.brf
    public int delete(@dza String str, @k1b String str2, @k1b Object[] objArr) {
        t08.checkNotNullParameter(str, "table");
        StringBuilder sb = new StringBuilder();
        sb.append("DELETE FROM ");
        sb.append(str);
        if (str2 != null && str2.length() != 0) {
            sb.append(" WHERE ");
            sb.append(str2);
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        grf grfVarCompileStatement = compileStatement(string);
        hxe.c.bind(grfVarCompileStatement, objArr);
        return grfVarCompileStatement.executeUpdateDelete();
    }

    @Override // defpackage.brf
    @smd(api = 16)
    public void disableWriteAheadLogging() {
        arf.a.disableWriteAheadLogging(this.a);
    }

    @Override // defpackage.brf
    public boolean enableWriteAheadLogging() {
        return this.a.enableWriteAheadLogging();
    }

    @Override // defpackage.brf
    public void endTransaction() {
        this.a.endTransaction();
    }

    @Override // defpackage.brf
    public void execPerConnectionSQL(@dza String str, @k1b Object[] objArr) {
        t08.checkNotNullParameter(str, "sql");
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            a.a.execPerConnectionSQL(this.a, str, objArr);
            return;
        }
        throw new UnsupportedOperationException("execPerConnectionSQL is not supported on a SDK version lower than 30, current version is: " + i);
    }

    @Override // defpackage.brf
    public void execSQL(@dza String str) throws SQLException {
        t08.checkNotNullParameter(str, "sql");
        this.a.execSQL(str);
    }

    @Override // defpackage.brf
    @k1b
    public List<Pair<String, String>> getAttachedDbs() {
        return this.a.getAttachedDbs();
    }

    @Override // defpackage.brf
    public long getMaximumSize() {
        return this.a.getMaximumSize();
    }

    @Override // defpackage.brf
    public long getPageSize() {
        return this.a.getPageSize();
    }

    @Override // defpackage.brf
    @k1b
    public String getPath() {
        return this.a.getPath();
    }

    @Override // defpackage.brf
    public int getVersion() {
        return this.a.getVersion();
    }

    @Override // defpackage.brf
    public boolean inTransaction() {
        return this.a.inTransaction();
    }

    @Override // defpackage.brf
    public long insert(@dza String str, int i, @dza ContentValues contentValues) throws SQLException {
        t08.checkNotNullParameter(str, "table");
        t08.checkNotNullParameter(contentValues, x.g);
        return this.a.insertWithOnConflict(str, null, contentValues, i);
    }

    @Override // defpackage.brf
    public boolean isDatabaseIntegrityOk() {
        return this.a.isDatabaseIntegrityOk();
    }

    @Override // defpackage.brf
    public boolean isDbLockedByCurrentThread() {
        return this.a.isDbLockedByCurrentThread();
    }

    public final boolean isDelegate(@dza SQLiteDatabase sQLiteDatabase) {
        t08.checkNotNullParameter(sQLiteDatabase, "sqLiteDatabase");
        return t08.areEqual(this.a, sQLiteDatabase);
    }

    @Override // defpackage.brf
    public boolean isExecPerConnectionSQLSupported() {
        return Build.VERSION.SDK_INT >= 30;
    }

    @Override // defpackage.brf
    public boolean isOpen() {
        return this.a.isOpen();
    }

    @Override // defpackage.brf
    public boolean isReadOnly() {
        return this.a.isReadOnly();
    }

    @Override // defpackage.brf
    @smd(api = 16)
    public boolean isWriteAheadLoggingEnabled() {
        return arf.a.isWriteAheadLoggingEnabled(this.a);
    }

    @Override // defpackage.brf
    public boolean needUpgrade(int i) {
        return this.a.needUpgrade(i);
    }

    @Override // defpackage.brf
    @dza
    public Cursor query(@dza String str) {
        t08.checkNotNullParameter(str, SearchIntents.EXTRA_QUERY);
        return query(new hxe(str));
    }

    @Override // defpackage.brf
    @smd(api = 16)
    public void setForeignKeyConstraintsEnabled(boolean z) {
        arf.a.setForeignKeyConstraintsEnabled(this.a, z);
    }

    @Override // defpackage.brf
    public void setLocale(@dza Locale locale) {
        t08.checkNotNullParameter(locale, dr1.B);
        this.a.setLocale(locale);
    }

    @Override // defpackage.brf
    public void setMaxSqlCacheSize(int i) {
        this.a.setMaxSqlCacheSize(i);
    }

    /* JADX INFO: renamed from: setMaximumSize, reason: collision with other method in class */
    public void m2200setMaximumSize(long j) {
        this.a.setMaximumSize(j);
    }

    @Override // defpackage.brf
    public void setPageSize(long j) {
        this.a.setPageSize(j);
    }

    @Override // defpackage.brf
    public void setTransactionSuccessful() {
        this.a.setTransactionSuccessful();
    }

    @Override // defpackage.brf
    public void setVersion(int i) {
        this.a.setVersion(i);
    }

    @Override // defpackage.brf
    public int update(@dza String str, int i, @dza ContentValues contentValues, @k1b String str2, @k1b Object[] objArr) {
        t08.checkNotNullParameter(str, "table");
        t08.checkNotNullParameter(contentValues, x.g);
        if (contentValues.size() == 0) {
            throw new IllegalArgumentException("Empty values");
        }
        int size = contentValues.size();
        int length = objArr == null ? size : objArr.length + size;
        Object[] objArr2 = new Object[length];
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE ");
        sb.append(c[i]);
        sb.append(str);
        sb.append(" SET ");
        int i2 = 0;
        for (String str3 : contentValues.keySet()) {
            sb.append(i2 > 0 ? "," : "");
            sb.append(str3);
            objArr2[i2] = contentValues.get(str3);
            sb.append("=?");
            i2++;
        }
        if (objArr != null) {
            for (int i3 = size; i3 < length; i3++) {
                objArr2[i3] = objArr[i3 - size];
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            sb.append(" WHERE ");
            sb.append(str2);
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        grf grfVarCompileStatement = compileStatement(string);
        hxe.c.bind(grfVarCompileStatement, objArr2);
        return grfVarCompileStatement.executeUpdateDelete();
    }

    @Override // defpackage.brf
    public boolean yieldIfContendedSafely() {
        return this.a.yieldIfContendedSafely();
    }

    @Override // defpackage.brf
    public void execSQL(@dza String str, @dza Object[] objArr) throws SQLException {
        t08.checkNotNullParameter(str, "sql");
        t08.checkNotNullParameter(objArr, "bindArgs");
        this.a.execSQL(str, objArr);
    }

    @Override // defpackage.brf
    @dza
    public Cursor query(@dza String str, @dza Object[] objArr) {
        t08.checkNotNullParameter(str, SearchIntents.EXTRA_QUERY);
        t08.checkNotNullParameter(objArr, "bindArgs");
        return query(new hxe(str, objArr));
    }

    @Override // defpackage.brf
    public long setMaximumSize(long j) {
        this.a.setMaximumSize(j);
        return this.a.getMaximumSize();
    }

    @Override // defpackage.brf
    public boolean yieldIfContendedSafely(long j) {
        return this.a.yieldIfContendedSafely(j);
    }

    @Override // defpackage.brf
    @dza
    public Cursor query(@dza erf erfVar) {
        t08.checkNotNullParameter(erfVar, SearchIntents.EXTRA_QUERY);
        final c cVar = new c(erfVar);
        Cursor cursorRawQueryWithFactory = this.a.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: gk6
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return hk6.query$lambda$0(cVar, sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
            }
        }, erfVar.getSql(), d, null);
        t08.checkNotNullExpressionValue(cursorRawQueryWithFactory, "delegate.rawQueryWithFac…EMPTY_STRING_ARRAY, null)");
        return cursorRawQueryWithFactory;
    }

    @Override // defpackage.brf
    @smd(16)
    @dza
    public Cursor query(@dza final erf erfVar, @k1b CancellationSignal cancellationSignal) {
        t08.checkNotNullParameter(erfVar, SearchIntents.EXTRA_QUERY);
        SQLiteDatabase sQLiteDatabase = this.a;
        String sql = erfVar.getSql();
        String[] strArr = d;
        t08.checkNotNull(cancellationSignal);
        return arf.a.rawQueryWithFactory(sQLiteDatabase, sql, strArr, null, cancellationSignal, new SQLiteDatabase.CursorFactory() { // from class: fk6
            @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
            public final Cursor newCursor(SQLiteDatabase sQLiteDatabase2, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                return hk6.query$lambda$1(erfVar, sQLiteDatabase2, sQLiteCursorDriver, str, sQLiteQuery);
            }
        });
    }
}
