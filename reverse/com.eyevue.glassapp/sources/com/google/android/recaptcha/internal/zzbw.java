package com.google.android.recaptcha.internal;

import defpackage.b94;
import defpackage.bw3;
import defpackage.ff2;
import defpackage.gce;
import defpackage.gm6;
import defpackage.ice;
import defpackage.q55;
import defpackage.qz3;
import defpackage.s68;
import defpackage.sw1;
import defpackage.sx7;
import defpackage.uw1;
import defpackage.uy2;
import defpackage.uz3;
import defpackage.wm6;
import defpackage.y03;
import defpackage.yfe;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes4.dex */
public final class zzbw implements bw3 {
    private final /* synthetic */ ff2 zza;

    public zzbw(ff2 ff2Var) {
        this.zza = ff2Var;
    }

    @Override // defpackage.s68
    @sx7
    public final sw1 attachChild(uw1 uw1Var) {
        return this.zza.attachChild(uw1Var);
    }

    @Override // defpackage.bw3
    public final Object await(uy2 uy2Var) {
        return this.zza.await(uy2Var);
    }

    @Override // defpackage.s68
    @qz3(level = uz3.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public final /* synthetic */ void cancel() {
        this.zza.cancel();
    }

    @Override // y03.b, defpackage.y03
    public final Object fold(Object obj, wm6 wm6Var) {
        return this.zza.fold(obj, wm6Var);
    }

    @Override // y03.b, defpackage.y03
    public final y03.b get(y03.c cVar) {
        return this.zza.get(cVar);
    }

    @Override // defpackage.s68
    @sx7
    public final CancellationException getCancellationException() {
        return this.zza.getCancellationException();
    }

    @Override // defpackage.s68
    public final yfe getChildren() {
        return this.zza.getChildren();
    }

    @Override // defpackage.bw3
    @q55
    public final Object getCompleted() {
        return this.zza.getCompleted();
    }

    @Override // defpackage.bw3
    @q55
    public final Throwable getCompletionExceptionOrNull() {
        return this.zza.getCompletionExceptionOrNull();
    }

    @Override // y03.b
    public final y03.c getKey() {
        return this.zza.getKey();
    }

    @Override // defpackage.bw3
    public final ice getOnAwait() {
        return this.zza.getOnAwait();
    }

    @Override // defpackage.s68
    public final gce getOnJoin() {
        return this.zza.getOnJoin();
    }

    @Override // defpackage.s68
    public final s68 getParent() {
        return this.zza.getParent();
    }

    @Override // defpackage.s68
    public final b94 invokeOnCompletion(gm6 gm6Var) {
        return this.zza.invokeOnCompletion(gm6Var);
    }

    @Override // defpackage.s68
    public final boolean isActive() {
        return this.zza.isActive();
    }

    @Override // defpackage.s68
    public final boolean isCancelled() {
        return this.zza.isCancelled();
    }

    @Override // defpackage.s68
    public final boolean isCompleted() {
        return this.zza.isCompleted();
    }

    @Override // defpackage.s68
    public final Object join(uy2 uy2Var) {
        return this.zza.join(uy2Var);
    }

    @Override // y03.b, defpackage.y03
    public final y03 minusKey(y03.c cVar) {
        return this.zza.minusKey(cVar);
    }

    @Override // defpackage.y03
    public final y03 plus(y03 y03Var) {
        return this.zza.plus(y03Var);
    }

    @Override // defpackage.s68
    public final boolean start() {
        return this.zza.start();
    }

    @Override // defpackage.s68
    public final void cancel(CancellationException cancellationException) {
        this.zza.cancel(cancellationException);
    }

    @Override // defpackage.s68
    @sx7
    public final b94 invokeOnCompletion(boolean z, boolean z2, gm6 gm6Var) {
        return this.zza.invokeOnCompletion(z, z2, gm6Var);
    }

    @Override // defpackage.s68
    @qz3(level = uz3.ERROR, message = "Operator '+' on two Job objects is meaningless. Job is a coroutine context element and `+` is a set-sum operator for coroutine contexts. The job to the right of `+` just replaces the job the left of `+`.")
    public final s68 plus(s68 s68Var) {
        return this.zza.plus(s68Var);
    }

    @Override // defpackage.s68
    @qz3(level = uz3.HIDDEN, message = "Since 1.2.0, binary compatibility with versions <= 1.1.x")
    public final /* synthetic */ boolean cancel(Throwable th) {
        return this.zza.cancel(th);
    }
}
