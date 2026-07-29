package androidx.lifecycle;

import android.os.Bundle;
import defpackage.dza;
import defpackage.e63;
import defpackage.fpd;
import defpackage.jhh;
import defpackage.k1b;
import defpackage.k3e;
import defpackage.m3e;
import defpackage.t08;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a extends f0.e implements f0.c {

    @k1b
    public k3e b;

    @k1b
    public j c;

    @k1b
    public Bundle d;

    public a() {
    }

    @dza
    public abstract <T extends jhh> T a(@dza String str, @dza Class<T> cls, @dza x xVar);

    @Override // androidx.lifecycle.f0.c
    @dza
    public <T extends jhh> T create(@dza Class<T> cls, @dza e63 e63Var) {
        t08.checkNotNullParameter(cls, "modelClass");
        t08.checkNotNullParameter(e63Var, "extras");
        String str = (String) e63Var.get(f0.d.d);
        if (str != null) {
            return this.b != null ? (T) create(str, cls) : (T) a(str, cls, a0.createSavedStateHandle(e63Var));
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    @Override // androidx.lifecycle.f0.e
    @fpd({fpd.a.LIBRARY_GROUP})
    public void onRequery(@dza jhh jhhVar) {
        t08.checkNotNullParameter(jhhVar, "viewModel");
        k3e k3eVar = this.b;
        if (k3eVar != null) {
            t08.checkNotNull(k3eVar);
            j jVar = this.c;
            t08.checkNotNull(jVar);
            i.attachHandleIfNeeded(jhhVar, k3eVar, jVar);
        }
    }

    public a(@dza m3e m3eVar, @k1b Bundle bundle) {
        t08.checkNotNullParameter(m3eVar, "owner");
        this.b = m3eVar.getSavedStateRegistry();
        this.c = m3eVar.getLifecycle();
        this.d = bundle;
    }

    private final <T extends jhh> T create(String str, Class<T> cls) {
        k3e k3eVar = this.b;
        t08.checkNotNull(k3eVar);
        j jVar = this.c;
        t08.checkNotNull(jVar);
        z zVarCreate = i.create(k3eVar, jVar, str, this.d);
        T t = (T) a(str, cls, zVarCreate.getHandle());
        t.addCloseable(i.b, zVarCreate);
        return t;
    }

    @Override // androidx.lifecycle.f0.c
    @dza
    public <T extends jhh> T create(@dza Class<T> cls) {
        t08.checkNotNullParameter(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            if (this.c != null) {
                return (T) create(canonicalName, cls);
            }
            throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
