package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class bk3 extends le1 {
    public long b;
    public int c;
    public boolean d;

    public interface a<S extends bk3> {
        void releaseOutputBuffer(S s);
    }

    @Override // defpackage.le1
    @em1
    public void clear() {
        super.clear();
        this.b = 0L;
        this.c = 0;
        this.d = false;
    }

    public abstract void release();
}
