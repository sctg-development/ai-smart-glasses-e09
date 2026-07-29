package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@sx7
public interface rw3 extends pw3 {

    public static final class a {
        @qz3(level = uz3.ERROR, message = "Deprecated without replacement as an internal method never intended for public use")
        @k1b
        public static Object delay(@dza rw3 rw3Var, long j, @dza uy2<? super u1h> uy2Var) {
            Object objDelay = pw3.a.delay(rw3Var, j, uy2Var);
            return objDelay == w08.getCOROUTINE_SUSPENDED() ? objDelay : u1h.a;
        }

        @dza
        public static b94 invokeOnTimeout(@dza rw3 rw3Var, long j, @dza Runnable runnable, @dza y03 y03Var) {
            return pw3.a.invokeOnTimeout(rw3Var, j, runnable, y03Var);
        }
    }

    @dza
    /* JADX INFO: renamed from: timeoutMessage-LRDsOJo, reason: not valid java name */
    String m4211timeoutMessageLRDsOJo(long j);
}
