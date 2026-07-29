package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nBufferedChannel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BufferedChannel.kt\nkotlinx/coroutines/channels/ChannelSegment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3116:1\n1#2:3117\n*E\n"})
public final class us1<E> extends sbe<us1<E>> {

    @k1b
    public final te1<E> e;
    public final /* synthetic */ AtomicReferenceArray f;

    public us1(long j, @k1b us1<E> us1Var, @k1b te1<E> te1Var, int i) {
        super(j, us1Var, i);
        this.e = te1Var;
        this.f = new AtomicReferenceArray(ue1.b * 2);
    }

    private final /* synthetic */ AtomicReferenceArray getData() {
        return this.f;
    }

    private final void setElementLazy(int i, Object obj) {
        getData().set(i * 2, obj);
    }

    public final boolean casState$kotlinx_coroutines_core(int i, @k1b Object obj, @k1b Object obj2) {
        return omf.a(getData(), (i * 2) + 1, obj, obj2);
    }

    public final void cleanElement$kotlinx_coroutines_core(int i) {
        setElementLazy(i, null);
    }

    @k1b
    public final Object getAndSetState$kotlinx_coroutines_core(int i, @k1b Object obj) {
        return getData().getAndSet((i * 2) + 1, obj);
    }

    @dza
    public final te1<E> getChannel() {
        te1<E> te1Var = this.e;
        t08.checkNotNull(te1Var);
        return te1Var;
    }

    public final E getElement$kotlinx_coroutines_core(int i) {
        return (E) getData().get(i * 2);
    }

    @Override // defpackage.sbe
    public int getNumberOfSlots() {
        return ue1.b;
    }

    @k1b
    public final Object getState$kotlinx_coroutines_core(int i) {
        return getData().get((i * 2) + 1);
    }

    @Override // defpackage.sbe
    public void onCancellation(int i, @k1b Throwable th, @dza y03 y03Var) throws IllegalAccessException, InvocationTargetException {
        gm6<E, u1h> gm6Var;
        gm6<E, u1h> gm6Var2;
        int i2 = ue1.b;
        boolean z = i >= i2;
        if (z) {
            i -= i2;
        }
        E element$kotlinx_coroutines_core = getElement$kotlinx_coroutines_core(i);
        while (true) {
            Object state$kotlinx_coroutines_core = getState$kotlinx_coroutines_core(i);
            if ((state$kotlinx_coroutines_core instanceof boh) || (state$kotlinx_coroutines_core instanceof coh)) {
                if (casState$kotlinx_coroutines_core(i, state$kotlinx_coroutines_core, z ? ue1.l : ue1.m)) {
                    cleanElement$kotlinx_coroutines_core(i);
                    onCancelledRequest(i, !z);
                    if (!z || (gm6Var = getChannel().b) == null) {
                        return;
                    }
                    bob.callUndeliveredElement(gm6Var, element$kotlinx_coroutines_core, y03Var);
                    return;
                }
            } else {
                if (state$kotlinx_coroutines_core == ue1.l || state$kotlinx_coroutines_core == ue1.m) {
                    break;
                }
                if (state$kotlinx_coroutines_core != ue1.i && state$kotlinx_coroutines_core != ue1.h) {
                    if (state$kotlinx_coroutines_core == ue1.k || state$kotlinx_coroutines_core == ue1.f || state$kotlinx_coroutines_core == ue1.getCHANNEL_CLOSED()) {
                        return;
                    }
                    throw new IllegalStateException(("unexpected state: " + state$kotlinx_coroutines_core).toString());
                }
            }
        }
        cleanElement$kotlinx_coroutines_core(i);
        if (!z || (gm6Var2 = getChannel().b) == null) {
            return;
        }
        bob.callUndeliveredElement(gm6Var2, element$kotlinx_coroutines_core, y03Var);
    }

    public final void onCancelledRequest(int i, boolean z) {
        if (z) {
            getChannel().waitExpandBufferCompletion$kotlinx_coroutines_core((this.c * ((long) ue1.b)) + ((long) i));
        }
        onSlotCleaned();
    }

    public final E retrieveElement$kotlinx_coroutines_core(int i) {
        E element$kotlinx_coroutines_core = getElement$kotlinx_coroutines_core(i);
        cleanElement$kotlinx_coroutines_core(i);
        return element$kotlinx_coroutines_core;
    }

    public final void setState$kotlinx_coroutines_core(int i, @k1b Object obj) {
        getData().set((i * 2) + 1, obj);
    }

    public final void storeElement$kotlinx_coroutines_core(int i, E e) {
        setElementLazy(i, e);
    }
}
