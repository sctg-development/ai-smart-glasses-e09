package com.google.firebase.concurrent;

import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import defpackage.a51;
import defpackage.dk2;
import defpackage.f2d;
import defpackage.fm0;
import defpackage.ik8;
import defpackage.nd3;
import defpackage.nrf;
import defpackage.oj2;
import defpackage.sx3;
import defpackage.tzg;
import defpackage.us8;
import defpackage.wj2;
import defpackage.wzg;
import defpackage.zzc;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes5.dex */
@nrf({"ThreadPoolCreation"})
public class ExecutorsRegistrar implements ComponentRegistrar {
    public static final ik8<ScheduledExecutorService> a = new ik8<>(new zzc() { // from class: s05
        @Override // defpackage.zzc
        public final Object get() {
            return ExecutorsRegistrar.lambda$static$0();
        }
    });
    public static final ik8<ScheduledExecutorService> b = new ik8<>(new zzc() { // from class: t05
        @Override // defpackage.zzc
        public final Object get() {
            return ExecutorsRegistrar.lambda$static$1();
        }
    });
    public static final ik8<ScheduledExecutorService> c = new ik8<>(new zzc() { // from class: u05
        @Override // defpackage.zzc
        public final Object get() {
            return ExecutorsRegistrar.lambda$static$2();
        }
    });
    public static final ik8<ScheduledExecutorService> d = new ik8<>(new zzc() { // from class: v05
        @Override // defpackage.zzc
        public final Object get() {
            return ExecutorsRegistrar.lambda$static$3();
        }
    });

    private static StrictMode.ThreadPolicy bgPolicy() {
        StrictMode.ThreadPolicy.Builder builderDetectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        builderDetectNetwork.detectResourceMismatches();
        builderDetectNetwork.detectUnbufferedIo();
        return builderDetectNetwork.penaltyLog().build();
    }

    private static ThreadFactory factory(String str, int i) {
        return new nd3(str, i, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService lambda$getComponents$4(wj2 wj2Var) {
        return a.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService lambda$getComponents$5(wj2 wj2Var) {
        return c.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService lambda$getComponents$6(wj2 wj2Var) {
        return b.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Executor lambda$getComponents$7(wj2 wj2Var) {
        return tzg.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService lambda$static$0() {
        return scheduled(Executors.newFixedThreadPool(4, factory("Firebase Background", 10, bgPolicy())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService lambda$static$1() {
        return scheduled(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), factory("Firebase Lite", 0, litePolicy())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService lambda$static$2() {
        return scheduled(Executors.newCachedThreadPool(factory("Firebase Blocking", 11)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ScheduledExecutorService lambda$static$3() {
        return Executors.newSingleThreadScheduledExecutor(factory("Firebase Scheduler", 0));
    }

    private static StrictMode.ThreadPolicy litePolicy() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    private static ScheduledExecutorService scheduled(ExecutorService executorService) {
        return new sx3(executorService, d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<oj2<?>> getComponents() {
        return Arrays.asList(oj2.builder(f2d.qualified(fm0.class, ScheduledExecutorService.class), f2d.qualified(fm0.class, ExecutorService.class), f2d.qualified(fm0.class, Executor.class)).factory(new dk2() { // from class: w05
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return ExecutorsRegistrar.lambda$getComponents$4(wj2Var);
            }
        }).build(), oj2.builder(f2d.qualified(a51.class, ScheduledExecutorService.class), f2d.qualified(a51.class, ExecutorService.class), f2d.qualified(a51.class, Executor.class)).factory(new dk2() { // from class: x05
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return ExecutorsRegistrar.lambda$getComponents$5(wj2Var);
            }
        }).build(), oj2.builder(f2d.qualified(us8.class, ScheduledExecutorService.class), f2d.qualified(us8.class, ExecutorService.class), f2d.qualified(us8.class, Executor.class)).factory(new dk2() { // from class: y05
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return ExecutorsRegistrar.lambda$getComponents$6(wj2Var);
            }
        }).build(), oj2.builder(f2d.qualified(wzg.class, Executor.class)).factory(new dk2() { // from class: z05
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return ExecutorsRegistrar.lambda$getComponents$7(wj2Var);
            }
        }).build());
    }

    private static ThreadFactory factory(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        return new nd3(str, i, threadPolicy);
    }
}
