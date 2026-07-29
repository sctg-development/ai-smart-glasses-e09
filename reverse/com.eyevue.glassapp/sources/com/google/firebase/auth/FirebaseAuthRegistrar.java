package com.google.firebase.auth;

import androidx.annotation.Keep;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.auth.FirebaseAuthRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import defpackage.a51;
import defpackage.dk2;
import defpackage.f2d;
import defpackage.fm0;
import defpackage.hx7;
import defpackage.iz3;
import defpackage.jl5;
import defpackage.kya;
import defpackage.n67;
import defpackage.nz7;
import defpackage.o67;
import defpackage.oj2;
import defpackage.r9i;
import defpackage.us8;
import defpackage.vr8;
import defpackage.wj2;
import defpackage.wzg;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes5.dex */
@Keep
@KeepForSdk
public class FirebaseAuthRegistrar implements ComponentRegistrar {
    public static /* synthetic */ FirebaseAuth lambda$getComponents$0(f2d f2dVar, f2d f2dVar2, f2d f2dVar3, f2d f2dVar4, f2d f2dVar5, wj2 wj2Var) {
        return new r9i((jl5) wj2Var.get(jl5.class), wj2Var.getProvider(nz7.class), wj2Var.getProvider(o67.class), (Executor) wj2Var.get(f2dVar), (Executor) wj2Var.get(f2dVar2), (Executor) wj2Var.get(f2dVar3), (ScheduledExecutorService) wj2Var.get(f2dVar4), (Executor) wj2Var.get(f2dVar5));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @kya
    @Keep
    public List<oj2<?>> getComponents() {
        final f2d f2dVarQualified = f2d.qualified(fm0.class, Executor.class);
        final f2d f2dVarQualified2 = f2d.qualified(a51.class, Executor.class);
        final f2d f2dVarQualified3 = f2d.qualified(us8.class, Executor.class);
        final f2d f2dVarQualified4 = f2d.qualified(us8.class, ScheduledExecutorService.class);
        final f2d f2dVarQualified5 = f2d.qualified(wzg.class, Executor.class);
        return Arrays.asList(oj2.builder(FirebaseAuth.class, hx7.class).add(iz3.required((Class<?>) jl5.class)).add(iz3.requiredProvider((Class<?>) o67.class)).add(iz3.required((f2d<?>) f2dVarQualified)).add(iz3.required((f2d<?>) f2dVarQualified2)).add(iz3.required((f2d<?>) f2dVarQualified3)).add(iz3.required((f2d<?>) f2dVarQualified4)).add(iz3.required((f2d<?>) f2dVarQualified5)).add(iz3.optionalProvider((Class<?>) nz7.class)).factory(new dk2() { // from class: v9i
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return FirebaseAuthRegistrar.lambda$getComponents$0(f2dVarQualified, f2dVarQualified2, f2dVarQualified3, f2dVarQualified4, f2dVarQualified5, wj2Var);
            }
        }).build(), n67.create(), vr8.create("fire-auth", "24.0.1"));
    }
}
