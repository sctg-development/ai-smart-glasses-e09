package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.util.Pair;
import androidx.lifecycle.x;
import com.google.android.gms.actions.SearchIntents;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class t3d implements brf {

    @dza
    public final brf a;

    @dza
    public final Executor b;

    @dza
    public final lsd.g c;

    public t3d(@dza brf brfVar, @dza Executor executor, @dza lsd.g gVar) {
        t08.checkNotNullParameter(brfVar, "delegate");
        t08.checkNotNullParameter(executor, "queryCallbackExecutor");
        t08.checkNotNullParameter(gVar, "queryCallback");
        this.a = brfVar;
        this.b = executor;
        this.c = gVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void beginTransaction$lambda$0(t3d t3dVar) {
        t08.checkNotNullParameter(t3dVar, "this$0");
        t3dVar.c.onQuery("BEGIN EXCLUSIVE TRANSACTION", t82.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void beginTransactionNonExclusive$lambda$1(t3d t3dVar) {
        t08.checkNotNullParameter(t3dVar, "this$0");
        t3dVar.c.onQuery("BEGIN DEFERRED TRANSACTION", t82.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void beginTransactionWithListener$lambda$2(t3d t3dVar) {
        t08.checkNotNullParameter(t3dVar, "this$0");
        t3dVar.c.onQuery("BEGIN EXCLUSIVE TRANSACTION", t82.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void beginTransactionWithListenerNonExclusive$lambda$3(t3d t3dVar) {
        t08.checkNotNullParameter(t3dVar, "this$0");
        t3dVar.c.onQuery("BEGIN DEFERRED TRANSACTION", t82.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void endTransaction$lambda$4(t3d t3dVar) {
        t08.checkNotNullParameter(t3dVar, "this$0");
        t3dVar.c.onQuery("END TRANSACTION", t82.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void execSQL$lambda$10(t3d t3dVar, String str) {
        t08.checkNotNullParameter(t3dVar, "this$0");
        t08.checkNotNullParameter(str, "$sql");
        t3dVar.c.onQuery(str, t82.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void execSQL$lambda$11(t3d t3dVar, String str, List list) {
        t08.checkNotNullParameter(t3dVar, "this$0");
        t08.checkNotNullParameter(str, "$sql");
        t08.checkNotNullParameter(list, "$inputArguments");
        t3dVar.c.onQuery(str, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void query$lambda$6(t3d t3dVar, String str) {
        t08.checkNotNullParameter(t3dVar, "this$0");
        t08.checkNotNullParameter(str, "$query");
        t3dVar.c.onQuery(str, t82.emptyList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void query$lambda$7(t3d t3dVar, String str, Object[] objArr) {
        t08.checkNotNullParameter(t3dVar, "this$0");
        t08.checkNotNullParameter(str, "$query");
        t08.checkNotNullParameter(objArr, "$bindArgs");
        t3dVar.c.onQuery(str, a80.toList(objArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void query$lambda$8(t3d t3dVar, erf erfVar, w3d w3dVar) {
        t08.checkNotNullParameter(t3dVar, "this$0");
        t08.checkNotNullParameter(erfVar, "$query");
        t08.checkNotNullParameter(w3dVar, "$queryInterceptorProgram");
        t3dVar.c.onQuery(erfVar.getSql(), w3dVar.getBindArgsCache$room_runtime_release());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void query$lambda$9(t3d t3dVar, erf erfVar, w3d w3dVar) {
        t08.checkNotNullParameter(t3dVar, "this$0");
        t08.checkNotNullParameter(erfVar, "$query");
        t08.checkNotNullParameter(w3dVar, "$queryInterceptorProgram");
        t3dVar.c.onQuery(erfVar.getSql(), w3dVar.getBindArgsCache$room_runtime_release());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setTransactionSuccessful$lambda$5(t3d t3dVar) {
        t08.checkNotNullParameter(t3dVar, "this$0");
        t3dVar.c.onQuery("TRANSACTION SUCCESSFUL", t82.emptyList());
    }

    @Override // defpackage.brf
    public void beginTransaction() {
        this.b.execute(new Runnable() { // from class: m3d
            @Override // java.lang.Runnable
            public final void run() {
                t3d.beginTransaction$lambda$0(this.a);
            }
        });
        this.a.beginTransaction();
    }

    @Override // defpackage.brf
    public void beginTransactionNonExclusive() {
        this.b.execute(new Runnable() { // from class: o3d
            @Override // java.lang.Runnable
            public final void run() {
                t3d.beginTransactionNonExclusive$lambda$1(this.a);
            }
        });
        this.a.beginTransactionNonExclusive();
    }

    @Override // defpackage.brf
    public void beginTransactionWithListener(@dza SQLiteTransactionListener sQLiteTransactionListener) {
        t08.checkNotNullParameter(sQLiteTransactionListener, "transactionListener");
        this.b.execute(new Runnable() { // from class: r3d
            @Override // java.lang.Runnable
            public final void run() {
                t3d.beginTransactionWithListener$lambda$2(this.a);
            }
        });
        this.a.beginTransactionWithListener(sQLiteTransactionListener);
    }

    @Override // defpackage.brf
    public void beginTransactionWithListenerNonExclusive(@dza SQLiteTransactionListener sQLiteTransactionListener) {
        t08.checkNotNullParameter(sQLiteTransactionListener, "transactionListener");
        this.b.execute(new Runnable() { // from class: i3d
            @Override // java.lang.Runnable
            public final void run() {
                t3d.beginTransactionWithListenerNonExclusive$lambda$3(this.a);
            }
        });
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
        return new c4d(this.a.compileStatement(str), str, this.b, this.c);
    }

    @Override // defpackage.brf
    public int delete(@dza String str, @k1b String str2, @k1b Object[] objArr) {
        t08.checkNotNullParameter(str, "table");
        return this.a.delete(str, str2, objArr);
    }

    @Override // defpackage.brf
    @smd(api = 16)
    public void disableWriteAheadLogging() {
        this.a.disableWriteAheadLogging();
    }

    @Override // defpackage.brf
    public boolean enableWriteAheadLogging() {
        return this.a.enableWriteAheadLogging();
    }

    @Override // defpackage.brf
    public void endTransaction() {
        this.b.execute(new Runnable() { // from class: h3d
            @Override // java.lang.Runnable
            public final void run() {
                t3d.endTransaction$lambda$4(this.a);
            }
        });
        this.a.endTransaction();
    }

    @Override // defpackage.brf
    public void execPerConnectionSQL(@dza String str, @k1b @nrf({"ArrayReturn"}) Object[] objArr) {
        t08.checkNotNullParameter(str, "sql");
        this.a.execPerConnectionSQL(str, objArr);
    }

    @Override // defpackage.brf
    public void execSQL(@dza final String str) {
        t08.checkNotNullParameter(str, "sql");
        this.b.execute(new Runnable() { // from class: l3d
            @Override // java.lang.Runnable
            public final void run() {
                t3d.execSQL$lambda$10(this.a, str);
            }
        });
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
    public long insert(@dza String str, int i, @dza ContentValues contentValues) {
        t08.checkNotNullParameter(str, "table");
        t08.checkNotNullParameter(contentValues, x.g);
        return this.a.insert(str, i, contentValues);
    }

    @Override // defpackage.brf
    public boolean isDatabaseIntegrityOk() {
        return this.a.isDatabaseIntegrityOk();
    }

    @Override // defpackage.brf
    public boolean isDbLockedByCurrentThread() {
        return this.a.isDbLockedByCurrentThread();
    }

    @Override // defpackage.brf
    public boolean isExecPerConnectionSQLSupported() {
        return this.a.isExecPerConnectionSQLSupported();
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
        return this.a.isWriteAheadLoggingEnabled();
    }

    @Override // defpackage.brf
    public boolean needUpgrade(int i) {
        return this.a.needUpgrade(i);
    }

    @Override // defpackage.brf
    @dza
    public Cursor query(@dza final String str) {
        t08.checkNotNullParameter(str, SearchIntents.EXTRA_QUERY);
        this.b.execute(new Runnable() { // from class: j3d
            @Override // java.lang.Runnable
            public final void run() {
                t3d.query$lambda$6(this.a, str);
            }
        });
        return this.a.query(str);
    }

    @Override // defpackage.brf
    @smd(api = 16)
    public void setForeignKeyConstraintsEnabled(boolean z) {
        this.a.setForeignKeyConstraintsEnabled(z);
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

    @Override // defpackage.brf
    public long setMaximumSize(long j) {
        return this.a.setMaximumSize(j);
    }

    @Override // defpackage.brf
    public void setPageSize(long j) {
        this.a.setPageSize(j);
    }

    @Override // defpackage.brf
    public void setTransactionSuccessful() {
        this.b.execute(new Runnable() { // from class: n3d
            @Override // java.lang.Runnable
            public final void run() {
                t3d.setTransactionSuccessful$lambda$5(this.a);
            }
        });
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
        return this.a.update(str, i, contentValues, str2, objArr);
    }

    @Override // defpackage.brf
    public boolean yieldIfContendedSafely() {
        return this.a.yieldIfContendedSafely();
    }

    @Override // defpackage.brf
    public boolean yieldIfContendedSafely(long j) {
        return this.a.yieldIfContendedSafely(j);
    }

    @Override // defpackage.brf
    public void execSQL(@dza final String str, @dza Object[] objArr) {
        t08.checkNotNullParameter(str, "sql");
        t08.checkNotNullParameter(objArr, "bindArgs");
        final ArrayList arrayList = new ArrayList();
        arrayList.addAll(s82.listOf(objArr));
        this.b.execute(new Runnable() { // from class: p3d
            @Override // java.lang.Runnable
            public final void run() {
                t3d.execSQL$lambda$11(this.a, str, arrayList);
            }
        });
        this.a.execSQL(str, new List[]{arrayList});
    }

    @Override // defpackage.brf
    @dza
    public Cursor query(@dza final String str, @dza final Object[] objArr) {
        t08.checkNotNullParameter(str, SearchIntents.EXTRA_QUERY);
        t08.checkNotNullParameter(objArr, "bindArgs");
        this.b.execute(new Runnable() { // from class: k3d
            @Override // java.lang.Runnable
            public final void run() {
                t3d.query$lambda$7(this.a, str, objArr);
            }
        });
        return this.a.query(str, objArr);
    }

    @Override // defpackage.brf
    @dza
    public Cursor query(@dza final erf erfVar) {
        t08.checkNotNullParameter(erfVar, SearchIntents.EXTRA_QUERY);
        final w3d w3dVar = new w3d();
        erfVar.bindTo(w3dVar);
        this.b.execute(new Runnable() { // from class: q3d
            @Override // java.lang.Runnable
            public final void run() {
                t3d.query$lambda$8(this.a, erfVar, w3dVar);
            }
        });
        return this.a.query(erfVar);
    }

    @Override // defpackage.brf
    @dza
    public Cursor query(@dza final erf erfVar, @k1b CancellationSignal cancellationSignal) {
        t08.checkNotNullParameter(erfVar, SearchIntents.EXTRA_QUERY);
        final w3d w3dVar = new w3d();
        erfVar.bindTo(w3dVar);
        this.b.execute(new Runnable() { // from class: s3d
            @Override // java.lang.Runnable
            public final void run() {
                t3d.query$lambda$9(this.a, erfVar, w3dVar);
            }
        });
        return this.a.query(erfVar);
    }
}
