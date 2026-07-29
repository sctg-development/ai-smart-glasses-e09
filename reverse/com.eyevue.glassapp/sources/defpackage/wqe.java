package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowSlot\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,746:1\n1#2:747\n*E\n"})
public final class wqe extends v4<uqe<?>> {

    @cb8
    public long a = -1;

    @cb8
    @k1b
    public uy2<? super u1h> b;

    @Override // defpackage.v4
    public boolean allocateLocked(@dza uqe<?> uqeVar) {
        if (this.a >= 0) {
            return false;
        }
        this.a = uqeVar.updateNewCollectorIndexLocked$kotlinx_coroutines_core();
        return true;
    }

    @Override // defpackage.v4
    @dza
    public uy2<u1h>[] freeLocked(@dza uqe<?> uqeVar) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return uqeVar.updateCollectorIndexLocked$kotlinx_coroutines_core(j);
    }
}
