package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Build;
import android.os.Bundle;
import defpackage.dza;
import defpackage.fb8;
import defpackage.fpd;
import defpackage.js8;
import defpackage.k1b;
import defpackage.lb8;
import defpackage.ms8;
import defpackage.oo3;
import defpackage.smd;
import defpackage.t08;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class w extends Fragment {

    @dza
    public static final b b = new b(null);

    @dza
    public static final String c = "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag";

    @k1b
    public a a;

    public interface a {
        void onCreate();

        void onResume();

        void onStart();
    }

    public static final class b {
        public /* synthetic */ b(oo3 oo3Var) {
            this();
        }

        @lb8
        public static /* synthetic */ void get$annotations(Activity activity) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @lb8
        public final void dispatch$lifecycle_runtime_release(@dza Activity activity, @dza j.a aVar) {
            t08.checkNotNullParameter(activity, "activity");
            t08.checkNotNullParameter(aVar, "event");
            if (activity instanceof ms8) {
                ((ms8) activity).getLifecycle().handleLifecycleEvent(aVar);
            } else if (activity instanceof js8) {
                j lifecycle = ((js8) activity).getLifecycle();
                if (lifecycle instanceof p) {
                    ((p) lifecycle).handleLifecycleEvent(aVar);
                }
            }
        }

        @fb8(name = "get")
        @dza
        public final w get(@dza Activity activity) {
            t08.checkNotNullParameter(activity, "<this>");
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag(w.c);
            t08.checkNotNull(fragmentFindFragmentByTag, "null cannot be cast to non-null type androidx.lifecycle.ReportFragment");
            return (w) fragmentFindFragmentByTag;
        }

        @lb8
        public final void injectIfNeededIn(@dza Activity activity) {
            t08.checkNotNullParameter(activity, "activity");
            if (Build.VERSION.SDK_INT >= 29) {
                c.Companion.registerIn(activity);
            }
            FragmentManager fragmentManager = activity.getFragmentManager();
            if (fragmentManager.findFragmentByTag(w.c) == null) {
                fragmentManager.beginTransaction().add(new w(), w.c).commit();
                fragmentManager.executePendingTransactions();
            }
        }

        private b() {
        }
    }

    @smd(29)
    public static final class c implements Application.ActivityLifecycleCallbacks {

        @dza
        public static final a Companion = new a(null);

        public static final class a {
            public /* synthetic */ a(oo3 oo3Var) {
                this();
            }

            @lb8
            public final void registerIn(@dza Activity activity) {
                t08.checkNotNullParameter(activity, "activity");
                activity.registerActivityLifecycleCallbacks(new c());
            }

            private a() {
            }
        }

        @lb8
        public static final void registerIn(@dza Activity activity) {
            Companion.registerIn(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@dza Activity activity, @k1b Bundle bundle) {
            t08.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(@dza Activity activity) {
            t08.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(@dza Activity activity) {
            t08.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(@dza Activity activity, @k1b Bundle bundle) {
            t08.checkNotNullParameter(activity, "activity");
            w.b.dispatch$lifecycle_runtime_release(activity, j.a.ON_CREATE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(@dza Activity activity) {
            t08.checkNotNullParameter(activity, "activity");
            w.b.dispatch$lifecycle_runtime_release(activity, j.a.ON_RESUME);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(@dza Activity activity) {
            t08.checkNotNullParameter(activity, "activity");
            w.b.dispatch$lifecycle_runtime_release(activity, j.a.ON_START);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(@dza Activity activity) {
            t08.checkNotNullParameter(activity, "activity");
            w.b.dispatch$lifecycle_runtime_release(activity, j.a.ON_DESTROY);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(@dza Activity activity) {
            t08.checkNotNullParameter(activity, "activity");
            w.b.dispatch$lifecycle_runtime_release(activity, j.a.ON_PAUSE);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(@dza Activity activity) {
            t08.checkNotNullParameter(activity, "activity");
            w.b.dispatch$lifecycle_runtime_release(activity, j.a.ON_STOP);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(@dza Activity activity) {
            t08.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(@dza Activity activity, @dza Bundle bundle) {
            t08.checkNotNullParameter(activity, "activity");
            t08.checkNotNullParameter(bundle, "bundle");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(@dza Activity activity) {
            t08.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(@dza Activity activity) {
            t08.checkNotNullParameter(activity, "activity");
        }
    }

    private final void dispatch(j.a aVar) {
        if (Build.VERSION.SDK_INT < 29) {
            b bVar = b;
            Activity activity = getActivity();
            t08.checkNotNullExpressionValue(activity, "activity");
            bVar.dispatch$lifecycle_runtime_release(activity, aVar);
        }
    }

    private final void dispatchCreate(a aVar) {
        if (aVar != null) {
            aVar.onCreate();
        }
    }

    private final void dispatchResume(a aVar) {
        if (aVar != null) {
            aVar.onResume();
        }
    }

    private final void dispatchStart(a aVar) {
        if (aVar != null) {
            aVar.onStart();
        }
    }

    @fb8(name = "get")
    @dza
    public static final w get(@dza Activity activity) {
        return b.get(activity);
    }

    @lb8
    public static final void injectIfNeededIn(@dza Activity activity) {
        b.injectIfNeededIn(activity);
    }

    @Override // android.app.Fragment
    public void onActivityCreated(@k1b Bundle bundle) {
        super.onActivityCreated(bundle);
        dispatchCreate(this.a);
        dispatch(j.a.ON_CREATE);
    }

    @Override // android.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        dispatch(j.a.ON_DESTROY);
        this.a = null;
    }

    @Override // android.app.Fragment
    public void onPause() {
        super.onPause();
        dispatch(j.a.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public void onResume() {
        super.onResume();
        dispatchResume(this.a);
        dispatch(j.a.ON_RESUME);
    }

    @Override // android.app.Fragment
    public void onStart() {
        super.onStart();
        dispatchStart(this.a);
        dispatch(j.a.ON_START);
    }

    @Override // android.app.Fragment
    public void onStop() {
        super.onStop();
        dispatch(j.a.ON_STOP);
    }

    public final void setProcessListener(@k1b a aVar) {
        this.a = aVar;
    }
}
