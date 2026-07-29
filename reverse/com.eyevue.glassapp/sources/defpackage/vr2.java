package defpackage;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.support.customtabs.trusted.ITrustedWebActivityService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class vr2 implements ServiceConnection {
    public static final int C = 1;
    public static final int F = 2;
    public static final int H = 3;
    public static final int m = 0;

    @kya
    public final Runnable a;

    @kya
    public final a b;
    public int c;

    @l1b
    public androidx.browser.trusted.a d;

    @kya
    public List<um1.a<androidx.browser.trusted.a>> e;

    @l1b
    public Exception f;

    public static class a {
        @kya
        public androidx.browser.trusted.a a(ComponentName componentName, IBinder iBinder) {
            return new androidx.browser.trusted.a(ITrustedWebActivityService.Stub.asInterface(iBinder), componentName);
        }
    }

    @be9
    public vr2(@kya Runnable runnable) {
        this(runnable, new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object lambda$getServiceWrapper$0(um1.a aVar) throws Exception {
        int i = this.c;
        if (i == 0) {
            this.e.add(aVar);
        } else {
            if (i != 1) {
                if (i == 2) {
                    throw new IllegalStateException("Service has been disconnected.");
                }
                if (i != 3) {
                    throw new IllegalStateException("Connection state is invalid");
                }
                throw this.f;
            }
            androidx.browser.trusted.a aVar2 = this.d;
            if (aVar2 == null) {
                throw new IllegalStateException("ConnectionHolder state is incorrect.");
            }
            aVar.set(aVar2);
        }
        return "ConnectionHolder, state = " + this.c;
    }

    @be9
    public void cancel(@kya Exception exc) {
        Iterator<um1.a<androidx.browser.trusted.a>> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().setException(exc);
        }
        this.e.clear();
        this.a.run();
        this.c = 3;
        this.f = exc;
    }

    @be9
    @kya
    public lx8<androidx.browser.trusted.a> getServiceWrapper() {
        return um1.getFuture(new um1.c() { // from class: ur2
            @Override // um1.c
            public final Object attachCompleter(um1.a aVar) {
                return this.a.lambda$getServiceWrapper$0(aVar);
            }
        });
    }

    @Override // android.content.ServiceConnection
    @be9
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        this.d = this.b.a(componentName, iBinder);
        Iterator<um1.a<androidx.browser.trusted.a>> it = this.e.iterator();
        while (it.hasNext()) {
            it.next().set(this.d);
        }
        this.e.clear();
        this.c = 1;
    }

    @Override // android.content.ServiceConnection
    @be9
    public void onServiceDisconnected(ComponentName componentName) {
        this.d = null;
        this.a.run();
        this.c = 2;
    }

    @be9
    public vr2(@kya Runnable runnable, @kya a aVar) {
        this.c = 0;
        this.e = new ArrayList();
        this.a = runnable;
        this.b = aVar;
    }
}
