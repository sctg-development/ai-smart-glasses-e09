package defpackage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class n7e extends SQLiteOpenHelper {
    public static final String C = "CREATE UNIQUE INDEX contexts_backend_priority on transport_contexts(backend_name, priority)";
    public static final String F = "DROP TABLE events";
    public static final String H = "DROP TABLE event_metadata";
    public static final String L = "DROP TABLE transport_contexts";
    public static final String M = "CREATE TABLE event_payloads (sequence_num INTEGER NOT NULL, event_id INTEGER NOT NULL, bytes BLOB NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE,PRIMARY KEY (sequence_num, event_id))";
    public static final String N = "DROP TABLE IF EXISTS event_payloads";
    public static final String Q = "CREATE TABLE log_event_dropped (log_source VARCHAR(45) NOT NULL,reason INTEGER NOT NULL,events_dropped_count BIGINT NOT NULL,PRIMARY KEY(log_source, reason))";
    public static final String X = "CREATE TABLE global_log_event_state (last_metrics_upload_ms BIGINT PRIMARY KEY)";
    public static final String Z = "DROP TABLE IF EXISTS log_event_dropped";
    public static final String c = "com.google.android.datatransport.events";
    public static final String d = "CREATE TABLE events (_id INTEGER PRIMARY KEY, context_id INTEGER NOT NULL, transport_name TEXT NOT NULL, timestamp_ms INTEGER NOT NULL, uptime_ms INTEGER NOT NULL, payload BLOB NOT NULL, code INTEGER, num_attempts INTEGER NOT NULL,FOREIGN KEY (context_id) REFERENCES transport_contexts(_id) ON DELETE CASCADE)";
    public static final String e = "CREATE TABLE event_metadata (_id INTEGER PRIMARY KEY, event_id INTEGER NOT NULL, name TEXT NOT NULL, value TEXT NOT NULL,FOREIGN KEY (event_id) REFERENCES events(_id) ON DELETE CASCADE)";
    public static final String f = "CREATE TABLE transport_contexts (_id INTEGER PRIMARY KEY, backend_name TEXT NOT NULL, priority INTEGER NOT NULL, next_request_ms INTEGER NOT NULL)";
    public static final String g1 = "DROP TABLE IF EXISTS global_log_event_state";
    public static final a i1;
    public static final a j1;
    public static final a k1;
    public static final a l1;
    public static final String m = "CREATE INDEX events_backend_id on events(context_id)";
    public static final a m1;
    public static final a n1;
    public static final a o1;
    public static final List<a> p1;
    public final int a;
    public boolean b;
    public static final String Y = "INSERT INTO global_log_event_state VALUES (" + System.currentTimeMillis() + wja.d;
    public static int h1 = 7;

    public interface a {
        void upgrade(SQLiteDatabase sQLiteDatabase);
    }

    static {
        a aVar = new a() { // from class: g7e
            @Override // n7e.a
            public final void upgrade(SQLiteDatabase sQLiteDatabase) {
                n7e.lambda$static$0(sQLiteDatabase);
            }
        };
        i1 = aVar;
        a aVar2 = new a() { // from class: h7e
            @Override // n7e.a
            public final void upgrade(SQLiteDatabase sQLiteDatabase) {
                n7e.lambda$static$1(sQLiteDatabase);
            }
        };
        j1 = aVar2;
        a aVar3 = new a() { // from class: i7e
            @Override // n7e.a
            public final void upgrade(SQLiteDatabase sQLiteDatabase) {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN payload_encoding TEXT");
            }
        };
        k1 = aVar3;
        a aVar4 = new a() { // from class: j7e
            @Override // n7e.a
            public final void upgrade(SQLiteDatabase sQLiteDatabase) {
                n7e.lambda$static$3(sQLiteDatabase);
            }
        };
        l1 = aVar4;
        a aVar5 = new a() { // from class: k7e
            @Override // n7e.a
            public final void upgrade(SQLiteDatabase sQLiteDatabase) {
                n7e.lambda$static$4(sQLiteDatabase);
            }
        };
        m1 = aVar5;
        a aVar6 = new a() { // from class: l7e
            @Override // n7e.a
            public final void upgrade(SQLiteDatabase sQLiteDatabase) {
                sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN product_id INTEGER");
            }
        };
        n1 = aVar6;
        a aVar7 = new a() { // from class: m7e
            @Override // n7e.a
            public final void upgrade(SQLiteDatabase sQLiteDatabase) {
                n7e.lambda$static$6(sQLiteDatabase);
            }
        };
        o1 = aVar7;
        p1 = Arrays.asList(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7);
    }

    @ip7
    public n7e(Context context, @dsa("SQLITE_DB_NAME") String str, @dsa("SCHEMA_VERSION") int i) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i);
        this.b = false;
        this.a = i;
    }

    private void ensureConfigured(SQLiteDatabase sQLiteDatabase) {
        if (this.b) {
            return;
        }
        onConfigure(sQLiteDatabase);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$0(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(d);
        sQLiteDatabase.execSQL(e);
        sQLiteDatabase.execSQL(f);
        sQLiteDatabase.execSQL(m);
        sQLiteDatabase.execSQL(C);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$1(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE transport_contexts ADD COLUMN extras BLOB");
        sQLiteDatabase.execSQL("CREATE UNIQUE INDEX contexts_backend_priority_extras on transport_contexts(backend_name, priority, extras)");
        sQLiteDatabase.execSQL("DROP INDEX contexts_backend_priority");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$3(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN inline BOOLEAN NOT NULL DEFAULT 1");
        sQLiteDatabase.execSQL(N);
        sQLiteDatabase.execSQL(M);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$4(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL(Z);
        sQLiteDatabase.execSQL(g1);
        sQLiteDatabase.execSQL(Q);
        sQLiteDatabase.execSQL(X);
        sQLiteDatabase.execSQL(Y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$6(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN pseudonymous_id TEXT");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_clear_blob BLOB");
        sQLiteDatabase.execSQL("ALTER TABLE events ADD COLUMN experiment_ids_encrypted_blob BLOB");
    }

    private void upgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        List<a> list = p1;
        if (i2 <= list.size()) {
            while (i < i2) {
                p1.get(i).upgrade(sQLiteDatabase);
                i++;
            }
            return;
        }
        throw new IllegalArgumentException("Migration from " + i + " to " + i2 + " was requested, but cannot be performed. Only " + list.size() + " migrations are provided");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onConfigure(SQLiteDatabase sQLiteDatabase) {
        this.b = true;
        sQLiteDatabase.rawQuery("PRAGMA busy_timeout=0;", new String[0]).close();
        sQLiteDatabase.setForeignKeyConstraintsEnabled(true);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        onCreate(sQLiteDatabase, this.a);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.execSQL(F);
        sQLiteDatabase.execSQL(H);
        sQLiteDatabase.execSQL(L);
        sQLiteDatabase.execSQL(N);
        sQLiteDatabase.execSQL(Z);
        sQLiteDatabase.execSQL(g1);
        onCreate(sQLiteDatabase, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onOpen(SQLiteDatabase sQLiteDatabase) {
        ensureConfigured(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        ensureConfigured(sQLiteDatabase);
        upgrade(sQLiteDatabase, i, i2);
    }

    private void onCreate(SQLiteDatabase sQLiteDatabase, int i) {
        ensureConfigured(sQLiteDatabase);
        upgrade(sQLiteDatabase, 0, i);
    }
}
