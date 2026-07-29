package defpackage;

import android.database.sqlite.SQLiteStatement;

/* JADX INFO: loaded from: classes3.dex */
public final class mk6 extends lk6 implements grf {

    @dza
    public final SQLiteStatement b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mk6(@dza SQLiteStatement sQLiteStatement) {
        super(sQLiteStatement);
        t08.checkNotNullParameter(sQLiteStatement, "delegate");
        this.b = sQLiteStatement;
    }

    @Override // defpackage.grf
    public void execute() {
        this.b.execute();
    }

    @Override // defpackage.grf
    public long executeInsert() {
        return this.b.executeInsert();
    }

    @Override // defpackage.grf
    public int executeUpdateDelete() {
        return this.b.executeUpdateDelete();
    }

    @Override // defpackage.grf
    public long simpleQueryForLong() {
        return this.b.simpleQueryForLong();
    }

    @Override // defpackage.grf
    @k1b
    public String simpleQueryForString() {
        return this.b.simpleQueryForString();
    }
}
