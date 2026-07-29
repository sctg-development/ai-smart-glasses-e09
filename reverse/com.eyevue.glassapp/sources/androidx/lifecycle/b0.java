package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import defpackage.dza;
import defpackage.e63;
import defpackage.fpd;
import defpackage.jhh;
import defpackage.jw;
import defpackage.k1b;
import defpackage.k3e;
import defpackage.m3e;
import defpackage.n3e;
import defpackage.nrf;
import defpackage.t08;
import java.lang.reflect.Constructor;

/* JADX INFO: loaded from: classes3.dex */
public final class b0 extends f0.e implements f0.c {

    @k1b
    public Application b;

    @dza
    public final f0.c c;

    @k1b
    public Bundle d;

    @k1b
    public j e;

    @k1b
    public k3e f;

    public b0() {
        this.c = new f0.a();
    }

    @Override // androidx.lifecycle.f0.c
    @dza
    public <T extends jhh> T create(@dza Class<T> cls, @dza e63 e63Var) {
        t08.checkNotNullParameter(cls, "modelClass");
        t08.checkNotNullParameter(e63Var, "extras");
        String str = (String) e63Var.get(f0.d.d);
        if (str == null) {
            throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
        }
        if (e63Var.get(a0.c) == null || e63Var.get(a0.d) == null) {
            if (this.e != null) {
                return (T) create(str, cls);
            }
            throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
        }
        Application application = (Application) e63Var.get(f0.a.h);
        boolean zIsAssignableFrom = jw.class.isAssignableFrom(cls);
        Constructor constructorFindMatchingConstructor = (!zIsAssignableFrom || application == null) ? n3e.findMatchingConstructor(cls, n3e.b) : n3e.findMatchingConstructor(cls, n3e.a);
        if (constructorFindMatchingConstructor == null) {
            return (T) this.c.create(cls, e63Var);
        }
        return (!zIsAssignableFrom || application == null) ? (T) n3e.newInstance(cls, constructorFindMatchingConstructor, a0.createSavedStateHandle(e63Var)) : (T) n3e.newInstance(cls, constructorFindMatchingConstructor, application, a0.createSavedStateHandle(e63Var));
    }

    @Override // androidx.lifecycle.f0.e
    @fpd({fpd.a.LIBRARY_GROUP})
    public void onRequery(@dza jhh jhhVar) {
        t08.checkNotNullParameter(jhhVar, "viewModel");
        if (this.e != null) {
            k3e k3eVar = this.f;
            t08.checkNotNull(k3eVar);
            j jVar = this.e;
            t08.checkNotNull(jVar);
            i.attachHandleIfNeeded(jhhVar, k3eVar, jVar);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b0(@k1b Application application, @dza m3e m3eVar) {
        this(application, m3eVar, null);
        t08.checkNotNullParameter(m3eVar, "owner");
    }

    @nrf({"LambdaLast"})
    public b0(@k1b Application application, @dza m3e m3eVar, @k1b Bundle bundle) {
        f0.a aVar;
        t08.checkNotNullParameter(m3eVar, "owner");
        this.f = m3eVar.getSavedStateRegistry();
        this.e = m3eVar.getLifecycle();
        this.d = bundle;
        this.b = application;
        if (application != null) {
            aVar = f0.a.f.getInstance(application);
        } else {
            aVar = new f0.a();
        }
        this.c = aVar;
    }

    @dza
    public final <T extends jhh> T create(@dza String str, @dza Class<T> cls) {
        Constructor constructorFindMatchingConstructor;
        T t;
        Application application;
        t08.checkNotNullParameter(str, "key");
        t08.checkNotNullParameter(cls, "modelClass");
        j jVar = this.e;
        if (jVar != null) {
            boolean zIsAssignableFrom = jw.class.isAssignableFrom(cls);
            if (zIsAssignableFrom && this.b != null) {
                constructorFindMatchingConstructor = n3e.findMatchingConstructor(cls, n3e.a);
            } else {
                constructorFindMatchingConstructor = n3e.findMatchingConstructor(cls, n3e.b);
            }
            if (constructorFindMatchingConstructor == null) {
                return this.b != null ? (T) this.c.create(cls) : (T) f0.d.b.getInstance().create(cls);
            }
            k3e k3eVar = this.f;
            t08.checkNotNull(k3eVar);
            z zVarCreate = i.create(k3eVar, jVar, str, this.d);
            if (zIsAssignableFrom && (application = this.b) != null) {
                t08.checkNotNull(application);
                t = (T) n3e.newInstance(cls, constructorFindMatchingConstructor, application, zVarCreate.getHandle());
            } else {
                t = (T) n3e.newInstance(cls, constructorFindMatchingConstructor, zVarCreate.getHandle());
            }
            t.addCloseable(i.b, zVarCreate);
            return t;
        }
        throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.lifecycle.f0.c
    @dza
    public <T extends jhh> T create(@dza Class<T> cls) {
        t08.checkNotNullParameter(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) create(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
