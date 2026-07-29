package defpackage;

import com.blankj.utilcode.util.f;
import defpackage.is0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public abstract class is0<T, U extends is0<T, U>> implements p84 {
    public int C;
    public CharSequence F;
    public boolean H;
    public long d;
    public Thread e;
    public boolean f;
    public int m;
    public final List<T> b = new mnh();
    public final List<Throwable> c = new mnh();
    public final CountDownLatch a = new CountDownLatch(1);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static abstract class b implements Runnable {
        public static final b a;
        public static final b b;
        public static final b c;
        public static final b d;
        public static final b e;
        public static final b f;
        public static final /* synthetic */ b[] m;

        public static enum a extends b {
            public a(String str, int i) {
                super(str, i);
            }

            @Override // is0.b, java.lang.Runnable
            public void run() {
            }
        }

        /* JADX INFO: renamed from: is0$b$b, reason: collision with other inner class name */
        public static enum C0429b extends b {
            public C0429b(String str, int i) {
                super(str, i);
            }

            @Override // is0.b, java.lang.Runnable
            public void run() {
                Thread.yield();
            }
        }

        public static enum c extends b {
            public c(String str, int i) {
                super(str, i);
            }

            @Override // is0.b, java.lang.Runnable
            public void run() {
                b.a(1);
            }
        }

        public static enum d extends b {
            public d(String str, int i) {
                super(str, i);
            }

            @Override // is0.b, java.lang.Runnable
            public void run() {
                b.a(10);
            }
        }

        public static enum e extends b {
            public e(String str, int i) {
                super(str, i);
            }

            @Override // is0.b, java.lang.Runnable
            public void run() {
                b.a(100);
            }
        }

        public static enum f extends b {
            public f(String str, int i) {
                super(str, i);
            }

            @Override // is0.b, java.lang.Runnable
            public void run() {
                b.a(1000);
            }
        }

        static {
            a aVar = new a("SPIN", 0);
            a = aVar;
            C0429b c0429b = new C0429b("YIELD", 1);
            b = c0429b;
            c cVar = new c("SLEEP_1MS", 2);
            c = cVar;
            d dVar = new d("SLEEP_10MS", 3);
            d = dVar;
            e eVar = new e("SLEEP_100MS", 4);
            e = eVar;
            f fVar = new f("SLEEP_1000MS", 5);
            f = fVar;
            m = new b[]{aVar, c0429b, cVar, dVar, eVar, fVar};
        }

        private b(String str, int i) {
            super(str, i);
        }

        public static void a(int i) {
            try {
                Thread.sleep(i);
            } catch (InterruptedException e2) {
                throw new RuntimeException(e2);
            }
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) m.clone();
        }

        @Override // java.lang.Runnable
        public abstract void run();
    }

    public static String valueAndClass(Object obj) {
        if (obj == null) {
            return "null";
        }
        return obj + " (class: " + obj.getClass().getSimpleName() + wja.d;
    }

    public final AssertionError a(String str) {
        StringBuilder sb = new StringBuilder(str.length() + 64);
        sb.append(str);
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
        if (this.H) {
            sb.append(", timeout!");
        }
        if (isDisposed()) {
            sb.append(", disposed!");
        }
        CharSequence charSequence = this.F;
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
                assertionError.initCause(new zm2(this.c));
            }
        }
        return assertionError;
    }

    public final U assertComplete() {
        long j = this.d;
        if (j == 0) {
            throw a("Not completed");
        }
        if (j <= 1) {
            return this;
        }
        throw a("Multiple completions: " + j);
    }

    public final U assertEmpty() {
        return (U) assertSubscribed().assertNoValues().assertNoErrors().assertNotComplete();
    }

    public final U assertError(Throwable th) {
        return (U) assertError(ho6.equalsWith(th));
    }

    public final U assertErrorMessage(String str) {
        int size = this.c.size();
        if (size == 0) {
            throw a("No errors");
        }
        if (size != 1) {
            throw a("Multiple errors");
        }
        String message = this.c.get(0).getMessage();
        if (d3b.equals(str, message)) {
            return this;
        }
        throw a("Error message differs; exptected: " + str + " but was: " + message);
    }

    public final U assertFailure(Class<? extends Throwable> cls, T... tArr) {
        return (U) assertSubscribed().assertValues(tArr).assertError(cls).assertNotComplete();
    }

    public final U assertFailureAndMessage(Class<? extends Throwable> cls, String str, T... tArr) {
        return (U) assertSubscribed().assertValues(tArr).assertError(cls).assertErrorMessage(str).assertNotComplete();
    }

    public final U assertNever(T t) {
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            if (d3b.equals(this.b.get(i), t)) {
                throw a("Value at position " + i + " is equal to " + valueAndClass(t) + "; Expected them to be different");
            }
        }
        return this;
    }

    public final U assertNoErrors() {
        if (this.c.size() == 0) {
            return this;
        }
        throw a("Error(s) present: " + this.c);
    }

    public final U assertNoTimeout() {
        if (this.H) {
            throw a("Timeout?!");
        }
        return this;
    }

    public final U assertNoValues() {
        return (U) assertValueCount(0);
    }

    public final U assertNotComplete() {
        long j = this.d;
        if (j == 1) {
            throw a("Completed!");
        }
        if (j <= 1) {
            return this;
        }
        throw a("Multiple completions: " + j);
    }

    public abstract U assertNotSubscribed();

    public final U assertNotTerminated() {
        if (this.a.getCount() != 0) {
            return this;
        }
        throw a("Subscriber terminated!");
    }

    public final U assertResult(T... tArr) {
        return (U) assertSubscribed().assertValues(tArr).assertNoErrors().assertComplete();
    }

    public abstract U assertSubscribed();

    public final U assertTerminated() {
        if (this.a.getCount() != 0) {
            throw a("Subscriber still running!");
        }
        long j = this.d;
        if (j > 1) {
            throw a("Terminated with multiple completions: " + j);
        }
        int size = this.c.size();
        if (size > 1) {
            throw a("Terminated with multiple errors: " + size);
        }
        if (j == 0 || size == 0) {
            return this;
        }
        throw a("Terminated with multiple completions and errors: " + j);
    }

    public final U assertTimeout() {
        if (this.H) {
            return this;
        }
        throw a("No timeout?!");
    }

    public final U assertValue(T t) {
        if (this.b.size() != 1) {
            throw a("expected: " + valueAndClass(t) + " but was: " + this.b);
        }
        T t2 = this.b.get(0);
        if (d3b.equals(t, t2)) {
            return this;
        }
        throw a("expected: " + valueAndClass(t) + " but was: " + valueAndClass(t2));
    }

    public final U assertValueAt(int i, T t) {
        int size = this.b.size();
        if (size == 0) {
            throw a("No values");
        }
        if (i >= size) {
            throw a("Invalid index: " + i);
        }
        T t2 = this.b.get(i);
        if (d3b.equals(t, t2)) {
            return this;
        }
        throw a("expected: " + valueAndClass(t) + " but was: " + valueAndClass(t2));
    }

    public final U assertValueCount(int i) {
        int size = this.b.size();
        if (size == i) {
            return this;
        }
        throw a("Value counts differ; expected: " + i + " but was: " + size);
    }

    public final U assertValueSequence(Iterable<? extends T> iterable) {
        boolean zHasNext;
        boolean zHasNext2;
        Iterator<T> it = this.b.iterator();
        Iterator<? extends T> it2 = iterable.iterator();
        int i = 0;
        while (true) {
            zHasNext = it2.hasNext();
            zHasNext2 = it.hasNext();
            if (!zHasNext2 || !zHasNext) {
                break;
            }
            T next = it2.next();
            T next2 = it.next();
            if (!d3b.equals(next, next2)) {
                throw a("Values at position " + i + " differ; expected: " + valueAndClass(next) + " but was: " + valueAndClass(next2));
            }
            i++;
        }
        if (zHasNext2) {
            throw a("More values received than expected (" + i + wja.d);
        }
        if (!zHasNext) {
            return this;
        }
        throw a("Fewer values received than expected (" + i + wja.d);
    }

    public final U assertValueSequenceOnly(Iterable<? extends T> iterable) {
        return (U) assertSubscribed().assertValueSequence(iterable).assertNoErrors().assertNotComplete();
    }

    public final U assertValueSet(Collection<? extends T> collection) {
        if (collection.isEmpty()) {
            assertNoValues();
            return this;
        }
        for (T t : this.b) {
            if (!collection.contains(t)) {
                throw a("Value not in the expected collection: " + valueAndClass(t));
            }
        }
        return this;
    }

    public final U assertValueSetOnly(Collection<? extends T> collection) {
        return (U) assertSubscribed().assertValueSet(collection).assertNoErrors().assertNotComplete();
    }

    public final U assertValues(T... tArr) {
        int size = this.b.size();
        if (size != tArr.length) {
            throw a("Value count differs; expected: " + tArr.length + f.z + Arrays.toString(tArr) + " but was: " + size + f.z + this.b);
        }
        for (int i = 0; i < size; i++) {
            T t = this.b.get(i);
            T t2 = tArr[i];
            if (!d3b.equals(t2, t)) {
                throw a("Values at position " + i + " differ; expected: " + valueAndClass(t2) + " but was: " + valueAndClass(t));
            }
        }
        return this;
    }

    public final U assertValuesOnly(T... tArr) {
        return (U) assertSubscribed().assertValues(tArr).assertNoErrors().assertNotComplete();
    }

    public final U await() throws InterruptedException {
        if (this.a.getCount() == 0) {
            return this;
        }
        this.a.await();
        return this;
    }

    public final U awaitCount(int i) {
        return (U) awaitCount(i, b.d, 5000L);
    }

    public final U awaitDone(long j, TimeUnit timeUnit) {
        try {
            if (!this.a.await(j, timeUnit)) {
                this.H = true;
                dispose();
            }
            return this;
        } catch (InterruptedException e) {
            dispose();
            throw az4.wrapOrThrow(e);
        }
    }

    public final boolean awaitTerminalEvent() {
        try {
            await();
            return true;
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    public final U clearTimeout() {
        this.H = false;
        return this;
    }

    public final long completions() {
        return this.d;
    }

    public final int errorCount() {
        return this.c.size();
    }

    public final List<Throwable> errors() {
        return this.c;
    }

    public final List<List<Object>> getEvents() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(values());
        arrayList.add(errors());
        ArrayList arrayList2 = new ArrayList();
        for (long j = 0; j < this.d; j++) {
            arrayList2.add(pza.createOnComplete());
        }
        arrayList.add(arrayList2);
        return arrayList;
    }

    public final boolean isTerminated() {
        return this.a.getCount() == 0;
    }

    public final boolean isTimeout() {
        return this.H;
    }

    public final Thread lastThread() {
        return this.e;
    }

    public final int valueCount() {
        return this.b.size();
    }

    public final List<T> values() {
        return this.b;
    }

    public final U withTag(CharSequence charSequence) {
        this.F = charSequence;
        return this;
    }

    public final U assertError(Class<? extends Throwable> cls) {
        return (U) assertError(ho6.isInstanceOf(cls));
    }

    public final U awaitCount(int i, Runnable runnable) {
        return (U) awaitCount(i, runnable, 5000L);
    }

    public final U assertError(sqc<Throwable> sqcVar) {
        int size = this.c.size();
        if (size != 0) {
            Iterator<Throwable> it = this.c.iterator();
            while (it.hasNext()) {
                try {
                    if (sqcVar.test(it.next())) {
                        if (size == 1) {
                            return this;
                        }
                        throw a("Error present but other errors as well");
                    }
                } catch (Exception e) {
                    throw az4.wrapOrThrow(e);
                }
            }
            throw a("Error not present");
        }
        throw a("No errors");
    }

    public final boolean await(long j, TimeUnit timeUnit) throws InterruptedException {
        boolean z = this.a.getCount() == 0 || this.a.await(j, timeUnit);
        this.H = !z;
        return z;
    }

    public final U awaitCount(int i, Runnable runnable, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        while (true) {
            if (j > 0 && System.currentTimeMillis() - jCurrentTimeMillis >= j) {
                this.H = true;
                break;
            }
            if (this.a.getCount() == 0 || this.b.size() >= i) {
                break;
            }
            runnable.run();
        }
        return this;
    }

    public final boolean awaitTerminalEvent(long j, TimeUnit timeUnit) {
        try {
            return await(j, timeUnit);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return false;
        }
    }

    public final U assertFailure(sqc<Throwable> sqcVar, T... tArr) {
        return (U) assertSubscribed().assertValues(tArr).assertError(sqcVar).assertNotComplete();
    }

    public final U assertNever(sqc<? super T> sqcVar) {
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            try {
                if (sqcVar.test(this.b.get(i))) {
                    throw a("Value at position " + i + " matches predicate " + sqcVar.toString() + ", which was not expected.");
                }
            } catch (Exception e) {
                throw az4.wrapOrThrow(e);
            }
        }
        return this;
    }

    public final U assertValue(sqc<T> sqcVar) {
        assertValueAt(0, (sqc) sqcVar);
        if (this.b.size() <= 1) {
            return this;
        }
        throw a("Value present but other values as well");
    }

    public final U assertValueAt(int i, sqc<T> sqcVar) {
        if (this.b.size() != 0) {
            if (i < this.b.size()) {
                try {
                    if (sqcVar.test(this.b.get(i))) {
                        return this;
                    }
                    throw a("Value not present");
                } catch (Exception e) {
                    throw az4.wrapOrThrow(e);
                }
            }
            throw a("Invalid index: " + i);
        }
        throw a("No values");
    }
}
