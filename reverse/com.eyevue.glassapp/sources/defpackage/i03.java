package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public abstract class i03 {
    public static final qxc<a> a = qxc.of("list-item-type");
    public static final qxc<Integer> b = qxc.of("bullet-list-item-level");
    public static final qxc<Integer> c = qxc.of("ordered-list-item-number");
    public static final qxc<Integer> d = qxc.of("heading-level");
    public static final qxc<String> e = qxc.of("link-destination");
    public static final qxc<Boolean> f = qxc.of("paragraph-is-in-tight-list");
    public static final qxc<String> g = qxc.of("code-block-info");

    public enum a {
        BULLET,
        ORDERED
    }

    private i03() {
    }
}
