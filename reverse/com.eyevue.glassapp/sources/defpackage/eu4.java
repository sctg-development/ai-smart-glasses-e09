package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class eu4<Z> implements jnd<Z> {
    public final boolean a;
    public final boolean b;
    public final jnd<Z> c;
    public final a d;
    public final md8 e;
    public int f;
    public boolean m;

    public interface a {
        void onResourceReleased(md8 md8Var, eu4<?> eu4Var);
    }

    public eu4(jnd<Z> jndVar, boolean z, boolean z2, md8 md8Var, a aVar) {
        this.c = (jnd) zpc.checkNotNull(jndVar);
        this.a = z;
        this.b = z2;
        this.e = md8Var;
        this.d = (a) zpc.checkNotNull(aVar);
    }

    public synchronized void a() {
        if (this.m) {
            throw new IllegalStateException("Cannot acquire a recycled resource");
        }
        this.f++;
    }

    public jnd<Z> b() {
        return this.c;
    }

    public boolean c() {
        return this.a;
    }

    public void d() {
        boolean z;
        synchronized (this) {
            int i = this.f;
            if (i <= 0) {
                throw new IllegalStateException("Cannot release a recycled or not yet acquired resource");
            }
            z = true;
            int i2 = i - 1;
            this.f = i2;
            if (i2 != 0) {
                z = false;
            }
        }
        if (z) {
            this.d.onResourceReleased(this.e, this);
        }
    }

    @Override // defpackage.jnd
    @kya
    public Z get() {
        return this.c.get();
    }

    @Override // defpackage.jnd
    @kya
    public Class<Z> getResourceClass() {
        return this.c.getResourceClass();
    }

    @Override // defpackage.jnd
    public int getSize() {
        return this.c.getSize();
    }

    @Override // defpackage.jnd
    public synchronized void recycle() {
        if (this.f > 0) {
            throw new IllegalStateException("Cannot recycle a resource while it is still acquired");
        }
        if (this.m) {
            throw new IllegalStateException("Cannot recycle a resource that has already been recycled");
        }
        this.m = true;
        if (this.b) {
            this.c.recycle();
        }
    }

    public synchronized String toString() {
        return "EngineResource{isMemoryCacheable=" + this.a + ", listener=" + this.d + ", key=" + this.e + ", acquired=" + this.f + ", isRecycled=" + this.m + ", resource=" + this.c + '}';
    }
}
