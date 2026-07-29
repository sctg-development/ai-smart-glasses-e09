package defpackage;

import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
@d17
@vp4
public abstract class rz2<A, B> implements bn6<A, B> {
    public final boolean a;

    @tv1
    @zpd
    @jm8
    public transient rz2<B, A> b;

    public class a implements Iterable<B> {
        public final /* synthetic */ Iterable a;
        public final /* synthetic */ rz2 b;

        /* JADX INFO: renamed from: rz2$a$a, reason: collision with other inner class name */
        public class C0635a implements Iterator<B> {
            public final Iterator<? extends A> a;

            public C0635a() {
                this.a = a.this.a.iterator();
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a.hasNext();
            }

            @Override // java.util.Iterator
            public B next() {
                return (B) a.this.b.convert(this.a.next());
            }

            @Override // java.util.Iterator
            public void remove() {
                this.a.remove();
            }
        }

        public a(final rz2 this$0, final Iterable val$fromIterable) {
            this.a = val$fromIterable;
            this.b = this$0;
        }

        @Override // java.lang.Iterable
        public Iterator<B> iterator() {
            return new C0635a();
        }
    }

    public static final class b<A, B, C> extends rz2<A, C> implements Serializable {
        private static final long serialVersionUID = 0;
        public final rz2<A, B> c;
        public final rz2<B, C> d;

        public b(rz2<A, B> first, rz2<B, C> second) {
            this.c = first;
            this.d = second;
        }

        @Override // defpackage.rz2
        @tv1
        public A a(@tv1 C c) {
            return (A) this.c.a(this.d.a(c));
        }

        @Override // defpackage.rz2
        @tv1
        public C b(@tv1 A a) {
            return (C) this.d.b(this.c.b(a));
        }

        @Override // defpackage.rz2
        public A d(C c) {
            throw new AssertionError();
        }

        @Override // defpackage.rz2
        public C e(A a) {
            throw new AssertionError();
        }

        @Override // defpackage.rz2, defpackage.bn6
        public boolean equals(@tv1 Object object) {
            if (!(object instanceof b)) {
                return false;
            }
            b bVar = (b) object;
            return this.c.equals(bVar.c) && this.d.equals(bVar.d);
        }

        public int hashCode() {
            return (this.c.hashCode() * 31) + this.d.hashCode();
        }

        public String toString() {
            return this.c + ".andThen(" + this.d + wja.d;
        }
    }

    public static final class c<A, B> extends rz2<A, B> implements Serializable {
        public final bn6<? super A, ? extends B> c;
        public final bn6<? super B, ? extends A> d;

        public /* synthetic */ c(bn6 bn6Var, bn6 bn6Var2, a aVar) {
            this(bn6Var, bn6Var2);
        }

        @Override // defpackage.rz2
        public A d(B b) {
            return this.d.apply(b);
        }

        @Override // defpackage.rz2
        public B e(A a) {
            return this.c.apply(a);
        }

        @Override // defpackage.rz2, defpackage.bn6
        public boolean equals(@tv1 Object object) {
            if (!(object instanceof c)) {
                return false;
            }
            c cVar = (c) object;
            return this.c.equals(cVar.c) && this.d.equals(cVar.d);
        }

        public int hashCode() {
            return (this.c.hashCode() * 31) + this.d.hashCode();
        }

        public String toString() {
            return "Converter.from(" + this.c + ", " + this.d + wja.d;
        }

        private c(bn6<? super A, ? extends B> forwardFunction, bn6<? super B, ? extends A> backwardFunction) {
            this.c = (bn6) bqc.checkNotNull(forwardFunction);
            this.d = (bn6) bqc.checkNotNull(backwardFunction);
        }
    }

    public static final class d<T> extends rz2<T, T> implements Serializable {
        public static final rz2<?, ?> c = new d();
        private static final long serialVersionUID = 0;

        private d() {
        }

        private Object readResolve() {
            return c;
        }

