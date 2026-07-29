package defpackage;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nHandlerDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerContext\n+ 2 Runnable.kt\nkotlinx/coroutines/RunnableKt\n*L\n1#1,212:1\n13#2:213\n*S KotlinDebug\n*F\n+ 1 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerContext\n*L\n140#1:213\n*E\n"})
public final class z17 extends a27 implements pw3 {

    @dza
    public final Handler c;

    @k1b
    public final String d;
    public final boolean e;

    @dza
    public final z17 f;

    @p9f({"SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n+ 2 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerContext\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,13:1\n141#2:14\n142#2:16\n1#3:15\n*E\n"})
    public static final class a implements Runnable {
        public final /* synthetic */ ko1 a;
        public final /* synthetic */ z17 b;

        public a(ko1 ko1Var, z17 z17Var) {
            this.a = ko1Var;
            this.b = z17Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.resumeUndispatched(this.b, u1h.a);
        }
    }

    private z17(Handler handler, String str, boolean z) {
        super(null);
        this.c = handler;
        this.d = str;
        this.e = z;
        this.f = z ? this : new z17(handler, str, true);
    }

    private final void cancelOnRejection(y03 y03Var, Runnable runnable) {
        x68.cancel(y03Var, new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed"));
        g84.getIO().mo4859dispatch(y03Var, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeOnTimeout$lambda$3(z17 z17Var, Runnable runnable) {
        z17Var.c.removeCallbacks(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final u1h scheduleResumeAfterDelay$lambda$2(z17 z17Var, Runnable runnable, Throwable th) {
        z17Var.c.removeCallbacks(runnable);
        return u1h.a;
    }

    @Override // defpackage.g13
    /* JADX INFO: renamed from: dispatch */
    public void mo4859dispatch(@dza y03 y03Var, @dza Runnable runnable) {
        if (this.c.post(runnable)) {
            return;
        }
        cancelOnRejection(y03Var, runnable);
    }

    public boolean equals(@k1b Object obj) {
        if (obj instanceof z17) {
            z17 z17Var = (z17) obj;
            if (z17Var.c == this.c && z17Var.e == this.e) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return System.identityHashCode(this.c) ^ (this.e ? 1231 : 1237);
    }

    @Override // defpackage.a27, defpackage.pw3
    @dza
    public b94 invokeOnTimeout(long j, @dza final Runnable runnable, @dza y03 y03Var) {
        if (this.c.postDelayed(runnable, y6d.coerceAtMost(j, 4611686018427387903L))) {
            return new b94() { // from class: x17
                @Override // defpackage.b94
                public final void dispose() {
                    z17.invokeOnTimeout$lambda$3(this.a, runnable);
                }
            };
        }
        cancelOnRejection(y03Var, runnable);
        return dya.a;
    }

    @Override // defpackage.g13
    public boolean isDispatchNeeded(@dza y03 y03Var) {
        return (this.e && t08.areEqual(Looper.myLooper(), this.c.getLooper())) ? false : true;
    }

    @Override // defpackage.pw3
    /* JADX INFO: renamed from: scheduleResumeAfterDelay */
    public void mo4860scheduleResumeAfterDelay(long j, @dza ko1<? super u1h> ko1Var) {
        final a aVar = new a(ko1Var, this);
        if (this.c.postDelayed(aVar, y6d.coerceAtMost(j, 4611686018427387903L))) {
            ko1Var.invokeOnCancellation(new gm6() { // from class: y17
                @Override // defpackage.gm6
                public final Object invoke(Object obj) {
                    return z17.scheduleResumeAfterDelay$lambda$2(this.a, aVar, (Throwable) obj);
                }
            });
        } else {
            cancelOnRejection(ko1Var.getContext(), aVar);
        }
    }

    @Override // defpackage.wd9, defpackage.g13
    @dza
    public String toString() {
        String strA = a();
        if (strA != null) {
            return strA;
        }
        String string = this.d;
        if (string == null) {
            string = this.c.toString();
        }
        if (!this.e) {
            return string;
        }
        return string + ".immediate";
    }

    @Override // defpackage.wd9
    @dza
    public z17 getImmediate() {
        return this.f;
    }

    public /* synthetic */ z17(Handler handler, String str, int i, oo3 oo3Var) {
        this(handler, (i & 2) != 0 ? null : str);
    }

    public z17(@dza Handler handler, @k1b String str) {
        this(handler, str, false);
    }
}
