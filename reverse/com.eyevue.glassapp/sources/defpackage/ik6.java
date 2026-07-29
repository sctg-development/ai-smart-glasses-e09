package defpackage;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import java.io.File;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class ik6 implements crf {

    @dza
    public static final a C = new a(null);

    @dza
    public static final String F = "SupportSQLite";

    @dza
    public final Context a;

    @k1b
    public final String b;

    @dza
    public final crf.a c;
    public final boolean d;
    public final boolean e;

    @dza
    public final kk8<c> f;
    public boolean m;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public static final class b {

        @k1b
        public hk6 a;

        public b(@k1b hk6 hk6Var) {
            this.a = hk6Var;
        }

        @k1b
        public final hk6 getDb() {
            return this.a;
        }

        public final void setDb(@k1b hk6 hk6Var) {
            this.a = hk6Var;
        }
    }

    public static final class c extends SQLiteOpenHelper {

        @dza
        public static final C0423c C = new C0423c(null);

        @dza
        public final Context a;

        @dza
        public final b b;

        @dza
        public final crf.a c;
        public final boolean d;
        public boolean e;

        @dza
        public final ivc f;
        public boolean m;

        public static final class a extends RuntimeException {

            @dza
            public final b a;

            @dza
            public final Throwable b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@dza b bVar, @dza Throwable th) {
                super(th);
                t08.checkNotNullParameter(bVar, "callbackName");
                t08.checkNotNullParameter(th, "cause");
                this.a = bVar;
                this.b = th;
            }

            @dza
            public final b getCallbackName() {
                return this.a;
            }

            @Override // java.lang.Throwable
            @dza
            public Throwable getCause() {
                return this.b;
            }
        }

        public enum b {
            ON_CONFIGURE,
            ON_CREATE,
            ON_UPGRADE,
            ON_DOWNGRADE,
            ON_OPEN
        }

        /* JADX INFO: renamed from: ik6$c$c, reason: collision with other inner class name */
        public static final class C0423c {
            public /* synthetic */ C0423c(oo3 oo3Var) {
                this();
            }

            @dza
            public final hk6 getWrappedDb(@dza b bVar, @dza SQLiteDatabase sQLiteDatabase) {
                t08.checkNotNullParameter(bVar, "refHolder");
                t08.checkNotNullParameter(sQLiteDatabase, "sqLiteDatabase");
                hk6 db = bVar.getDb();
                if (db != null && db.isDelegate(sQLiteDatabase)) {
                    return db;
                }
                hk6 hk6Var = new hk6(sQLiteDatabase);
                bVar.setDb(hk6Var);
                return hk6Var;
            }

            private C0423c() {
            }
        }

        public /* synthetic */ class d {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.ON_CONFIGURE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.ON_CREATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[b.ON_UPGRADE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[b.ON_DOWNGRADE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[b.ON_OPEN.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@dza Context context, @k1b String str, @dza final b bVar, @dza final crf.a aVar, boolean z) {
            super(context, str, null, aVar.a, new DatabaseErrorHandler() { // from class: jk6
                @Override // android.database.DatabaseErrorHandler
                public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                    ik6.c._init_$lambda$0(aVar, bVar, sQLiteDatabase);
                }
            });
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(bVar, "dbRef");
            t08.checkNotNullParameter(aVar, "callback");
            this.a = context;
            this.b = bVar;
            this.c = aVar;
            this.d = z;
            if (str == null) {
                str = UUID.randomUUID().toString();
                t08.checkNotNullExpressionValue(str, "randomUUID().toString()");
            }
            this.f = new ivc(str, context.getCacheDir(), false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(crf.a aVar, b bVar, SQLiteDatabase sQLiteDatabase) {
            t08.checkNotNullParameter(aVar, "$callback");
            t08.checkNotNullParameter(bVar, "$dbRef");
            C0423c c0423c = C;
            t08.checkNotNullExpressionValue(sQLiteDatabase, "dbObj");
            aVar.onCorruption(c0423c.getWrappedDb(bVar, sQLiteDatabase));
        }

        private final SQLiteDatabase getWritableOrReadableDatabase(boolean z) {
            if (z) {
                SQLiteDatabase writableDatabase = super.getWritableDatabase();
                t08.checkNotNullExpressionValue(writableDatabase, "{\n                super.…eDatabase()\n            }");
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase = super.getReadableDatabase();
            t08.checkNotNullExpressionValue(readableDatabase, "{\n                super.…eDatabase()\n            }");
            return readableDatabase;
        }

        private final SQLiteDatabase innerGetDatabase(boolean z) throws Throwable {
            File parentFile;
            String databaseName = getDatabaseName();
            boolean z2 = this.m;
            if (databaseName != null && !z2 && (parentFile = this.a.getDatabasePath(databaseName).getParentFile()) != null) {
                parentFile.mkdirs();
                if (!parentFile.isDirectory()) {
                    Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
                }
            }
            try {
                return getWritableOrReadableDatabase(z);
            } catch (Throwable unused) {
                super.close();
                try {
                    Thread.sleep(500L);
                } catch (InterruptedException unused2) {
                }
                try {
                    return getWritableOrReadableDatabase(z);
                } catch (Throwable th) {
                    super.close();
                    if (th instanceof a) {
                        a aVar = th;
                        Throwable cause = aVar.getCause();
                        int i = d.a[aVar.getCallbackName().ordinal()];
                        if (i == 1 || i == 2 || i == 3 || i == 4 || !(cause instanceof SQLiteException)) {
                            throw cause;
                        }
                    } else if (!(th instanceof SQLiteException) || databaseName == null || !this.d) {
                        throw th;
                    }
                    this.a.deleteDatabase(databaseName);
                    try {
                        return getWritableOrReadableDatabase(z);
                    } catch (a e) {
                        throw e.getCause();
                    }
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
        public void close() {
            try {
                ivc.lock$default(this.f, false, 1, null);
                super.close();
                this.b.setDb(null);
                this.m = false;
            } finally {
                this.f.unlock();
            }
        }

        public final boolean getAllowDataLossOnRecovery() {
            return this.d;
        }

        @dza
        public final crf.a getCallback() {
            return this.c;
        }

        @dza
        public final Context getContext() {
            return this.a;
        }

        @dza
        public final b getDbRef() {
            return this.b;
        }

        @dza
        public final brf getSupportDatabase(boolean z) {
            try {
                this.f.lock((this.m || getDatabaseName() == null) ? false : true);
                this.e = false;
                SQLiteDatabase sQLiteDatabaseInnerGetDatabase = innerGetDatabase(z);
                if (!this.e) {
                    return getWrappedDb(sQLiteDatabaseInnerGetDatabase);
                }
                close();
                return getSupportDatabase(z);
            } finally {
                this.f.unlock();
            }
        }

        @dza
        public final hk6 getWrappedDb(@dza SQLiteDatabase sQLiteDatabase) {
            t08.checkNotNullParameter(sQLiteDatabase, "sqLiteDatabase");
            return C.getWrappedDb(this.b, sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onConfigure(@dza SQLiteDatabase sQLiteDatabase) {
            t08.checkNotNullParameter(sQLiteDatabase, "db");
            if (!this.e && this.c.a != sQLiteDatabase.getVersion()) {
                sQLiteDatabase.setMaxSqlCacheSize(1);
            }
            try {
                this.c.onConfigure(getWrappedDb(sQLiteDatabase));
            } catch (Throwable th) {
                throw new a(b.ON_CONFIGURE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(@dza SQLiteDatabase sQLiteDatabase) {
            t08.checkNotNullParameter(sQLiteDatabase, "sqLiteDatabase");
            try {
                this.c.onCreate(getWrappedDb(sQLiteDatabase));
            } catch (Throwable th) {
                throw new a(b.ON_CREATE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(@dza SQLiteDatabase sQLiteDatabase, int i, int i2) {
            t08.checkNotNullParameter(sQLiteDatabase, "db");
            this.e = true;
            try {
                this.c.onDowngrade(getWrappedDb(sQLiteDatabase), i, i2);
            } catch (Throwable th) {
                throw new a(b.ON_DOWNGRADE, th);
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onOpen(@dza SQLiteDatabase sQLiteDatabase) {
            t08.checkNotNullParameter(sQLiteDatabase, "db");
            if (!this.e) {
                try {
                    this.c.onOpen(getWrappedDb(sQLiteDatabase));
                } catch (Throwable th) {
                    throw new a(b.ON_OPEN, th);
                }
            }
            this.m = true;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(@dza SQLiteDatabase sQLiteDatabase, int i, int i2) {
            t08.checkNotNullParameter(sQLiteDatabase, "sqLiteDatabase");
            this.e = true;
            try {
                this.c.onUpgrade(getWrappedDb(sQLiteDatabase), i, i2);
            } catch (Throwable th) {
                throw new a(b.ON_UPGRADE, th);
            }
        }
    }

    public static final class d extends ah8 implements dm6<c> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final c invoke() {
            c cVar;
            if (ik6.this.b == null || !ik6.this.d) {
                cVar = new c(ik6.this.a, ik6.this.b, new b(null), ik6.this.c, ik6.this.e);
            } else {
                cVar = new c(ik6.this.a, new File(arf.c.getNoBackupFilesDir(ik6.this.a), ik6.this.b).getAbsolutePath(), new b(null), ik6.this.c, ik6.this.e);
            }
            arf.a.setWriteAheadLoggingEnabled(cVar, ik6.this.m);
            return cVar;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public ik6(@dza Context context, @k1b String str, @dza crf.a aVar) {
        this(context, str, aVar, false, false, 24, null);
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(aVar, "callback");
    }

    private final c getDelegate() {
        return this.f.getValue();
    }

    @Override // defpackage.crf, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f.isInitialized()) {
            getDelegate().close();
        }
    }

    @Override // defpackage.crf
    @k1b
    public String getDatabaseName() {
        return this.b;
    }

    @Override // defpackage.crf
    @dza
    public brf getReadableDatabase() {
        return getDelegate().getSupportDatabase(false);
    }

    @Override // defpackage.crf
    @dza
    public brf getWritableDatabase() {
        return getDelegate().getSupportDatabase(true);
    }

    @Override // defpackage.crf
    @smd(api = 16)
    public void setWriteAheadLoggingEnabled(boolean z) {
        if (this.f.isInitialized()) {
            arf.a.setWriteAheadLoggingEnabled(getDelegate(), z);
        }
        this.m = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @gb8
    public ik6(@dza Context context, @k1b String str, @dza crf.a aVar, boolean z) {
        this(context, str, aVar, z, false, 16, null);
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(aVar, "callback");
    }

    @gb8
    public ik6(@dza Context context, @k1b String str, @dza crf.a aVar, boolean z, boolean z2) {
        t08.checkNotNullParameter(context, "context");
        t08.checkNotNullParameter(aVar, "callback");
        this.a = context;
        this.b = str;
        this.c = aVar;
        this.d = z;
        this.e = z2;
        this.f = mm8.lazy(new d());
    }

    public /* synthetic */ ik6(Context context, String str, crf.a aVar, boolean z, boolean z2, int i, oo3 oo3Var) {
        this(context, str, aVar, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2);
    }
}
