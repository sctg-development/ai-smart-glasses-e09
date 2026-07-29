package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class uwf {
    public final rgg a;

    public static final class a extends b1c {
        public a(String str) {
            super(str, null, false, 1);
        }
    }

    public uwf(rgg rggVar) {
        this.a = rggVar;
    }

    public abstract boolean a(o0c o0cVar) throws b1c;

    public abstract boolean b(o0c o0cVar, long j) throws b1c;

    public final boolean consume(o0c o0cVar, long j) throws b1c {
        return a(o0cVar) && b(o0cVar, j);
    }

    public abstract void seek();
}
