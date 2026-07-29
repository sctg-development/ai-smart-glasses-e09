package com.google.firebase.firestore.core;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.firebase.firestore.core.ActivityScope;
import defpackage.l1b;
import defpackage.n80;
import defpackage.vx8;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes5.dex */
public class ActivityScope {
    public static final String a = "FirestoreOnStopObserverSupportFragment";
    public static final String b = "FirestoreOnStopObserverFragment";

    public static class StopListenerSupportFragment extends Fragment {
        public b a = new b();

        @Override // androidx.fragment.app.Fragment
        public void onStop() {
            b bVar;
            super.onStop();
            synchronized (this.a) {
                bVar = this.a;
                this.a = new b();
            }
            bVar.b();
        }
    }

    public static class b {
        public final List<Runnable> a;

        private b() {
            this.a = new ArrayList();
        }

        public synchronized void a(Runnable runnable) {
            this.a.add(runnable);
        }

        public void b() {
            for (Runnable runnable : this.a) {
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
    }

    public static class c extends android.app.Fragment {
        public b a = new b();

        @Override // android.app.Fragment
        public void onStop() {
            b bVar;
            super.onStop();
            synchronized (this.a) {
                bVar = this.a;
                this.a = new b();
            }
            bVar.b();
        }
    }

    public static vx8 bind(@l1b Activity activity, final vx8 vx8Var) {
        if (activity != null) {
            if (activity instanceof FragmentActivity) {
                Objects.requireNonNull(vx8Var);
                onFragmentActivityStopCallOnce((FragmentActivity) activity, new Runnable() { // from class: yc
                    @Override // java.lang.Runnable
                    public final void run() {
                        vx8Var.remove();
                    }
                });
            } else {
                Objects.requireNonNull(vx8Var);
                onActivityStopCallOnce(activity, new Runnable() { // from class: yc
                    @Override // java.lang.Runnable
                    public final void run() {
                        vx8Var.remove();
                    }
                });
            }
        }
        return vx8Var;
    }

    @l1b
    private static <T> T castFragment(Class<T> cls, @l1b Object obj, String str) {
        if (obj == null) {
            return null;
        }
        try {
            return cls.cast(obj);
        } catch (ClassCastException unused) {
            throw new IllegalStateException("Fragment with tag '" + str + "' is a " + obj.getClass().getName() + " but should be a " + cls.getName());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onActivityStopCallOnce$0(Activity activity, Runnable runnable) {
        c cVar = (c) castFragment(c.class, activity.getFragmentManager().findFragmentByTag(b), b);
        if (cVar == null || cVar.isRemoving()) {
            cVar = new c();
            activity.getFragmentManager().beginTransaction().add(cVar, b).commitAllowingStateLoss();
            activity.getFragmentManager().executePendingTransactions();
        }
        cVar.a.a(runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onFragmentActivityStopCallOnce$1(FragmentActivity fragmentActivity, Runnable runnable) {
        StopListenerSupportFragment stopListenerSupportFragment = (StopListenerSupportFragment) castFragment(StopListenerSupportFragment.class, fragmentActivity.getSupportFragmentManager().findFragmentByTag(a), a);
        if (stopListenerSupportFragment == null || stopListenerSupportFragment.isRemoving()) {
            stopListenerSupportFragment = new StopListenerSupportFragment();
            fragmentActivity.getSupportFragmentManager().beginTransaction().add(stopListenerSupportFragment, a).commitAllowingStateLoss();
            fragmentActivity.getSupportFragmentManager().executePendingTransactions();
        }
        stopListenerSupportFragment.a.a(runnable);
    }

    private static void onActivityStopCallOnce(final Activity activity, final Runnable runnable) {
        n80.hardAssert(!(activity instanceof FragmentActivity), "onActivityStopCallOnce must be called with a *non*-FragmentActivity Activity.", new Object[0]);
        activity.runOnUiThread(new Runnable() { // from class: ad
            @Override // java.lang.Runnable
            public final void run() {
                ActivityScope.lambda$onActivityStopCallOnce$0(activity, runnable);
            }
        });
    }

    private static void onFragmentActivityStopCallOnce(final FragmentActivity fragmentActivity, final Runnable runnable) {
        fragmentActivity.runOnUiThread(new Runnable() { // from class: zc
            @Override // java.lang.Runnable
            public final void run() {
                ActivityScope.lambda$onFragmentActivityStopCallOnce$1(fragmentActivity, runnable);
            }
        });
    }
}
