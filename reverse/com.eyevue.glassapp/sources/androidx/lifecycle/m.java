package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import defpackage.dza;
import defpackage.k1b;
import defpackage.lb8;
import defpackage.lr4;
import defpackage.mkh;
import defpackage.t08;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class m {

    @dza
    public static final m a = new m();

    @dza
    public static final AtomicBoolean b = new AtomicBoolean(false);

    @mkh
    public static final class a extends lr4 {
        @Override // defpackage.lr4, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(@dza Activity activity, @k1b Bundle bundle) {
            t08.checkNotNullParameter(activity, "activity");
            w.b.injectIfNeededIn(activity);
        }
    }

    private m() {
    }

    @lb8
    public static final void init(@dza Context context) {
        t08.checkNotNullParameter(context, "context");
        if (b.getAndSet(true)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        t08.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new a());
    }
}
