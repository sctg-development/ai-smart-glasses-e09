package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class c9 extends m0g {
    public volatile int c;

    public class a extends Thread {
        public final /* synthetic */ ozf a;
        public final /* synthetic */ d0g b;

        public a(ozf ozfVar, d0g d0gVar) {
            this.a = ozfVar;
            this.b = d0gVar;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                this.a.run(this.b);
            } finally {
                c9.this.runFinished();
            }
        }
    }

    public c9() {
    }

    public synchronized void a() {
        while (this.c < testCount()) {
            try {
                wait();
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    @Override // defpackage.m0g, defpackage.ozf
    public void run(d0g d0gVar) {
        this.c = 0;
        super.run(d0gVar);
        a();
    }

    public synchronized void runFinished() {
        this.c++;
        notifyAll();
    }

    @Override // defpackage.m0g
    public void runTest(ozf ozfVar, d0g d0gVar) {
        new a(ozfVar, d0gVar).start();
    }

    public c9(Class<? extends pzf> cls) {
        super(cls);
    }

    public c9(String str) {
        super(str);
    }

    public c9(Class<? extends pzf> cls, String str) {
        super(cls, str);
    }
}
