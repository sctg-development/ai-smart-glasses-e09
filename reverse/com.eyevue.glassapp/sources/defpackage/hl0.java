package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nAwait.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitAll\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,121:1\n351#2,9:122\n360#2,2:133\n13346#3,2:131\n*S KotlinDebug\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitAll\n*L\n63#1:122,9\n63#1:133,2\n75#1:131,2\n*E\n"})
public final class hl0<T> {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(hl0.class, "notCompletedCount$volatile");

    @dza
    public final bw3<T>[] a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    @p9f({"SMAP\nAwait.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitAll$AwaitAllNode\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,121:1\n11102#2:122\n11437#2,3:123\n*S KotlinDebug\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitAll$AwaitAllNode\n*L\n115#1:122\n115#1:123,3\n*E\n"})
    public final class a extends a78 {
        public static final /* synthetic */ AtomicReferenceFieldUpdater C = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_disposer$volatile");
        private volatile /* synthetic */ Object _disposer$volatile;

        @dza
        public final ko1<List<? extends T>> e;
        public b94 f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(ko1<? super List<? extends T>> ko1Var) {
            this.e = ko1Var;
        }

        private final /* synthetic */ Object get_disposer$volatile() {
            return this._disposer$volatile;
        }

        private final /* synthetic */ void set_disposer$volatile(Object obj) {
            this._disposer$volatile = obj;
        }

        @k1b
        public final hl0<T>.b getDisposer() {
            return (b) C.get(this);
        }

        @dza
        public final b94 getHandle() {
            b94 b94Var = this.f;
            if (b94Var != null) {
                return b94Var;
            }
            t08.throwUninitializedPropertyAccessException("handle");
            return null;
        }

        @Override // defpackage.a78
        public boolean getOnCancelling() {
            return false;
        }

        @Override // defpackage.a78
        public void invoke(@k1b Throwable th) {
            if (th != null) {
                Object objTryResumeWithException = this.e.tryResumeWithException(th);
                if (objTryResumeWithException != null) {
                    this.e.completeResume(objTryResumeWithException);
                    hl0<T>.b disposer = getDisposer();
                    if (disposer != null) {
                        disposer.disposeAll();
                        return;
                    }
                    return;
                }
                return;
            }
            if (hl0.getNotCompletedCount$volatile$FU().decrementAndGet(hl0.this) == 0) {
                ko1<List<? extends T>> ko1Var = this.e;
                bw3[] bw3VarArr = hl0.this.a;
                ArrayList arrayList = new ArrayList(bw3VarArr.length);
                for (bw3 bw3Var : bw3VarArr) {
                    arrayList.add(bw3Var.getCompleted());
                }
                lpd.a aVar = lpd.b;
                ko1Var.resumeWith(lpd.m3125constructorimpl(arrayList));
            }
        }

        public final void setDisposer(@k1b hl0<T>.b bVar) {
            C.set(this, bVar);
        }

        public final void setHandle(@dza b94 b94Var) {
            this.f = b94Var;
        }
    }

    @p9f({"SMAP\nAwait.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,121:1\n13346#2,2:122\n*S KotlinDebug\n*F\n+ 1 Await.kt\nkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel\n*L\n88#1:122,2\n*E\n"})
    public final class b implements ao1 {

        @dza
        public final hl0<T>.a[] a;

        public b(hl0<T>.a[] aVarArr) {
            this.a = aVarArr;
        }

        public final void disposeAll() {
            for (hl0<T>.a aVar : this.a) {
                aVar.getHandle().dispose();
            }
        }

        @Override // defpackage.ao1
        public void invoke(@k1b Throwable th) {
            disposeAll();
        }

        @dza
        public String toString() {
            return "DisposeHandlersOnCancel[" + this.a + g2.l;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public hl0(@dza bw3<? extends T>[] bw3VarArr) {
        this.a = bw3VarArr;
        this.notCompletedCount$volatile = bw3VarArr.length;
    }

    private final /* synthetic */ int getNotCompletedCount$volatile() {
        return this.notCompletedCount$volatile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ AtomicIntegerFieldUpdater getNotCompletedCount$volatile$FU() {
        return b;
    }

    private final /* synthetic */ void setNotCompletedCount$volatile(int i) {
        this.notCompletedCount$volatile = i;
    }

    @k1b
    public final Object await(@dza uy2<? super List<? extends T>> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        int length = this.a.length;
        a[] aVarArr = new a[length];
        for (int i = 0; i < length; i++) {
            bw3 bw3Var = this.a[i];
            bw3Var.start();
            a aVar = new a(mo1Var);
            aVar.setHandle(z68.invokeOnCompletion$default(bw3Var, false, aVar, 1, null));
            u1h u1hVar = u1h.a;
            aVarArr[i] = aVar;
        }
        hl0<T>.b bVar = new b(aVarArr);
        for (int i2 = 0; i2 < length; i2++) {
            aVarArr[i2].setDisposer(bVar);
        }
        if (mo1Var.isCompleted()) {
            bVar.disposeAll();
        } else {
            oo1.invokeOnCancellation(mo1Var, bVar);
        }
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }
}
