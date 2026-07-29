package defpackage;

import android.adservices.common.AdData;
import android.adservices.customaudience.CustomAudience;
import android.adservices.customaudience.CustomAudienceManager;
import android.adservices.customaudience.JoinCustomAudienceRequest;
import android.adservices.customaudience.LeaveCustomAudienceRequest;
import android.adservices.customaudience.TrustedBiddingData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nCustomAudienceManagerImplCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomAudienceManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/customaudience/CustomAudienceManagerImplCommon\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,148:1\n314#2,11:149\n314#2,11:160\n*S KotlinDebug\n*F\n+ 1 CustomAudienceManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/customaudience/CustomAudienceManagerImplCommon\n*L\n44#1:149,11\n67#1:160,11\n*E\n"})
@umd.a({@umd(extension = 1000000, version = 4), @umd(extension = 31, version = 9)})
@fpd({fpd.a.LIBRARY})
@nrf({"NewApi", "ClassVerificationFailure"})
public class yb3 extends sa3 {

    @dza
    public final CustomAudienceManager b;

    @umd.a({@umd(extension = 1000000, version = 10), @umd(extension = 31, version = 10)})
    public static final class a {

        @dza
        public static final C0798a a = new C0798a(null);

        /* JADX INFO: renamed from: yb3$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nCustomAudienceManagerImplCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CustomAudienceManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/customaudience/CustomAudienceManagerImplCommon$Ext10Impl$Companion\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,148:1\n314#2,11:149\n*S KotlinDebug\n*F\n+ 1 CustomAudienceManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/customaudience/CustomAudienceManagerImplCommon$Ext10Impl$Companion\n*L\n137#1:149,11\n*E\n"})
        public static final class C0798a {
            public /* synthetic */ C0798a(oo3 oo3Var) {
                this();
            }

            @la4
            @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
            @k1b
            public final Object fetchAndJoinCustomAudience(@dza CustomAudienceManager customAudienceManager, @dza sf5 sf5Var, @dza uy2<? super u1h> uy2Var) {
                mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
                mo1Var.initCancellability();
                customAudienceManager.fetchAndJoinCustomAudience(sf5Var.convertToAdServices$ads_adservices_release(), new j63(), srb.asOutcomeReceiver(mo1Var));
                Object result = mo1Var.getResult();
                if (result == w08.getCOROUTINE_SUSPENDED()) {
                    zi3.probeCoroutineSuspended(uy2Var);
                }
                return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
            }

            private C0798a() {
            }
        }

        private a() {
        }
    }

    public yb3(@dza CustomAudienceManager customAudienceManager) {
        t08.checkNotNullParameter(customAudienceManager, "customAudienceManager");
        this.b = customAudienceManager;
    }

    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public static /* synthetic */ Object a(yb3 yb3Var, sf5 sf5Var, uy2<? super u1h> uy2Var) {
        ah ahVar = ah.a;
        if (ahVar.adServicesVersion() < 10 && ahVar.extServicesVersionS() < 10) {
            throw new UnsupportedOperationException("API is not available. Min version is API 31 ext 10");
        }
        Object objFetchAndJoinCustomAudience = a.a.fetchAndJoinCustomAudience(yb3Var.b, sf5Var, uy2Var);
        return objFetchAndJoinCustomAudience == w08.getCOROUTINE_SUSPENDED() ? objFetchAndJoinCustomAudience : u1h.a;
    }

    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public static /* synthetic */ Object c(yb3 yb3Var, e78 e78Var, uy2<? super u1h> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        yb3Var.b().joinCustomAudience(yb3Var.convertJoinRequest(e78Var), new j63(), srb.asOutcomeReceiver(mo1Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
    }

    private final List<AdData> convertAds(List<te> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<te> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().convertToAdServices$ads_adservices_release());
        }
        return arrayList;
    }

    private final CustomAudience convertCustomAudience(ra3 ra3Var) {
        CustomAudience.Builder trustedBiddingData = ob3.a().setActivationTime(ra3Var.getActivationTime()).setAds(convertAds(ra3Var.getAds())).setBiddingLogicUri(ra3Var.getBiddingLogicUri()).setBuyer(ra3Var.getBuyer().convertToAdServices$ads_adservices_release()).setDailyUpdateUri(ra3Var.getDailyUpdateUri()).setExpirationTime(ra3Var.getExpirationTime()).setName(ra3Var.getName()).setTrustedBiddingData(convertTrustedSignals(ra3Var.getTrustedBiddingSignals()));
        zg userBiddingSignals = ra3Var.getUserBiddingSignals();
        CustomAudience customAudienceBuild = trustedBiddingData.setUserBiddingSignals(userBiddingSignals != null ? userBiddingSignals.convertToAdServices$ads_adservices_release() : null).build();
        t08.checkNotNullExpressionValue(customAudienceBuild, "Builder()\n            .s…s())\n            .build()");
        return customAudienceBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JoinCustomAudienceRequest convertJoinRequest(e78 e78Var) {
        JoinCustomAudienceRequest joinCustomAudienceRequestBuild = nb3.a().setCustomAudience(convertCustomAudience(e78Var.getCustomAudience())).build();
        t08.checkNotNullExpressionValue(joinCustomAudienceRequestBuild, "Builder()\n            .s…ce))\n            .build()");
        return joinCustomAudienceRequestBuild;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LeaveCustomAudienceRequest convertLeaveRequest(sq8 sq8Var) {
        LeaveCustomAudienceRequest leaveCustomAudienceRequestBuild = lb3.a().setBuyer(sq8Var.getBuyer().convertToAdServices$ads_adservices_release()).setName(sq8Var.getName()).build();
        t08.checkNotNullExpressionValue(leaveCustomAudienceRequestBuild, "Builder()\n            .s…ame)\n            .build()");
        return leaveCustomAudienceRequestBuild;
    }

    private final TrustedBiddingData convertTrustedSignals(qsg qsgVar) {
        if (qsgVar == null) {
            return null;
        }
        return mb3.a().setTrustedBiddingKeys(qsgVar.getTrustedBiddingKeys()).setTrustedBiddingUri(qsgVar.getTrustedBiddingUri()).build();
    }

    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public static /* synthetic */ Object d(yb3 yb3Var, sq8 sq8Var, uy2<? super u1h> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        yb3Var.b().leaveCustomAudience(yb3Var.convertLeaveRequest(sq8Var), new j63(), srb.asOutcomeReceiver(mo1Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
    }

    @dza
    public final CustomAudienceManager b() {
        return this.b;
    }

    @Override // defpackage.sa3
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    @k1b
    public Object fetchAndJoinCustomAudience(@dza sf5 sf5Var, @dza uy2<? super u1h> uy2Var) {
        return a(this, sf5Var, uy2Var);
    }

    @Override // defpackage.sa3
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    @k1b
    public Object joinCustomAudience(@dza e78 e78Var, @dza uy2<? super u1h> uy2Var) {
        return c(this, e78Var, uy2Var);
    }

    @Override // defpackage.sa3
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    @k1b
    public Object leaveCustomAudience(@dza sq8 sq8Var, @dza uy2<? super u1h> uy2Var) {
        return d(this, sq8Var, uy2Var);
    }
}