        @Override // defpackage.rz2
        public <S> rz2<T, S> c(rz2<T, S> otherConverter) {
            return (rz2) bqc.checkNotNull(otherConverter, "otherConverter");
        }

        @Override // defpackage.rz2
        public T d(T t) {
            return t;
        }

        @Override // defpackage.rz2
        public T e(T t) {
            return t;
        }

        public String toString() {
            return "Converter.identity()";
        }

        @Override // defpackage.rz2
        public d<T> reverse() {
            return this;
        }
    }

    public static final class e<A, B> extends rz2<B, A> implements Serializable {
        private static final long serialVersionUID = 0;
        public final rz2<A, B> c;

        public e(rz2<A, B> original) {
            this.c = original;
        }

        @Override // defpackage.rz2
        @tv1
        public B a(@tv1 A a) {
            return this.c.b(a);
        }

        @Override // defpackage.rz2
        @tv1
        public A b(@tv1 B b) {
            return this.c.a(b);
        }

        @Override // defpackage.rz2
        public B d(A a) {
            throw new AssertionError();
        }

        @Override // defpackage.rz2
        public A e(B b) {
            throw new AssertionError();
        }

        @Override // defpackage.rz2, defpackage.bn6
        public boolean equals(@tv1 Object object) {
            if (object instanceof e) {
                return this.c.equals(((e) object).c);
            }
            return false;
        }

        public int hashCode() {
            return ~this.c.hashCode();
        }

        @Override // defpackage.rz2
        public rz2<A, B> reverse() {
            return this.c;
        }

        public String toString() {
            return this.c + ".reverse()";
        }
    }

    public rz2() {
        this(true);
    }

    public static <A, B> rz2<A, B> from(bn6<? super A, ? extends B> forwardFunction, bn6<? super B, ? extends A> backwardFunction) {
        return new c(forwardFunction, backwardFunction, null);
    }

    public static <T> rz2<T, T> identity() {
        return (d) d.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @tv1
    private A unsafeDoBackward(@tv1 B b2) {
        return (A) d(y1b.a(b2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @tv1
    private B unsafeDoForward(@tv1 A a2) {
        return (B) e(y1b.a(a2));
    }

    @tv1
    public A a(@tv1 B b2) {
        if (!this.a) {
            return unsafeDoBackward(b2);
        }
        if (b2 == null) {
            return null;
        }
        return (A) bqc.checkNotNull(d(b2));
    }

    public final <C> rz2<A, C> andThen(rz2<B, C> secondConverter) {
        return c(secondConverter);
    }

    @Override // defpackage.bn6
    @Deprecated
    @xp7(replacement = "this.convert(a)")
    public final B apply(A a2) {
        return convert(a2);
    }

    @tv1
    public B b(@tv1 A a2) {
        if (!this.a) {
            return unsafeDoForward(a2);
        }
        if (a2 == null) {
            return null;
        }
        return (B) bqc.checkNotNull(e(a2));
    }

    public <C> rz2<A, C> c(rz2<B, C> secondConverter) {
        return new b(this, (rz2) bqc.checkNotNull(secondConverter));
    }

    @tv1
    public final B convert(@tv1 A a2) {
        return b(a2);
    }

    public Iterable<B> convertAll(Iterable<? extends A> fromIterable) {
        bqc.checkNotNull(fromIterable, "fromIterable");
        return new a(this, fromIterable);
    }

    @de6
    public abstract A d(B b2);

    @de6
    public abstract B e(A a2);

    @Override // defpackage.bn6
    public boolean equals(@tv1 Object object) {
        return super.equals(object);
    }

    @wv1
    public rz2<B, A> reverse() {
        rz2<B, A> rz2Var = this.b;
        if (rz2Var != null) {
            return rz2Var;
        }
        e eVar = new e(this);
        this.b = eVar;
        return eVar;
    }

    public rz2(boolean handleNullAutomatically) {
        this.a = handleNullAutomatically;
    }
}
