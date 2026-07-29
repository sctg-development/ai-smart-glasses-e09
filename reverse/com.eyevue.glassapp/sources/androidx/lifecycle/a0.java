package androidx.lifecycle;

import android.os.Bundle;
import defpackage.be9;
import defpackage.cb8;
import defpackage.dza;
import defpackage.e63;
import defpackage.fb8;
import defpackage.h3e;
import defpackage.i3e;
import defpackage.jhh;
import defpackage.k3e;
import defpackage.m3e;
import defpackage.p9f;
import defpackage.t08;
import defpackage.uhh;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nSavedStateHandleSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleSupport.kt\nandroidx/lifecycle/SavedStateHandleSupport\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,226:1\n1#2:227\n*E\n"})
@fb8(name = "SavedStateHandleSupport")
public final class a0 {

    @dza
    public static final String a = "androidx.lifecycle.internal.SavedStateHandlesVM";

    @dza
    public static final String b = "androidx.lifecycle.internal.SavedStateHandlesProvider";

    @dza
    @cb8
    public static final e63.b<m3e> c = new b();

    @dza
    @cb8
    public static final e63.b<uhh> d = new c();

    @dza
    @cb8
    public static final e63.b<Bundle> e = new a();

    public static final class a implements e63.b<Bundle> {
    }

    public static final class b implements e63.b<m3e> {
    }

    public static final class c implements e63.b<uhh> {
    }

    public static final class d implements f0.c {
        @Override // androidx.lifecycle.f0.c
        @dza
        public <T extends jhh> T create(@dza Class<T> cls, @dza e63 e63Var) {
            t08.checkNotNullParameter(cls, "modelClass");
            t08.checkNotNullParameter(e63Var, "extras");
            return new i3e();
        }
    }

    private static final x createSavedStateHandle(m3e m3eVar, uhh uhhVar, String str, Bundle bundle) {
        h3e savedStateHandlesProvider = getSavedStateHandlesProvider(m3eVar);
        i3e savedStateHandlesVM = getSavedStateHandlesVM(uhhVar);
        x xVar = savedStateHandlesVM.getHandles().get(str);
        if (xVar != null) {
            return xVar;
        }
        x xVarCreateHandle = x.f.createHandle(savedStateHandlesProvider.consumeRestoredStateForKey(str), bundle);
        savedStateHandlesVM.getHandles().put(str, xVarCreateHandle);
        return xVarCreateHandle;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @be9
    public static final <T extends m3e & uhh> void enableSavedStateHandles(@dza T t) {
        t08.checkNotNullParameter(t, "<this>");
        j.b currentState = t.getLifecycle().getCurrentState();
        if (currentState != j.b.INITIALIZED && currentState != j.b.CREATED) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (t.getSavedStateRegistry().getSavedStateProvider(b) == null) {
            h3e h3eVar = new h3e(t.getSavedStateRegistry(), t);
            t.getSavedStateRegistry().registerSavedStateProvider(b, h3eVar);
            t.getLifecycle().addObserver(new y(h3eVar));
        }
    }

    @dza
    public static final h3e getSavedStateHandlesProvider(@dza m3e m3eVar) {
        t08.checkNotNullParameter(m3eVar, "<this>");
        k3e.c savedStateProvider = m3eVar.getSavedStateRegistry().getSavedStateProvider(b);
        h3e h3eVar = savedStateProvider instanceof h3e ? (h3e) savedStateProvider : null;
        if (h3eVar != null) {
            return h3eVar;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    @dza
    public static final i3e getSavedStateHandlesVM(@dza uhh uhhVar) {
        t08.checkNotNullParameter(uhhVar, "<this>");
        return (i3e) new f0(uhhVar, new d()).get(a, i3e.class);
    }

    @be9
    @dza
    public static final x createSavedStateHandle(@dza e63 e63Var) {
        t08.checkNotNullParameter(e63Var, "<this>");
        m3e m3eVar = (m3e) e63Var.get(c);
        if (m3eVar != null) {
            uhh uhhVar = (uhh) e63Var.get(d);
            if (uhhVar != null) {
                Bundle bundle = (Bundle) e63Var.get(e);
                String str = (String) e63Var.get(f0.d.d);
                if (str != null) {
                    return createSavedStateHandle(m3eVar, uhhVar, str, bundle);
                }
                throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            }
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
    }
}
