package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class fz4 {
    private fz4() {
        throw new IllegalStateException("No instances!");
    }

    @iya
    public static RuntimeException propagate(@iya Throwable t) {
        throw bz4.wrapOrThrow(t);
    }

    public static void throwIfFatal(@iya Throwable t) {
        if (t instanceof VirtualMachineError) {
            throw ((VirtualMachineError) t);
        }
        if (t instanceof ThreadDeath) {
            throw ((ThreadDeath) t);
        }
        if (t instanceof LinkageError) {
            throw ((LinkageError) t);
        }
    }
}
