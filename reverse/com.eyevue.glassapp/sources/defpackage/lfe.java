package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSemaphore.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreSegment\n*L\n1#1,396:1\n370#1,2:397\n*S KotlinDebug\n*F\n+ 1 Semaphore.kt\nkotlinx/coroutines/sync/SemaphoreSegment\n*L\n383#1:397,2\n*E\n"})
public final class lfe extends sbe<lfe> {
    public final /* synthetic */ AtomicReferenceArray e;

    public lfe(long j, @k1b lfe lfeVar, int i) {
        super(j, lfeVar, i);
        this.e = new AtomicReferenceArray(kfe.f);
    }

    public final boolean cas(int i, @k1b Object obj, @k1b Object obj2) {
        return omf.a(getAcquirers(), i, obj, obj2);
    }

    @k1b
    public final Object get(int i) {
        return getAcquirers().get(i);
    }

    public final /* synthetic */ AtomicReferenceArray getAcquirers() {
        return this.e;
    }

    @k1b
    public final Object getAndSet(int i, @k1b Object obj) {
        return getAcquirers().getAndSet(i, obj);
    }

    @Override // defpackage.sbe
    public int getNumberOfSlots() {
        return kfe.f;
    }

    @Override // defpackage.sbe
    public void onCancellation(int i, @k1b Throwable th, @dza y03 y03Var) {
        getAcquirers().set(i, kfe.e);
        onSlotCleaned();
    }

    public final void set(int i, @k1b Object obj) {
        getAcquirers().set(i, obj);
    }

    @dza
    public String toString() {
        return "SemaphoreSegment[id=" + this.c + ", hashCode=" + hashCode() + g2.l;
    }
}
