package androidx.lifecycle;

import defpackage.dza;
import defpackage.js8;
import defpackage.k3e;
import defpackage.p9f;
import defpackage.t08;
import java.io.Closeable;

/* JADX INFO: loaded from: classes3.dex */
@p9f({"SMAP\nSavedStateHandleController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SavedStateHandleController.kt\nandroidx/lifecycle/SavedStateHandleController\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,48:1\n1#2:49\n*E\n"})
public final class z implements n, Closeable {

    @dza
    public final String a;

    @dza
    public final x b;
    public boolean c;

    public z(@dza String str, @dza x xVar) {
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(xVar, "handle");
        this.a = str;
        this.b = xVar;
    }

    public final void attachToLifecycle(@dza k3e k3eVar, @dza j jVar) {
        t08.checkNotNullParameter(k3eVar, "registry");
        t08.checkNotNullParameter(jVar, "lifecycle");
        if (this.c) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.c = true;
        jVar.addObserver(this);
        k3eVar.registerSavedStateProvider(this.a, this.b.savedStateProvider());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @dza
    public final x getHandle() {
        return this.b;
    }

    public final boolean isAttached() {
        return this.c;
    }

    @Override // androidx.lifecycle.n
    public void onStateChanged(@dza js8 js8Var, @dza j.a aVar) {
        t08.checkNotNullParameter(js8Var, "source");
        t08.checkNotNullParameter(aVar, "event");
        if (aVar == j.a.ON_DESTROY) {
            this.c = false;
            js8Var.getLifecycle().removeObserver(this);
        }
    }
}
