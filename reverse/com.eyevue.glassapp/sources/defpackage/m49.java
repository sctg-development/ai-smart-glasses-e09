package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public final class m49<Z> implements jnd<Z>, md5.f {
    public static final wmc.a<m49<?>> e = md5.threadSafe(20, new a());
    public final uff a = uff.newInstance();
    public jnd<Z> b;
    public boolean c;
    public boolean d;

    public class a implements md5.d<m49<?>> {
        @Override // md5.d
        public m49<?> create() {
            return new m49<>();
        }
    }

    @kya
    public static <Z> m49<Z> a(jnd<Z> jndVar) {
        m49<Z> m49Var = (m49) zpc.checkNotNull(e.acquire());
        m49Var.init(jndVar);
        return m49Var;
    }

    private void init(jnd<Z> jndVar) {
        this.d = false;
        this.c = true;
        this.b = jndVar;
    }

    private void release() {
        this.b = null;
        e.release(this);
    }

    public synchronized void b() {
        this.a.throwIfRecycled();
        if (!this.c) {
            throw new IllegalStateException("Already unlocked");
        }
        this.c = false;
        if (this.d) {
            recycle();
        }
    }

    @Override // defpackage.jnd
    @kya
    public Z get() {
        return this.b.get();
    }

    @Override // defpackage.jnd
    @kya
    public Class<Z> getResourceClass() {
        return this.b.getResourceClass();
    }

    @Override // defpackage.jnd
    public int getSize() {
        return this.b.getSize();
    }

    @Override // md5.f
    @kya
    public uff getVerifier() {
        return this.a;
    }

    @Override // defpackage.jnd
    public synchronized void recycle() {
        this.a.throwIfRecycled();
        this.d = true;
        if (!this.c) {
            this.b.recycle();
            release();
        }
    }
}
