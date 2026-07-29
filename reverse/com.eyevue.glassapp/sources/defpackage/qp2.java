package defpackage;

import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nConcurrentLinkedList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n+ 2 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListNode\n*L\n1#1,265:1\n42#1,8:280\n103#2,7:266\n103#2,7:273\n*S KotlinDebug\n*F\n+ 1 ConcurrentLinkedList.kt\nkotlinx/coroutines/internal/ConcurrentLinkedListKt\n*L\n70#1:280,8\n23#1:266,7\n81#1:273,7\n*E\n"})
public final class qp2 {
    public static final int a = 16;

    @dza
    public static final usf b = new usf("CLOSED");

    private static final /* synthetic */ boolean addConditionally$atomicfu(Object obj, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, int i, gm6<? super Integer, Boolean> gm6Var) {
        int i2;
        do {
            i2 = atomicIntegerFieldUpdater.get(obj);
            if (!gm6Var.invoke(Integer.valueOf(i2)).booleanValue()) {
                return false;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(obj, i2, i2 + i));
        return true;
    }

    private static final /* synthetic */ boolean addConditionally$atomicfu$array(AtomicIntegerArray atomicIntegerArray, int i, int i2, gm6<? super Integer, Boolean> gm6Var) {
        int i3;
        do {
            i3 = atomicIntegerArray.get(i);
            if (!gm6Var.invoke(Integer.valueOf(i3)).booleanValue()) {
                return false;
            }
        } while (!atomicIntegerArray.compareAndSet(i, i3, i3 + i2));
        return true;
    }

    @dza
    public static final <N extends rp2<N>> N close(@dza N n) {
        while (true) {
            Object nextOrClosed = n.getNextOrClosed();
            if (nextOrClosed == b) {
                return n;
            }
            rp2 rp2Var = (rp2) nextOrClosed;
            if (rp2Var != null) {
                n = (N) rp2Var;
            } else if (n.markAsClosed()) {
                return n;
            }
        }
    }

    public static final /* synthetic */ <S extends sbe<S>> Object findSegmentAndMoveForward$atomicfu(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, long j, S s, wm6<? super Long, ? super S, ? extends S> wm6Var) {
        Object objFindSegmentInternal;
        loop0: while (true) {
            objFindSegmentInternal = findSegmentInternal(s, j, wm6Var);
            if (!ace.m113isClosedimpl(objFindSegmentInternal)) {
                sbe sbeVarM111getSegmentimpl = ace.m111getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    sbe sbeVar = (sbe) atomicReferenceFieldUpdater.get(obj);
                    if (sbeVar.c >= sbeVarM111getSegmentimpl.c) {
                        break loop0;
                    }
                    if (!sbeVarM111getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    if (j4.a(atomicReferenceFieldUpdater, obj, sbeVar, sbeVarM111getSegmentimpl)) {
                        if (!sbeVar.decPointers$kotlinx_coroutines_core()) {
                            break loop0;
                        }
                        sbeVar.remove();
                        break loop0;
                    }
                    if (sbeVarM111getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                        sbeVarM111getSegmentimpl.remove();
                    }
                }
            } else {
                break;
            }
        }
        return objFindSegmentInternal;
    }

    public static final /* synthetic */ <S extends sbe<S>> Object findSegmentAndMoveForward$atomicfu$array(AtomicReferenceArray atomicReferenceArray, int i, long j, S s, wm6<? super Long, ? super S, ? extends S> wm6Var) {
        Object objFindSegmentInternal;
        loop0: while (true) {
            objFindSegmentInternal = findSegmentInternal(s, j, wm6Var);
            if (!ace.m113isClosedimpl(objFindSegmentInternal)) {
                sbe sbeVarM111getSegmentimpl = ace.m111getSegmentimpl(objFindSegmentInternal);
                while (true) {
                    sbe sbeVar = (sbe) atomicReferenceArray.get(i);
                    if (sbeVar.c >= sbeVarM111getSegmentimpl.c) {
                        break loop0;
                    }
                    if (!sbeVarM111getSegmentimpl.tryIncPointers$kotlinx_coroutines_core()) {
                        break;
                    }
                    if (omf.a(atomicReferenceArray, i, sbeVar, sbeVarM111getSegmentimpl)) {
                        if (!sbeVar.decPointers$kotlinx_coroutines_core()) {
                            break loop0;
                        }
                        sbeVar.remove();
                        break loop0;
                    }
                    if (sbeVarM111getSegmentimpl.decPointers$kotlinx_coroutines_core()) {
                        sbeVarM111getSegmentimpl.remove();
                    }
                }
            } else {
                break;
            }
        }
        return objFindSegmentInternal;
    }

    @dza
    public static final <S extends sbe<S>> Object findSegmentInternal(@dza S s, long j, @dza wm6<? super Long, ? super S, ? extends S> wm6Var) {
        while (true) {
            if (s.c >= j && !s.isRemoved()) {
                return ace.m108constructorimpl(s);
            }
            Object nextOrClosed = s.getNextOrClosed();
            if (nextOrClosed == b) {
                return ace.m108constructorimpl(b);
            }
            S sInvoke = (S) ((rp2) nextOrClosed);
            if (sInvoke == null) {
                sInvoke = wm6Var.invoke(Long.valueOf(s.c + 1), s);
                if (s.trySetNext(sInvoke)) {
                    if (s.isRemoved()) {
                        s.remove();
                    }
                }
            }
            s = (Object) sInvoke;
        }
    }

    public static final /* synthetic */ <S extends sbe<S>> boolean moveForward$atomicfu(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, S s) {
        while (true) {
            sbe sbeVar = (sbe) atomicReferenceFieldUpdater.get(obj);
            if (sbeVar.c >= s.c) {
                return true;
            }
            if (!s.tryIncPointers$kotlinx_coroutines_core()) {
                return false;
            }
            if (j4.a(atomicReferenceFieldUpdater, obj, sbeVar, s)) {
                if (sbeVar.decPointers$kotlinx_coroutines_core()) {
                    sbeVar.remove();
                }
                return true;
            }
            if (s.decPointers$kotlinx_coroutines_core()) {
                s.remove();
            }
        }
    }

    public static final /* synthetic */ <S extends sbe<S>> boolean moveForward$atomicfu$array(AtomicReferenceArray atomicReferenceArray, int i, S s) {
        while (true) {
            sbe sbeVar = (sbe) atomicReferenceArray.get(i);
            if (sbeVar.c >= s.c) {
                return true;
            }
            if (!s.tryIncPointers$kotlinx_coroutines_core()) {
                return false;
            }
            if (omf.a(atomicReferenceArray, i, sbeVar, s)) {
                if (sbeVar.decPointers$kotlinx_coroutines_core()) {
                    sbeVar.remove();
                }
                return true;
            }
            if (s.decPointers$kotlinx_coroutines_core()) {
                s.remove();
            }
        }
    }
}
