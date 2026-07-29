package defpackage;

import android.adservices.measurement.MeasurementManager;
import android.net.Uri;
import android.view.InputEvent;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nMeasurementManagerImplCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasurementManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/measurement/MeasurementManagerImplCommon\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,130:1\n314#2,11:131\n314#2,11:142\n314#2,11:153\n314#2,11:164\n314#2,11:175\n314#2,11:186\n*S KotlinDebug\n*F\n+ 1 MeasurementManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/measurement/MeasurementManagerImplCommon\n*L\n44#1:131,11\n56#1:142,11\n69#1:153,11\n81#1:164,11\n111#1:175,11\n123#1:186,11\n*E\n"})
@umd.a({@umd(extension = 1000000, version = 5), @umd(extension = 31, version = 9)})
@fpd({fpd.a.LIBRARY})
@nrf({"NewApi", "ClassVerificationFailure"})
public class ez9 extends ry9 {

    @dza
    public final MeasurementManager d;

    @p9f({"SMAP\nMeasurementManagerImplCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasurementManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/measurement/MeasurementManagerImplCommon$registerSource$4\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,130:1\n1855#2,2:131\n*S KotlinDebug\n*F\n+ 1 MeasurementManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/measurement/MeasurementManagerImplCommon$registerSource$4\n*L\n94#1:131,2\n*E\n"})
    @si3(c = "androidx.privacysandbox.ads.adservices.measurement.MeasurementManagerImplCommon$registerSource$4", f = "MeasurementManagerImplCommon.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ z9f c;
        public final /* synthetic */ ez9 d;

        /* JADX INFO: renamed from: ez9$a$a, reason: collision with other inner class name */
        @p9f({"SMAP\nMeasurementManagerImplCommon.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MeasurementManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/measurement/MeasurementManagerImplCommon$registerSource$4$1$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,130:1\n314#2,11:131\n*S KotlinDebug\n*F\n+ 1 MeasurementManagerImplCommon.kt\nandroidx/privacysandbox/ads/adservices/measurement/MeasurementManagerImplCommon$registerSource$4$1$1\n*L\n96#1:131,11\n*E\n"})
        @si3(c = "androidx.privacysandbox.ads.adservices.measurement.MeasurementManagerImplCommon$registerSource$4$1$1", f = "MeasurementManagerImplCommon.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {})
        public static final class C0350a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public Object a;
            public Object b;
            public Object c;
            public int d;
            public final /* synthetic */ ez9 e;
            public final /* synthetic */ Uri f;
            public final /* synthetic */ z9f m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0350a(ez9 ez9Var, Uri uri, z9f z9fVar, uy2<? super C0350a> uy2Var) {
                super(2, uy2Var);
                this.e = ez9Var;
                this.f = uri;
                this.m = z9fVar;
            }

            @Override // defpackage.wo0
            public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
                return new C0350a(this.e, this.f, this.m, uy2Var);
            }

            @Override // defpackage.wm6
            public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
                return ((C0350a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.d;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    ez9 ez9Var = this.e;
                    Uri uri = this.f;
                    z9f z9fVar = this.m;
                    this.a = ez9Var;
                    this.b = uri;
                    this.c = z9fVar;
                    this.d = 1;
                    mo1 mo1Var = new mo1(v08.intercepted(this), 1);
                    mo1Var.initCancellability();
                    ez9Var.b().registerSource(uri, z9fVar.getInputEvent(), new j63(), srb.asOutcomeReceiver(mo1Var));
                    Object result = mo1Var.getResult();
                    if (result == w08.getCOROUTINE_SUSPENDED()) {
                        zi3.probeCoroutineSuspended(this);
                    }
                    if (result == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                return u1h.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(z9f z9fVar, ez9 ez9Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.c = z9fVar;
            this.d = ez9Var;
        }

        @Override // defpackage.wo0
        public final uy2<u1h> create(Object obj, uy2<?> uy2Var) {
            a aVar = new a(this.c, this.d, uy2Var);
            aVar.b = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        public final Object invoke(r13 r13Var, uy2<? super u1h> uy2Var) {
            return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        public final Object invokeSuspend(Object obj) {
            w08.getCOROUTINE_SUSPENDED();
            if (this.a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
            r13 r13Var = (r13) this.b;
            List<Uri> registrationUris = this.c.getRegistrationUris();
            ez9 ez9Var = this.d;
            z9f z9fVar = this.c;
            Iterator<T> it = registrationUris.iterator();
            while (it.hasNext()) {
                of1.launch$default(r13Var, null, null, new C0350a(ez9Var, (Uri) it.next(), z9fVar, null), 3, null);
            }
            return u1h.a;
        }
    }

    public ez9(@dza MeasurementManager measurementManager) {
        t08.checkNotNullParameter(measurementManager, "mMeasurementManager");
        this.d = measurementManager;
    }

    @la4
    public static /* synthetic */ Object a(ez9 ez9Var, sy3 sy3Var, uy2<? super u1h> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        ez9Var.b().deleteRegistrations(sy3Var.convertToAdServices$ads_adservices_release(), new j63(), srb.asOutcomeReceiver(mo1Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
    }

    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    public static /* synthetic */ Object c(ez9 ez9Var, uy2<? super Integer> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        ez9Var.b().getMeasurementApiStatus(new j63(), srb.asOutcomeReceiver(mo1Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result;
    }

    @la4
    @s55.e
    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    public static /* synthetic */ Object d(ez9 ez9Var, z9f z9fVar, uy2<? super u1h> uy2Var) {
        Object objCoroutineScope = s13.coroutineScope(new a(z9fVar, ez9Var, null), uy2Var);
        return objCoroutineScope == w08.getCOROUTINE_SUSPENDED() ? objCoroutineScope : u1h.a;
    }

    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    public static /* synthetic */ Object e(ez9 ez9Var, Uri uri, InputEvent inputEvent, uy2<? super u1h> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        ez9Var.b().registerSource(uri, inputEvent, new j63(), srb.asOutcomeReceiver(mo1Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
    }

    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    public static /* synthetic */ Object f(ez9 ez9Var, Uri uri, uy2<? super u1h> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        ez9Var.b().registerTrigger(uri, new j63(), srb.asOutcomeReceiver(mo1Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
    }

    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    public static /* synthetic */ Object g(ez9 ez9Var, dqh dqhVar, uy2<? super u1h> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        ez9Var.b().registerWebSource(dqhVar.convertToAdServices$ads_adservices_release(), new j63(), srb.asOutcomeReceiver(mo1Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
    }

    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    public static /* synthetic */ Object h(ez9 ez9Var, mqh mqhVar, uy2<? super u1h> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        ez9Var.b().registerWebTrigger(mqhVar.convertToAdServices$ads_adservices_release(), new j63(), srb.asOutcomeReceiver(mo1Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
    }

    @dza
    public final MeasurementManager b() {
        return this.d;
    }

    @Override // defpackage.ry9
    @la4
    @k1b
    public Object deleteRegistrations(@dza sy3 sy3Var, @dza uy2<? super u1h> uy2Var) {
        return a(this, sy3Var, uy2Var);
    }

    @Override // defpackage.ry9
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    @k1b
    public Object getMeasurementApiStatus(@dza uy2<? super Integer> uy2Var) {
        return c(this, uy2Var);
    }

    @Override // defpackage.ry9
    @la4
    @s55.e
    @k1b
    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    public Object registerSource(@dza z9f z9fVar, @dza uy2<? super u1h> uy2Var) {
        return d(this, z9fVar, uy2Var);
    }

    @Override // defpackage.ry9
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    @k1b
    public Object registerTrigger(@dza Uri uri, @dza uy2<? super u1h> uy2Var) {
        return f(this, uri, uy2Var);
    }

    @Override // defpackage.ry9
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    @k1b
    public Object registerWebSource(@dza dqh dqhVar, @dza uy2<? super u1h> uy2Var) {
        return g(this, dqhVar, uy2Var);
    }

    @Override // defpackage.ry9
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    @k1b
    public Object registerWebTrigger(@dza mqh mqhVar, @dza uy2<? super u1h> uy2Var) {
        return h(this, mqhVar, uy2Var);
    }

    @Override // defpackage.ry9
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_ATTRIBUTION")
    @k1b
    public Object registerSource(@dza Uri uri, @k1b InputEvent inputEvent, @dza uy2<? super u1h> uy2Var) {
        return e(this, uri, inputEvent, uy2Var);
    }
}
