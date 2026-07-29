package defpackage;

import android.os.Bundle;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class b51 implements xn, wn {
    public static final String g = "_ae";
    public final q33 a;
    public final int b;
    public final TimeUnit c;
    public CountDownLatch e;
    public final Object d = new Object();
    public boolean f = false;

    public b51(@kya q33 q33Var, int i, TimeUnit timeUnit) {
        this.a = q33Var;
        this.b = i;
        this.c = timeUnit;
    }

    public boolean a() {
        return this.f;
    }

    @Override // defpackage.wn
    public void logEvent(@kya String str, @l1b Bundle bundle) {
        synchronized (this.d) {
            try {
                w59.getLogger().v("Logging event " + str + " to Firebase Analytics with params " + bundle);
                this.e = new CountDownLatch(1);
                this.f = false;
                this.a.logEvent(str, bundle);
                w59.getLogger().v("Awaiting app exception callback from Analytics...");
                try {
                    if (this.e.await(this.b, this.c)) {
                        this.f = true;
                        w59.getLogger().v("App exception callback received from Analytics listener.");
                    } else {
                        w59.getLogger().w("Timeout exceeded while awaiting app exception callback from Analytics listener.");
                    }
                } catch (InterruptedException unused) {
                    w59.getLogger().e("Interrupted while awaiting app exception callback from Analytics listener.");
                }
                this.e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.xn
    public void onEvent(@kya String str, @kya Bundle bundle) {
        CountDownLatch countDownLatch = this.e;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
