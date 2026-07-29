package defpackage;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteCursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteProgram;
import android.database.sqlite.SQLiteQuery;
import android.database.sqlite.SQLiteStatement;
import android.database.sqlite.SQLiteTransactionListener;
import com.google.firebase.firestore.f;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class n0e extends k9c {
    public static final int l = 900;
    public final c c;
    public final n09 d;
    public final t1e e;
    public final oxd f;
    public final t0e g;
    public final tzd h;
    public final SQLiteTransactionListener i;
    public SQLiteDatabase j;
    public boolean k;

    public class a implements SQLiteTransactionListener {
        public a() {
        }

        @Override // android.database.sqlite.SQLiteTransactionListener
        public void onBegin() {
            n0e.this.h.onTransactionStarted();
        }

        @Override // android.database.sqlite.SQLiteTransactionListener
        public void onCommit() {
            n0e.this.h.onTransactionCommitted();
        }

        @Override // android.database.sqlite.SQLiteTransactionListener
        public void onRollback() {
        }
    }

    @mkh
    public static class c extends SQLiteOpenHelper {
        public final n09 a;
        public boolean b;

        public /* synthetic */ c(Context context, n09 n09Var, String str, a aVar) {
            this(context, n09Var, str);
        }

        private void ensureConfigured(SQLiteDatabase sQLiteDatabase) {
            if (this.b) {
                return;
            }
            onConfigure(sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(SQLiteDatabase sQLiteDatabase) {
            this.b = true;
            sQLiteDatabase.rawQuery("PRAGMA locking_mode = EXCLUSIVE", new String[0]).close();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            ensureConfigured(sQLiteDatabase);
            new n1e(sQLiteDatabase, this.a).v(0);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            ensureConfigured(sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(SQLiteDatabase sQLiteDatabase) {
            ensureConfigured(sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            ensureConfigured(sQLiteDatabase);
            new n1e(sQLiteDatabase, this.a).v(i);
        }

        private c(Context context, n09 n09Var, String str) {
            this(context, n09Var, str, 18);
        }

        @mkh
        public c(Context context, n09 n09Var, String str, int i) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, i);
            this.a = n09Var;
        }
    }

    public static class d {
        public final SQLiteDatabase a;
        public final String b;
        public SQLiteDatabase.CursorFactory c;

        public d(SQLiteDatabase sQLiteDatabase, String str) {
            this.a = sQLiteDatabase;
            this.b = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ Cursor lambda$binding$0(Object[] objArr, SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
            n0e.bind(sQLiteQuery, objArr);
            return new SQLiteCursor(sQLiteCursorDriver, str, sQLiteQuery);
        }

        private Cursor startQuery() {
            SQLiteDatabase.CursorFactory cursorFactory = this.c;
            return cursorFactory != null ? this.a.rawQueryWithFactory(cursorFactory, this.b, null, null) : this.a.rawQuery(this.b, null);
        }

        public d b(final Object... objArr) {
            this.c = new SQLiteDatabase.CursorFactory() { // from class: o0e
                @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
                public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                    return n0e.d.lambda$binding$0(objArr, sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
                }
            };
            return this;
        }

        public int c(ru2<Cursor> ru2Var) {
            Cursor cursorStartQuery = startQuery();
            try {
                if (!cursorStartQuery.moveToFirst()) {
                    cursorStartQuery.close();
                    return 0;
                }
                ru2Var.accept(cursorStartQuery);
                cursorStartQuery.close();
                return 1;
            } catch (Throwable th) {
                if (cursorStartQuery != null) {
                    try {
                        cursorStartQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        @l1b
        public <T> T d(fn6<Cursor, T> fn6Var) {
            Cursor cursorStartQuery = startQuery();
            try {
                if (!cursorStartQuery.moveToFirst()) {
                    cursorStartQuery.close();
                    return null;
                }
                T tApply = fn6Var.apply(cursorStartQuery);
                cursorStartQuery.close();
                return tApply;
            } catch (Throwable th) {
                if (cursorStartQuery != null) {
                    try {
                        cursorStartQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }

        public int e(ru2<Cursor> ru2Var) {
            Cursor cursorStartQuery = startQuery();
            int i = 0;
            while (cursorStartQuery.moveToNext()) {
                try {
                    i++;
                    ru2Var.accept(cursorStartQuery);
                } catch (Throwable th) {
                    if (cursorStartQuery != null) {
                        try {
                            cursorStartQuery.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            }
            cursorStartQuery.close();
            return i;
        }

        public boolean f() {
            Cursor cursorStartQuery = startQuery();
            try {
                boolean z = !cursorStartQuery.moveToFirst();
                cursorStartQuery.close();
                return z;
            } catch (Throwable th) {
                if (cursorStartQuery != null) {
                    try {
                        cursorStartQuery.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
    }

    public n0e(Context context, String str, hh3 hh3Var, n09 n09Var, nc9.b bVar) {
        this(n09Var, bVar, new c(context, n09Var, databaseName(str, hh3Var), (a) null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void bind(SQLiteProgram sQLiteProgram, Object[] objArr) {
        for (int i = 0; i < objArr.length; i++) {
            Object obj = objArr[i];
            if (obj == null) {
                sQLiteProgram.bindNull(i + 1);
            } else if (obj instanceof String) {
                sQLiteProgram.bindString(i + 1, (String) obj);
            } else if (obj instanceof Integer) {
                sQLiteProgram.bindLong(i + 1, ((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                sQLiteProgram.bindLong(i + 1, ((Long) obj).longValue());
            } else if (obj instanceof Double) {
                sQLiteProgram.bindDouble(i + 1, ((Double) obj).doubleValue());
            } else {
                if (!(obj instanceof byte[])) {
                    throw n80.fail("Unknown argument %s of type %s", obj, obj.getClass());
                }
                sQLiteProgram.bindBlob(i + 1, (byte[]) obj);
            }
        }
    }

    public static void clearPersistence(Context context, hh3 hh3Var, String str) throws f {
        String path = context.getDatabasePath(databaseName(str, hh3Var)).getPath();
        String str2 = path + "-wal";
        File file = new File(path);
        File file2 = new File(path + "-journal");
        File file3 = new File(str2);
        try {
            si5.delete(file);
            si5.delete(file2);
            si5.delete(file3);
        } catch (IOException e) {
            throw new f("Failed to clear persistence." + e, f.a.UNKNOWN);
        }
    }

    @mkh
    public static String databaseName(String str, hh3 hh3Var) {
        try {
            return "firestore." + URLEncoder.encode(str, dh3.c) + "." + URLEncoder.encode(hh3Var.getProjectId(), dh3.c) + "." + URLEncoder.encode(hh3Var.getDatabaseId(), dh3.c);
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    private long getPageCount() {
        return ((Long) t("PRAGMA page_count").d(new fn6() { // from class: l0e
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return n0e.lambda$getPageCount$1((Cursor) obj);
            }
        })).longValue();
    }

    private long getPageSize() {
        return ((Long) t("PRAGMA page_size").d(new fn6() { // from class: m0e
            @Override // defpackage.fn6
            public final Object apply(Object obj) {
                return n0e.lambda$getPageSize$0((Cursor) obj);
            }
        })).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long lambda$getPageCount$1(Cursor cursor) {
        return Long.valueOf(cursor.getLong(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long lambda$getPageSize$0(Cursor cursor) {
        return Long.valueOf(cursor.getLong(0));
    }

    @Override // defpackage.k9c
    public vf1 a() {
        return this.f;
    }

    @Override // defpackage.k9c
    public jb4 b(c7h c7hVar) {
        return new ayd(this, this.d, c7hVar);
    }

    @Override // defpackage.k9c
    public jv6 c() {
        return new gzd(this);
    }

    @Override // defpackage.k9c
    public qn7 d(c7h c7hVar) {
        return new pzd(this, this.d, c7hVar);
    }

    @Override // defpackage.k9c
    public cra e(c7h c7hVar, qn7 qn7Var) {
        return new g0e(this, this.d, c7hVar, qn7Var);
    }

    @Override // defpackage.k9c
    public vsb f() {
        return new k0e(this);
    }

    @Override // defpackage.k9c
    public igd g() {
        return this.g;
    }

    @Override // defpackage.k9c
    public <T> T i(String str, rqf<T> rqfVar) {
        x59.debug(k9c.a, "Starting transaction: %s", str);
        this.j.beginTransactionWithListener(this.i);
        try {
            T t = rqfVar.get();
            this.j.setTransactionSuccessful();
            return t;
        } finally {
            this.j.endTransaction();
        }
    }

    @Override // defpackage.k9c
    public boolean isStarted() {
        return this.k;
    }

    @Override // defpackage.k9c
    public void j(String str, Runnable runnable) {
        x59.debug(k9c.a, "Starting transaction: %s", str);
        this.j.beginTransactionWithListener(this.i);
        try {
            runnable.run();
            this.j.setTransactionSuccessful();
        } finally {
            this.j.endTransaction();
        }
    }

    public int o(SQLiteStatement sQLiteStatement, Object... objArr) {
        sQLiteStatement.clearBindings();
        bind(sQLiteStatement, objArr);
        return sQLiteStatement.executeUpdateDelete();
    }

    public void p(String str, Object... objArr) {
        this.j.execSQL(str, objArr);
    }

    public long q() {
        return getPageCount() * getPageSize();
    }

    @Override // defpackage.k9c
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public t1e h() {
        return this.e;
    }

    public SQLiteStatement s(String str) {
        return this.j.compileStatement(str);
    }

    @Override // defpackage.k9c
    public void shutdown() {
        n80.hardAssert(this.k, "SQLitePersistence shutdown without start!", new Object[0]);
        this.k = false;
        this.j.close();
        this.j = null;
    }

    @Override // defpackage.k9c
    public void start() {
        n80.hardAssert(!this.k, "SQLitePersistence double-started!", new Object[0]);
        this.k = true;
        try {
            this.j = this.c.getWritableDatabase();
            this.e.g();
            this.h.d(this.e.getHighestListenSequenceNumber());
        } catch (SQLiteDatabaseLockedException e) {
            throw new RuntimeException("Failed to gain exclusive lock to the Cloud Firestore client's offline persistence. This generally means you are using Cloud Firestore from multiple processes in your app. Keep in mind that multi-process Android apps execute the code in your Application class in all processes, so you may need to avoid initializing Cloud Firestore in your Application class. If you are intentionally using Cloud Firestore from multiple processes, you can only enable offline persistence (that is, call setPersistenceEnabled(true)) in one of them.", e);
        }
    }

    public d t(String str) {
        return new d(this.j, str);
    }

    @Override // defpackage.k9c
    public tzd getReferenceDelegate() {
        return this.h;
    }

    public n0e(n09 n09Var, nc9.b bVar, c cVar) {
        this.i = new a();
        this.c = cVar;
        this.d = n09Var;
        this.e = new t1e(this, n09Var);
        this.f = new oxd(this, n09Var);
        this.g = new t0e(this, n09Var);
        this.h = new tzd(this, bVar);
    }

    public static class b {
        public static final int g = 900;
        public final n0e a;
        public final String b;
        public final String c;
        public final List<Object> d;
        public int e;
        public final Iterator<Object> f;

        public b(n0e n0eVar, String str, List<Object> list, String str2) {
            this.e = 0;
            this.a = n0eVar;
            this.b = str;
            this.d = Collections.emptyList();
            this.c = str2;
            this.f = list.iterator();
        }

        private Object[] getNextSubqueryArgs() {
            ArrayList arrayList = new ArrayList(this.d);
            for (int i = 0; this.f.hasNext() && i < 900 - this.d.size(); i++) {
                arrayList.add(this.f.next());
            }
            return arrayList.toArray();
        }

        public void a() {
            this.e++;
            Object[] nextSubqueryArgs = getNextSubqueryArgs();
            this.a.p(this.b + ((Object) v8h.repeatSequence("?", nextSubqueryArgs.length, ", ")) + this.c, nextSubqueryArgs);
        }

        public int b() {
            return this.e;
        }

        public boolean c() {
            return this.f.hasNext();
        }

        public d d() {
            this.e++;
            Object[] nextSubqueryArgs = getNextSubqueryArgs();
            return this.a.t(this.b + ((Object) v8h.repeatSequence("?", nextSubqueryArgs.length, ", ")) + this.c).b(nextSubqueryArgs);
        }

        public b(n0e n0eVar, String str, List<Object> list, List<Object> list2, String str2) {
            this.e = 0;
            this.a = n0eVar;
            this.b = str;
            this.d = list;
            this.c = str2;
            this.f = list2.iterator();
        }
    }
}
