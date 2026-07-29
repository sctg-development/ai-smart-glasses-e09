package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.util.Pair;
import java.io.Closeable;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public interface brf extends Closeable {
    void beginTransaction();

    void beginTransactionNonExclusive();

    void beginTransactionWithListener(@dza SQLiteTransactionListener sQLiteTransactionListener);

    void beginTransactionWithListenerNonExclusive(@dza SQLiteTransactionListener sQLiteTransactionListener);

    @dza
    grf compileStatement(@dza String str);

    int delete(@dza String str, @k1b String str2, @k1b Object[] objArr);

    @smd(api = 16)
    void disableWriteAheadLogging();

    boolean enableWriteAheadLogging();

    void endTransaction();

    default void execPerConnectionSQL(@dza String str, @k1b @nrf({"ArrayReturn"}) Object[] objArr) {
        t08.checkNotNullParameter(str, "sql");
        throw new UnsupportedOperationException();
    }

    void execSQL(@dza String str) throws SQLException;

    void execSQL(@dza String str, @dza Object[] objArr) throws SQLException;

    @k1b
    List<Pair<String, String>> getAttachedDbs();

    long getMaximumSize();

    long getPageSize();

    @k1b
    String getPath();

    int getVersion();

    boolean inTransaction();

    long insert(@dza String str, int i, @dza ContentValues contentValues) throws SQLException;

    boolean isDatabaseIntegrityOk();

    boolean isDbLockedByCurrentThread();

    default boolean isExecPerConnectionSQLSupported() {
        return false;
    }

    boolean isOpen();

    boolean isReadOnly();

    @smd(api = 16)
    boolean isWriteAheadLoggingEnabled();

    boolean needUpgrade(int i);

    @dza
    Cursor query(@dza erf erfVar);

    @smd(api = 16)
    @dza
    Cursor query(@dza erf erfVar, @k1b CancellationSignal cancellationSignal);

    @dza
    Cursor query(@dza String str);

    @dza
    Cursor query(@dza String str, @dza Object[] objArr);

    @smd(api = 16)
    void setForeignKeyConstraintsEnabled(boolean z);

    void setLocale(@dza Locale locale);

    void setMaxSqlCacheSize(int i);

    long setMaximumSize(long j);

    void setPageSize(long j);

    void setTransactionSuccessful();

    void setVersion(int i);

    int update(@dza String str, int i, @dza ContentValues contentValues, @k1b String str2, @k1b Object[] objArr);

    boolean yieldIfContendedSafely();

    boolean yieldIfContendedSafely(long j);
}
