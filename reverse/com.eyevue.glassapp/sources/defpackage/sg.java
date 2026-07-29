package defpackage;

import android.adservices.adselection.AdSelectionConfig;
import android.adservices.adselection.AdSelectionManager;
import android.adservices.adselection.AdSelectionOutcome;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nAdSelectionManagerImplCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdSelectionManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/adselection/AdSelectionManagerImplCommon\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,230:1\n314#2,11:231\n314#2,11:242\n*S KotlinDebug\n*F\n+ 1 AdSelectionManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/adselection/AdSelectionManagerImplCommon\n*L\n50#1:231,11\n70#1:242,11\n*E\n"})
@umd.a({@umd(extension = 1000000, version = 4), @umd(extension = 31, version = 9)})
@fpd({fpd.a.LIBRARY})
@nrf({"NewApi", "ClassVerificationFailure"})
public class sg extends eg {

    @dza
    public final AdSelectionManager b;

    @umd.a({@umd(extension = 1000000, version = 10), @umd(extension = 31, version = 10)})
    public static final class a {

        @dza
        public static final C0644a a = new C0644a(null);

        /* JADX INFO: renamed from: sg$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nAdSelectionManagerImplCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdSelectionManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/adselection/AdSelectionManagerImplCommon$Ext10Impl$Companion\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,230:1\n314#2,11:231\n314#2,11:242\n314#2,11:253\n*S KotlinDebug\n*F\n+ 1 AdSelectionManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/adselection/AdSelectionManagerImplCommon$Ext10Impl$Companion\n*L\n146#1:231,11\n165#1:242,11\n182#1:253,11\n*E\n"})
        public static final class C0644a {

            /* JADX INFO: renamed from: sg$a$a$a, reason: collision with other inner class name */
            @si3(c = "androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$Ext10Impl$Companion", f = "AdSelectionManagerImplCommon.kt", i = {0, 0}, l = {231}, m = "getAdSelectionData", n = {"adSelectionManager", "getAdSelectionDataRequest"}, s = {"L$0", "L$1"})
            public static final class C0645a extends xy2 {
                public Object a;
                public Object b;
                public /* synthetic */ Object c;
                public int e;

                public C0645a(uy2<? super C0645a> uy2Var) {
                    super(uy2Var);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    this.c = obj;
                    this.e |= Integer.MIN_VALUE;
                    return C0644a.this.getAdSelectionData(null, null, this);
                }
            }

            /* JADX INFO: renamed from: sg$a$a$b */
            @si3(c = "androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$Ext10Impl$Companion", f = "AdSelectionManagerImplCommon.kt", i = {0, 0}, l = {231}, m = "persistAdSelectionResult", n = {"adSelectionManager", "persistAdSelectionResultRequest"}, s = {"L$0", "L$1"})
            public static final class b extends xy2 {
                public Object a;
                public Object b;
                public /* synthetic */ Object c;
                public int e;

                public b(uy2<? super b> uy2Var) {
                    super(uy2Var);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    this.c = obj;
                    this.e |= Integer.MIN_VALUE;
                    return C0644a.this.persistAdSelectionResult(null, null, this);
                }
            }

            /* JADX INFO: renamed from: sg$a$a$c */
            @si3(c = "androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon$Ext10Impl$Companion", f = "AdSelectionManagerImplCommon.kt", i = {0, 0}, l = {231}, m = "selectAds", n = {"adSelectionManager", "adSelectionFromOutcomesConfig"}, s = {"L$0", "L$1"})
            public static final class c extends xy2 {
                public Object a;
                public Object b;
                public /* synthetic */ Object c;
                public int e;

                public c(uy2<? super c> uy2Var) {
                    super(uy2Var);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    this.c = obj;
                    this.e |= Integer.MIN_VALUE;
                    return C0644a.this.selectAds(null, null, this);
                }
            }

