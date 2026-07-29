package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface l40<N> {

    public static final class a {
        @Deprecated
        public static <N> void onBeginChanges(@dza l40<N> l40Var) {
            l40.super.onBeginChanges();
        }

        @Deprecated
        public static <N> void onEndChanges(@dza l40<N> l40Var) {
            l40.super.onEndChanges();
        }
    }

    void clear();

    void down(N n);

    N getCurrent();

    void insertBottomUp(int i, N n);

    void insertTopDown(int i, N n);

    void move(int i, int i2, int i3);

    default void onBeginChanges() {
    }

    default void onEndChanges() {
    }

    void remove(int i, int i2);

    void up();
}
