package defpackage;

import android.database.Cursor;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class nsd extends crf.a {

    @dza
    public static final a h = new a(null);

    @k1b
    public fh3 d;

    @dza
    public final b e;

    @dza
    public final String f;

    @dza
    public final String g;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        public final boolean hasEmptySchema$room_runtime_release(@dza brf brfVar) {
            t08.checkNotNullParameter(brfVar, "db");
            Cursor cursorQuery = brfVar.query("SELECT count(*) FROM sqlite_master WHERE name != 'android_metadata'");
            try {
                boolean z = false;
                if (cursorQuery.moveToFirst() && cursorQuery.getInt(0) == 0) {
                    z = true;
                }
                g32.closeFinally(cursorQuery, null);
                return z;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    g32.closeFinally(cursorQuery, th);
                    throw th2;
                }
            }
        }

        public final boolean hasRoomMasterTable$room_runtime_release(@dza brf brfVar) {
            t08.checkNotNullParameter(brfVar, "db");
            Cursor cursorQuery = brfVar.query("SELECT 1 FROM sqlite_master WHERE type = 'table' AND name='room_master_table'");
            try {
                boolean z = false;
                if (cursorQuery.moveToFirst() && cursorQuery.getInt(0) != 0) {
                    z = true;
                }
                g32.closeFinally(cursorQuery, null);
                return z;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    g32.closeFinally(cursorQuery, th);
                    throw th2;
                }
            }
        }

        private a() {
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static abstract class b {

        @cb8
        public final int version;

        public b(int i) {
            this.version = i;
        }

        public abstract void createAllTables(@dza brf brfVar);

        public abstract void dropAllTables(@dza brf brfVar);

        public abstract void onCreate(@dza brf brfVar);

        public abstract void onOpen(@dza brf brfVar);

        public void onPostMigrate(@dza brf brfVar) {
            t08.checkNotNullParameter(brfVar, "database");
        }

        public void onPreMigrate(@dza brf brfVar) {
            t08.checkNotNullParameter(brfVar, "database");
        }

        @dza
        public c onValidateSchema(@dza brf brfVar) {
            t08.checkNotNullParameter(brfVar, "db");
            validateMigration(brfVar);
            return new c(true, null);
        }

        @qz3(message = "Use [onValidateSchema(SupportSQLiteDatabase)]")
        public void validateMigration(@dza brf brfVar) {
            t08.checkNotNullParameter(brfVar, "db");
            throw new UnsupportedOperationException("validateMigration is deprecated");
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public static class c {

        @cb8
        public final boolean a;

        @cb8
        @k1b
        public final String b;

        public c(boolean z, @k1b String str) {
            this.a = z;
            this.b = str;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nsd(@dza fh3 fh3Var, @dza b bVar, @dza String str, @dza String str2) {
        super(bVar.version);
        t08.checkNotNullParameter(fh3Var, "configuration");
        t08.checkNotNullParameter(bVar, "delegate");
        t08.checkNotNullParameter(str, "identityHash");
        t08.checkNotNullParameter(str2, "legacyHash");
        this.d = fh3Var;
        this.e = bVar;
        this.f = str;
        this.g = str2;
    }

    private final void checkIdentity(brf brfVar) {
        if (!h.hasRoomMasterTable$room_runtime_release(brfVar)) {
            c cVarOnValidateSchema = this.e.onValidateSchema(brfVar);
            if (cVarOnValidateSchema.a) {
                this.e.onPostMigrate(brfVar);
                updateIdentity(brfVar);
                return;
            } else {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + cVarOnValidateSchema.b);
            }
        }
        Cursor cursorQuery = brfVar.query(new hxe(msd.h));
        try {
            String string = cursorQuery.moveToFirst() ? cursorQuery.getString(0) : null;
            g32.closeFinally(cursorQuery, null);
            if (t08.areEqual(this.f, string) || t08.areEqual(this.g, string)) {
                return;
            }
            throw new IllegalStateException("Room cannot verify the data integrity. Looks like you've changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: " + this.f + ", found: " + string);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                g32.closeFinally(cursorQuery, th);
                throw th2;
            }
        }
    }

    private final void createMasterTableIfNotExists(brf brfVar) {
        brfVar.execSQL(msd.g);
    }

    private final void updateIdentity(brf brfVar) {
        createMasterTableIfNotExists(brfVar);
        brfVar.execSQL(msd.createInsertQuery(this.f));
    }

    @Override // crf.a
    public void onConfigure(@dza brf brfVar) {
        t08.checkNotNullParameter(brfVar, "db");
        super.onConfigure(brfVar);
    }

    @Override // crf.a
    public void onCreate(@dza brf brfVar) {
        t08.checkNotNullParameter(brfVar, "db");
        boolean zHasEmptySchema$room_runtime_release = h.hasEmptySchema$room_runtime_release(brfVar);
        this.e.createAllTables(brfVar);
        if (!zHasEmptySchema$room_runtime_release) {
            c cVarOnValidateSchema = this.e.onValidateSchema(brfVar);
            if (!cVarOnValidateSchema.a) {
                throw new IllegalStateException("Pre-packaged database has an invalid schema: " + cVarOnValidateSchema.b);
            }
        }
        updateIdentity(brfVar);
        this.e.onCreate(brfVar);
    }

    @Override // crf.a
    public void onDowngrade(@dza brf brfVar, int i, int i2) {
        t08.checkNotNullParameter(brfVar, "db");
        onUpgrade(brfVar, i, i2);
    }

    @Override // crf.a
    public void onOpen(@dza brf brfVar) {
        t08.checkNotNullParameter(brfVar, "db");
        super.onOpen(brfVar);
        checkIdentity(brfVar);
        this.e.onOpen(brfVar);
        this.d = null;
    }

    @Override // crf.a
    public void onUpgrade(@dza brf brfVar, int i, int i2) {
        List<efa> listFindMigrationPath;
        t08.checkNotNullParameter(brfVar, "db");
        fh3 fh3Var = this.d;
        if (fh3Var == null || (listFindMigrationPath = fh3Var.d.findMigrationPath(i, i2)) == null) {
            fh3 fh3Var2 = this.d;
            if (fh3Var2 != null && !fh3Var2.isMigrationRequired(i, i2)) {
                this.e.dropAllTables(brfVar);
                this.e.createAllTables(brfVar);
                return;
            }
            throw new IllegalStateException("A migration from " + i + " to " + i2 + " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods.");
        }
        this.e.onPreMigrate(brfVar);
        Iterator<T> it = listFindMigrationPath.iterator();
        while (it.hasNext()) {
            ((efa) it.next()).migrate(brfVar);
        }
        c cVarOnValidateSchema = this.e.onValidateSchema(brfVar);
        if (cVarOnValidateSchema.a) {
            this.e.onPostMigrate(brfVar);
            updateIdentity(brfVar);
        } else {
            throw new IllegalStateException("Migration didn't properly handle: " + cVarOnValidateSchema.b);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public nsd(@dza fh3 fh3Var, @dza b bVar, @dza String str) {
        this(fh3Var, bVar, "", str);
        t08.checkNotNullParameter(fh3Var, "configuration");
        t08.checkNotNullParameter(bVar, "delegate");
        t08.checkNotNullParameter(str, "legacyHash");
    }
}
