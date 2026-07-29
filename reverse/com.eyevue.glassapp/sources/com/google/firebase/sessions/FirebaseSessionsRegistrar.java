package com.google.firebase.sessions;

import android.content.Context;
import android.util.Log;
import androidx.annotation.Keep;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import defpackage.a51;
import defpackage.bo5;
import defpackage.dk2;
import defpackage.dza;
import defpackage.f2d;
import defpackage.fm0;
import defpackage.g13;
import defpackage.iz3;
import defpackage.jl5;
import defpackage.mma;
import defpackage.nqg;
import defpackage.oj2;
import defpackage.oo3;
import defpackage.sn5;
import defpackage.t08;
import defpackage.t82;
import defpackage.vr8;
import defpackage.wj2;
import defpackage.y03;
import defpackage.zzc;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @dza
    private static final a Companion = new a(null);

    @dza
    @Deprecated
    public static final String LIBRARY_NAME = "fire-sessions";

    @dza
    private static final f2d<Context> appContext;

    @dza
    private static final f2d<g13> backgroundDispatcher;

    @dza
    private static final f2d<g13> blockingDispatcher;

    @dza
    private static final f2d<jl5> firebaseApp;

    @dza
    private static final f2d<sn5> firebaseInstallationsApi;

    @dza
    private static final f2d<b> firebaseSessionsComponent;

    @dza
    private static final f2d<nqg> transportFactory;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final f2d<Context> getAppContext() {
            return FirebaseSessionsRegistrar.appContext;
        }

        @dza
        public final f2d<g13> getBackgroundDispatcher() {
            return FirebaseSessionsRegistrar.backgroundDispatcher;
        }

        @dza
        public final f2d<g13> getBlockingDispatcher() {
            return FirebaseSessionsRegistrar.blockingDispatcher;
        }

        @dza
        public final f2d<jl5> getFirebaseApp() {
            return FirebaseSessionsRegistrar.firebaseApp;
        }

        @dza
        public final f2d<sn5> getFirebaseInstallationsApi() {
            return FirebaseSessionsRegistrar.firebaseInstallationsApi;
        }

        @dza
        public final f2d<b> getFirebaseSessionsComponent() {
            return FirebaseSessionsRegistrar.firebaseSessionsComponent;
        }

        @dza
        public final f2d<nqg> getTransportFactory() {
            return FirebaseSessionsRegistrar.transportFactory;
        }

        private a() {
        }
    }

    static {
        f2d<Context> f2dVarUnqualified = f2d.unqualified(Context.class);
        t08.checkNotNullExpressionValue(f2dVarUnqualified, "unqualified(...)");
        appContext = f2dVarUnqualified;
        f2d<jl5> f2dVarUnqualified2 = f2d.unqualified(jl5.class);
        t08.checkNotNullExpressionValue(f2dVarUnqualified2, "unqualified(...)");
        firebaseApp = f2dVarUnqualified2;
        f2d<sn5> f2dVarUnqualified3 = f2d.unqualified(sn5.class);
        t08.checkNotNullExpressionValue(f2dVarUnqualified3, "unqualified(...)");
        firebaseInstallationsApi = f2dVarUnqualified3;
        f2d<g13> f2dVarQualified = f2d.qualified(fm0.class, g13.class);
        t08.checkNotNullExpressionValue(f2dVarQualified, "qualified(...)");
        backgroundDispatcher = f2dVarQualified;
        f2d<g13> f2dVarQualified2 = f2d.qualified(a51.class, g13.class);
        t08.checkNotNullExpressionValue(f2dVarQualified2, "qualified(...)");
        blockingDispatcher = f2dVarQualified2;
        f2d<nqg> f2dVarUnqualified4 = f2d.unqualified(nqg.class);
        t08.checkNotNullExpressionValue(f2dVarUnqualified4, "unqualified(...)");
        transportFactory = f2dVarUnqualified4;
        f2d<b> f2dVarUnqualified5 = f2d.unqualified(b.class);
        t08.checkNotNullExpressionValue(f2dVarUnqualified5, "unqualified(...)");
        firebaseSessionsComponent = f2dVarUnqualified5;
        try {
            mma.a.getClass();
        } catch (NoClassDefFoundError unused) {
            Log.w(bo5.d, "Your app is experiencing a known issue in the Android Gradle plugin, see https://issuetracker.google.com/328687152\n\nIt affects Java-only apps using AGP version 8.3.2 and under. To avoid the issue, either:\n\n1. Upgrade Android Gradle plugin to 8.4.0+\n   Follow the guide at https://developer.android.com/build/agp-upgrade-assistant\n\n2. Or, add the Kotlin plugin to your app\n   Follow the guide at https://developer.android.com/kotlin/add-kotlin\n\n3. Or, do the technical workaround described in https://issuetracker.google.com/issues/328687152#comment3");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final bo5 getComponents$lambda$0(wj2 wj2Var) {
        return ((b) wj2Var.get(firebaseSessionsComponent)).getFirebaseSessions();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b getComponents$lambda$1(wj2 wj2Var) {
        b.a aVarBuilder = com.google.firebase.sessions.a.builder();
        Object obj = wj2Var.get(appContext);
        t08.checkNotNullExpressionValue(obj, "get(...)");
        b.a aVarAppContext = aVarBuilder.appContext((Context) obj);
        Object obj2 = wj2Var.get(backgroundDispatcher);
        t08.checkNotNullExpressionValue(obj2, "get(...)");
        b.a aVarBackgroundDispatcher = aVarAppContext.backgroundDispatcher((y03) obj2);
        Object obj3 = wj2Var.get(blockingDispatcher);
        t08.checkNotNullExpressionValue(obj3, "get(...)");
        b.a aVarBlockingDispatcher = aVarBackgroundDispatcher.blockingDispatcher((y03) obj3);
        Object obj4 = wj2Var.get(firebaseApp);
        t08.checkNotNullExpressionValue(obj4, "get(...)");
        b.a aVarFirebaseApp = aVarBlockingDispatcher.firebaseApp((jl5) obj4);
        Object obj5 = wj2Var.get(firebaseInstallationsApi);
        t08.checkNotNullExpressionValue(obj5, "get(...)");
        b.a aVarFirebaseInstallationsApi = aVarFirebaseApp.firebaseInstallationsApi((sn5) obj5);
        zzc<nqg> provider = wj2Var.getProvider(transportFactory);
        t08.checkNotNullExpressionValue(provider, "getProvider(...)");
        return aVarFirebaseInstallationsApi.transportFactoryProvider(provider).build();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @dza
    public List<oj2<? extends Object>> getComponents() {
        return t82.listOf((Object[]) new oj2[]{oj2.builder(bo5.class).name(LIBRARY_NAME).add(iz3.required(firebaseSessionsComponent)).factory(new dk2() { // from class: ho5
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return FirebaseSessionsRegistrar.getComponents$lambda$0(wj2Var);
            }
        }).eagerInDefaultApp().build(), oj2.builder(b.class).name("fire-sessions-component").add(iz3.required(appContext)).add(iz3.required(backgroundDispatcher)).add(iz3.required(blockingDispatcher)).add(iz3.required(firebaseApp)).add(iz3.required(firebaseInstallationsApi)).add(iz3.requiredProvider(transportFactory)).factory(new dk2() { // from class: io5
            @Override // defpackage.dk2
            public final Object create(wj2 wj2Var) {
                return FirebaseSessionsRegistrar.getComponents$lambda$1(wj2Var);
            }
        }).build(), vr8.create(LIBRARY_NAME, BuildConfig.VERSION_NAME)});
    }
}
