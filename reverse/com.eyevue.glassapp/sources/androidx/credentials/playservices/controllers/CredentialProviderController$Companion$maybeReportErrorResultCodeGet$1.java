package androidx.credentials.playservices.controllers;

import defpackage.ah8;
import defpackage.dm6;
import defpackage.gdd;
import defpackage.gm6;
import defpackage.or6;
import defpackage.u1h;

/* JADX INFO: loaded from: classes3.dex */
public final class CredentialProviderController$Companion$maybeReportErrorResultCodeGet$1 extends ah8 implements dm6<u1h> {
    final /* synthetic */ gdd.h<or6> $exception;
    final /* synthetic */ gm6<or6, u1h> $onError;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CredentialProviderController$Companion$maybeReportErrorResultCodeGet$1(gm6<? super or6, u1h> gm6Var, gdd.h<or6> hVar) {
        super(0);
        this.$onError = gm6Var;
        this.$exception = hVar;
    }

    @Override // defpackage.dm6
    public /* bridge */ /* synthetic */ u1h invoke() {
        invoke2();
        return u1h.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$onError.invoke(this.$exception.a);
    }
}
