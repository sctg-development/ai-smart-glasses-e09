package defpackage;

import android.adservices.signals.ProtectedSignalsManager;
import android.adservices.signals.UpdateSignalsRequest;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nProtectedSignalsManagerImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProtectedSignalsManagerImpl.kt\nandroidx/privacysandbox/ads/adservices/signals/ProtectedSignalsManagerImpl\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,55:1\n314#2,11:56\n*S KotlinDebug\n*F\n+ 1 ProtectedSignalsManagerImpl.kt\nandroidx/privacysandbox/ads/adservices/signals/ProtectedSignalsManagerImpl\n*L\n40#1:56,11\n*E\n"})
@fpd({fpd.a.LIBRARY})
@umd(extension = 1000000, version = 12)
@nrf({"NewApi", "ClassVerificationFailure"})
@s55.c
public class vyc extends pyc {

    @dza
    public final ProtectedSignalsManager c;

    public vyc(@dza ProtectedSignalsManager protectedSignalsManager) {
        t08.checkNotNullParameter(protectedSignalsManager, "protectedSignalsManager");
        this.c = protectedSignalsManager;
    }

    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_PROTECTED_SIGNALS")
    public static /* synthetic */ Object a(vyc vycVar, b5h b5hVar, uy2<? super u1h> uy2Var) {
        mo1 mo1Var = new mo1(v08.intercepted(uy2Var), 1);
        mo1Var.initCancellability();
        vycVar.c.updateSignals(vycVar.convertUpdateRequest(b5hVar), new j63(), srb.asOutcomeReceiver(mo1Var));
        Object result = mo1Var.getResult();
        if (result == w08.getCOROUTINE_SUSPENDED()) {
            zi3.probeCoroutineSuspended(uy2Var);
        }
        return result == w08.getCOROUTINE_SUSPENDED() ? result : u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UpdateSignalsRequest convertUpdateRequest(b5h b5hVar) {
        uyc.a();
        UpdateSignalsRequest updateSignalsRequestBuild = tyc.a(b5hVar.getUpdateUri()).build();
        t08.checkNotNullExpressionValue(updateSignalsRequestBuild, "Builder(request.updateUri).build()");
        return updateSignalsRequestBuild;
    }

    @Override // defpackage.pyc
    @la4
    @zmd("android.permission.ACCESS_ADSERVICES_PROTECTED_SIGNALS")
    @k1b
    public Object updateSignals(@dza b5h b5hVar, @dza uy2<? super u1h> uy2Var) {
        return a(this, b5hVar, uy2Var);
    }
}
