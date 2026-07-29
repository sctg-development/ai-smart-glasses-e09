package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public abstract class l6f {
    public static final int a = 0;

    @ddf(parameters = 0)
    public static final class a extends l6f {
        public static final int c = 8;

        @dza
        public final j6f b;

        public a(@dza j6f j6fVar) {
            super(null);
            this.b = j6fVar;
        }

        @Override // defpackage.l6f
        public void check() throws k6f {
            this.b.dispose();
            throw new k6f(this.b);
        }

        @dza
        public final j6f getSnapshot() {
            return this.b;
        }

        @Override // defpackage.l6f
        public boolean getSucceeded() {
            return false;
        }
    }

    @ddf(parameters = 1)
    public static final class b extends l6f {

        @dza
        public static final b b = new b();
        public static final int c = 0;

        private b() {
            super(null);
        }

        @Override // defpackage.l6f
        public void check() {
        }

        @Override // defpackage.l6f
        public boolean getSucceeded() {
            return true;
        }
    }

    public /* synthetic */ l6f(oo3 oo3Var) {
        this();
    }

    public abstract void check();

    public abstract boolean getSucceeded();

    private l6f() {
    }
}
