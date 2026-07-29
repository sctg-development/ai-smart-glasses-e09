package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nBroadcastFrameClock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastFrameClock.kt\nandroidx/compose/runtime/BroadcastFrameClock\n+ 2 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,139:1\n89#2:140\n89#2:150\n89#2:153\n314#3,9:141\n323#3,2:151\n33#4,6:154\n*S KotlinDebug\n*F\n+ 1 BroadcastFrameClock.kt\nandroidx/compose/runtime/BroadcastFrameClock\n*L\n66#1:140\n86#1:150\n118#1:153\n84#1:141,9\n84#1:151,2\n121#1:154,6\n*E\n"})
public final class hc1 implements fia {
    public static final int m = 8;

    @k1b
    public final dm6<u1h> a;

    @dza
    public final Object b;

    @k1b
    public Throwable c;

    @dza
    public List<a<?>> d;

    @dza
    public List<a<?>> e;

    @dza
    public final ib0 f;

    @p9f({"SMAP\nBroadcastFrameClock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastFrameClock.kt\nandroidx/compose/runtime/BroadcastFrameClock$FrameAwaiter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,139:1\n1#2:140\n*E\n"})
    public static final class a<R> {

        @dza
        public final gm6<Long, R> a;

        @dza
        public final uy2<R> b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@dza gm6<? super Long, ? extends R> gm6Var, @dza uy2<? super R> uy2Var) {
            this.a = gm6Var;
            this.b = uy2Var;
        }

        @dza
        public final uy2<R> getContinuation() {
            return this.b;
        }

        @dza
        public final gm6<Long, R> getOnFrame() {
            return this.a;
        }

        public final void resume(long j) {
            Object objM3125constructorimpl;
            uy2<R> uy2Var = this.b;
            try {
                lpd.a aVar = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(this.a.invoke(Long.valueOf(j)));
            } catch (Throwable th) {
                lpd.a aVar2 = lpd.b;
                objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
            }
            uy2Var.resumeWith(objM3125constructorimpl);
        }
    }

    @p9f({"SMAP\nBroadcastFrameClock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BroadcastFrameClock.kt\nandroidx/compose/runtime/BroadcastFrameClock$withFrameNanos$2$1\n+ 2 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n*L\n1#1,139:1\n89#2:140\n*S KotlinDebug\n*F\n+ 1 BroadcastFrameClock.kt\nandroidx/compose/runtime/BroadcastFrameClock$withFrameNanos$2$1\n*L\n99#1:140\n*E\n"})
    public static final class b extends ah8 implements gm6<Throwable, u1h> {
        public final /* synthetic */ a<R> b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a<R> aVar) {
            super(1);
            this.b = aVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Throwable th) {
            Object obj = hc1.this.b;
            hc1 hc1Var = hc1.this;
            Object obj2 = this.b;
            synchronized (obj) {
                try {
                    hc1Var.d.remove(obj2);
                    if (hc1Var.d.isEmpty()) {
                        hc1Var.f.set(0);
                    }
                    u1h u1hVar = u1h.a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public hc1() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ void cancel$default(hc1 hc1Var, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = new CancellationException("clock cancelled");
        }
        hc1Var.cancel(cancellationException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fail(Throwable th) {
        synchronized (this.b) {
            try {
                if (this.c != null) {
                    return;
                }
                this.c = th;
                List<a<?>> list = this.d;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    uy2<?> continuation = list.get(i).getContinuation();
                    lpd.a aVar = lpd.b;
                    continuation.resumeWith(lpd.m3125constructorimpl(opd.createFailure(th)));
                }
                this.d.clear();
                this.f.set(0);
                u1h u1hVar = u1h.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void cancel(@dza CancellationException cancellationException) {
        fail(cancellationException);
    }

    @Override // y03.b, defpackage.y03
    public <R> R fold(R r, @dza wm6<? super R, ? super y03.b, ? extends R> wm6Var) {
        return (R) fia.a.fold(this, r, wm6Var);
    }

    @Override // y03.b, defpackage.y03
    @k1b
    public <E extends y03.b> E get(@dza y03.c<E> cVar) {
        return (E) fia.a.get(this, cVar);
    }

    public final boolean getHasAwaiters() {
        return this.f.get() != 0;
    }

    @Override // y03.b, defpackage.y03
    @dza
    public y03 minusKey(@dza y03.c<?> cVar) {
        return fia.a.minusKey(this, cVar);
    }

    @Override // defpackage.y03
    @dza
    public y03 plus(@dza y03 y03Var) {
        return fia.a.plus(this, y03Var);
    }

    public final void sendFrame(long j) {
        synchronized (this.b) {
            try {
                List<a<?>> list = this.d;
                this.d = this.e;
                this.e = list;
                this.f.set(0);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    list.get(i).resume(j);
                }
                list.clear();
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.fia
    @k1b
    public <R> Object withFrameNanos(@dza gm6<? super Long, ? extends R> gm6Var, @dza uy2<? super R> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        a aVar = new a(gm6Var, mo1Var);
        synchronized (this.b) {
            Throwable th = this.c;
            if (th != null) {
                lpd.a aVar2 = lpd.b;
                mo1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(th)));
            } else {
                boolean zIsEmpty = this.d.isEmpty();
                this.d.add(aVar);
                if (zIsEmpty) {
                    this.f.set(1);
                }
                mo1Var.invokeOnCancellation(new b(aVar));
                if (zIsEmpty && this.a != null) {
                    try {
                        this.a.invoke();
                    } catch (Throwable th2) {
                        fail(th2);
                    }
                }
            }
        }
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    public hc1(@k1b dm6<u1h> dm6Var) {
        this.a = dm6Var;
        this.b = new Object();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ib0(0);
    }

    public /* synthetic */ hc1(dm6 dm6Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? null : dm6Var);
    }
}
