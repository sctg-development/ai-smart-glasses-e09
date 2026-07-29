package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import android.util.Pair;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public interface crf extends Closeable {

    public static abstract class a {

        @dza
        public static final C0303a b = new C0303a(null);

        @dza
        public static final String c = "SupportSQLite";

        @cb8
        public final int a;

        /* JADX INFO: renamed from: crf$a$a, reason: collision with other inner class name */
        public static final class C0303a {
            public /* synthetic */ C0303a(oo3 oo3Var) {
                this();
            }

            private C0303a() {
            }
        }

        public a(int i) {
            this.a = i;
        }

        private final void deleteDatabaseFile(String str) {
            if (ulf.equals(str, ":memory:", true)) {
                return;
            }
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = t08.compare((int) str.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            if (str.subSequence(i, length + 1).toString().length() == 0) {
                return;
            }
            Log.w("SupportSQLite", "deleting the database file: " + str);
            try {
                arf.a.deleteDatabase(new File(str));
            } catch (Exception e) {
                Log.w("SupportSQLite", "delete failed: ", e);
            }
        }

        public void onConfigure(@dza brf brfVar) {
            t08.checkNotNullParameter(brfVar, "db");
        }

        public void onCorruption(@dza brf brfVar) {
            t08.checkNotNullParameter(brfVar, "db");
            Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + brfVar + ".path");
            if (!brfVar.isOpen()) {
                String path = brfVar.getPath();
                if (path != null) {
                    deleteDatabaseFile(path);
                    return;
                }
                return;
            }
            List<Pair<String, String>> attachedDbs = null;
            try {
                try {
                    attachedDbs = brfVar.getAttachedDbs();
                } catch (SQLiteException unused) {
                }
                try {
                    brfVar.close();
                } catch (IOException unused2) {
                }
                if (attachedDbs != null) {
                    return;
                }
            } finally {
                if (attachedDbs != null) {
                    Iterator<T> it = attachedDbs.iterator();
                    while (it.hasNext()) {
                        Object obj = ((Pair) it.next()).second;
                        t08.checkNotNullExpressionValue(obj, "p.second");
                        deleteDatabaseFile((String) obj);
                    }
                } else {
                    String path2 = brfVar.getPath();
                    if (path2 != null) {
                        deleteDatabaseFile(path2);
                    }
                }
            }
        }

        public abstract void onCreate(@dza brf brfVar);

        public void onDowngrade(@dza brf brfVar, int i, int i2) {
            t08.checkNotNullParameter(brfVar, "db");
            throw new SQLiteException("Can't downgrade database from version " + i + " to " + i2);
        }

        public void onOpen(@dza brf brfVar) {
            t08.checkNotNullParameter(brfVar, "db");
        }

        public abstract void onUpgrade(@dza brf brfVar, int i, int i2);
    }

    public interface c {
        @dza
        crf create(@dza b bVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    @k1b
    String getDatabaseName();

    @dza
    brf getReadableDatabase();

    @dza
    brf getWritableDatabase();

    @smd(api = 16)
    void setWriteAheadLoggingEnabled(boolean z);

    public static final class b {

        @dza
        public static final C0304b f = new C0304b(null);

        @dza
        @cb8
        public final Context a;

        @cb8
        @k1b
        public final String b;

        @dza
        @cb8
        public final a c;

        @cb8
        public final boolean d;

        @cb8
        public final boolean e;

        public static class a {

            @dza
            public final Context a;

            @k1b
            public String b;

            @k1b
            public a c;
            public boolean d;
            public boolean e;

            public a(@dza Context context) {
                t08.checkNotNullParameter(context, "context");
                this.a = context;
            }

            @dza
            public a allowDataLossOnRecovery(boolean z) {
                this.e = z;
                return this;
            }

            @dza
            public b build() {
                String str;
                a aVar = this.c;
                if (aVar == null) {
                    throw new IllegalArgumentException("Must set a callback to create the configuration.");
                }
                if (this.d && ((str = this.b) == null || str.length() == 0)) {
                    throw new IllegalArgumentException("Must set a non-null database name to a configuration that uses the no backup directory.");
                }
                return new b(this.a, this.b, aVar, this.d, this.e);
            }

            @dza
            public a callback(@dza a aVar) {
                t08.checkNotNullParameter(aVar, "callback");
                this.c = aVar;
                return this;
            }

            @dza
            public a name(@k1b String str) {
                this.b = str;
                return this;
            }

            @dza
            public a noBackupDirectory(boolean z) {
                this.d = z;
                return this;
            }
        }

        /* JADX INFO: renamed from: crf$b$b, reason: collision with other inner class name */
        public static final class C0304b {
            public /* synthetic */ C0304b(oo3 oo3Var) {
                this();
            }

            @lb8
            @dza
            public final a builder(@dza Context context) {
                t08.checkNotNullParameter(context, "context");
                return new a(context);
            }

            private C0304b() {
            }
        }

        public b(@dza Context context, @k1b String str, @dza a aVar, boolean z, boolean z2) {
            t08.checkNotNullParameter(context, "context");
            t08.checkNotNullParameter(aVar, "callback");
            this.a = context;
            this.b = str;
            this.c = aVar;
            this.d = z;
            this.e = z2;
        }

        @lb8
        @dza
        public static final a builder(@dza Context context) {
            return f.builder(context);
        }

        public /* synthetic */ b(Context context, String str, a aVar, boolean z, boolean z2, int i, oo3 oo3Var) {
            this(context, str, aVar, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2);
        }
    }
}
