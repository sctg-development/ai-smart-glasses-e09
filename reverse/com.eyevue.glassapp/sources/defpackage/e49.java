package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nLockFreeLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LockFreeLinkedList.kt\nkotlinx/coroutines/internal/LockFreeLinkedListNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,290:1\n1#2:291\n*E\n"})
@sx7
public class e49 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(e49.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(e49.class, Object.class, "_prev$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(e49.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    private final e49 correctPrev() {
        Object obj;
        while (true) {
            e49 e49Var = (e49) b.get(this);
            e49 e49Var2 = e49Var;
            while (true) {
                e49 e49Var3 = null;
                while (true) {
                    obj = a.get(e49Var2);
                    if (obj == this) {
                        if (e49Var != e49Var2 && !j4.a(b, this, e49Var, e49Var2)) {
                            break;
                        }
                        return e49Var2;
                    }
                    if (isRemoved()) {
                        return null;
                    }
                    if (!(obj instanceof fhd)) {
                        t08.checkNotNull(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
                        e49Var3 = e49Var2;
                        e49Var2 = (e49) obj;
                    } else {
                        if (e49Var3 != null) {
                            break;
                        }
                        e49Var2 = (e49) b.get(e49Var2);
                    }
                }
                if (!j4.a(a, e49Var3, e49Var2, ((fhd) obj).a)) {
                    break;
                }
                e49Var2 = e49Var3;
            }
        }
    }

    private final e49 findPrevNonRemoved(e49 e49Var) {
        while (e49Var.isRemoved()) {
            e49Var = (e49) b.get(e49Var);
        }
        return e49Var;
    }

    private final void finishAdd(e49 e49Var) {
        e49 e49Var2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
        do {
            e49Var2 = (e49) atomicReferenceFieldUpdater.get(e49Var);
            if (getNext() != e49Var) {
                return;
            }
        } while (!j4.a(b, e49Var, e49Var2, this));
        if (isRemoved()) {
            e49Var.correctPrev();
        }
    }

    private final /* synthetic */ Object get_next$volatile() {
        return this._next$volatile;
    }

    private final /* synthetic */ Object get_prev$volatile() {
        return this._prev$volatile;
    }

    private final /* synthetic */ Object get_removedRef$volatile() {
        return this._removedRef$volatile;
    }

    private final /* synthetic */ void loop$atomicfu(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, gm6<Object, u1h> gm6Var) {
        while (true) {
            gm6Var.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    private final fhd removed() {
        fhd fhdVar = (fhd) c.get(this);
        if (fhdVar != null) {
            return fhdVar;
        }
        fhd fhdVar2 = new fhd(this);
        c.set(this, fhdVar2);
        return fhdVar2;
    }

    private final /* synthetic */ void set_next$volatile(Object obj) {
        this._next$volatile = obj;
    }

    private final /* synthetic */ void set_prev$volatile(Object obj) {
        this._prev$volatile = obj;
    }

    private final /* synthetic */ void set_removedRef$volatile(Object obj) {
        this._removedRef$volatile = obj;
    }

    public final boolean addLast(@dza e49 e49Var, int i) {
        e49 prevNode;
        do {
            prevNode = getPrevNode();
            if (prevNode instanceof pv8) {
                return (((pv8) prevNode).d & i) == 0 && prevNode.addLast(e49Var, i);
            }
        } while (!prevNode.addNext(e49Var, this));
        return true;
    }

    @o1d
    public final boolean addNext(@dza e49 e49Var, @dza e49 e49Var2) {
        b.set(e49Var, this);
        a.set(e49Var, e49Var2);
        if (!j4.a(a, this, e49Var2, e49Var)) {
            return false;
        }
        e49Var.finishAdd(e49Var2);
        return true;
    }

    public final boolean addOneIfEmpty(@dza e49 e49Var) {
        b.set(e49Var, this);
        a.set(e49Var, this);
        while (getNext() == this) {
            if (j4.a(a, this, this, e49Var)) {
                e49Var.finishAdd(this);
                return true;
            }
        }
        return false;
    }

    public final void close(int i) {
        addLast(new pv8(i), i);
    }

    @dza
    public final Object getNext() {
        return a.get(this);
    }

    @dza
    public final e49 getNextNode() {
        e49 e49Var;
        Object next = getNext();
        fhd fhdVar = next instanceof fhd ? (fhd) next : null;
        if (fhdVar != null && (e49Var = fhdVar.a) != null) {
            return e49Var;
        }
        t08.checkNotNull(next, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        return (e49) next;
    }

    @dza
    public final e49 getPrevNode() {
        e49 e49VarCorrectPrev = correctPrev();
        return e49VarCorrectPrev == null ? findPrevNonRemoved((e49) b.get(this)) : e49VarCorrectPrev;
    }

    public boolean isRemoved() {
        return getNext() instanceof fhd;
    }

    /* JADX INFO: renamed from: remove */
    public boolean mo982remove() {
        return removeOrNext() == null;
    }

    @k1b
    @o1d
    public final e49 removeOrNext() {
        Object next;
        e49 e49Var;
        do {
            next = getNext();
            if (next instanceof fhd) {
                return ((fhd) next).a;
            }
            if (next == this) {
                return (e49) next;
            }
            t08.checkNotNull(next, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            e49Var = (e49) next;
        } while (!j4.a(a, this, next, e49Var.removed()));
        e49Var.correctPrev();
        return null;
    }

    @dza
    public String toString() {
        return new fyc(this) { // from class: e49.a
            @Override // defpackage.fyc, defpackage.qc8
            public Object get() {
                return aj3.getClassSimpleName(this.receiver);
            }
        } + '@' + aj3.getHexAddress(this);
    }

    public final void validateNode$kotlinx_coroutines_core(@dza e49 e49Var, @dza e49 e49Var2) {
    }
}
