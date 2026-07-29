package defpackage;

import android.adservices.adid.AdId;
import android.adservices.adid.AdIdManager;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nAdIdManagerImplCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdIdManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/adid/AdIdManagerImplCommon\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,53:1\n314#2,11:54\n*S KotlinDebug\n*F\n+ 1 AdIdManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/adid/AdIdManagerImplCommon\n*L\n45#1:54,11\n*E\n"})
@umd.a({@umd(extension = 1000000, version = 4), @umd(extension = 31, version = 9)})
@fpd({fpd.a.LIBRARY})
@nrf({"ClassVerificationFailure", "NewApi"})
public class kf extends ze {

    @dza
    public final AdIdManager b;

    @si3(c = "androidx.privacysandbox.ads.adservices.adid.AdIdManagerImplCommon", f = "AdIdManagerImplCommon.kt", i = {}, l = {40}, m = "getAdId$suspendImpl", n = {}, s = {})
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
            return kf.a(kf.this, this);
        }
    }

    public kf(@dza AdIdManager adIdManager) {
        t08.checkNotNullParameter(adIdManager, "mAdIdManager");
        this.b = adIdManager;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_AD_ID")
    public static /* synthetic */ Object a(kf kfVar, uy2<? super ye> uy2Var) {
        a aVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.d = i - Integer.MIN_VALUE;
            } else {
                aVar = kfVar.new a(uy2Var);
            }
        } else {
            aVar = kfVar.new a(uy2Var);
        }
        Object adIdAsyncInternal = aVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.d;
        if (i2 == 0) {
            opd.throwOnFailure(adIdAsyncInternal);
            aVar.a = kfVar;
            aVar.d = 1;
            adIdAsyncInternal = kfVar.getAdIdAsyncInternal(aVar);
            if (adIdAsyncInternal == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kfVar = (kf) aVar.a;
            opd.throwOnFailure(adIdAsyncInternal);
        }
        return kfVar.convertResponse(gf.a(adIdAsyncInternal));
    }

    private final ye convertResponse(AdId adId) {
        String adId2 = adId.getAdId();
        t08.checkNotNullExpressionValue(adId2, "response.adId");
        return new ye(adId2, adId.isLimitAdTrackingEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @zmd("android.permission.ACCESS_ADSERVICES_AD_ID")
    public final Object getAdIdAsyncInternal(uy2<? super AdId> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        this.b.getAdId(new j63(), srb.asOutcomeReceiver(mo1Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    @Override // defpackage.ze
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_AD_ID")
    @k1b
    public Object getAdId(@dza uy2<? super ye> uy2Var) {
        return a(this, uy2Var);
    }
}
