package defpackage;

import android.adservices.appsetid.AppSetId;
import android.adservices.appsetid.AppSetIdManager;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nAppSetIdManagerImplCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppSetIdManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/appsetid/AppSetIdManagerImplCommon\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,53:1\n314#2,11:54\n*S KotlinDebug\n*F\n+ 1 AppSetIdManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/appsetid/AppSetIdManagerImplCommon\n*L\n42#1:54,11\n*E\n"})
@umd.a({@umd(extension = 1000000, version = 4), @umd(extension = 31, version = 9)})
@fpd({fpd.a.LIBRARY})
@nrf({"ClassVerificationFailure", "NewApi"})
public class v30 extends k30 {

    @dza
    public final AppSetIdManager b;

    @si3(c = "androidx.privacysandbox.ads.adservices.appsetid.AppSetIdManagerImplCommon", f = "AppSetIdManagerImplCommon.kt", i = {}, l = {38}, m = "getAppSetId$suspendImpl", n = {}, s = {})
    public static final class a extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return v30.a(v30.this, this);
        }
    }

    public v30(@dza AppSetIdManager appSetIdManager) {
        t08.checkNotNullParameter(appSetIdManager, "mAppSetIdManager");
        this.b = appSetIdManager;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @la4
    public static /* synthetic */ Object a(v30 v30Var, uy2<? super j30> uy2Var) {
        a aVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.d = i - Integer.MIN_VALUE;
            } else {
                aVar = v30Var.new a(uy2Var);
            }
        } else {
            aVar = v30Var.new a(uy2Var);
        }
        Object appSetIdAsyncInternal = aVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.d;
        if (i2 == 0) {
            opd.throwOnFailure(appSetIdAsyncInternal);
            aVar.a = v30Var;
            aVar.d = 1;
            appSetIdAsyncInternal = v30Var.getAppSetIdAsyncInternal(aVar);
            if (appSetIdAsyncInternal == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            v30Var = (v30) aVar.a;
            opd.throwOnFailure(appSetIdAsyncInternal);
        }
        return v30Var.convertResponse(s30.a(appSetIdAsyncInternal));
    }

    private final j30 convertResponse(AppSetId appSetId) {
        if (appSetId.getScope() == 1) {
            String id = appSetId.getId();
            t08.checkNotNullExpressionValue(id, "response.id");
            return new j30(id, 1);
        }
        String id2 = appSetId.getId();
        t08.checkNotNullExpressionValue(id2, "response.id");
        return new j30(id2, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getAppSetIdAsyncInternal(uy2<? super AppSetId> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        this.b.getAppSetId(new j63(), srb.asOutcomeReceiver(mo1Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    @Override // defpackage.k30
    @la4
    @k1b
    public Object getAppSetId(@dza uy2<? super j30> uy2Var) {
        return a(this, uy2Var);
    }
}
