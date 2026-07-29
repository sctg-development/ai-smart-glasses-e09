package defpackage;

import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.TopicsManager;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nTopicsManagerImplCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TopicsManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/topics/TopicsManagerImplCommon\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,62:1\n314#2,11:63\n*S KotlinDebug\n*F\n+ 1 TopicsManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/topics/TopicsManagerImplCommon\n*L\n46#1:63,11\n*E\n"})
@umd.a({@umd(extension = 1000000, version = 4), @umd(extension = 31, version = 9)})
@fpd({fpd.a.LIBRARY})
@nrf({"NewApi"})
public class rfg extends ffg {

    @dza
    public final TopicsManager b;

    @si3(c = "androidx.privacysandbox.ads.adservices.topics.TopicsManagerImplCommon", f = "TopicsManagerImplCommon.kt", i = {}, l = {40}, m = "getTopics$suspendImpl", n = {}, s = {})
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
            return rfg.a(rfg.this, null, this);
        }
    }

    public rfg(@dza TopicsManager topicsManager) {
        t08.checkNotNullParameter(topicsManager, "mTopicsManager");
        this.b = topicsManager;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_TOPICS")
    public static /* synthetic */ Object a(rfg rfgVar, ys6 ys6Var, uy2<? super et6> uy2Var) {
        a aVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.d = i - Integer.MIN_VALUE;
            } else {
                aVar = rfgVar.new a(uy2Var);
            }
        } else {
            aVar = rfgVar.new a(uy2Var);
        }
        Object topicsAsyncInternal = aVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar.d;
        if (i2 == 0) {
            opd.throwOnFailure(topicsAsyncInternal);
            GetTopicsRequest getTopicsRequestConvertRequest$ads_adservices_release = rfgVar.convertRequest$ads_adservices_release(ys6Var);
            aVar.a = rfgVar;
            aVar.d = 1;
            topicsAsyncInternal = rfgVar.getTopicsAsyncInternal(getTopicsRequestConvertRequest$ads_adservices_release, aVar);
            if (topicsAsyncInternal == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            rfgVar = (rfg) aVar.a;
            opd.throwOnFailure(topicsAsyncInternal);
        }
        return rfgVar.convertResponse$ads_adservices_release(pfg.a(topicsAsyncInternal));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @zmd("android.permission.ACCESS_ADSERVICES_TOPICS")
    public final Object getTopicsAsyncInternal(GetTopicsRequest getTopicsRequest, uy2<? super GetTopicsResponse> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        this.b.getTopics(getTopicsRequest, new j63(), srb.asOutcomeReceiver(mo1Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    @dza
    public GetTopicsRequest convertRequest$ads_adservices_release(@dza ys6 ys6Var) {
        t08.checkNotNullParameter(ys6Var, "request");
        return dt6.a.convertRequestWithoutRecordObservation$ads_adservices_release(ys6Var);
    }

    @dza
    public et6 convertResponse$ads_adservices_release(@dza GetTopicsResponse getTopicsResponse) {
        t08.checkNotNullParameter(getTopicsResponse, "response");
        return pt6.a.convertResponse$ads_adservices_release(getTopicsResponse);
    }

    @Override // defpackage.ffg
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_TOPICS")
    @k1b
    public Object getTopics(@dza ys6 ys6Var, @dza uy2<? super et6> uy2Var) {
        return a(this, ys6Var, uy2Var);
    }
}
