package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class ayf {
    public static final int c = 0;
    public static final int d = 1;
    public static final int e = 1;
    public int a;
    public int b;

    public ayf(int i, int i2) {
        n80.hardAssert((i & 1) == i, "Generator ID %d contains more than %d reserved bits", Integer.valueOf(i), 1);
        this.b = i;
        seek(i2);
    }

    public static ayf forSyncEngine() {
        return new ayf(1, 1);
    }

    public static ayf forTargetCache(int i) {
        ayf ayfVar = new ayf(0, i);
        ayfVar.nextId();
        return ayfVar;
    }

    private void seek(int i) {
        n80.hardAssert((i & 1) == this.b, "Cannot supply target ID from different generator ID", new Object[0]);
        this.a = i;
    }

    public int nextId() {
        int i = this.a;
        this.a = i + 2;
        return i;
    }
}
