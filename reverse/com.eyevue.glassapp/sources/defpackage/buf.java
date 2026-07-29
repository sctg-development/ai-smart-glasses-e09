package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class buf implements u22 {
    public static buf a;

    private buf() {
    }

    public static buf getInstance() {
        if (a == null) {
            a = new buf();
        }
        return a;
    }

    @Override // defpackage.u22
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }
}
