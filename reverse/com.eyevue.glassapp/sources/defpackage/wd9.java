package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public abstract class wd9 extends g13 {
    @sx7
    @k1b
    public final String a() {
        wd9 immediate;
        wd9 main = g84.getMain();
        if (this == main) {
            return "Dispatchers.Main";
        }
        try {
            immediate = main.getImmediate();
        } catch (UnsupportedOperationException unused) {
            immediate = null;
        }
        if (this == immediate) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @dza
    public abstract wd9 getImmediate();

    @Override // defpackage.g13
    @dza
    public g13 limitedParallelism(int i, @k1b String str) {
        ft8.checkParallelism(i);
        return ft8.namedOrThis(this, str);
    }

    @Override // defpackage.g13
    @dza
    public String toString() {
        String strA = a();
        if (strA != null) {
            return strA;
        }
        return aj3.getClassSimpleName(this) + '@' + aj3.getHexAddress(this);
    }
}
