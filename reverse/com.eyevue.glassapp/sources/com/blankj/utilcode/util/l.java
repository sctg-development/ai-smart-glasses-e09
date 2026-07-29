package com.blankj.utilcode.util;

import android.app.Activity;
import android.app.Application;
import android.util.Log;
import defpackage.kya;
import defpackage.nrf;

/* JADX INFO: loaded from: classes3.dex */
public final class l {

    @nrf({"StaticFieldLeak"})
    public static Application a;

    public static class a {
        public void onActivityCreated(@kya Activity activity) {
            if (activity == null) {
                throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
        }

        public void onActivityDestroyed(@kya Activity activity) {
            if (activity == null) {
                throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
        }

        public void onActivityPaused(@kya Activity activity) {
            if (activity == null) {
                throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
        }

        public void onActivityResumed(@kya Activity activity) {
            if (activity == null) {
                throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
        }

        public void onActivityStarted(@kya Activity activity) {
            if (activity == null) {
                throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
        }

        public void onActivityStopped(@kya Activity activity) {
            if (activity == null) {
                throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 1, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
        }

        public void onLifecycleChanged(@kya Activity activity, androidx.lifecycle.j.a aVar) {
            if (activity == null) {
                throw new NullPointerException("Argument 'activity' of type Activity (#0 out of 2, zero-based) is marked by @androidx.annotation.NonNull but got null for it");
            }
        }
    }

    public interface b<T> {
        void accept(T t);
    }

    public interface c<Ret, Par> {
        Ret call(Par par);
    }

    public interface d {
        void onBackground(Activity activity);

        void onForeground(Activity activity);
    }

    public interface e<T> {
        T get();
    }

    public static abstract class f<Result> extends k.e<Result> {
        public b<Result> X;

        public f(b<Result> bVar) {
            this.X = bVar;
        }

        @Override // com.blankj.utilcode.util.k.g
        public void onSuccess(Result result) {
            b<Result> bVar = this.X;
            if (bVar != null) {
                bVar.accept(result);
            }
        }
    }

    private l() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static Application getApp() {
        Application application = a;
        if (application != null) {
            return application;
        }
        init(n.K());
        if (a == null) {
            throw new NullPointerException("reflect failed.");
        }
        Log.i("Utils", n.M() + " reflect app success.");
        return a;
    }

    public static void init(Application application) {
        if (application == null) {
            Log.e("Utils", "app is null.");
            return;
        }
        Application application2 = a;
        if (application2 == null) {
            a = application;
            n.k0(application);
            n.K0();
        } else {
            if (application2.equals(application)) {
                return;
            }
            n.b1(a);
            a = application;
            n.k0(application);
        }
    }
}
