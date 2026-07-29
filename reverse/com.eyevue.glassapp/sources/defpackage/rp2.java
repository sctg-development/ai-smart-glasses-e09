package defpackage;

import defpackage.rp2;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nConcurrentLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,265:1\n103#1,7:266\n1#2:273\n*S KotlinDebug\n*F\n+ 1 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListNode\n*L\n111#1:266,7\n*E\n"})
public abstract class rp2<N extends rp2<N>> {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(rp2.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(rp2.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public rp2(@k1b N n) {
        this._prev$volatile = n;
    }

    private final N getAliveSegmentLeft() {
        N n = (N) getPrev();
        while (n != null && n.isRemoved()) {
            n = (N) b.get(n);
        }
        return n;
    }

    private final N getAliveSegmentRight() {
        rp2 next;
        N n = (N) getNext();
        t08.checkNotNull(n);
        while (n.isRemoved() && (next = n.getNext()) != null) {
            n = (N) next;
        }
        return n;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getNextOrClosed() {
        return a.get(this);
    }

    private final /* synthetic */ Object get_next$volatile() {
        return this._next$volatile;
    }

    private final /* synthetic */ Object get_prev$volatile() {
        return this._prev$volatile;
    }

    private final /* synthetic */ void set_next$volatile(Object obj) {
        this._next$volatile = obj;
    }

    private final /* synthetic */ void set_prev$volatile(Object obj) {
        this._prev$volatile = obj;
    }

    private final /* synthetic */ void update$atomicfu(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, gm6<Object, ? extends Object> gm6Var) {
        Object obj2;
        do {
            obj2 = atomicReferenceFieldUpdater.get(obj);
        } while (!j4.a(atomicReferenceFieldUpdater, obj, obj2, gm6Var.invoke(obj2)));
    }

    public final void cleanPrev() {
        b.set(this, null);
    }

    @k1b
    public final N getNext() {
        Object nextOrClosed = getNextOrClosed();
        if (nextOrClosed == qp2.b) {
            return null;
        }
        return (N) nextOrClosed;
    }

    @k1b
    public final N getPrev() {
        return (N) b.get(this);
    }

    public abstract boolean isRemoved();

    public final boolean isTail() {
        return getNext() == null;
    }

    public final boolean markAsClosed() {
        return j4.a(a, this, null, qp2.b);
    }

    @k1b
    public final N nextOrIfClosed(@dza dm6 dm6Var) {
        Object nextOrClosed = getNextOrClosed();
        if (nextOrClosed != qp2.b) {
            return (N) nextOrClosed;
        }
        dm6Var.invoke();
        throw new bg8();
    }

    public final void remove() {
        Object obj;
        if (isTail()) {
            return;
        }
        while (true) {
            rp2 aliveSegmentLeft = getAliveSegmentLeft();
            rp2 aliveSegmentRight = getAliveSegmentRight();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            do {
                obj = atomicReferenceFieldUpdater.get(aliveSegmentRight);
            } while (!j4.a(atomicReferenceFieldUpdater, aliveSegmentRight, obj, ((rp2) obj) == null ? null : aliveSegmentLeft));
            if (aliveSegmentLeft != null) {
                a.set(aliveSegmentLeft, aliveSegmentRight);
            }
            if (!aliveSegmentRight.isRemoved() || aliveSegmentRight.isTail()) {
                if (aliveSegmentLeft == null || !aliveSegmentLeft.isRemoved()) {
                    return;
                }
            }
        }
    }

    public final boolean trySetNext(@dza N n) {
        return j4.a(a, this, null, n);
    }
}
