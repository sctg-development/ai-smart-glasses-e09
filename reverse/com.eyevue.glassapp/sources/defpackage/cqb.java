package defpackage;

import java.io.Serializable;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
@d17(serializable = true)
@ma4("Use Optional.of(value) or Optional.absent()")
@vp4
public abstract class cqb<T> implements Serializable {
    private static final long serialVersionUID = 0;

    public class a implements Iterable<T> {
        public final /* synthetic */ Iterable a;

        /* JADX INFO: renamed from: cqb$a$a, reason: collision with other inner class name */
        public class C0302a extends c2<T> {
            public final Iterator<? extends cqb<? extends T>> c;

            public C0302a() {
                this.c = (Iterator) bqc.checkNotNull(a.this.a.iterator());
            }

            @Override // defpackage.c2
            @tv1
            public T a() {
                while (this.c.hasNext()) {
                    cqb<? extends T> next = this.c.next();
                    if (next.isPresent()) {
                        return next.get();
                    }
                }
                return b();
            }
        }

        public a(final Iterable val$optionals) {
            this.a = val$optionals;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return new C0302a();
        }
    }

    public static <T> cqb<T> absent() {
        return q.a();
    }

    public static <T> cqb<T> fromNullable(@tv1 T nullableReference) {
        return nullableReference == null ? absent() : new tsc(nullableReference);
    }

    public static <T> cqb<T> of(T reference) {
        return new tsc(bqc.checkNotNull(reference));
    }

    public static <T> Iterable<T> presentInstances(final Iterable<? extends cqb<? extends T>> optionals) {
        bqc.checkNotNull(optionals);
        return new a(optionals);
    }

    public abstract Set<T> asSet();

    public abstract boolean equals(@tv1 Object object);

    public abstract T get();

    public abstract int hashCode();

    public abstract boolean isPresent();

    public abstract cqb<T> or(cqb<? extends T> secondChoice);

    public abstract T or(T defaultValue);

    public abstract T or(qqf<? extends T> supplier);

    @tv1
    public abstract T orNull();

    public abstract String toString();

    public abstract <V> cqb<V> transform(bn6<? super T, V> function);
}
