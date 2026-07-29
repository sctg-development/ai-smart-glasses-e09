package com.google.firebase.crashlytics;

import com.google.firebase.components.ComponentRegistrar;
import defpackage.a51;
import defpackage.a53;
import defpackage.bne;
import defpackage.dk2;
import defpackage.f2d;
import defpackage.fm0;
import defpackage.go5;
import defpackage.iz3;
import defpackage.jl5;
import defpackage.l33;
import defpackage.oj2;
import defpackage.qn;
import defpackage.sn5;
import defpackage.us8;
import defpackage.vr8;
import defpackage.w59;
import defpackage.wj2;
import defpackage.zn5;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
public class CrashlyticsRegistrar implements ComponentRegistrar {
    public static final String d = "fire-cls";
    public final f2d<ExecutorService> a = f2d.qualified(fm0.class, ExecutorService.class);
    public final f2d<ExecutorService> b = f2d.qualified(a51.class, ExecutorService.class);
    public final f2d<ExecutorService> c = f2d.qualified(us8.class, ExecutorService.class);

    static {
        go5.addDependency(bne.a.CRASHLYTICS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FirebaseCrashlytics buildCrashlytics(wj2 wj2Var) {
        a53.setEnforcement(false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        FirebaseCrashlytics firebaseCrashlyticsB = FirebaseCrashlytics.b((jl5) wj2Var.get(jl5.class), (sn5) wj2Var.get(sn5.class), wj2Var.getDeferred(l33.class), wj2Var.getDeferred(qn.class), wj2Var.getDeferred(zn5.class), (ExecutorService) wj2Var.get(this.a), (ExecutorService) wj2Var.get(this.b), (ExecutorService) wj2Var.get(this.c));
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 16) {
            w59.getLogger().d("Initializing Crashlytics blocked main for " + jCurrentTimeMillis2 + " ms");
        }
        return firebaseCrashlyticsB;
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<oj2<?>> getComponents() {
        return Arrays.asList(oj2.builder(FirebaseCrashlytics.class).name(d).add(iz3.required((Class<?>) jl5.class)).add(iz3.required((Class<?>) sn5.class)).add(iz3.required(this.a)).add(iz3.required(this.b)).add(iz3.required(this.c)).add(iz3.deferred((Class<?>) l33.class)).add(iz3.deferred((Class<?>) qn.class)).add(iz3.deferred((Class<?>) zn5.class)).factory(new dk2() { // from class: r33
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return this.a.buildCrashlytics(wj2Var);
            }
        }).eagerInDefaultApp().build(), vr8.create(d, "20.0.3"));
    }
}
