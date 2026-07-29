package com.watchfun.base;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.j;
import defpackage.dza;
import defpackage.me7;
import defpackage.p84;
import defpackage.qfh;
import defpackage.us0;
import defpackage.xm2;

/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseFragment<T extends qfh> extends LazyLoadFragment implements us0 {
    protected T binding;
    protected BaseActivity mActivity;
    protected xm2 mDisposables;

    public void addNetDisposable(p84 p84Var) {
        if (this.mDisposables == null) {
            this.mDisposables = new xm2();
        }
        this.mDisposables.add(p84Var);
    }

    public void dispose() {
        xm2 xm2Var = this.mDisposables;
        if (xm2Var != null) {
            xm2Var.dispose();
            this.mDisposables.clear();
        }
    }

    public View findView(@me7 int i) {
        return this.binding.getRoot().findViewById(i);
    }

    public String getPageName() {
        return "";
    }

    public View getRootView() {
        return this.binding.getRoot();
    }

    public j getViewLifecycle() {
        return getLifecycle();
    }

    public void initListener() {
    }

    public void initView() {
    }

    public boolean isFragmentValid() {
        return !isDetached() && isAdded();
    }

    public abstract void loadData();

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@dza Context context) {
        super.onAttach(context);
        this.mActivity = (BaseActivity) context;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@dza LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        T t = this.binding;
        if (t == null) {
            this.binding = (T) provideViewBinding(viewGroup);
            initView();
            initListener();
        } else {
            ViewGroup viewGroup2 = (ViewGroup) t.getRoot().getParent();
            if (viewGroup2 != null) {
                viewGroup2.removeView(this.binding.getRoot());
            }
        }
        return this.binding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        dispose();
    }

    @Override // com.watchfun.base.LazyLoadFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.binding = null;
    }

    @Override // com.watchfun.base.LazyLoadFragment
    public void onFragmentFirstVisible() {
        loadData();
    }

    @Override // com.watchfun.base.LazyLoadFragment
    public void onFragmentResume() {
        super.onFragmentResume();
    }

    @Override // com.watchfun.base.LazyLoadFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    public abstract T provideViewBinding(ViewGroup viewGroup);

    public void replaceFragmentReload(int i, String str, Bundle bundle) {
        FragmentManager childFragmentManager = getChildFragmentManager();
        Fragment fragmentFindFragmentByTag = childFragmentManager.findFragmentByTag(str);
        if (fragmentFindFragmentByTag == null && str != null) {
            try {
                fragmentFindFragmentByTag = (Fragment) Class.forName(str).newInstance();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (fragmentFindFragmentByTag != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
            if (bundle != null) {
                fragmentFindFragmentByTag.setArguments(bundle);
            }
            fragmentTransactionBeginTransaction.replace(i, fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }
}
