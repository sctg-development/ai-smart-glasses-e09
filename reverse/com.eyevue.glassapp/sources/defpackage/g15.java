package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class g15 {
    public final int a;
    public v61 b;

    public g15(int i) {
        this.a = i;
    }

    public int getCount() {
        return this.a;
    }

    @l1b
    public v61 getUnchangedNames() {
        return this.b;
    }

    public String toString() {
        return "ExistenceFilter{count=" + this.a + ", unchangedNames=" + this.b + '}';
    }

    public g15(int i, @l1b v61 v61Var) {
        this.a = i;
        this.b = v61Var;
    }
}
