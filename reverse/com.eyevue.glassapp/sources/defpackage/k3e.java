package defpackage;

import android.os.Bundle;
import androidx.lifecycle.j;
import androidx.lifecycle.n;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nSavedStateRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateRegistry.kt\nandroidx/savedstate/SavedStateRegistry\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,272:1\n1#2:273\n*E\n"})
@nrf({"RestrictedApi"})
public final class k3e {

    @dza
    public static final b g = new b(null);

    @dza
    @Deprecated
    public static final String h = "androidx.lifecycle.BundlableSavedStateRegistry.key";
    public boolean b;

    @k1b
    public Bundle c;
    public boolean d;

    @k1b
    public ncd.b e;

    @dza
    public final g2e<String, c> a = new g2e<>();
    public boolean f = true;

    public interface a {
        void onRecreated(@dza m3e m3eVar);
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        private b() {
        }
    }

    public interface c {
        @dza
        Bundle saveState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void performAttach$lambda$4(k3e k3eVar, js8 js8Var, j.a aVar) {
        t08.checkNotNullParameter(k3eVar, "this$0");
        t08.checkNotNullParameter(js8Var, "<anonymous parameter 0>");
        t08.checkNotNullParameter(aVar, "event");
        if (aVar == j.a.ON_START) {
            k3eVar.f = true;
        } else if (aVar == j.a.ON_STOP) {
            k3eVar.f = false;
        }
    }

    @be9
    @k1b
    public final Bundle consumeRestoredStateForKey(@dza String str) {
        t08.checkNotNullParameter(str, "key");
        if (!this.d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle != null ? bundle.getBundle(str) : null;
        Bundle bundle3 = this.c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.c;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.c = null;
        }
        return bundle2;
    }

    @k1b
    public final c getSavedStateProvider(@dza String str) {
        t08.checkNotNullParameter(str, "key");
        for (Map.Entry<String, c> entry : this.a) {
            t08.checkNotNullExpressionValue(entry, "components");
            String key = entry.getKey();
            c value = entry.getValue();
            if (t08.areEqual(key, str)) {
                return value;
            }
        }
        return null;
    }

    public final boolean isAllowingSavingState$savedstate_release() {
        return this.f;
    }

    @be9
    public final boolean isRestored() {
        return this.d;
    }

    @be9
    public final void performAttach$savedstate_release(@dza j jVar) {
        t08.checkNotNullParameter(jVar, "lifecycle");
        if (this.b) {
            throw new IllegalStateException("SavedStateRegistry was already attached.");
        }
        jVar.addObserver(new n() { // from class: j3e
            @Override // androidx.lifecycle.n
            public final void onStateChanged(js8 js8Var, j.a aVar) {
                k3e.performAttach$lambda$4(this.a, js8Var, aVar);
            }
        });
        this.b = true;
    }

    @be9
    public final void performRestore$savedstate_release(@k1b Bundle bundle) {
        if (!this.b) {
            throw new IllegalStateException("You must call performAttach() before calling performRestore(Bundle).");
        }
        if (this.d) {
            throw new IllegalStateException("SavedStateRegistry was already restored.");
        }
        this.c = bundle != null ? bundle.getBundle(h) : null;
        this.d = true;
    }

    @be9
    public final void performSave(@dza Bundle bundle) {
        t08.checkNotNullParameter(bundle, "outBundle");
        Bundle bundle2 = new Bundle();
        Bundle bundle3 = this.c;
        if (bundle3 != null) {
            bundle2.putAll(bundle3);
        }
        g2e<String, c>.d dVarIteratorWithAdditions = this.a.iteratorWithAdditions();
        t08.checkNotNullExpressionValue(dVarIteratorWithAdditions, "this.components.iteratorWithAdditions()");
        while (dVarIteratorWithAdditions.hasNext()) {
            Map.Entry next = dVarIteratorWithAdditions.next();
            bundle2.putBundle((String) next.getKey(), ((c) next.getValue()).saveState());
        }
        if (bundle2.isEmpty()) {
            return;
        }
        bundle.putBundle(h, bundle2);
    }

    @be9
    public final void registerSavedStateProvider(@dza String str, @dza c cVar) {
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(cVar, "provider");
        if (this.a.putIfAbsent(str, cVar) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    @be9
    public final void runOnNextRecreation(@dza Class<? extends a> cls) {
        t08.checkNotNullParameter(cls, "clazz");
        if (!this.f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        ncd.b bVar = this.e;
        if (bVar == null) {
            bVar = new ncd.b(this);
        }
        this.e = bVar;
        try {
            cls.getDeclaredConstructor(null);
            ncd.b bVar2 = this.e;
            if (bVar2 != null) {
                String name = cls.getName();
                t08.checkNotNullExpressionValue(name, "clazz.name");
                bVar2.add(name);
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + cls.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public final void setAllowingSavingState$savedstate_release(boolean z) {
        this.f = z;
    }

    @be9
    public final void unregisterSavedStateProvider(@dza String str) {
        t08.checkNotNullParameter(str, "key");
        this.a.remove(str);
    }
}
