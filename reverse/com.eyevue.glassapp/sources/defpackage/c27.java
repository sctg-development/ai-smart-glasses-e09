package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nHandlerDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerDispatcherKt\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 Runnable.kt\nkotlinx/coroutines/RunnableKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,212:1\n351#2,11:213\n351#2,9:224\n360#2,2:234\n13#3:233\n1#4:236\n*S KotlinDebug\n*F\n+ 1 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerDispatcherKt\n*L\n184#1:213,11\n192#1:224,9\n192#1:234,2\n196#1:233\n*E\n"})
public final class c27 {
    public static final long a = 4611686018427387903L;

    @cb8
    @k1b
    public static final a27 b;

    @k1b
    private static volatile Choreographer choreographer;

    @p9f({"SMAP\nRunnable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Runnable.kt\nkotlinx/coroutines/RunnableKt$Runnable$1\n+ 2 HandlerDispatcher.kt\nkotlinx/coroutines/android/HandlerDispatcherKt\n*L\n1#1,13:1\n197#2,2:14\n*E\n"})
    public static final class a implements Runnable {
        public final /* synthetic */ ko1 a;

        public a(ko1 ko1Var) {
            this.a = ko1Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            c27.updateChoreographerAndPostFrameCallback(this.a);
        }
    }

    static {
        Object objM3125constructorimpl;
        try {
            lpd.a aVar = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(new z17(asHandler(Looper.getMainLooper(), true), null, 2, null));
        } catch (Throwable th) {
            lpd.a aVar2 = lpd.b;
            objM3125constructorimpl = lpd.m3125constructorimpl(opd.createFailure(th));
        }
        b = (a27) (lpd.m3131isFailureimpl(objM3125constructorimpl) ? null : objM3125constructorimpl);
    }

    @dza
    @mkh
    public static final Handler asHandler(@dza Looper looper, boolean z) throws IllegalAccessException, InvocationTargetException {
        if (!z) {
            return new Handler(looper);
        }
        if (Build.VERSION.SDK_INT >= 28) {
            Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
            t08.checkNotNull(objInvoke, "null cannot be cast to non-null type android.os.Handler");
            return (Handler) objInvoke;
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (NoSuchMethodException unused) {
            return new Handler(looper);
        }
    }

    @k1b
    public static final Object awaitFrame(@dza uy2<? super Long> uy2Var) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 == null) {
            return awaitFrameSlowPath(uy2Var);
        }
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        postFrameCallback(choreographer2, mo1Var);
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object awaitFrameSlowPath(uy2<? super Long> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        if (Looper.myLooper() == Looper.getMainLooper()) {
            updateChoreographerAndPostFrameCallback(mo1Var);
        } else {
            g84.getMain().mo4859dispatch(mo1Var.getContext(), new a(mo1Var));
        }
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    @fb8(name = svg.h.c)
    @gb8
    @dza
    public static final a27 from(@dza Handler handler) {
        return from$default(handler, null, 1, null);
    }

    public static /* synthetic */ a27 from$default(Handler handler, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return from(handler, str);
    }

    @qz3(level = uz3.HIDDEN, message = "Use Dispatchers.Main instead")
    public static /* synthetic */ void getMain$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void postFrameCallback(Choreographer choreographer2, final ko1<? super Long> ko1Var) {
        choreographer2.postFrameCallback(new Choreographer.FrameCallback() { // from class: b27
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                c27.postFrameCallback$lambda$6(ko1Var, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void postFrameCallback$lambda$6(ko1 ko1Var, long j) {
        ko1Var.resumeUndispatched(g84.getMain(), Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateChoreographerAndPostFrameCallback(ko1<? super Long> ko1Var) {
        Choreographer choreographer2 = choreographer;
        if (choreographer2 == null) {
            choreographer2 = Choreographer.getInstance();
            t08.checkNotNull(choreographer2);
            choreographer = choreographer2;
        }
        postFrameCallback(choreographer2, ko1Var);
    }

    @fb8(name = svg.h.c)
    @gb8
    @dza
    public static final a27 from(@dza Handler handler, @k1b String str) {
        return new z17(handler, str);
    }
}
