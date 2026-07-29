package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d97 {

    @dza
    public static final a a = new a(null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private final void loadStateAndCompose(Object obj) {
            rad.z.loadStateAndComposeForHotReload$runtime_release(obj);
        }

        private final Object saveStateAndDispose(Object obj) {
            return rad.z.saveStateAndDisposeForHotReload$runtime_release();
        }

        @c0g
        public final void clearErrors$runtime_release() {
            rad.z.clearErrors$runtime_release();
        }

        @c0g
        @dza
        public final List<sad> getCurrentErrors$runtime_release() {
            return rad.z.getCurrentErrors$runtime_release();
        }

        @c0g
        public final void invalidateGroupsWithKey$runtime_release(int i) {
            rad.z.invalidateGroupsWithKey$runtime_release(i);
        }

        @c0g
        public final void simulateHotReload$runtime_release(@dza Object obj) {
            loadStateAndCompose(saveStateAndDispose(obj));
        }

        private a() {
        }
    }
}
