package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public final class ez4 {
    private ez4() {
        throw new IllegalStateException("No instances!");
    }

    @hya
    public static RuntimeException propagate(@hya Throwable th) {
        throw az4.wrapOrThrow(th);
    }

    public static void throwIfFatal(@hya Throwable th) {
        if (th instanceof VirtualMachineError) {
            throw ((VirtualMachineError) th);
        }
        if (th instanceof ThreadDeath) {
            throw ((ThreadDeath) th);
        }
        if (th instanceof LinkageError) {
            throw ((LinkageError) th);
        }
    }
}
