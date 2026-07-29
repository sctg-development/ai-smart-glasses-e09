package com.bumptech.glide.manager;

import android.content.Context;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import defpackage.bb;
import defpackage.cmd;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.nrf;
import defpackage.qqh;
import defpackage.zld;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class SupportRequestManagerFragment extends Fragment {
    public static final String m = "SupportRMFragment";
    public final bb a;
    public final cmd b;
    public final Set<SupportRequestManagerFragment> c;

    @l1b
    public SupportRequestManagerFragment d;

    @l1b
    public zld e;

    @l1b
    public Fragment f;

    public class a implements cmd {
        public a() {
        }

        @Override // defpackage.cmd
        @kya
        public Set<zld> getDescendants() {
            Set<SupportRequestManagerFragment> setA = SupportRequestManagerFragment.this.a();
            HashSet hashSet = new HashSet(setA.size());
            for (SupportRequestManagerFragment supportRequestManagerFragment : setA) {
                if (supportRequestManagerFragment.getRequestManager() != null) {
                    hashSet.add(supportRequestManagerFragment.getRequestManager());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + SupportRequestManagerFragment.this + qqh.e;
        }
    }

    public SupportRequestManagerFragment() {
        this(new bb());
    }

    private void addChildRequestManagerFragment(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.c.add(supportRequestManagerFragment);
    }

    @l1b
    private Fragment getParentFragmentUsingHint() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f;
    }

    @l1b
    private static FragmentManager getRootFragmentManager(@kya Fragment fragment) {
        while (fragment.getParentFragment() != null) {
            fragment = fragment.getParentFragment();
        }
        return fragment.getFragmentManager();
    }

    private boolean isDescendant(@kya Fragment fragment) {
        Fragment parentFragmentUsingHint = getParentFragmentUsingHint();
        while (true) {
            Fragment parentFragment = fragment.getParentFragment();
            if (parentFragment == null) {
                return false;
            }
            if (parentFragment.equals(parentFragmentUsingHint)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    private void registerFragmentWithRoot(@kya Context context, @kya FragmentManager fragmentManager) {
        unregisterFragmentWithRoot();
        SupportRequestManagerFragment supportRequestManagerFragmentB = com.bumptech.glide.a.get(context).getRequestManagerRetriever().b(fragmentManager);
        this.d = supportRequestManagerFragmentB;
        if (equals(supportRequestManagerFragmentB)) {
            return;
        }
        this.d.addChildRequestManagerFragment(this);
    }

    private void removeChildRequestManagerFragment(SupportRequestManagerFragment supportRequestManagerFragment) {
        this.c.remove(supportRequestManagerFragment);
    }

    private void unregisterFragmentWithRoot() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.d;
        if (supportRequestManagerFragment != null) {
            supportRequestManagerFragment.removeChildRequestManagerFragment(this);
            this.d = null;
        }
    }

    @kya
    public Set<SupportRequestManagerFragment> a() {
        SupportRequestManagerFragment supportRequestManagerFragment = this.d;
        if (supportRequestManagerFragment == null) {
            return Collections.emptySet();
        }
        if (equals(supportRequestManagerFragment)) {
            return Collections.unmodifiableSet(this.c);
        }
        HashSet hashSet = new HashSet();
        for (SupportRequestManagerFragment supportRequestManagerFragment2 : this.d.a()) {
            if (isDescendant(supportRequestManagerFragment2.getParentFragmentUsingHint())) {
                hashSet.add(supportRequestManagerFragment2);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @kya
    public bb b() {
        return this.a;
    }

    public void c(@l1b Fragment fragment) {
        FragmentManager rootFragmentManager;
        this.f = fragment;
        if (fragment == null || fragment.getContext() == null || (rootFragmentManager = getRootFragmentManager(fragment)) == null) {
            return;
        }
        registerFragmentWithRoot(fragment.getContext(), rootFragmentManager);
    }

    @l1b
    public zld getRequestManager() {
        return this.e;
    }

    @kya
    public cmd getRequestManagerTreeNode() {
        return this.b;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        FragmentManager rootFragmentManager = getRootFragmentManager(this);
        if (rootFragmentManager == null) {
            if (Log.isLoggable(m, 5)) {
                Log.w(m, "Unable to register fragment with root, ancestor detached");
            }
        } else {
            try {
                registerFragmentWithRoot(getContext(), rootFragmentManager);
            } catch (IllegalStateException e) {
                if (Log.isLoggable(m, 5)) {
                    Log.w(m, "Unable to register fragment with root", e);
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.a.a();
        unregisterFragmentWithRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f = null;
        unregisterFragmentWithRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.a.b();
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.a.c();
    }

    public void setRequestManager(@l1b zld zldVar) {
        this.e = zldVar;
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + getParentFragmentUsingHint() + qqh.e;
    }

    @mkh
    @nrf({"ValidFragment"})
    public SupportRequestManagerFragment(@kya bb bbVar) {
        this.b = new a();
        this.c = new HashSet();
        this.a = bbVar;
    }
}
