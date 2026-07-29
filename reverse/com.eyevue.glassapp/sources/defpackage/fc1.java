package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public final class fc1 {

    @dza
    public static final usf a = new usf("NO_ELEMENT");

    @qz3(level = uz3.ERROR, message = "BroadcastChannel is deprecated in the favour of SharedFlow and StateFlow, and is no longer supported")
    @dza
    @ehb
    public static final <E> dc1<E> BroadcastChannel(int i) {
        if (i == -2) {
            return new ec1(zr1.h.getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core());
        }
        if (i == -1) {
            return new vq2();
        }
        if (i == 0) {
            throw new IllegalArgumentException("Unsupported 0 capacity for BroadcastChannel");
        }
        if (i != Integer.MAX_VALUE) {
            return new ec1(i);
        }
        throw new IllegalArgumentException("Unsupported UNLIMITED capacity for BroadcastChannel");
    }
}
