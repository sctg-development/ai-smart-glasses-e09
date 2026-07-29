package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.b0;
import androidx.lifecycle.f0;
import androidx.lifecycle.h;
import androidx.lifecycle.j;
import androidx.lifecycle.p;
import defpackage.k3e;
import defpackage.kya;
import defpackage.l1b;
import defpackage.l3e;
import defpackage.m3e;
import defpackage.thh;
import defpackage.uhh;

/* JADX INFO: loaded from: classes3.dex */
class FragmentViewLifecycleOwner implements h, m3e, uhh {
    private f0.c mDefaultFactory;
    private final Fragment mFragment;
    private p mLifecycleRegistry = null;
    private l3e mSavedStateRegistryController = null;
    private final thh mViewModelStore;

    public FragmentViewLifecycleOwner(@kya Fragment fragment, @kya thh thhVar) {
        this.mFragment = fragment;
        this.mViewModelStore = thhVar;
    }

    @Override // androidx.lifecycle.h
    @kya
    public f0.c getDefaultViewModelProviderFactory() {
        Application application;
        f0.c defaultViewModelProviderFactory = this.mFragment.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.mFragment.mDefaultFactory)) {
            this.mDefaultFactory = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.mDefaultFactory == null) {
            Context applicationContext = this.mFragment.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            this.mDefaultFactory = new b0(application, this, this.mFragment.getArguments());
        }
        return this.mDefaultFactory;
    }

    @Override // defpackage.js8
    @kya
    public j getLifecycle() {
        initialize();
        return this.mLifecycleRegistry;
    }

    @Override // defpackage.m3e
    @kya
    public k3e getSavedStateRegistry() {
        initialize();
        return this.mSavedStateRegistryController.getSavedStateRegistry();
    }

    @Override // defpackage.uhh
    @kya
    public thh getViewModelStore() {
        initialize();
        return this.mViewModelStore;
    }

    public void handleLifecycleEvent(@kya j.a aVar) {
        this.mLifecycleRegistry.handleLifecycleEvent(aVar);
    }

    public void initialize() {
        if (this.mLifecycleRegistry == null) {
            this.mLifecycleRegistry = new p(this);
            this.mSavedStateRegistryController = l3e.create(this);
        }
    }

    public boolean isInitialized() {
        return this.mLifecycleRegistry != null;
    }

    public void performRestore(@l1b Bundle bundle) {
        this.mSavedStateRegistryController.performRestore(bundle);
    }

    public void performSave(@kya Bundle bundle) {
        this.mSavedStateRegistryController.performSave(bundle);
    }

    public void setCurrentState(@kya j.b bVar) {
        this.mLifecycleRegistry.setCurrentState(bVar);
    }
}
