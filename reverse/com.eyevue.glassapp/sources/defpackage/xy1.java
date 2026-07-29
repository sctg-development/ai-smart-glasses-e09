package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class xy1 extends hld {
    public final Object a;
    public final Class<?> b;
    public final boolean c;
    public volatile ivd d;

    public xy1(Class<?> cls, boolean z) {
        this.a = new Object();
        this.b = cls;
        this.c = z;
    }

    @Override // defpackage.hld
    public ivd getRunner() {
        if (this.d == null) {
            synchronized (this.a) {
                try {
                    if (this.d == null) {
                        this.d = new ym(this.c).safeRunnerForClass(this.b);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.d;
    }

    public xy1(Class<?> cls) {
        this(cls, true);
    }
}
