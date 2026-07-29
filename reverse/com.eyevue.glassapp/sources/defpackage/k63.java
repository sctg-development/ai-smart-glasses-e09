package defpackage;

import android.app.PendingIntent;
import android.content.Context;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nCredentialManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CredentialManager.kt\nandroidx/credentials/CredentialManager\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,450:1\n314#2,11:451\n314#2,11:462\n314#2,11:473\n314#2,11:484\n314#2,11:495\n*S KotlinDebug\n*F\n+ 1 CredentialManager.kt\nandroidx/credentials/CredentialManager\n*L\n115#1:451,11\n163#1:462,11\n205#1:473,11\n246#1:484,11\n290#1:495,11\n*E\n"})
@smd(16)
@nrf({"ObsoleteSdkInt"})
public interface k63 {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        private a() {
        }

        @lb8
        @dza
        public final k63 create(@dza Context context) {
            t08.checkNotNullParameter(context, "context");
            return new m63(context);
        }
    }

    public static final class b extends ah8 implements gm6<Throwable, u1h> {
        public final /* synthetic */ CancellationSignal a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CancellationSignal cancellationSignal) {
            super(1);
            this.a = cancellationSignal;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Throwable th) {
            this.a.cancel();
        }
    }

    public static final class c implements l63<Void, oz1> {
        public final /* synthetic */ ko1<u1h> a;

        /* JADX WARN: Multi-variable type inference failed */
        public c(ko1<? super u1h> ko1Var) {
            this.a = ko1Var;
        }

        @Override // defpackage.l63
        public void onError(@dza oz1 oz1Var) {
            t08.checkNotNullParameter(oz1Var, "e");
            ko1<u1h> ko1Var = this.a;
            lpd.a aVar = lpd.b;
            ko1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(oz1Var)));
        }

        @Override // defpackage.l63
        public void onResult(@k1b Void r2) {
            ko1<u1h> ko1Var = this.a;
            lpd.a aVar = lpd.b;
            ko1Var.resumeWith(lpd.m3125constructorimpl(u1h.a));
        }
    }

    public static final class d extends ah8 implements gm6<Throwable, u1h> {
        public final /* synthetic */ CancellationSignal a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(CancellationSignal cancellationSignal) {
            super(1);
            this.a = cancellationSignal;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Throwable th) {
            this.a.cancel();
        }
    }

    public static final class e implements l63<k53, f53> {
        public final /* synthetic */ ko1<k53> a;

        /* JADX WARN: Multi-variable type inference failed */
        public e(ko1<? super k53> ko1Var) {
            this.a = ko1Var;
        }

        @Override // defpackage.l63
        public void onError(@dza f53 f53Var) {
            t08.checkNotNullParameter(f53Var, "e");
            ko1<k53> ko1Var = this.a;
            lpd.a aVar = lpd.b;
            ko1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(f53Var)));
        }

        @Override // defpackage.l63
        public void onResult(@dza k53 k53Var) {
            t08.checkNotNullParameter(k53Var, "result");
            ko1<k53> ko1Var = this.a;
            lpd.a aVar = lpd.b;
            ko1Var.resumeWith(lpd.m3125constructorimpl(k53Var));
        }
    }

    public static final class f extends ah8 implements gm6<Throwable, u1h> {
        public final /* synthetic */ CancellationSignal a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(CancellationSignal cancellationSignal) {
            super(1);
            this.a = cancellationSignal;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Throwable th) {
            this.a.cancel();
        }
    }

    public static final class g implements l63<sr6, or6> {
        public final /* synthetic */ ko1<sr6> a;

        /* JADX WARN: Multi-variable type inference failed */
        public g(ko1<? super sr6> ko1Var) {
            this.a = ko1Var;
        }

        @Override // defpackage.l63
        public void onError(@dza or6 or6Var) {
            t08.checkNotNullParameter(or6Var, "e");
            ko1<sr6> ko1Var = this.a;
            lpd.a aVar = lpd.b;
            ko1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(or6Var)));
        }

        @Override // defpackage.l63
        public void onResult(@dza sr6 sr6Var) {
            t08.checkNotNullParameter(sr6Var, "result");
            ko1<sr6> ko1Var = this.a;
            lpd.a aVar = lpd.b;
            ko1Var.resumeWith(lpd.m3125constructorimpl(sr6Var));
        }
    }

    public static final class h extends ah8 implements gm6<Throwable, u1h> {
        public final /* synthetic */ CancellationSignal a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(CancellationSignal cancellationSignal) {
            super(1);
            this.a = cancellationSignal;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Throwable th) {
            this.a.cancel();
        }
    }

    public static final class i implements l63<sr6, or6> {
        public final /* synthetic */ ko1<sr6> a;

        /* JADX WARN: Multi-variable type inference failed */
        public i(ko1<? super sr6> ko1Var) {
            this.a = ko1Var;
        }

        @Override // defpackage.l63
        public void onError(@dza or6 or6Var) {
            t08.checkNotNullParameter(or6Var, "e");
            ko1<sr6> ko1Var = this.a;
            lpd.a aVar = lpd.b;
            ko1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(or6Var)));
        }

        @Override // defpackage.l63
        public void onResult(@dza sr6 sr6Var) {
            t08.checkNotNullParameter(sr6Var, "result");
            ko1<sr6> ko1Var = this.a;
            lpd.a aVar = lpd.b;
            ko1Var.resumeWith(lpd.m3125constructorimpl(sr6Var));
        }
    }

    public static final class j extends ah8 implements gm6<Throwable, u1h> {
        public final /* synthetic */ CancellationSignal a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(CancellationSignal cancellationSignal) {
            super(1);
            this.a = cancellationSignal;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(Throwable th) {
            invoke2(th);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@k1b Throwable th) {
            this.a.cancel();
        }
    }

    public static final class k implements l63<qsc, or6> {
        public final /* synthetic */ ko1<qsc> a;

        /* JADX WARN: Multi-variable type inference failed */
        public k(ko1<? super qsc> ko1Var) {
            this.a = ko1Var;
        }

        @Override // defpackage.l63
        public void onError(@dza or6 or6Var) {
            t08.checkNotNullParameter(or6Var, "e");
            ko1<qsc> ko1Var = this.a;
            lpd.a aVar = lpd.b;
            ko1Var.resumeWith(lpd.m3125constructorimpl(opd.createFailure(or6Var)));
        }

        @Override // defpackage.l63
        public void onResult(@dza qsc qscVar) {
            t08.checkNotNullParameter(qscVar, "result");
            ko1<qsc> ko1Var = this.a;
            lpd.a aVar = lpd.b;
            ko1Var.resumeWith(lpd.m3125constructorimpl(qscVar));
        }
    }

    static /* synthetic */ Object clearCredentialState$suspendImpl(k63 k63Var, rz1 rz1Var, uy2<? super u1h> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        CancellationSignal cancellationSignal = new CancellationSignal();
        mo1Var.invokeOnCancellation(new b(cancellationSignal));
        k63Var.clearCredentialStateAsync(rz1Var, cancellationSignal, new j63(), new c(mo1Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
    }

    @lb8
    @dza
    static k63 create(@dza Context context) {
        return a.create(context);
    }

    static /* synthetic */ Object createCredential$suspendImpl(k63 k63Var, Context context, j53 j53Var, uy2<? super k53> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        CancellationSignal cancellationSignal = new CancellationSignal();
        mo1Var.invokeOnCancellation(new d(cancellationSignal));
        k63Var.createCredentialAsync(context, j53Var, cancellationSignal, new j63(), new e(mo1Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    static /* synthetic */ Object getCredential$suspendImpl(k63 k63Var, Context context, rr6 rr6Var, uy2<? super sr6> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        CancellationSignal cancellationSignal = new CancellationSignal();
        mo1Var.invokeOnCancellation(new f(cancellationSignal));
        k63Var.getCredentialAsync(context, rr6Var, cancellationSignal, new j63(), new g(mo1Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    @smd(34)
    static /* synthetic */ Object prepareGetCredential$suspendImpl(k63 k63Var, rr6 rr6Var, uy2<? super qsc> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        CancellationSignal cancellationSignal = new CancellationSignal();
        mo1Var.invokeOnCancellation(new j(cancellationSignal));
        k63Var.prepareGetCredentialAsync(rr6Var, cancellationSignal, new j63(), new k(mo1Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    @k1b
    default Object clearCredentialState(@dza rz1 rz1Var, @dza uy2<? super u1h> uy2Var) {
        return clearCredentialState$suspendImpl(this, rz1Var, uy2Var);
    }

    void clearCredentialStateAsync(@dza rz1 rz1Var, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<Void, oz1> l63Var);

    @k1b
    default Object createCredential(@dza Context context, @dza j53 j53Var, @dza uy2<? super k53> uy2Var) {
        return createCredential$suspendImpl(this, context, j53Var, uy2Var);
    }

    void createCredentialAsync(@dza Context context, @dza j53 j53Var, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<k53, f53> l63Var);

    @smd(34)
    @dza
    PendingIntent createSettingsPendingIntent();

    @k1b
    default Object getCredential(@dza Context context, @dza rr6 rr6Var, @dza uy2<? super sr6> uy2Var) {
        return getCredential$suspendImpl(this, context, rr6Var, uy2Var);
    }

    @smd(34)
    void getCredentialAsync(@dza Context context, @dza qsc.b bVar, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<sr6, or6> l63Var);

    void getCredentialAsync(@dza Context context, @dza rr6 rr6Var, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<sr6, or6> l63Var);

    @smd(34)
    @k1b
    default Object prepareGetCredential(@dza rr6 rr6Var, @dza uy2<? super qsc> uy2Var) {
        return prepareGetCredential$suspendImpl(this, rr6Var, uy2Var);
    }

    @smd(34)
    void prepareGetCredentialAsync(@dza rr6 rr6Var, @k1b CancellationSignal cancellationSignal, @dza Executor executor, @dza l63<qsc, or6> l63Var);

    @smd(34)
    @k1b
    default Object getCredential(@dza Context context, @dza qsc.b bVar, @dza uy2<? super sr6> uy2Var) {
        return getCredential$suspendImpl(this, context, bVar, uy2Var);
    }

    @smd(34)
    static /* synthetic */ Object getCredential$suspendImpl(k63 k63Var, Context context, qsc.b bVar, uy2<? super sr6> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        CancellationSignal cancellationSignal = new CancellationSignal();
        mo1Var.invokeOnCancellation(new h(cancellationSignal));
        k63Var.getCredentialAsync(context, bVar, cancellationSignal, new j63(), new i(mo1Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }
}
