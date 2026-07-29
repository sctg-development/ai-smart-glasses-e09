package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface ira {

    public static final class a {
        @qz3(level = uz3.WARNING, message = "Mutex.onLock deprecated without replacement. For additional details please refer to #2794")
        public static /* synthetic */ void getOnLock$annotations() {
        }

        public static /* synthetic */ Object lock$default(ira iraVar, Object obj, uy2 uy2Var, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lock");
            }
            if ((i & 1) != 0) {
                obj = null;
            }
            return iraVar.lock(obj, uy2Var);
        }

        public static /* synthetic */ boolean tryLock$default(ira iraVar, Object obj, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tryLock");
            }
            if ((i & 1) != 0) {
                obj = null;
            }
            return iraVar.tryLock(obj);
        }

        public static /* synthetic */ void unlock$default(ira iraVar, Object obj, int i, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: unlock");
            }
            if ((i & 1) != 0) {
                obj = null;
            }
            iraVar.unlock(obj);
        }
    }

    @dza
    kce<Object, ira> getOnLock();

    boolean holdsLock(@dza Object obj);

    boolean isLocked();

    @k1b
    Object lock(@k1b Object obj, @dza uy2<? super u1h> uy2Var);

    boolean tryLock(@k1b Object obj);

    void unlock(@k1b Object obj);
}
