package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public abstract class uff {
    public static final boolean a = false;

    public static class b extends uff {
        public volatile RuntimeException b;

        public b() {
            super();
        }

        @Override // defpackage.uff
        public void setRecycled(boolean z) {
            if (z) {
                this.b = new RuntimeException("Released");
            } else {
                this.b = null;
            }
        }

        @Override // defpackage.uff
        public void throwIfRecycled() {
            if (this.b != null) {
                throw new IllegalStateException("Already released", this.b);
            }
        }
    }

    public static class c extends uff {
        public volatile boolean b;

        public c() {
            super();
        }

        @Override // defpackage.uff
        public void setRecycled(boolean z) {
            this.b = z;
        }

        @Override // defpackage.uff
        public void throwIfRecycled() {
            if (this.b) {
                throw new IllegalStateException("Already released");
            }
        }
    }

    @kya
    public static uff newInstance() {
        return new c();
    }

    public abstract void setRecycled(boolean z);

    public abstract void throwIfRecycled();

    private uff() {
    }
}
