package defpackage;

import android.os.Bundle;
import androidx.lifecycle.j;

/* JADX INFO: loaded from: classes3.dex */
public final class l3e {

    @dza
    public static final a d = new a(null);

    @dza
    public final m3e a;

    @dza
    public final k3e b;
    public boolean c;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final l3e create(@dza m3e m3eVar) {
            t08.checkNotNullParameter(m3eVar, "owner");
            return new l3e(m3eVar, null);
        }

        private a() {
        }
    }

    public /* synthetic */ l3e(m3e m3eVar, oo3 oo3Var) {
        this(m3eVar);
    }

    @lb8
    @dza
    public static final l3e create(@dza m3e m3eVar) {
        return d.create(m3eVar);
    }

    @dza
    public final k3e getSavedStateRegistry() {
        return this.b;
    }

    @be9
    public final void performAttach() {
        j lifecycle = this.a.getLifecycle();
        if (lifecycle.getCurrentState() != j.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.addObserver(new ncd(this.a));
        this.b.performAttach$savedstate_release(lifecycle);
        this.c = true;
    }

    @be9
    public final void performRestore(@k1b Bundle bundle) {
        if (!this.c) {
            performAttach();
        }
        j lifecycle = this.a.getLifecycle();
        if (!lifecycle.getCurrentState().isAtLeast(j.b.STARTED)) {
            this.b.performRestore$savedstate_release(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.getCurrentState()).toString());
    }

    @be9
    public final void performSave(@dza Bundle bundle) {
        t08.checkNotNullParameter(bundle, "outBundle");
        this.b.performSave(bundle);
    }

    private l3e(m3e m3eVar) {
        this.a = m3eVar;
        this.b = new k3e();
    }
}
