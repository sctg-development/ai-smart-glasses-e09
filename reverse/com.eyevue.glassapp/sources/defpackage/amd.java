package defpackage;

import android.app.Activity;
import android.app.Fragment;
import android.util.Log;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class amd extends Fragment {
    public static final String m = "RMFragment";
    public final bb a;
    public final cmd b;
    public final Set<amd> c;

    @l1b
    public zld d;

    @l1b
    public amd e;

    @l1b
    public Fragment f;

    public class a implements cmd {
        public a() {
        }

        @Override // defpackage.cmd
        @kya
        public Set<zld> getDescendants() {
            Set<amd> setA = amd.this.a();
            HashSet hashSet = new HashSet(setA.size());
            for (amd amdVar : setA) {
                if (amdVar.getRequestManager() != null) {
                    hashSet.add(amdVar.getRequestManager());
                }
            }
            return hashSet;
        }

        public String toString() {
            return super.toString() + "{fragment=" + amd.this + qqh.e;
        }
    }

    public amd() {
        this(new bb());
    }

    private void addChildRequestManagerFragment(amd amdVar) {
        this.c.add(amdVar);
    }

    @l1b
    @pxf(17)
    private Fragment getParentFragmentUsingHint() {
        Fragment parentFragment = getParentFragment();
        return parentFragment != null ? parentFragment : this.f;
    }

    @pxf(17)
    private boolean isDescendant(@kya Fragment fragment) {
        Fragment parentFragment = getParentFragment();
        while (true) {
            Fragment parentFragment2 = fragment.getParentFragment();
            if (parentFragment2 == null) {
                return false;
            }
            if (parentFragment2.equals(parentFragment)) {
                return true;
            }
            fragment = fragment.getParentFragment();
        }
    }

    private void registerFragmentWithRoot(@kya Activity activity) {
        unregisterFragmentWithRoot();
        amd amdVarA = com.bumptech.glide.a.get(activity).getRequestManagerRetriever().a(activity);
        this.e = amdVarA;
        if (equals(amdVarA)) {
            return;
        }
        this.e.addChildRequestManagerFragment(this);
    }

    private void removeChildRequestManagerFragment(amd amdVar) {
        this.c.remove(amdVar);
    }

    private void unregisterFragmentWithRoot() {
        amd amdVar = this.e;
        if (amdVar != null) {
            amdVar.removeChildRequestManagerFragment(this);
            this.e = null;
        }
    }

    @kya
    @pxf(17)
    public Set<amd> a() {
        if (equals(this.e)) {
            return Collections.unmodifiableSet(this.c);
        }
        if (this.e == null) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        for (amd amdVar : this.e.a()) {
            if (isDescendant(amdVar.getParentFragment())) {
                hashSet.add(amdVar);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }

    @kya
    public bb b() {
        return this.a;
    }

    public void c(@l1b Fragment fragment) {
        this.f = fragment;
        if (fragment == null || fragment.getActivity() == null) {
            return;
        }
        registerFragmentWithRoot(fragment.getActivity());
    }

    @l1b
    public zld getRequestManager() {
        return this.d;
    }

    @kya
    public cmd getRequestManagerTreeNode() {
        return this.b;
    }

    @Override // android.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        try {
            registerFragmentWithRoot(activity);
        } catch (IllegalStateException e) {
            if (Log.isLoggable(m, 5)) {
                Log.w(m, "Unable to register fragment with root", e);
            }
        }
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.a.a();
        unregisterFragmentWithRoot();
    }

    @Override // android.app.Fragment
    public void onDetach() {
        super.onDetach();
        unregisterFragmentWithRoot();
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        this.a.b();
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        this.a.c();
    }

    public void setRequestManager(@l1b zld zldVar) {
        this.d = zldVar;
    }

    @Override // android.app.Fragment
    public String toString() {
        return super.toString() + "{parent=" + getParentFragmentUsingHint() + qqh.e;
    }

    @mkh
    @nrf({"ValidFragment"})
    public amd(@kya bb bbVar) {
        this.b = new a();
        this.c = new HashSet();
        this.a = bbVar;
    }
}
