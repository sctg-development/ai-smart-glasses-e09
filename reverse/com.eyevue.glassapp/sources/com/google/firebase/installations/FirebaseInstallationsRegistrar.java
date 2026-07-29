package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import defpackage.a51;
import defpackage.dk2;
import defpackage.f2d;
import defpackage.fm0;
import defpackage.iz3;
import defpackage.jl5;
import defpackage.n67;
import defpackage.o67;
import defpackage.oj2;
import defpackage.rm5;
import defpackage.rn5;
import defpackage.sn5;
import defpackage.vr8;
import defpackage.wj2;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ sn5 lambda$getComponents$0(wj2 wj2Var) {
        return new rn5((jl5) wj2Var.get(jl5.class), wj2Var.getProvider(o67.class), (ExecutorService) wj2Var.get(f2d.qualified(fm0.class, ExecutorService.class)), rm5.newSequentialExecutor((Executor) wj2Var.get(f2d.qualified(a51.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<oj2<?>> getComponents() {
        return Arrays.asList(oj2.builder(sn5.class).name(LIBRARY_NAME).add(iz3.required((Class<?>) jl5.class)).add(iz3.optionalProvider((Class<?>) o67.class)).add(iz3.required((f2d<?>) f2d.qualified(fm0.class, ExecutorService.class))).add(iz3.required((f2d<?>) f2d.qualified(a51.class, Executor.class))).factory(new dk2() { // from class: un5
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(wj2Var);
            }
        }).build(), n67.create(), vr8.create(LIBRARY_NAME, BuildConfig.VERSION_NAME));
    }
}
