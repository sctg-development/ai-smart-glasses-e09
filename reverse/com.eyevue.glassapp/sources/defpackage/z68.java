package defpackage;

import java.util.Iterator;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes7.dex */
@p9f({"SMAP\nJob.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Job.kt\nkotlinx/coroutines/JobKt__JobKt\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,677:1\n1317#2,2:678\n1317#2,2:680\n1317#2,2:682\n1317#2,2:684\n*S KotlinDebug\n*F\n+ 1 Job.kt\nkotlinx/coroutines/JobKt__JobKt\n*L\n505#1:678,2\n519#1:680,2\n613#1:682,2\n637#1:684,2\n*E\n"})
public final /* synthetic */ class z68 {

    public /* synthetic */ class a extends eo6 implements gm6<Throwable, u1h> {
        public a(Object obj) {
            super(1, obj, a78.class, "invoke", "invoke(Ljava/lang/Throwable;)V", 0);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th) {
            ((a78) this.receiver).invoke(th);
        }
    }

    @dza
    /* JADX INFO: renamed from: Job, reason: collision with other method in class */
    public static final tg2 m5606Job(@k1b s68 s68Var) {
        return new u68(s68Var);
    }

    /* JADX INFO: renamed from: Job$default, reason: collision with other method in class */
    public static /* synthetic */ tg2 m5607Job$default(s68 s68Var, int i, Object obj) {
        if ((i & 1) != 0) {
            s68Var = null;
        }
        return x68.m5171Job(s68Var);
    }

    public static final void cancel(@dza y03 y03Var, @k1b CancellationException cancellationException) {
        s68 s68Var = (s68) y03Var.get(s68.y);
        if (s68Var != null) {
            s68Var.cancel(cancellationException);
        }
    }

    public static /* synthetic */ void cancel$default(y03 y03Var, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        x68.cancel(y03Var, cancellationException);
    }

    @k1b
    public static final Object cancelAndJoin(@dza s68 s68Var, @dza uy2<? super u1h> uy2Var) {
        s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
        Object objJoin = s68Var.join(uy2Var);
        return objJoin == w08.getCOROUTINE_SUSPENDED() ? objJoin : u1h.a;
    }

    public static final void cancelChildren(@dza s68 s68Var, @k1b CancellationException cancellationException) {
        Iterator<s68> it = s68Var.getChildren().iterator();
        while (it.hasNext()) {
            it.next().cancel(cancellationException);
        }
    }

    public static /* synthetic */ void cancelChildren$default(s68 s68Var, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        x68.cancelChildren(s68Var, cancellationException);
    }

    @dza
    public static final b94 disposeOnCompletion(@dza s68 s68Var, @dza b94 b94Var) {
        return invokeOnCompletion$default(s68Var, false, new w94(b94Var), 1, null);
    }

    public static final void ensureActive(@dza s68 s68Var) {
        if (!s68Var.isActive()) {
            throw s68Var.getCancellationException();
        }
    }

    @dza
    public static final s68 getJob(@dza y03 y03Var) {
        s68 s68Var = (s68) y03Var.get(s68.y);
        if (s68Var != null) {
            return s68Var;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + y03Var).toString());
    }

    @dza
    public static final b94 invokeOnCompletion(@dza s68 s68Var, boolean z, @dza a78 a78Var) {
        return s68Var instanceof b78 ? ((b78) s68Var).invokeOnCompletionInternal$kotlinx_coroutines_core(z, a78Var) : s68Var.invokeOnCompletion(a78Var.getOnCancelling(), z, new a(a78Var));
    }

    public static /* synthetic */ b94 invokeOnCompletion$default(s68 s68Var, boolean z, a78 a78Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return x68.invokeOnCompletion(s68Var, z, a78Var);
    }

    public static final boolean isActive(@dza y03 y03Var) {
        s68 s68Var = (s68) y03Var.get(s68.y);
        if (s68Var != null) {
            return s68Var.isActive();
        }
        return true;
    }

    private static final Throwable orCancellation$JobKt__JobKt(Throwable th, s68 s68Var) {
        return th == null ? new t68("Job was cancelled", null, s68Var) : th;
    }

    @fb8(name = "Job")
    @qz3(level = uz3.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ s68 Job(s68 s68Var) {
        return x68.m5171Job(s68Var);
    }

    public static /* synthetic */ s68 Job$default(s68 s68Var, int i, Object obj) {
        if ((i & 1) != 0) {
            s68Var = null;
        }
        return Job(s68Var);
    }

    public static /* synthetic */ void cancel$default(s68 s68Var, String str, Throwable th, int i, Object obj) {
        if ((i & 2) != 0) {
            th = null;
        }
        x68.cancel(s68Var, str, th);
    }

    public static /* synthetic */ void cancelChildren$default(s68 s68Var, Throwable th, int i, Object obj) throws Throwable {
        if ((i & 1) != 0) {
            th = null;
        }
        cancelChildren(s68Var, th);
    }

    public static final void ensureActive(@dza y03 y03Var) {
        s68 s68Var = (s68) y03Var.get(s68.y);
        if (s68Var != null) {
            x68.ensureActive(s68Var);
        }
    }

    public static final void cancel(@dza s68 s68Var, @dza String str, @k1b Throwable th) {
        s68Var.cancel(pz4.CancellationException(str, th));
    }

    public static /* synthetic */ boolean cancel$default(y03 y03Var, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            th = null;
        }
        return cancel(y03Var, th);
    }

    public static /* synthetic */ void cancelChildren$default(y03 y03Var, CancellationException cancellationException, int i, Object obj) {
        if ((i & 1) != 0) {
            cancellationException = null;
        }
        x68.cancelChildren(y03Var, cancellationException);
    }

    @qz3(level = uz3.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ boolean cancel(y03 y03Var, Throwable th) throws Throwable {
        y03.b bVar = y03Var.get(s68.y);
        b78 b78Var = bVar instanceof b78 ? (b78) bVar : null;
        if (b78Var == null) {
            return false;
        }
        b78Var.cancelInternal(orCancellation$JobKt__JobKt(th, b78Var));
        return true;
    }

    public static /* synthetic */ void cancelChildren$default(y03 y03Var, Throwable th, int i, Object obj) throws Throwable {
        if ((i & 1) != 0) {
            th = null;
        }
        cancelChildren(y03Var, th);
    }

    @qz3(level = uz3.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ void cancelChildren(s68 s68Var, Throwable th) throws Throwable {
        for (s68 s68Var2 : s68Var.getChildren()) {
            b78 b78Var = s68Var2 instanceof b78 ? (b78) s68Var2 : null;
            if (b78Var != null) {
                b78Var.cancelInternal(orCancellation$JobKt__JobKt(th, s68Var));
            }
        }
    }

    public static final void cancelChildren(@dza y03 y03Var, @k1b CancellationException cancellationException) {
        yfe<s68> children;
        s68 s68Var = (s68) y03Var.get(s68.y);
        if (s68Var == null || (children = s68Var.getChildren()) == null) {
            return;
        }
        Iterator<s68> it = children.iterator();
        while (it.hasNext()) {
            it.next().cancel(cancellationException);
        }
    }

    @qz3(level = uz3.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public static final /* synthetic */ void cancelChildren(y03 y03Var, Throwable th) throws Throwable {
        s68 s68Var = (s68) y03Var.get(s68.y);
        if (s68Var == null) {
            return;
        }
        for (s68 s68Var2 : s68Var.getChildren()) {
            b78 b78Var = s68Var2 instanceof b78 ? (b78) s68Var2 : null;
            if (b78Var != null) {
                b78Var.cancelInternal(orCancellation$JobKt__JobKt(th, s68Var));
            }
        }
    }
}
