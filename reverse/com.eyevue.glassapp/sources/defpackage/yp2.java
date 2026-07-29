package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class yp2 {
    public volatile boolean a;

    public synchronized void a() throws InterruptedException {
        while (!this.a) {
            wait();
        }
    }

    public synchronized void b() {
        this.a = false;
    }

    public synchronized void c() {
        boolean z = this.a;
        this.a = true;
        if (!z) {
            notify();
        }
    }

    public synchronized void d(boolean z) {
        try {
            if (z) {
                c();
            } else {
                b();
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
