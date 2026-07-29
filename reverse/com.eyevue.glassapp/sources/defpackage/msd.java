package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public final class msd {

    @dza
    public static final msd a = new msd();

    @dza
    public static final String b = "room_master_table";

    @dza
    public static final String c = "room_master_table";

    @dza
    public static final String d = "id";

    @dza
    public static final String e = "identity_hash";

    @dza
    public static final String f = "42";

    @dza
    public static final String g = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)";

    @dza
    public static final String h = "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1";

    private msd() {
    }

    @lb8
    @dza
    public static final String createInsertQuery(@dza String str) {
        t08.checkNotNullParameter(str, "hash");
        return "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '" + str + "')";
    }
}
