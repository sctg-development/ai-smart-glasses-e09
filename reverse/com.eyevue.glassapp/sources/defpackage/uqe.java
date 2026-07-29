package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nSharedFlow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowImpl\n+ 2 Synchronized.common.kt\nkotlinx/coroutines/internal/Synchronized_commonKt\n+ 3 Synchronized.kt\nkotlinx/coroutines/internal/SynchronizedKt\n+ 4 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 AbstractSharedFlow.kt\nkotlinx/coroutines/flow/internal/AbstractSharedFlow\n+ 7 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 8 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,746:1\n27#2:747\n27#2:750\n27#2:769\n27#2:773\n27#2:782\n27#2:793\n27#2:804\n16#3:748\n16#3:751\n16#3:770\n16#3:774\n16#3:783\n16#3:794\n16#3:805\n326#4:749\n1#5:752\n91#6,2:753\n93#6,2:756\n95#6:759\n91#6,2:775\n93#6,2:778\n95#6:781\n91#6,2:797\n93#6,2:800\n95#6:803\n13346#7:755\n13347#7:758\n13346#7:777\n13347#7:780\n13346#7:799\n13347#7:802\n351#8,9:760\n360#8,2:771\n351#8,9:784\n360#8,2:795\n*S KotlinDebug\n*F\n+ 1 SharedFlow.kt\nkotlinx/coroutines/flow/SharedFlowImpl\n*L\n366#1:747\n406#1:750\n500#1:769\n521#1:773\n641#1:782\n676#1:793\n704#1:804\n366#1:748\n406#1:751\n500#1:770\n521#1:774\n641#1:783\n676#1:794\n704#1:805\n388#1:749\n468#1:753,2\n468#1:756,2\n468#1:759\n544#1:775,2\n544#1:778,2\n544#1:781\n691#1:797,2\n691#1:800,2\n691#1:803\n468#1:755\n468#1:758\n544#1:777\n544#1:780\n691#1:799\n691#1:802\n498#1:760,9\n498#1:771,2\n675#1:784,9\n675#1:795,2\n*E\n"})
public class uqe<T> extends t4<wqe> implements fqa<T>, ro1<T>, ro6<T> {

    @k1b
    public Object[] C;
    public long F;
    public long H;
    public int L;
    public int M;
    public final int e;
    public final int f;

    @dza
    public final pe1 m;

    public static final class a implements b94 {

        @dza
        @cb8
        public final uqe<?> a;

        @cb8
        public long b;

        @cb8
        @k1b
        public final Object c;

        @dza
        @cb8
        public final uy2<u1h> d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@dza uqe<?> uqeVar, long j, @k1b Object obj, @dza uy2<? super u1h> uy2Var) {
            this.a = uqeVar;
            this.b = j;
            this.c = obj;
            this.d = uy2Var;
        }

