package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@p9f({"SMAP\nStateObjectImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateObjectImpl.kt\nandroidx/compose/runtime/snapshots/StateObjectImpl\n+ 2 StateObjectImpl.kt\nandroidx/compose/runtime/snapshots/ReaderKind\n*L\n1#1,55:1\n47#2:56\n45#2:57\n47#2:58\n*S KotlinDebug\n*F\n+ 1 StateObjectImpl.kt\nandroidx/compose/runtime/snapshots/StateObjectImpl\n*L\n32#1:56\n34#1:57\n39#1:58\n*E\n"})
public abstract class rff implements qff {
    public static final int b = 0;

    @dza
    public final ib0 a = new ib0(0);

    /* JADX INFO: renamed from: isReadIn-h_f27i8$runtime_release, reason: not valid java name */
    public final boolean m4130isReadInh_f27i8$runtime_release(int i) {
        return (i & h9d.m2144constructorimpl(this.a.get())) != 0;
    }

    /* JADX INFO: renamed from: recordReadIn-h_f27i8$runtime_release, reason: not valid java name */
    public final void m4131recordReadInh_f27i8$runtime_release(int i) {
        int iM2144constructorimpl;
        do {
            iM2144constructorimpl = h9d.m2144constructorimpl(this.a.get());
            if ((iM2144constructorimpl & i) != 0) {
                return;
            }
        } while (!this.a.compareAndSet(iM2144constructorimpl, h9d.m2144constructorimpl(iM2144constructorimpl | i)));
    }
}