            public /* synthetic */ C0644a(oo3 oo3Var) {
                this();
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @la4
            @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
            @k1b
            public final Object getAdSelectionData(@dza AdSelectionManager adSelectionManager, @dza gr6 gr6Var, @dza uy2<? super cr6> uy2Var) {
                C0645a c0645a;
                if (uy2Var instanceof C0645a) {
                    c0645a = (C0645a) uy2Var;
                    int i = c0645a.e;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0645a.e = i - Integer.MIN_VALUE;
                    } else {
                        c0645a = new C0645a(uy2Var);
                    }
                } else {
                    c0645a = new C0645a(uy2Var);
                }
                Object result = c0645a.c;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i2 = c0645a.e;
                if (i2 == 0) {
                    opd.throwOnFailure(result);
                    c0645a.a = adSelectionManager;
                    c0645a.b = gr6Var;
                    c0645a.e = 1;
                    mo1 mo1Var = new mo1(v08.intercepted(c0645a), 1);
                    mo1Var.initCancellability();
                    adSelectionManager.getAdSelectionData(gr6Var.convertToAdServices$ads_adservices_release(), new j63(), srb.asOutcomeReceiver(mo1Var));
                    result = mo1Var.getResult();
                    if (result == w08.getCOROUTINE_SUSPENDED()) {
                        zi3.probeCoroutineSuspended(c0645a);
                    }
                    if (result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ig.a(c0645a.a);
                    opd.throwOnFailure(result);
                }
                return new cr6(qg.a(result));
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @la4
            @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
            @k1b
            public final Object persistAdSelectionResult(@dza AdSelectionManager adSelectionManager, @dza d9c d9cVar, @dza uy2<? super xg> uy2Var) {
                b bVar;
                if (uy2Var instanceof b) {
                    bVar = (b) uy2Var;
                    int i = bVar.e;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        bVar.e = i - Integer.MIN_VALUE;
                    } else {
                        bVar = new b(uy2Var);
                    }
                } else {
                    bVar = new b(uy2Var);
                }
                Object result = bVar.c;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i2 = bVar.e;
                if (i2 == 0) {
                    opd.throwOnFailure(result);
                    bVar.a = adSelectionManager;
                    bVar.b = d9cVar;
                    bVar.e = 1;
                    mo1 mo1Var = new mo1(v08.intercepted(bVar), 1);
                    mo1Var.initCancellability();
                    adSelectionManager.persistAdSelectionResult(d9cVar.convertToAdServices$ads_adservices_release(), new j63(), srb.asOutcomeReceiver(mo1Var));
                    result = mo1Var.getResult();
                    if (result == w08.getCOROUTINE_SUSPENDED()) {
                        zi3.probeCoroutineSuspended(bVar);
                    }
                    if (result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ig.a(bVar.a);
                    opd.throwOnFailure(result);
                }
                return new xg(lg.a(result));
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @la4
            @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
            @k1b
            public final Object selectAds(@dza AdSelectionManager adSelectionManager, @dza dg dgVar, @dza uy2<? super xg> uy2Var) {
                c cVar;
                if (uy2Var instanceof c) {
                    cVar = (c) uy2Var;
                    int i = cVar.e;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        cVar.e = i - Integer.MIN_VALUE;
                    } else {
                        cVar = new c(uy2Var);
                    }
                } else {
                    cVar = new c(uy2Var);
                }
                Object result = cVar.c;
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i2 = cVar.e;
                if (i2 == 0) {
                    opd.throwOnFailure(result);
                    cVar.a = adSelectionManager;
                    cVar.b = dgVar;
                    cVar.e = 1;
                    mo1 mo1Var = new mo1(v08.intercepted(cVar), 1);
                    mo1Var.initCancellability();
                    adSelectionManager.selectAds(dgVar.convertToAdServices$ads_adservices_release(), new j63(), srb.asOutcomeReceiver(mo1Var));
                    result = mo1Var.getResult();
                    if (result == w08.getCOROUTINE_SUSPENDED()) {
                        zi3.probeCoroutineSuspended(cVar);
                    }
                    if (result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ig.a(cVar.a);
                    opd.throwOnFailure(result);
                }
                return new xg(lg.a(result));
            }

            private C0644a() {
            }
        }

        private a() {
        }
    }

    @umd.a({@umd(extension = 1000000, version = 8), @umd(extension = 31, version = 9)})
    public static final class b {

        @dza
        public static final a a = new a(null);

        @p9f({"SMAP\nAdSelectionManagerImplCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdSelectionManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/adselection/AdSelectionManagerImplCommon$Ext8Impl$Companion\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,230:1\n314#2,11:231\n314#2,11:242\n*S KotlinDebug\n*F\n+ 1 AdSelectionManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/adselection/AdSelectionManagerImplCommon$Ext8Impl$Companion\n*L\n204#1:231,11\n219#1:242,11\n*E\n"})
        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            @la4
            @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
            @k1b
            public final Object reportEvent(@dza AdSelectionManager adSelectionManager, @dza nkd nkdVar, @dza uy2<? super u1h> uy2Var) {
                mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
                mo1Var.initCancellability();
                adSelectionManager.reportEvent(nkdVar.convertToAdServices$ads_adservices_release(), new j63(), srb.asOutcomeReceiver(mo1Var));
                Object result = mo1Var.getResult();
                if (result == w08.getCOROUTINE_SUSPENDED()) {
                    zi3.probeCoroutineSuspended(uy2Var);
                }
                return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
            }

            @la4
            @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
            @k1b
            public final Object updateAdCounterHistogram(@dza AdSelectionManager adSelectionManager, @dza x4h x4hVar, @dza uy2<? super u1h> uy2Var) {
                mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
                mo1Var.initCancellability();
                adSelectionManager.updateAdCounterHistogram(x4hVar.convertToAdServices$ads_adservices_release(), new j63(), srb.asOutcomeReceiver(mo1Var));
                Object result = mo1Var.getResult();
                if (result == w08.getCOROUTINE_SUSPENDED()) {
                    zi3.probeCoroutineSuspended(uy2Var);
                }
                return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
            }

            private a() {
            }
        }

        private b() {
        }
    }

