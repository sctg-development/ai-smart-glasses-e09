package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class ryf extends nyf {

    @dza
    @cb8
    public final Runnable c;

    public ryf(@dza Runnable runnable, long j, boolean z) {
        super(j, z);
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.c.run();
    }

    @dza
    public String toString() {
        return "Task[" + aj3.getClassSimpleName(this.c) + '@' + aj3.getHexAddress(this.c) + ", " + this.a + ", " + wyf.taskContextString(this.b) + g2.l;
    }
}
