package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nStateFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowSlot\n+ 2 Concurrent.common.kt\nkotlinx/coroutines/internal/Concurrent_commonKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,433:1\n37#2,2:434\n1#3:436\n351#4,11:437\n*S KotlinDebug\n*F\n+ 1 StateFlow.kt\nkotlinx/coroutines/flow/StateFlowSlot\n*L\n280#1:434,2\n303#1:437,11\n*E\n"})
public final class hff extends v4<fff<?>> {

    @dza
    public final AtomicReference<Object> a = new AtomicReference<>(null);

    @k1b
    public final Object awaitPending(@dza uy2<? super u1h> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        if (!fra.a(this.a, gff.a, mo1Var)) {
            lpd.a aVar = lpd.b;
            mo1Var.resumeWith(lpd.m3125constructorimpl(u1h.a));
        }
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
    }

    public final void makePending() {
        AtomicReference<Object> atomicReference = this.a;
        while (true) {
            Object value = wp2.getValue(atomicReference);
            if (value == null || value == gff.b) {
                return;
            }
            if (value == gff.a) {
                if (fra.a(this.a, value, gff.b)) {
                    return;
                }
            } else if (fra.a(this.a, value, gff.a)) {
                lpd.a aVar = lpd.b;
                ((mo1) value).resumeWith(lpd.m3125constructorimpl(u1h.a));
                return;
            }
        }
    }

    public final boolean takePending() {
        Object andSet = this.a.getAndSet(gff.a);
        t08.checkNotNull(andSet);
        return andSet == gff.b;
    }

    @Override // defpackage.v4
    public boolean allocateLocked(@dza fff<?> fffVar) {
        if (wp2.getValue(this.a) != null) {
            return false;
        }
        wp2.setValue(this.a, gff.a);
        return true;
    }

    @Override // defpackage.v4
    @dza
    public uy2<u1h>[] freeLocked(@dza fff<?> fffVar) {
        wp2.setValue(this.a, null);
        return u4.a;
    }
}
