package defpackage;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bumptech.glide.d;
import com.bumptech.glide.manager.SupportRequestManagerFragment;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class bmd implements Handler.Callback {

    @mkh
    public static final String H = "com.bumptech.glide.manager";
    public static final String L = "RMRetriever";
    public static final int M = 1;
    public static final int N = 1;
    public static final int Q = 2;
    public static final String X = "key";
    public static final b Y = new a();
    public final fj6 F;
    public volatile zld a;
    public final Handler d;
    public final b e;

    @mkh
    public final Map<FragmentManager, amd> b = new HashMap();

    @mkh
    public final Map<androidx.fragment.app.FragmentManager, SupportRequestManagerFragment> c = new HashMap();
    public final t60<View, Fragment> f = new t60<>();
    public final t60<View, android.app.Fragment> m = new t60<>();
    public final Bundle C = new Bundle();

    public class a implements b {
        @Override // bmd.b
        @kya
        public zld build(@kya com.bumptech.glide.a aVar, @kya xr8 xr8Var, @kya cmd cmdVar, @kya Context context) {
            return new zld(aVar, xr8Var, cmdVar, context);
        }
    }

    public interface b {
        @kya
        zld build(@kya com.bumptech.glide.a aVar, @kya xr8 xr8Var, @kya cmd cmdVar, @kya Context context);
    }

    public bmd(@l1b b bVar, d dVar) {
        this.e = bVar == null ? Y : bVar;
        this.d = new Handler(Looper.getMainLooper(), this);
        this.F = buildFrameWaiter(dVar);
    }

    @pxf(17)
    private static void assertNotDestroyed(@kya Activity activity) {
        if (activity.isDestroyed()) {
            throw new IllegalArgumentException("You cannot start a load for a destroyed activity");
        }
    }

    private static fj6 buildFrameWaiter(d dVar) {
        if (h47.i && h47.h) {
            return dVar.isEnabled(com.bumptech.glide.b.g.class) ? new jq5() : new kq5();
        }
        return new na4();
    }

    @l1b
    private static Activity findActivity(@kya Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return findActivity(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    @pxf(26)
    @Deprecated
    private void findAllFragmentsWithViews(@kya FragmentManager fragmentManager, @kya t60<View, android.app.Fragment> t60Var) {
        for (android.app.Fragment fragment : fragmentManager.getFragments()) {
            if (fragment.getView() != null) {
                t60Var.put(fragment.getView(), fragment);
                findAllFragmentsWithViews(fragment.getChildFragmentManager(), t60Var);
            }
        }
    }

    @Deprecated
    private void findAllFragmentsWithViewsPreO(@kya FragmentManager fragmentManager, @kya t60<View, android.app.Fragment> t60Var) {
        android.app.Fragment fragment;
        int i = 0;
        while (true) {
            int i2 = i + 1;
            this.C.putInt("key", i);
            try {
                fragment = fragmentManager.getFragment(this.C, "key");
            } catch (Exception unused) {
                fragment = null;
            }
            if (fragment == null) {
                return;
            }
            if (fragment.getView() != null) {
                t60Var.put(fragment.getView(), fragment);
                findAllFragmentsWithViews(fragment.getChildFragmentManager(), t60Var);
            }
            i = i2;
        }
    }

    private static void findAllSupportFragmentsWithViews(@l1b Collection<Fragment> collection, @kya Map<View, Fragment> map) {
        if (collection == null) {
            return;
        }
        for (Fragment fragment : collection) {
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                findAllSupportFragmentsWithViews(fragment.getChildFragmentManager().getFragments(), map);
            }
        }
    }

    @l1b
    @Deprecated
    private android.app.Fragment findFragment(@kya View view, @kya Activity activity) {
        this.m.clear();
        findAllFragmentsWithViews(activity.getFragmentManager(), this.m);
        View viewFindViewById = activity.findViewById(R.id.content);
        android.app.Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = this.m.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.m.clear();
        return fragment;
    }

    @l1b
    private Fragment findSupportFragment(@kya View view, @kya FragmentActivity fragmentActivity) {
        this.f.clear();
        findAllSupportFragmentsWithViews(fragmentActivity.getSupportFragmentManager().getFragments(), this.f);
        View viewFindViewById = fragmentActivity.findViewById(R.id.content);
        Fragment fragment = null;
        while (!view.equals(viewFindViewById) && (fragment = this.f.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        this.f.clear();
        return fragment;
    }

    @kya
    @Deprecated
    private zld fragmentGet(@kya Context context, @kya FragmentManager fragmentManager, @l1b android.app.Fragment fragment, boolean z) {
        amd requestManagerFragment = getRequestManagerFragment(fragmentManager, fragment);
        zld requestManager = requestManagerFragment.getRequestManager();
        if (requestManager == null) {
            requestManager = this.e.build(com.bumptech.glide.a.get(context), requestManagerFragment.b(), requestManagerFragment.getRequestManagerTreeNode(), context);
            if (z) {
                requestManager.onStart();
            }
            requestManagerFragment.setRequestManager(requestManager);
        }
        return requestManager;
    }

    @kya
    private zld getApplicationManager(@kya Context context) {
        if (this.a == null) {
            synchronized (this) {
                try {
                    if (this.a == null) {
                        this.a = this.e.build(com.bumptech.glide.a.get(context.getApplicationContext()), new h40(), new is4(), context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.a;
    }

    @kya
    private amd getRequestManagerFragment(@kya FragmentManager fragmentManager, @l1b android.app.Fragment fragment) {
        amd amdVar = this.b.get(fragmentManager);
        if (amdVar != null) {
            return amdVar;
        }
        amd amdVar2 = (amd) fragmentManager.findFragmentByTag(H);
        if (amdVar2 == null) {
            amdVar2 = new amd();
            amdVar2.c(fragment);
            this.b.put(fragmentManager, amdVar2);
            fragmentManager.beginTransaction().add(amdVar2, H).commitAllowingStateLoss();
            this.d.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return amdVar2;
    }

    @kya
    private SupportRequestManagerFragment getSupportRequestManagerFragment(@kya androidx.fragment.app.FragmentManager fragmentManager, @l1b Fragment fragment) {
        SupportRequestManagerFragment supportRequestManagerFragment = this.c.get(fragmentManager);
        if (supportRequestManagerFragment != null) {
            return supportRequestManagerFragment;
        }
        SupportRequestManagerFragment supportRequestManagerFragment2 = (SupportRequestManagerFragment) fragmentManager.findFragmentByTag(H);
        if (supportRequestManagerFragment2 == null) {
            supportRequestManagerFragment2 = new SupportRequestManagerFragment();
            supportRequestManagerFragment2.c(fragment);
            this.c.put(fragmentManager, supportRequestManagerFragment2);
            fragmentManager.beginTransaction().add(supportRequestManagerFragment2, H).commitAllowingStateLoss();
            this.d.obtainMessage(2, fragmentManager).sendToTarget();
        }
        return supportRequestManagerFragment2;
    }

    private static boolean isActivityVisible(Context context) {
        Activity activityFindActivity = findActivity(context);
        return activityFindActivity == null || !activityFindActivity.isFinishing();
    }

    @kya
    private zld supportFragmentGet(@kya Context context, @kya androidx.fragment.app.FragmentManager fragmentManager, @l1b Fragment fragment, boolean z) {
        SupportRequestManagerFragment supportRequestManagerFragment = getSupportRequestManagerFragment(fragmentManager, fragment);
        zld requestManager = supportRequestManagerFragment.getRequestManager();
        if (requestManager == null) {
            requestManager = this.e.build(com.bumptech.glide.a.get(context), supportRequestManagerFragment.b(), supportRequestManagerFragment.getRequestManagerTreeNode(), context);
            if (z) {
                requestManager.onStart();
            }
            supportRequestManagerFragment.setRequestManager(requestManager);
        }
        return requestManager;
    }

    private boolean verifyOurFragmentWasAddedOrCantBeAdded(FragmentManager fragmentManager, boolean z) {
        amd amdVar = this.b.get(fragmentManager);
        amd amdVar2 = (amd) fragmentManager.findFragmentByTag(H);
        if (amdVar2 == amdVar) {
            return true;
        }
        if (amdVar2 != null && amdVar2.getRequestManager() != null) {
            throw new IllegalStateException("We've added two fragments with requests! Old: " + amdVar2 + " New: " + amdVar);
        }
        if (z || fragmentManager.isDestroyed()) {
            if (Log.isLoggable(L, 5)) {
                if (fragmentManager.isDestroyed()) {
                    Log.w(L, "Parent was destroyed before our Fragment could be added");
                } else {
                    Log.w(L, "Tried adding Fragment twice and failed twice, giving up!");
                }
            }
            amdVar.b().a();
            return true;
        }
        FragmentTransaction fragmentTransactionAdd = fragmentManager.beginTransaction().add(amdVar, H);
        if (amdVar2 != null) {
            fragmentTransactionAdd.remove(amdVar2);
        }
        fragmentTransactionAdd.commitAllowingStateLoss();
        this.d.obtainMessage(1, 1, 0, fragmentManager).sendToTarget();
        Log.isLoggable(L, 3);
        return false;
    }

    private boolean verifyOurSupportFragmentWasAddedOrCantBeAdded(androidx.fragment.app.FragmentManager fragmentManager, boolean z) {
        SupportRequestManagerFragment supportRequestManagerFragment = this.c.get(fragmentManager);
        SupportRequestManagerFragment supportRequestManagerFragment2 = (SupportRequestManagerFragment) fragmentManager.findFragmentByTag(H);
        if (supportRequestManagerFragment2 == supportRequestManagerFragment) {
            return true;
        }
        if (supportRequestManagerFragment2 != null && supportRequestManagerFragment2.getRequestManager() != null) {
            throw new IllegalStateException("We've added two fragments with requests! Old: " + supportRequestManagerFragment2 + " New: " + supportRequestManagerFragment);
        }
        if (z || fragmentManager.isDestroyed()) {
            if (fragmentManager.isDestroyed()) {
                if (Log.isLoggable(L, 5)) {
                    Log.w(L, "Parent was destroyed before our Fragment could be added, all requests for the destroyed parent are cancelled");
                }
            } else if (Log.isLoggable(L, 6)) {
                Log.e(L, "ERROR: Tried adding Fragment twice and failed twice, giving up and cancelling all associated requests! This probably means you're starting loads in a unit test with an Activity that you haven't created and never create. If you're using Robolectric, create the Activity as part of your test setup");
            }
            supportRequestManagerFragment.b().a();
            return true;
        }
        androidx.fragment.app.FragmentTransaction fragmentTransactionAdd = fragmentManager.beginTransaction().add(supportRequestManagerFragment, H);
        if (supportRequestManagerFragment2 != null) {
            fragmentTransactionAdd.remove(supportRequestManagerFragment2);
        }
        fragmentTransactionAdd.commitNowAllowingStateLoss();
        this.d.obtainMessage(2, 1, 0, fragmentManager).sendToTarget();
        Log.isLoggable(L, 3);
        return false;
    }

    @kya
    @Deprecated
    public amd a(Activity activity) {
        return getRequestManagerFragment(activity.getFragmentManager(), null);
    }

    @kya
    public SupportRequestManagerFragment b(androidx.fragment.app.FragmentManager fragmentManager) {
        return getSupportRequestManagerFragment(fragmentManager, null);
    }

    @kya
    public zld get(@kya Context context) {
        if (context == null) {
            throw new IllegalArgumentException("You cannot start a load on a null Context");
        }
        if (z8h.isOnMainThread() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return get((FragmentActivity) context);
            }
            if (context instanceof Activity) {
                return get((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return get(contextWrapper.getBaseContext());
                }
            }
        }
        return getApplicationManager(context);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0037  */
    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        androidx.fragment.app.FragmentManager fragmentManager;
        androidx.fragment.app.FragmentManager fragmentManager2;
        boolean z = true;
        boolean z2 = false;
        boolean z3 = message.arg1 == 1;
        int i = message.what;
        Object objRemove = null;
        if (i == 1) {
            FragmentManager fragmentManager3 = (FragmentManager) message.obj;
            if (verifyOurFragmentWasAddedOrCantBeAdded(fragmentManager3, z3)) {
                objRemove = this.b.remove(fragmentManager3);
                fragmentManager2 = fragmentManager3;
                z2 = true;
                fragmentManager = fragmentManager2;
            } else {
                fragmentManager = null;
                z2 = true;
                z = false;
            }
        } else if (i != 2) {
            z = false;
            fragmentManager = null;
        } else {
            androidx.fragment.app.FragmentManager fragmentManager4 = (androidx.fragment.app.FragmentManager) message.obj;
            if (verifyOurSupportFragmentWasAddedOrCantBeAdded(fragmentManager4, z3)) {
                objRemove = this.c.remove(fragmentManager4);
                fragmentManager2 = fragmentManager4;
                z2 = true;
                fragmentManager = fragmentManager2;
            } else {
                fragmentManager = null;
                z2 = true;
                z = false;
            }
        }
        if (Log.isLoggable(L, 5) && z && objRemove == null) {
            Log.w(L, "Failed to remove expected request manager fragment, manager: " + fragmentManager);
        }
        return z2;
    }

    @kya
    public zld get(@kya FragmentActivity fragmentActivity) {
        if (z8h.isOnBackgroundThread()) {
            return get(fragmentActivity.getApplicationContext());
        }
        assertNotDestroyed(fragmentActivity);
        this.F.registerSelf(fragmentActivity);
        return supportFragmentGet(fragmentActivity, fragmentActivity.getSupportFragmentManager(), null, isActivityVisible(fragmentActivity));
    }

    @kya
    public zld get(@kya Fragment fragment) {
        zpc.checkNotNull(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
        if (z8h.isOnBackgroundThread()) {
            return get(fragment.getContext().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            this.F.registerSelf(fragment.getActivity());
        }
        return supportFragmentGet(fragment.getContext(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
    }

    @kya
    public zld get(@kya Activity activity) {
        if (z8h.isOnBackgroundThread()) {
            return get(activity.getApplicationContext());
        }
        if (activity instanceof FragmentActivity) {
            return get((FragmentActivity) activity);
        }
        assertNotDestroyed(activity);
        this.F.registerSelf(activity);
        return fragmentGet(activity, activity.getFragmentManager(), null, isActivityVisible(activity));
    }

    @kya
    public zld get(@kya View view) {
        if (z8h.isOnBackgroundThread()) {
            return get(view.getContext().getApplicationContext());
        }
        zpc.checkNotNull(view);
        zpc.checkNotNull(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityFindActivity = findActivity(view.getContext());
        if (activityFindActivity == null) {
            return get(view.getContext().getApplicationContext());
        }
        if (activityFindActivity instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activityFindActivity;
            Fragment fragmentFindSupportFragment = findSupportFragment(view, fragmentActivity);
            return fragmentFindSupportFragment != null ? get(fragmentFindSupportFragment) : get(fragmentActivity);
        }
        android.app.Fragment fragmentFindFragment = findFragment(view, activityFindActivity);
        if (fragmentFindFragment == null) {
            return get(activityFindActivity);
        }
        return get(fragmentFindFragment);
    }

    @kya
    @pxf(17)
    @Deprecated
    public zld get(@kya android.app.Fragment fragment) {
        if (fragment.getActivity() != null) {
            if (!z8h.isOnBackgroundThread()) {
                if (fragment.getActivity() != null) {
                    this.F.registerSelf(fragment.getActivity());
                }
                return fragmentGet(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
            }
            return get(fragment.getActivity().getApplicationContext());
        }
        throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
    }
}
