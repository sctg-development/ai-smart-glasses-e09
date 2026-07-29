package defpackage;

import com.blankj.utilcode.util.f;
import defpackage.js0;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class js0<T, U extends js0<T, U>> {
    public boolean C;
    public long d;
    public Thread e;
    public boolean f;
    public CharSequence m;
    public final List<T> b = new lnh();
    public final List<Throwable> c = new lnh();
    public final CountDownLatch a = new CountDownLatch(1);

    @iya
    public static String valueAndClass(@h1b Object o) {
        if (o == null) {
            return "null";
        }
        return o + " (class: " + o.getClass().getSimpleName() + wja.d;
    }

    @iya
    public abstract U a();

    @iya
    public final U assertComplete() {
        long j = this.d;
        if (j == 0) {
            throw b("Not completed");
        }
        if (j <= 1) {
            return this;
        }
        throw b("Multiple completions: " + j);
    }

    @iya
    public final U assertEmpty() {
        return (U) a().assertNoValues().assertNoErrors().assertNotComplete();
    }

    @iya
    public final U assertError(@iya Throwable th) {
        return (U) assertError(io6.equalsWith(th), true);
    }

    @SafeVarargs
    @iya
    public final U assertFailure(@iya Class<? extends Throwable> cls, @iya T... tArr) {
        return (U) a().assertValues(tArr).assertError(cls).assertNotComplete();
    }

    @iya
    public final U assertNoErrors() {
        if (this.c.size() == 0) {
            return this;
        }
        throw b("Error(s) present: " + this.c);
    }

    @iya
    public final U assertNoValues() {
        return (U) assertValueCount(0);
    }

    @iya
    public final U assertNotComplete() {
        long j = this.d;
        if (j == 1) {
            throw b("Completed!");
        }
        if (j <= 1) {
            return this;
        }
        throw b("Multiple completions: " + j);
    }

    @SafeVarargs
    @iya
    public final U assertResult(@iya T... tArr) {
        return (U) a().assertValues(tArr).assertNoErrors().assertComplete();
    }

    @iya
    public final U assertValue(@iya T value) {
        if (this.b.size() != 1) {
            throw b("\nexpected: " + valueAndClass(value) + "\ngot: " + this.b);
        }
        T t = this.b.get(0);
        if (Objects.equals(value, t)) {
            return this;
        }
        throw b("\nexpected: " + valueAndClass(value) + "\ngot: " + valueAndClass(t));
    }

    @iya
    public final U assertValueAt(int index, @iya T value) {
        int size = this.b.size();
        if (size == 0) {
            throw b("No values");
        }
        if (index < 0 || index >= size) {
            throw b("Index " + index + " is out of range [0, " + size + wja.d);
        }
        T t = this.b.get(index);
        if (Objects.equals(value, t)) {
            return this;
        }
        throw b("\nexpected: " + valueAndClass(value) + "\ngot: " + valueAndClass(t) + "; Value at position " + index + " differ");
    }

    @iya
    public final U assertValueCount(int count) {
        int size = this.b.size();
        if (size == count) {
            return this;
        }
        throw b("\nexpected: " + count + "\ngot: " + size + "; Value counts differ");
    }

    @iya
    public final U assertValueSequence(@iya Iterable<? extends T> sequence) {
        boolean zHasNext;
        boolean zHasNext2;
        Iterator<T> it = this.b.iterator();
        Iterator<? extends T> it2 = sequence.iterator();
        int i = 0;
        while (true) {
            zHasNext = it2.hasNext();
            zHasNext2 = it.hasNext();
            if (!zHasNext2 || !zHasNext) {
                break;
            }
            T next = it2.next();
            T next2 = it.next();
            if (!Objects.equals(next, next2)) {
                throw b("\nexpected: " + valueAndClass(next) + "\ngot: " + valueAndClass(next2) + "; Value at position " + i + " differ");
            }
            i++;
        }
        if (zHasNext2) {
            throw b("More values received than expected (" + i + wja.d);
        }
        if (!zHasNext) {
            return this;
        }
        throw b("Fewer values received than expected (" + i + wja.d);
    }

    @SafeVarargs
    @iya
    public final U assertValues(@iya T... values) {
        int size = this.b.size();
        if (size != values.length) {
            throw b("\nexpected: " + values.length + f.z + Arrays.toString(values) + "\ngot: " + size + f.z + this.b + "; Value count differs");
        }
        for (int i = 0; i < size; i++) {
            T t = this.b.get(i);
            T t2 = values[i];
            if (!Objects.equals(t2, t)) {
                throw b("\nexpected: " + valueAndClass(t2) + "\ngot: " + valueAndClass(t) + "; Value at position " + i + " differ");
            }
        }
        return this;
    }

    @SafeVarargs
    @iya
    public final U assertValuesOnly(@iya T... tArr) {
        return (U) a().assertValues(tArr).assertNoErrors().assertNotComplete();
    }

    @iya
    public final U await() throws InterruptedException {
        if (this.a.getCount() == 0) {
            return this;
        }
        this.a.await();
        return this;
    }

    @iya
    public final U awaitCount(int atLeast) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (System.currentTimeMillis() - jCurrentTimeMillis < 5000) {
            if (this.a.getCount() == 0 || this.b.size() >= atLeast) {
                return this;
            }
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        this.C = true;
        return this;
    }

    @iya
    public final U awaitDone(long time, @iya TimeUnit unit) {
        try {
            if (!this.a.await(time, unit)) {
                this.C = true;
                dispose();
            }
            return this;
        } catch (InterruptedException e) {
            dispose();
            throw bz4.wrapOrThrow(e);
        }
    }

    @iya
    public final AssertionError b(@iya String message) {
        StringBuilder sb = new StringBuilder(message.length() + 64);
        sb.append(message);
        sb.append(" (");
        sb.append("latch = ");
        sb.append(this.a.getCount());
        sb.append(", ");
        sb.append("values = ");
        sb.append(this.b.size());
        sb.append(", ");
        sb.append("errors = ");
        sb.append(this.c.size());
        sb.append(", ");
        sb.append("completions = ");
        sb.append(this.d);
        if (this.C) {
            sb.append(", timeout!");
        }
        if (isDisposed()) {
            sb.append(", disposed!");
        }
        CharSequence charSequence = this.m;
        if (charSequence != null) {
            sb.append(", tag = ");
            sb.append(charSequence);
        }
        sb.append(')');
        AssertionError assertionError = new AssertionError(sb.toString());
        if (!this.c.isEmpty()) {
            if (this.c.size() == 1) {
                assertionError.initCause(this.c.get(0));
            } else {
                assertionError.initCause(new an2(this.c));
            }
        }
        return assertionError;
    }

    public abstract void dispose();

    public abstract boolean isDisposed();

    @iya
    public final List<T> values() {
        return this.b;
    }

    @iya
    public final U withTag(@h1b CharSequence tag) {
        this.m = tag;
        return this;
    }

    @iya
    public final U assertError(@iya Class<? extends Throwable> cls) {
        return (U) assertError(io6.isInstanceOf(cls), true);
    }

    @iya
    public final U assertError(@iya tqc<Throwable> tqcVar) {
        return (U) assertError(tqcVar, false);
    }

    public final boolean await(long time, @iya TimeUnit unit) throws InterruptedException {
        boolean z = this.a.getCount() == 0 || this.a.await(time, unit);
        this.C = !z;
        return z;
    }

    @iya
    private U assertError(@iya tqc<Throwable> errorPredicate, boolean exact) {
        int size = this.c.size();
        if (size != 0) {
            Iterator<Throwable> it = this.c.iterator();
            while (it.hasNext()) {
                try {
                    if (errorPredicate.test(it.next())) {
                        if (size == 1) {
                            return this;
                        }
                        if (exact) {
                            throw b("Error present but other errors as well");
                        }
                        throw b("One error passed the predicate but other errors are present as well");
                    }
                } catch (Throwable th) {
                    throw bz4.wrapOrThrow(th);
                }
            }
            if (exact) {
                throw b("Error not present");
            }
            throw b("No error(s) passed the predicate");
        }
        throw b("No errors");
    }

    @iya
    public final U assertValue(@iya tqc<T> valuePredicate) {
        assertValueAt(0, (tqc) valuePredicate);
        if (this.b.size() <= 1) {
            return this;
        }
        throw b("The first value passed the predicate but this consumer received more than one value");
    }

    @iya
    public final U assertValueAt(int index, @iya tqc<T> valuePredicate) {
        int size = this.b.size();
        if (size == 0) {
            throw b("No values");
        }
        if (index >= 0 && index < size) {
            T t = this.b.get(index);
            try {
                if (valuePredicate.test(t)) {
                    return this;
                }
                throw b("Value " + valueAndClass(t) + " at position " + index + " did not pass the predicate");
            } catch (Throwable th) {
                throw bz4.wrapOrThrow(th);
            }
        }
        throw b("Index " + index + " is out of range [0, " + size + wja.d);
    }
}
