package androidx.lifecycle;

import android.os.Bundle;
import defpackage.dza;
import defpackage.jhh;
import defpackage.js8;
import defpackage.k1b;
import defpackage.k3e;
import defpackage.lb8;
import defpackage.m3e;
import defpackage.t08;
import defpackage.thh;
import defpackage.uhh;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class i {

    @dza
    public static final i a = new i();

    @dza
    public static final String b = "androidx.lifecycle.savedstate.vm.tag";

    public static final class a implements k3e.a {
        @Override // k3e.a
        public void onRecreated(@dza m3e m3eVar) {
            t08.checkNotNullParameter(m3eVar, "owner");
            if (!(m3eVar instanceof uhh)) {
                throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
            }
            thh viewModelStore = ((uhh) m3eVar).getViewModelStore();
            k3e savedStateRegistry = m3eVar.getSavedStateRegistry();
            Iterator<String> it = viewModelStore.keys().iterator();
            while (it.hasNext()) {
                jhh jhhVar = viewModelStore.get(it.next());
                t08.checkNotNull(jhhVar);
                i.attachHandleIfNeeded(jhhVar, savedStateRegistry, m3eVar.getLifecycle());
            }
            if (viewModelStore.keys().isEmpty()) {
                return;
            }
            savedStateRegistry.runOnNextRecreation(a.class);
        }
    }

    public static final class b implements n {
        public final /* synthetic */ j a;
        public final /* synthetic */ k3e b;

        public b(j jVar, k3e k3eVar) {
            this.a = jVar;
            this.b = k3eVar;
        }

        @Override // androidx.lifecycle.n
        public void onStateChanged(@dza js8 js8Var, @dza j.a aVar) {
            t08.checkNotNullParameter(js8Var, "source");
            t08.checkNotNullParameter(aVar, "event");
            if (aVar == j.a.ON_START) {
                this.a.removeObserver(this);
                this.b.runOnNextRecreation(a.class);
            }
        }
    }

    private i() {
    }

    @lb8
    public static final void attachHandleIfNeeded(@dza jhh jhhVar, @dza k3e k3eVar, @dza j jVar) {
        t08.checkNotNullParameter(jhhVar, "viewModel");
        t08.checkNotNullParameter(k3eVar, "registry");
        t08.checkNotNullParameter(jVar, "lifecycle");
        z zVar = (z) jhhVar.getCloseable(b);
        if (zVar == null || zVar.isAttached()) {
            return;
        }
        zVar.attachToLifecycle(k3eVar, jVar);
        a.tryToAddRecreator(k3eVar, jVar);
    }

    @lb8
    @dza
    public static final z create(@dza k3e k3eVar, @dza j jVar, @k1b String str, @k1b Bundle bundle) {
        t08.checkNotNullParameter(k3eVar, "registry");
        t08.checkNotNullParameter(jVar, "lifecycle");
        t08.checkNotNull(str);
        z zVar = new z(str, x.f.createHandle(k3eVar.consumeRestoredStateForKey(str), bundle));
        zVar.attachToLifecycle(k3eVar, jVar);
        a.tryToAddRecreator(k3eVar, jVar);
        return zVar;
    }

    private final void tryToAddRecreator(k3e k3eVar, j jVar) {
        j.b currentState = jVar.getCurrentState();
        if (currentState == j.b.INITIALIZED || currentState.isAtLeast(j.b.STARTED)) {
            k3eVar.runOnNextRecreation(a.class);
        } else {
            jVar.addObserver(new b(jVar, k3eVar));
        }
    }
}