        @Override // defpackage.b94
        public void dispose() {
            this.a.cancelEmitter(this);
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[pe1.values().length];
            try {
                iArr[pe1.SUSPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[pe1.DROP_LATEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[pe1.DROP_OLDEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    @si3(c = "kotlinx.coroutines.flow.SharedFlowImpl", f = "SharedFlow.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2}, l = {387, 394, 397}, m = "collect$suspendImpl", n = {"$this", "collector", "slot", "$this", "collector", "slot", "collectorJob", "$this", "collector", "slot", "collectorJob"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3"})
    public static final class c<T> extends xy2 {
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public /* synthetic */ Object e;
        public final /* synthetic */ uqe<T> f;
        public int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(uqe<T> uqeVar, uy2<? super c> uy2Var) {
            super(uy2Var);
            this.f = uqeVar;
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.e = obj;
            this.m |= Integer.MIN_VALUE;
            return uqe.f(this.f, null, this);
        }
    }

    public uqe(int i, int i2, @dza pe1 pe1Var) {
        this.e = i;
        this.f = i2;
        this.m = pe1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object awaitValue(wqe wqeVar, uy2<? super u1h> uy2Var) {
        u1h u1hVar;
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        synchronized (this) {
            try {
                if (tryPeekLocked(wqeVar) < 0) {
                    wqeVar.b = mo1Var;
                } else {
                    lpd.a aVar = lpd.b;
                    mo1Var.resumeWith(lpd.m3125constructorimpl(u1h.a));
                }
                u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result == w08.getCOROUTINE_SUSPENDED() ? result : u1hVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelEmitter(a aVar) {
        synchronized (this) {
            if (aVar.b < getHead()) {
                return;
            }
            Object[] objArr = this.C;
            t08.checkNotNull(objArr);
            if (vqe.getBufferAt(objArr, aVar.b) != aVar) {
                return;
            }
            vqe.setBufferAt(objArr, aVar.b, vqe.a);
            cleanupTailLocked();
            u1h u1hVar = u1h.a;
        }
    }

    private final void cleanupTailLocked() {
        if (this.f != 0 || this.M > 1) {
            Object[] objArr = this.C;
            t08.checkNotNull(objArr);
            while (this.M > 0 && vqe.getBufferAt(objArr, (getHead() + ((long) getTotalSize())) - 1) == vqe.a) {
                this.M--;
                vqe.setBufferAt(objArr, getHead() + ((long) getTotalSize()), null);
            }
        }
    }

    private final void correctCollectorIndexesOnDropOldest(long j) {
        v4[] v4VarArr;
        if (this.b != 0 && (v4VarArr = this.a) != null) {
            for (v4 v4Var : v4VarArr) {
                if (v4Var != null) {
                    wqe wqeVar = (wqe) v4Var;
                    long j2 = wqeVar.a;
                    if (j2 >= 0 && j2 < j) {
                        wqeVar.a = j;
                    }
                }
            }
        }
        this.H = j;
    }

    private final void dropOldestLocked() {
        Object[] objArr = this.C;
        t08.checkNotNull(objArr);
        vqe.setBufferAt(objArr, getHead(), null);
        this.L--;
        long head = getHead() + 1;
        if (this.F < head) {
            this.F = head;
        }
        if (this.H < head) {
            correctCollectorIndexesOnDropOldest(head);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object emitSuspend(T t, uy2<? super u1h> uy2Var) {
        uy2<u1h>[] uy2VarArrFindSlotsToResumeLocked;
        a aVar;
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        uy2<u1h>[] uy2VarArrFindSlotsToResumeLocked2 = u4.a;
        synchronized (this) {
            try {
                if (tryEmitLocked(t)) {
                    lpd.a aVar2 = lpd.b;
                    mo1Var.resumeWith(lpd.m3125constructorimpl(u1h.a));
                    uy2VarArrFindSlotsToResumeLocked = findSlotsToResumeLocked(uy2VarArrFindSlotsToResumeLocked2);
                    aVar = null;
                } else {
                    a aVar3 = new a(this, ((long) getTotalSize()) + getHead(), t, mo1Var);
                    enqueueLocked(aVar3);
                    this.M++;
                    if (this.f == 0) {
                        uy2VarArrFindSlotsToResumeLocked2 = findSlotsToResumeLocked(uy2VarArrFindSlotsToResumeLocked2);
                    }
                    uy2VarArrFindSlotsToResumeLocked = uy2VarArrFindSlotsToResumeLocked2;
                    aVar = aVar3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (aVar != null) {
            oo1.disposeOnCancellation(mo1Var, aVar);
        }
        for (uy2<u1h> uy2Var2 : uy2VarArrFindSlotsToResumeLocked) {
            if (uy2Var2 != null) {
                lpd.a aVar4 = lpd.b;
                uy2Var2.resumeWith(lpd.m3125constructorimpl(u1h.a));
            }
        }
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enqueueLocked(Object obj) {
        int totalSize = getTotalSize();
        Object[] objArrGrowBuffer = this.C;
        if (objArrGrowBuffer == null) {
            objArrGrowBuffer = growBuffer(null, 0, 2);
        } else if (totalSize >= objArrGrowBuffer.length) {
            objArrGrowBuffer = growBuffer(objArrGrowBuffer, totalSize, objArrGrowBuffer.length * 2);
        }
        vqe.setBufferAt(objArrGrowBuffer, getHead() + ((long) totalSize), obj);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ <T> Object f(uqe<T> uqeVar, dv5<? super T> dv5Var, uy2<?> uy2Var) throws Throwable {
        c cVar;
        uqe<T> uqeVar2;
        Throwable th;
        wqe wqeVar;
        dv5<? super T> dv5Var2;
        s68 s68Var;
        dv5 dv5Var3;
        if (uy2Var instanceof c) {
            cVar = (c) uy2Var;
            int i = cVar.m;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.m = i - Integer.MIN_VALUE;
            } else {
                cVar = new c(uqeVar, uy2Var);
            }
        } else {
            cVar = new c(uqeVar, uy2Var);
        }
        Object obj = cVar.e;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = cVar.m;
        if (i2 != 0) {
            if (i2 == 1) {
                wqeVar = (wqe) cVar.c;
                dv5<? super T> dv5Var4 = (dv5) cVar.b;
                uqe<T> uqeVar3 = (uqe) cVar.a;
                try {
                    opd.throwOnFailure(obj);
                    dv5Var2 = dv5Var4;
                    uqeVar = uqeVar3;
                    try {
                        s68Var = (s68) cVar.getContext().get(s68.y);
                        dv5Var3 = dv5Var2;
                    } catch (Throwable th2) {
                        uqeVar2 = uqeVar;
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    uqeVar2 = uqeVar3;
                }
            } else {
                if (i2 != 2 && i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                s68 s68Var2 = (s68) cVar.d;
                wqeVar = (wqe) cVar.c;
                dv5 dv5Var5 = (dv5) cVar.b;
                uqeVar2 = (uqe) cVar.a;
                try {
                    opd.throwOnFailure(obj);
                    dv5Var3 = dv5Var5;
                    s68Var = s68Var2;
                    uqeVar = uqeVar2;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
            uqeVar2.c(wqeVar);
            throw th;
        }
        opd.throwOnFailure(obj);
        wqe wqeVarA = uqeVar.a();
        try {
            if (dv5Var instanceof iof) {
                cVar.a = uqeVar;
                cVar.b = dv5Var;
                cVar.c = wqeVarA;
                cVar.m = 1;
                if (((iof) dv5Var).onSubscription(cVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            dv5Var2 = dv5Var;
            wqeVar = wqeVarA;
            s68Var = (s68) cVar.getContext().get(s68.y);
            dv5Var3 = dv5Var2;
        } catch (Throwable th5) {
            uqeVar2 = uqeVar;
            th = th5;
            wqeVar = wqeVarA;
        }
        while (true) {
            Object objTryTakeValue = uqeVar.tryTakeValue(wqeVar);
            if (objTryTakeValue == vqe.a) {
                cVar.a = uqeVar;
                cVar.b = dv5Var3;
                cVar.c = wqeVar;
                cVar.d = s68Var;
                cVar.m = 2;
                if (uqeVar.awaitValue(wqeVar, cVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (s68Var != null) {
                    x68.ensureActive(s68Var);
                }
                cVar.a = uqeVar;
                cVar.b = dv5Var3;
                cVar.c = wqeVar;
                cVar.d = s68Var;
                cVar.m = 3;
                if (dv5Var3.emit(objTryTakeValue, cVar) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [uy2<u1h>[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final uy2<u1h>[] findSlotsToResumeLocked(uy2<u1h>[] uy2VarArr) {
        v4[] v4VarArr;
        wqe wqeVar;
        uy2<? super u1h> uy2Var;
        int length = uy2VarArr.length;
        if (this.b != 0 && (v4VarArr = this.a) != null) {
            int length2 = v4VarArr.length;
            int i = 0;
            while (i < length2) {
                v4 v4Var = v4VarArr[i];
                if (v4Var == null || (uy2Var = (wqeVar = (wqe) v4Var).b) == null || tryPeekLocked(wqeVar) < 0) {
                    uy2VarArr = uy2VarArr;
                } else {
                    if (length >= uy2VarArr.length) {
                        uy2VarArr = uy2VarArr;
                        uy2VarArr = uy2VarArr;
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) uy2VarArr, Math.max(2, uy2VarArr.length * 2));
                        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                        uy2VarArr = objArrCopyOf;
                    }
                    uy2VarArr = uy2VarArr;
                    uy2VarArr = uy2VarArr;
                    ((uy2[]) uy2VarArr)[length] = uy2Var;
                    wqeVar.b = null;
                    length++;
                }
                i++;
                uy2VarArr = uy2VarArr;
            }
            uy2VarArr = uy2VarArr;
        }
        return (uy2[]) uy2VarArr;
    }

    private final long getBufferEndIndex() {
        return getHead() + ((long) this.L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getHead() {
        return Math.min(this.H, this.F);
    }

    private final Object getPeekedValueLockedAt(long j) {
        Object[] objArr = this.C;
        t08.checkNotNull(objArr);
        Object bufferAt = vqe.getBufferAt(objArr, j);
        return bufferAt instanceof a ? ((a) bufferAt).c : bufferAt;
    }

    private final long getQueueEndIndex() {
        return getHead() + ((long) this.L) + ((long) this.M);
    }

    private final int getReplaySize() {
        return (int) ((getHead() + ((long) this.L)) - this.F);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getTotalSize() {
        return this.L + this.M;
    }

    private final Object[] growBuffer(Object[] objArr, int i, int i2) {
        if (i2 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i2];
        this.C = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long head = getHead();
        for (int i3 = 0; i3 < i; i3++) {
            long j = ((long) i3) + head;
            vqe.setBufferAt(objArr2, j, vqe.getBufferAt(objArr, j));
        }
        return objArr2;
    }

    public static /* synthetic */ <T> Object i(uqe<T> uqeVar, T t, uy2<? super u1h> uy2Var) {
        Object objEmitSuspend;
        return (!uqeVar.tryEmit(t) && (objEmitSuspend = uqeVar.emitSuspend(t, uy2Var)) == w08.getCOROUTINE_SUSPENDED()) ? objEmitSuspend : u1h.a;
    }

    public static /* synthetic */ void k() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean tryEmitLocked(T t) {
        if (d() == 0) {
            return tryEmitNoCollectorsLocked(t);
        }
        if (this.L >= this.f && this.H <= this.F) {
            int i = b.a[this.m.ordinal()];
            if (i == 1) {
                return false;
            }
            if (i == 2) {
                return true;
            }
            if (i != 3) {
                throw new ixa();
            }
        }
        enqueueLocked(t);
        int i2 = this.L + 1;
        this.L = i2;
        if (i2 > this.f) {
            dropOldestLocked();
        }
        if (getReplaySize() > this.e) {
            updateBufferLocked(this.F + 1, this.H, getBufferEndIndex(), getQueueEndIndex());
        }
        return true;
    }

    private final boolean tryEmitNoCollectorsLocked(T t) {
        if (this.e == 0) {
            return true;
        }
        enqueueLocked(t);
        int i = this.L + 1;
        this.L = i;
        if (i > this.e) {
            dropOldestLocked();
        }
        this.H = getHead() + ((long) this.L);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long tryPeekLocked(wqe wqeVar) {
        long j = wqeVar.a;
        if (j < getBufferEndIndex()) {
            return j;
        }
        if (this.f <= 0 && j <= getHead() && this.M != 0) {
            return j;
        }
        return -1L;
    }

    private final Object tryTakeValue(wqe wqeVar) {
        Object obj;
        uy2<u1h>[] uy2VarArrUpdateCollectorIndexLocked$kotlinx_coroutines_core = u4.a;
        synchronized (this) {
            try {
                long jTryPeekLocked = tryPeekLocked(wqeVar);
                if (jTryPeekLocked < 0) {
                    obj = vqe.a;
                } else {
                    long j = wqeVar.a;
                    Object peekedValueLockedAt = getPeekedValueLockedAt(jTryPeekLocked);
                    wqeVar.a = jTryPeekLocked + 1;
                    uy2VarArrUpdateCollectorIndexLocked$kotlinx_coroutines_core = updateCollectorIndexLocked$kotlinx_coroutines_core(j);
                    obj = peekedValueLockedAt;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (uy2<u1h> uy2Var : uy2VarArrUpdateCollectorIndexLocked$kotlinx_coroutines_core) {
            if (uy2Var != null) {
                lpd.a aVar = lpd.b;
                uy2Var.resumeWith(lpd.m3125constructorimpl(u1h.a));
            }
        }
        return obj;
    }

    private final void updateBufferLocked(long j, long j2, long j3, long j4) {
        long jMin = Math.min(j2, j);
        for (long head = getHead(); head < jMin; head++) {
            Object[] objArr = this.C;
            t08.checkNotNull(objArr);
            vqe.setBufferAt(objArr, head, null);
        }
        this.F = j;
        this.H = j2;
        this.L = (int) (j3 - jMin);
        this.M = (int) (j4 - j3);
    }

    @Override // defpackage.tqe, defpackage.iu5
    @k1b
    public Object collect(@dza dv5<? super T> dv5Var, @dza uy2<?> uy2Var) {
        return f(this, dv5Var, uy2Var);
    }

    @Override // defpackage.fqa, defpackage.dv5
    @k1b
    public Object emit(T t, @dza uy2<? super u1h> uy2Var) {
        return i(this, t, uy2Var);
    }

    @Override // defpackage.ro6
    @dza
    public iu5<T> fuse(@dza y03 y03Var, int i, @dza pe1 pe1Var) {
        return vqe.fuseSharedFlow(this, y03Var, i, pe1Var);
    }

    @Override // defpackage.t4
    @dza
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public wqe createSlot() {
        return new wqe();
    }

    @Override // defpackage.tqe
    @dza
    public List<T> getReplayCache() {
        synchronized (this) {
            int replaySize = getReplaySize();
            if (replaySize == 0) {
                return t82.emptyList();
            }
            ArrayList arrayList = new ArrayList(replaySize);
            Object[] objArr = this.C;
            t08.checkNotNull(objArr);
            for (int i = 0; i < replaySize; i++) {
                arrayList.add(vqe.getBufferAt(objArr, this.F + ((long) i)));
            }
            return arrayList;
        }
    }

    @Override // defpackage.t4
    @dza
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public wqe[] createSlotArray(int i) {
        return new wqe[i];
    }

    public final T j() {
        Object[] objArr = this.C;
        t08.checkNotNull(objArr);
        return (T) vqe.getBufferAt(objArr, (this.F + ((long) getReplaySize())) - 1);
    }

    @Override // defpackage.fqa
    public void resetReplayCache() {
        synchronized (this) {
            updateBufferLocked(getBufferEndIndex(), this.H, getBufferEndIndex(), getQueueEndIndex());
            u1h u1hVar = u1h.a;
        }
    }

    @Override // defpackage.fqa
    public boolean tryEmit(T t) {
        int i;
        boolean z;
        uy2<u1h>[] uy2VarArrFindSlotsToResumeLocked = u4.a;
        synchronized (this) {
            if (tryEmitLocked(t)) {
                uy2VarArrFindSlotsToResumeLocked = findSlotsToResumeLocked(uy2VarArrFindSlotsToResumeLocked);
                z = true;
            } else {
                z = false;
            }
        }
        for (uy2<u1h> uy2Var : uy2VarArrFindSlotsToResumeLocked) {
            if (uy2Var != null) {
                lpd.a aVar = lpd.b;
                uy2Var.resumeWith(lpd.m3125constructorimpl(u1h.a));
            }
        }
        return z;
    }

    @dza
    public final uy2<u1h>[] updateCollectorIndexLocked$kotlinx_coroutines_core(long j) {
        long j2;
        long j3;
        long j4;
        v4[] v4VarArr;
        if (j > this.H) {
            return u4.a;
        }
        long head = getHead();
        long j5 = ((long) this.L) + head;
        if (this.f == 0 && this.M > 0) {
            j5++;
        }
        if (this.b != 0 && (v4VarArr = this.a) != null) {
            for (v4 v4Var : v4VarArr) {
                if (v4Var != null) {
                    long j6 = ((wqe) v4Var).a;
                    if (j6 >= 0 && j6 < j5) {
                        j5 = j6;
                    }
                }
            }
        }
        if (j5 <= this.H) {
            return u4.a;
        }
        long bufferEndIndex = getBufferEndIndex();
        int iMin = d() > 0 ? Math.min(this.M, this.f - ((int) (bufferEndIndex - j5))) : this.M;
        uy2<u1h>[] uy2VarArr = u4.a;
        long j7 = ((long) this.M) + bufferEndIndex;
        if (iMin > 0) {
            uy2VarArr = new uy2[iMin];
            Object[] objArr = this.C;
            t08.checkNotNull(objArr);
            long j8 = bufferEndIndex;
            int i = 0;
            while (true) {
                if (bufferEndIndex >= j7) {
                    j2 = j5;
                    j3 = j7;
                    break;
                }
                Object bufferAt = vqe.getBufferAt(objArr, bufferEndIndex);
                j2 = j5;
                usf usfVar = vqe.a;
                if (bufferAt != usfVar) {
                    t08.checkNotNull(bufferAt, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    a aVar = (a) bufferAt;
                    int i2 = i + 1;
                    j3 = j7;
                    uy2VarArr[i] = aVar.d;
                    vqe.setBufferAt(objArr, bufferEndIndex, usfVar);
                    vqe.setBufferAt(objArr, j8, aVar.c);
                    j4 = 1;
                    j8++;
                    if (i2 >= iMin) {
                        break;
                    }
                    i = i2;
                } else {
                    j3 = j7;
                    j4 = 1;
                }
                bufferEndIndex += j4;
                j5 = j2;
                j7 = j3;
            }
            bufferEndIndex = j8;
        } else {
            j2 = j5;
            j3 = j7;
        }
        int i3 = (int) (bufferEndIndex - head);
        long j9 = d() == 0 ? bufferEndIndex : j2;
        long jMax = Math.max(this.F, bufferEndIndex - ((long) Math.min(this.e, i3)));
        if (this.f == 0 && jMax < j3) {
            Object[] objArr2 = this.C;
            t08.checkNotNull(objArr2);
            if (t08.areEqual(vqe.getBufferAt(objArr2, jMax), vqe.a)) {
                bufferEndIndex++;
                jMax++;
            }
        }
        updateBufferLocked(jMax, j9, bufferEndIndex, j3);
        cleanupTailLocked();
        return !(uy2VarArr.length == 0) ? findSlotsToResumeLocked(uy2VarArr) : uy2VarArr;
    }

    public final long updateNewCollectorIndexLocked$kotlinx_coroutines_core() {
        long j = this.F;
        if (j < this.H) {
            this.H = j;
        }
        return j;
    }
}
