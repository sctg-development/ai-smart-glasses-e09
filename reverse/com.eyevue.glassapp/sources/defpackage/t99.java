package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public class t99 {
    public static final t99 b = new t99();
    public final gc9<String, s99> a = new gc9<>(20);

    @mkh
    public t99() {
    }

    public static t99 getInstance() {
        return b;
    }

    public void clear() {
        this.a.evictAll();
    }

    @l1b
    public s99 get(@l1b String str) {
        if (str == null) {
            return null;
        }
        return this.a.get(str);
    }

    public void put(@l1b String str, s99 s99Var) {
        if (str == null) {
            return;
        }
        this.a.put(str, s99Var);
    }

    public void resize(int i) {
        this.a.resize(i);
    }
}
