package defpackage;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nRecomposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/ProduceFrameSignal\n+ 2 ActualJvm.jvm.kt\nandroidx/compose/runtime/ActualJvm_jvmKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n*L\n1#1,1646:1\n89#2:1647\n89#2:1657\n314#3,9:1648\n323#3,2:1658\n50#4,7:1660\n*S KotlinDebug\n*F\n+ 1 Recomposer.kt\nandroidx/compose/runtime/ProduceFrameSignal\n*L\n1592#1:1647\n1599#1:1657\n1598#1:1648,9\n1598#1:1658,2\n1616#1:1660,7\n*E\n"})
public final class svc {

    @k1b
    public Object a;

    @k1b
    public final Object awaitFrameRequest(@dza Object obj, @dza uy2<? super u1h> uy2Var) {
        mo1 mo1Var;
        synchronized (obj) {
            if (this.a == uad.b) {
                this.a = uad.c;
                return u1h.a;
            }
            u1h u1hVar = u1h.a;
            mo1 mo1Var2 = new mo1(v08.intercepted(uy2Var), 1);
            mo1Var2.initCancellability();
            synchronized (obj) {
                try {
                    if (this.a == uad.b) {
                        this.a = uad.c;
                        mo1Var = mo1Var2;
                    } else {
                        this.a = mo1Var2;
                        mo1Var = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (mo1Var != null) {
                lpd.a aVar = lpd.b;
                mo1Var.resumeWith(lpd.m3125constructorimpl(u1hVar));
            }
            Object result = mo1Var2.getResult();
            if (result == w08.getCOROUTINE_SUSPENDED()) {
                zi3.probeCoroutineSuspended(uy2Var);
            }
            return result == w08.getCOROUTINE_SUSPENDED() ? result : u1hVar;
        }
    }

    @k1b
    public final uy2<u1h> requestFrameLocked() {
        Object obj = this.a;
        if (obj instanceof uy2) {
            this.a = uad.c;
            return (uy2) obj;
        }
        if (!(t08.areEqual(obj, uad.b) ? true : t08.areEqual(obj, uad.c))) {
            if (obj != null) {
                throw new IllegalStateException(("invalid pendingFrameContinuation " + obj).toString());
            }
            this.a = uad.b;
        }
        return null;
    }

    public final void takeFrameRequestLocked() {
        if (!(this.a == uad.c)) {
            gqc.throwIllegalStateException("frame not pending");
        }
        this.a = null;
    }
}
