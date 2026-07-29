package androidx.lifecycle;

import android.os.Handler;
import defpackage.dza;
import defpackage.js8;
import defpackage.k1b;
import defpackage.t08;

/* JADX INFO: loaded from: classes3.dex */
public class c0 {

    @dza
    public final p a;

    @dza
    public final Handler b;

    @k1b
    public a c;

    public static final class a implements Runnable {

        @dza
        public final p a;

        @dza
        public final j.a b;
        public boolean c;

        public a(@dza p pVar, @dza j.a aVar) {
            t08.checkNotNullParameter(pVar, "registry");
            t08.checkNotNullParameter(aVar, "event");
            this.a = pVar;
            this.b = aVar;
        }

        @dza
        public final j.a getEvent() {
            return this.b;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.c) {
                return;
            }
            this.a.handleLifecycleEvent(this.b);
            this.c = true;
        }
    }

    public c0(@dza js8 js8Var) {
        t08.checkNotNullParameter(js8Var, "provider");
        this.a = new p(js8Var);
        this.b = new Handler();
    }

    private final void postDispatchRunnable(j.a aVar) {
        a aVar2 = this.c;
        if (aVar2 != null) {
            aVar2.run();
        }
        a aVar3 = new a(this.a, aVar);
        this.c = aVar3;
        Handler handler = this.b;
        t08.checkNotNull(aVar3);
        handler.postAtFrontOfQueue(aVar3);
    }

    @dza
    public j getLifecycle() {
        return this.a;
    }

    public void onServicePreSuperOnBind() {
        postDispatchRunnable(j.a.ON_START);
    }

    public void onServicePreSuperOnCreate() {
        postDispatchRunnable(j.a.ON_CREATE);
    }

    public void onServicePreSuperOnDestroy() {
        postDispatchRunnable(j.a.ON_STOP);
        postDispatchRunnable(j.a.ON_DESTROY);
    }

    public void onServicePreSuperOnStart() {
        postDispatchRunnable(j.a.ON_START);
    }
}
