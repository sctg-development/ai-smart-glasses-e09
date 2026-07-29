package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class kv5 {
    @o1d
    public static final int checkIndexOverflow(int i) {
        if (i >= 0) {
            return i;
        }
        throw new ArithmeticException("Index overflow has happened");
    }

    public static final void checkOwnership(@dza l lVar, @dza Object obj) {
        if (lVar.a != obj) {
            throw lVar;
        }
    }
}
