package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@np4
public final class lz7 {

    public static class b {
        public final yf9 a;
        public boolean b;

        public <E> kz7<E> build() {
            if (!this.b) {
                this.a.weakKeys();
            }
            return new d(this.a);
        }

        public b concurrencyLevel(int concurrencyLevel) {
            this.a.concurrencyLevel(concurrencyLevel);
            return this;
        }

        public b strong() {
            this.b = true;
            return this;
        }

        @g17("java.lang.ref.WeakReference")
        public b weak() {
            this.b = false;
            return this;
        }

        private b() {
            this.a = new yf9();
            this.b = true;
        }
    }

    public static class c<E> implements bn6<E, E> {
        public final kz7<E> a;

        public c(kz7<E> interner) {
            this.a = interner;
        }

        @Override // defpackage.bn6
        public E apply(E input) {
            return this.a.intern(input);
        }

        @Override // defpackage.bn6
        public boolean equals(@tv1 Object other) {
            if (other instanceof c) {
                return this.a.equals(((c) other).a);
            }
            return false;
        }

        public int hashCode() {
            return this.a.hashCode();
        }
    }

    @nkh
    public static final class d<E> implements kz7<E> {

        @nkh
        public final zf9<E, yf9.a, ?, ?> a;

        @Override // defpackage.kz7
        public E intern(E e) {
            E e2;
            do {
                zf9.j jVarE = this.a.e(e);
                if (jVarE != null && (e2 = (E) jVarE.getKey()) != null) {
                    return e2;
                }
            } while (this.a.putIfAbsent(e, yf9.a.VALUE) != null);
            return e;
        }

        private d(yf9 mapMaker) {
            this.a = zf9.d(mapMaker.f(mw4.equals()));
        }
    }

    private lz7() {
    }

    public static <E> bn6<E, E> asFunction(kz7<E> interner) {
        return new c((kz7) bqc.checkNotNull(interner));
    }

    public static b newBuilder() {
        return new b();
    }

    public static <E> kz7<E> newStrongInterner() {
        return newBuilder().strong().build();
    }

    @g17("java.lang.ref.WeakReference")
    public static <E> kz7<E> newWeakInterner() {
        return newBuilder().weak().build();
    }
}
