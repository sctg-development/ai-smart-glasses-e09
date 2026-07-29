package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.j;
import defpackage.cz;
import defpackage.kya;
import defpackage.l1b;
import defpackage.me7;
import defpackage.pw;
import defpackage.qnf;
import defpackage.tkf;
import defpackage.vfh;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class FragmentTransaction {
    static final int OP_ADD = 1;
    static final int OP_ATTACH = 7;
    static final int OP_DETACH = 6;
    static final int OP_HIDE = 4;
    static final int OP_NULL = 0;
    static final int OP_REMOVE = 3;
    static final int OP_REPLACE = 2;
    static final int OP_SET_MAX_LIFECYCLE = 10;
    static final int OP_SET_PRIMARY_NAV = 8;
    static final int OP_SHOW = 5;
    static final int OP_UNSET_PRIMARY_NAV = 9;
    public static final int TRANSIT_ENTER_MASK = 4096;
    public static final int TRANSIT_EXIT_MASK = 8192;
    public static final int TRANSIT_FRAGMENT_CLOSE = 8194;
    public static final int TRANSIT_FRAGMENT_FADE = 4099;
    public static final int TRANSIT_FRAGMENT_OPEN = 4097;
    public static final int TRANSIT_NONE = 0;
    public static final int TRANSIT_UNSET = -1;
    boolean mAddToBackStack;
    boolean mAllowAddToBackStack;
    int mBreadCrumbShortTitleRes;
    CharSequence mBreadCrumbShortTitleText;
    int mBreadCrumbTitleRes;
    CharSequence mBreadCrumbTitleText;
    private final ClassLoader mClassLoader;
    ArrayList<Runnable> mCommitRunnables;
    int mEnterAnim;
    int mExitAnim;
    private final FragmentFactory mFragmentFactory;

    @l1b
    String mName;
    ArrayList<Op> mOps;
    int mPopEnterAnim;
    int mPopExitAnim;
    boolean mReorderingAllowed;
    ArrayList<String> mSharedElementSourceNames;
    ArrayList<String> mSharedElementTargetNames;
    int mTransition;

    public static final class Op {
        int mCmd;
        j.b mCurrentMaxState;
        int mEnterAnim;
        int mExitAnim;
        Fragment mFragment;
        j.b mOldMaxState;
        int mPopEnterAnim;
        int mPopExitAnim;

        public Op() {
        }

        public Op(int i, Fragment fragment) {
            this.mCmd = i;
            this.mFragment = fragment;
            j.b bVar = j.b.RESUMED;
            this.mOldMaxState = bVar;
            this.mCurrentMaxState = bVar;
        }

        public Op(int i, @kya Fragment fragment, j.b bVar) {
            this.mCmd = i;
            this.mFragment = fragment;
            this.mOldMaxState = fragment.mMaxState;
            this.mCurrentMaxState = bVar;
        }
    }

    @Deprecated
    public FragmentTransaction() {
        this.mOps = new ArrayList<>();
        this.mAllowAddToBackStack = true;
        this.mReorderingAllowed = false;
        this.mFragmentFactory = null;
        this.mClassLoader = null;
    }

    @kya
    private Fragment createFragment(@kya Class<? extends Fragment> cls, @l1b Bundle bundle) {
        FragmentFactory fragmentFactory = this.mFragmentFactory;
        if (fragmentFactory == null) {
            throw new IllegalStateException("Creating a Fragment requires that this FragmentTransaction was built with FragmentManager.beginTransaction()");
        }
        ClassLoader classLoader = this.mClassLoader;
        if (classLoader == null) {
            throw new IllegalStateException("The FragmentManager must be attached to itshost to create a Fragment");
        }
        Fragment fragmentInstantiate = fragmentFactory.instantiate(classLoader, cls.getName());
        if (bundle != null) {
            fragmentInstantiate.setArguments(bundle);
        }
        return fragmentInstantiate;
    }

    @kya
    public final FragmentTransaction add(@kya Class<? extends Fragment> cls, @l1b Bundle bundle, @l1b String str) {
        return add(createFragment(cls, bundle), str);
    }

    public void addOp(Op op) {
        this.mOps.add(op);
        op.mEnterAnim = this.mEnterAnim;
        op.mExitAnim = this.mExitAnim;
        op.mPopEnterAnim = this.mPopEnterAnim;
        op.mPopExitAnim = this.mPopExitAnim;
    }

    @kya
    public FragmentTransaction addSharedElement(@kya View view, @kya String str) {
        if (FragmentTransition.supportsTransition()) {
            String transitionName = vfh.getTransitionName(view);
            if (transitionName == null) {
                throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
            }
            if (this.mSharedElementSourceNames == null) {
                this.mSharedElementSourceNames = new ArrayList<>();
                this.mSharedElementTargetNames = new ArrayList<>();
            } else {
                if (this.mSharedElementTargetNames.contains(str)) {
                    throw new IllegalArgumentException("A shared element with the target name '" + str + "' has already been added to the transaction.");
                }
                if (this.mSharedElementSourceNames.contains(transitionName)) {
                    throw new IllegalArgumentException("A shared element with the source name '" + transitionName + "' has already been added to the transaction.");
                }
            }
            this.mSharedElementSourceNames.add(transitionName);
            this.mSharedElementTargetNames.add(str);
        }
        return this;
    }

    @kya
    public FragmentTransaction addToBackStack(@l1b String str) {
        if (!this.mAllowAddToBackStack) {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
        this.mAddToBackStack = true;
        this.mName = str;
        return this;
    }

    @kya
    public FragmentTransaction attach(@kya Fragment fragment) {
        addOp(new Op(7, fragment));
        return this;
    }

    public abstract int commit();

    public abstract int commitAllowingStateLoss();

    public abstract void commitNow();

    public abstract void commitNowAllowingStateLoss();

    @kya
    public FragmentTransaction detach(@kya Fragment fragment) {
        addOp(new Op(6, fragment));
        return this;
    }

    @kya
    public FragmentTransaction disallowAddToBackStack() {
        if (this.mAddToBackStack) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        this.mAllowAddToBackStack = false;
        return this;
    }

    public void doAddOp(int i, Fragment fragment, @l1b String str, int i2) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = fragment.mTag;
            if (str2 != null && !str.equals(str2)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
            fragment.mTag = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i3 = fragment.mFragmentId;
            if (i3 != 0 && i3 != i) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i);
            }
            fragment.mFragmentId = i;
            fragment.mContainerId = i;
        }
        addOp(new Op(i2, fragment));
    }

    @kya
    public FragmentTransaction hide(@kya Fragment fragment) {
        addOp(new Op(4, fragment));
        return this;
    }

    public boolean isAddToBackStackAllowed() {
        return this.mAllowAddToBackStack;
    }

    public boolean isEmpty() {
        return this.mOps.isEmpty();
    }

    @kya
    public FragmentTransaction remove(@kya Fragment fragment) {
        addOp(new Op(3, fragment));
        return this;
    }

    @kya
    public final FragmentTransaction replace(@me7 int i, @kya Class<? extends Fragment> cls, @l1b Bundle bundle) {
        return replace(i, cls, bundle, null);
    }

    @kya
    public FragmentTransaction runOnCommit(@kya Runnable runnable) {
        disallowAddToBackStack();
        if (this.mCommitRunnables == null) {
            this.mCommitRunnables = new ArrayList<>();
        }
        this.mCommitRunnables.add(runnable);
        return this;
    }

    @kya
    @Deprecated
    public FragmentTransaction setAllowOptimization(boolean z) {
        return setReorderingAllowed(z);
    }

    @kya
    @Deprecated
    public FragmentTransaction setBreadCrumbShortTitle(@tkf int i) {
        this.mBreadCrumbShortTitleRes = i;
        this.mBreadCrumbShortTitleText = null;
        return this;
    }

    @kya
    @Deprecated
    public FragmentTransaction setBreadCrumbTitle(@tkf int i) {
        this.mBreadCrumbTitleRes = i;
        this.mBreadCrumbTitleText = null;
        return this;
    }

    @kya
    public FragmentTransaction setCustomAnimations(@cz @pw int i, @cz @pw int i2) {
        return setCustomAnimations(i, i2, 0, 0);
    }

    @kya
    public FragmentTransaction setMaxLifecycle(@kya Fragment fragment, @kya j.b bVar) {
        addOp(new Op(10, fragment, bVar));
        return this;
    }

    @kya
    public FragmentTransaction setPrimaryNavigationFragment(@l1b Fragment fragment) {
        addOp(new Op(8, fragment));
        return this;
    }

    @kya
    public FragmentTransaction setReorderingAllowed(boolean z) {
        this.mReorderingAllowed = z;
        return this;
    }

    @kya
    public FragmentTransaction setTransition(int i) {
        this.mTransition = i;
        return this;
    }

    @kya
    @Deprecated
    public FragmentTransaction setTransitionStyle(@qnf int i) {
        return this;
    }

    @kya
    public FragmentTransaction show(@kya Fragment fragment) {
        addOp(new Op(5, fragment));
        return this;
    }

    @kya
    public FragmentTransaction add(@kya Fragment fragment, @l1b String str) {
        doAddOp(0, fragment, str, 1);
        return this;
    }

    @kya
    public FragmentTransaction replace(@me7 int i, @kya Fragment fragment) {
        return replace(i, fragment, (String) null);
    }

    @kya
    public FragmentTransaction setCustomAnimations(@cz @pw int i, @cz @pw int i2, @cz @pw int i3, @cz @pw int i4) {
        this.mEnterAnim = i;
        this.mExitAnim = i2;
        this.mPopEnterAnim = i3;
        this.mPopExitAnim = i4;
        return this;
    }

    @kya
    public final FragmentTransaction add(@me7 int i, @kya Class<? extends Fragment> cls, @l1b Bundle bundle) {
        return add(i, createFragment(cls, bundle));
    }

    @kya
    public final FragmentTransaction replace(@me7 int i, @kya Class<? extends Fragment> cls, @l1b Bundle bundle, @l1b String str) {
        return replace(i, createFragment(cls, bundle), str);
    }

    @kya
    @Deprecated
    public FragmentTransaction setBreadCrumbShortTitle(@l1b CharSequence charSequence) {
        this.mBreadCrumbShortTitleRes = 0;
        this.mBreadCrumbShortTitleText = charSequence;
        return this;
    }

    @kya
    @Deprecated
    public FragmentTransaction setBreadCrumbTitle(@l1b CharSequence charSequence) {
        this.mBreadCrumbTitleRes = 0;
        this.mBreadCrumbTitleText = charSequence;
        return this;
    }

    @kya
    public FragmentTransaction add(@me7 int i, @kya Fragment fragment) {
        doAddOp(i, fragment, null, 1);
        return this;
    }

    @kya
    public FragmentTransaction replace(@me7 int i, @kya Fragment fragment, @l1b String str) {
        if (i != 0) {
            doAddOp(i, fragment, str, 2);
            return this;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    @kya
    public final FragmentTransaction add(@me7 int i, @kya Class<? extends Fragment> cls, @l1b Bundle bundle, @l1b String str) {
        return add(i, createFragment(cls, bundle), str);
    }

    @kya
    public FragmentTransaction add(@me7 int i, @kya Fragment fragment, @l1b String str) {
        doAddOp(i, fragment, str, 1);
        return this;
    }

    public FragmentTransaction(@kya FragmentFactory fragmentFactory, @l1b ClassLoader classLoader) {
        this.mOps = new ArrayList<>();
        this.mAllowAddToBackStack = true;
        this.mReorderingAllowed = false;
        this.mFragmentFactory = fragmentFactory;
        this.mClassLoader = classLoader;
    }

    public FragmentTransaction add(@kya ViewGroup viewGroup, @kya Fragment fragment, @l1b String str) {
        fragment.mContainer = viewGroup;
        return add(viewGroup.getId(), fragment, str);
    }
}