    @si3(c = "androidx.privacysandbox.ads.adservices.adselection.AdSelectionManagerImplCommon", f = "AdSelectionManagerImplCommon.kt", i = {}, l = {44}, m = "selectAds$suspendImpl", n = {}, s = {})
    public static final class c extends xy2 {
        public /* synthetic */ Object a;
        public int c;

        public c(uy2<? super c> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.c |= Integer.MIN_VALUE;
            return sg.f(sg.this, null, this);
        }
    }

    public sg(@dza AdSelectionManager adSelectionManager) {
        t08.checkNotNullParameter(adSelectionManager, "mAdSelectionManager");
        this.b = adSelectionManager;
    }

    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public static /* synthetic */ Object a(sg sgVar, gr6 gr6Var, uy2<? super cr6> uy2Var) {
        ah ahVar = ah.a;
        if (ahVar.adServicesVersion() >= 10 || ahVar.extServicesVersionS() >= 10) {
            return a.a.getAdSelectionData(sgVar.b, gr6Var, uy2Var);
        }
        throw new UnsupportedOperationException("API is not available. Min version is API 31 ext 10");
    }

    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public static /* synthetic */ Object c(sg sgVar, d9c d9cVar, uy2<? super xg> uy2Var) {
        ah ahVar = ah.a;
        if (ahVar.adServicesVersion() >= 10 || ahVar.extServicesVersionS() >= 10) {
            return a.a.persistAdSelectionResult(sgVar.b, d9cVar, uy2Var);
        }
        throw new UnsupportedOperationException("API is not available. Min version is API 31 ext 10");
    }

    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public static /* synthetic */ Object d(sg sgVar, nkd nkdVar, uy2<? super u1h> uy2Var) {
        ah ahVar = ah.a;
        if (ahVar.adServicesVersion() < 8 && ahVar.extServicesVersionS() < 9) {
            throw new UnsupportedOperationException("API is unsupported. Min version is API 33 ext 8 or API 31/32 ext 9");
        }
        Object objReportEvent = b.a.reportEvent(sgVar.b, nkdVar, uy2Var);
        return objReportEvent == w08.getCOROUTINE_SUSPENDED() ? objReportEvent : u1h.a;
    }

    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public static /* synthetic */ Object e(sg sgVar, wkd wkdVar, uy2<? super u1h> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        sgVar.b().reportImpression(wkdVar.convertToAdServices$ads_adservices_release(), new j63(), srb.asOutcomeReceiver(mo1Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public static /* synthetic */ Object f(sg sgVar, wf wfVar, uy2<? super xg> uy2Var) {
        c cVar;
        if (uy2Var instanceof c) {
            cVar = (c) uy2Var;
            int i = cVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cVar.c = i - Integer.MIN_VALUE;
            } else {
                cVar = sgVar.new c(uy2Var);
            }
        } else {
            cVar = sgVar.new c(uy2Var);
        }
        Object objSelectAdsInternal = cVar.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = cVar.c;
        if (i2 == 0) {
            opd.throwOnFailure(objSelectAdsInternal);
            AdSelectionConfig adSelectionConfigConvertToAdServices$ads_adservices_release = wfVar.convertToAdServices$ads_adservices_release();
            cVar.c = 1;
            objSelectAdsInternal = sgVar.selectAdsInternal(adSelectionConfigConvertToAdServices$ads_adservices_release, cVar);
            if (objSelectAdsInternal == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(objSelectAdsInternal);
        }
        return new xg(lg.a(objSelectAdsInternal));
    }

    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public static /* synthetic */ Object g(sg sgVar, dg dgVar, uy2<? super xg> uy2Var) {
        ah ahVar = ah.a;
        if (ahVar.adServicesVersion() >= 10 || ahVar.extServicesVersionS() >= 10) {
            return a.a.selectAds(sgVar.b, dgVar, uy2Var);
        }
        throw new UnsupportedOperationException("API is not available. Min version is API 31 ext 10");
    }

    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public static /* synthetic */ Object h(sg sgVar, x4h x4hVar, uy2<? super u1h> uy2Var) {
        ah ahVar = ah.a;
        if (ahVar.adServicesVersion() < 8 && ahVar.extServicesVersionS() < 9) {
            throw new UnsupportedOperationException("API is unsupported. Min version is API 33 ext 8 or API 31/32 ext 9");
        }
        Object objUpdateAdCounterHistogram = b.a.updateAdCounterHistogram(sgVar.b, x4hVar, uy2Var);
        return objUpdateAdCounterHistogram == w08.getCOROUTINE_SUSPENDED() ? objUpdateAdCounterHistogram : u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    public final Object selectAdsInternal(AdSelectionConfig adSelectionConfig, uy2<? super AdSelectionOutcome> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        b().selectAds(adSelectionConfig, new j63(), srb.asOutcomeReceiver(mo1Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    @dza
    public final AdSelectionManager b() {
        return this.b;
    }

    @Override // defpackage.eg
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    @k1b
    public Object getAdSelectionData(@dza gr6 gr6Var, @dza uy2<? super cr6> uy2Var) {
        return a(this, gr6Var, uy2Var);
    }

    @Override // defpackage.eg
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    @k1b
    public Object persistAdSelectionResult(@dza d9c d9cVar, @dza uy2<? super xg> uy2Var) {
        return c(this, d9cVar, uy2Var);
    }

    @Override // defpackage.eg
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    @k1b
    public Object reportEvent(@dza nkd nkdVar, @dza uy2<? super u1h> uy2Var) {
        return d(this, nkdVar, uy2Var);
    }

    @Override // defpackage.eg
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    @k1b
    public Object reportImpression(@dza wkd wkdVar, @dza uy2<? super u1h> uy2Var) {
        return e(this, wkdVar, uy2Var);
    }

    @Override // defpackage.eg
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    @k1b
    public Object selectAds(@dza wf wfVar, @dza uy2<? super xg> uy2Var) {
        return f(this, wfVar, uy2Var);
    }

    @Override // defpackage.eg
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    @k1b
    public Object updateAdCounterHistogram(@dza x4h x4hVar, @dza uy2<? super u1h> uy2Var) {
        return h(this, x4hVar, uy2Var);
    }

    @Override // defpackage.eg
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE")
    @k1b
    public Object selectAds(@dza dg dgVar, @dza uy2<? super xg> uy2Var) {
        return g(this, dgVar, uy2Var);
    }
}
