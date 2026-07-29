package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public abstract class sff {
    public static final int c = 8;
    public int a = x6f.currentSnapshot().getId();

    @k1b
    public sff b;

    public abstract void assign(@dza sff sffVar);

    @dza
    public abstract sff create();

    @k1b
    public final sff getNext$runtime_release() {
        return this.b;
    }

    public final int getSnapshotId$runtime_release() {
        return this.a;
    }

    public final void setNext$runtime_release(@k1b sff sffVar) {
        this.b = sffVar;
    }

    public final void setSnapshotId$runtime_release(int i) {
        this.a = i;
    }
}
