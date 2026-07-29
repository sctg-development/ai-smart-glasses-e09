package defpackage;

import java.io.Closeable;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
@kp4
@i48
@ma4("Use ClosingFuture.from(Futures.immediate*Future)")
public final class s32<V> {
    public static final uo8 d = new uo8(s32.class);
    public final AtomicReference<w> a;
    public final m b;
    public final na6<V> c;

    public class a implements Runnable {
        public final /* synthetic */ y a;
        public final /* synthetic */ s32 b;

        public a(final s32 this$0, final y val$consumer) {
            this.a = val$consumer;
            this.b = this$0;
        }

        @Override // java.lang.Runnable
        public void run() {
            s32.provideValueAndCloser(this.a, this.b);
        }
    }

    public class b implements Callable<V> {
        public final /* synthetic */ n a;
        public final /* synthetic */ m b;

        public b(final n val$callable, final m val$closeables) {
            this.a = val$callable;
            this.b = val$closeables;
        }

        @Override // java.util.concurrent.Callable
        @hzb
        public V call() throws Exception {
            return (V) this.a.call(this.b.a);
        }

        public String toString() {
            return this.a.toString();
        }
    }

    public class c implements g90<V> {
        public final /* synthetic */ k a;
        public final /* synthetic */ m b;

        public c(final k val$callable, final m val$closeables) {
            this.a = val$callable;
            this.b = val$closeables;
        }

        @Override // defpackage.g90
        public lx8<V> call() throws Exception {
            m mVar = new m(null);
            try {
                s32<V> s32VarCall = this.a.call(mVar.a);
                s32VarCall.becomeSubsumedInto(this.b);
                return s32VarCall.c;
            } finally {
                this.b.b(mVar, sia.directExecutor());
            }
        }

        public String toString() {
            return this.a.toString();
        }
    }

    public class d implements to6<AutoCloseable> {
        public final /* synthetic */ Executor b;

        public d(final Executor val$closingExecutor) {
            this.b = val$closingExecutor;
        }

        @Override // defpackage.to6
        public void onFailure(Throwable t) {
        }

        @Override // defpackage.to6
        public void onSuccess(@tv1 AutoCloseable result) {
            s32.this.b.a.eventuallyClose(result, this.b);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [U] */
    public class e<U> implements q90<V, U> {
        public final /* synthetic */ o a;
        public final /* synthetic */ s32 b;

        public e(final s32 this$0, final o val$function) {
            this.a = val$function;
            this.b = this$0;
        }

        @Override // defpackage.q90
        public lx8<U> apply(V input) throws Exception {
            return this.b.b.d(this.a, input);
        }

        public String toString() {
            return this.a.toString();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [U] */
    public class f<U> implements q90<V, U> {
        public final /* synthetic */ l a;
        public final /* synthetic */ s32 b;

        public f(final s32 this$0, final l val$function) {
            this.a = val$function;
            this.b = this$0;
        }

        @Override // defpackage.q90
        public lx8<U> apply(V input) throws Exception {
            return this.b.b.c(this.a, input);
        }

        public String toString() {
            return this.a.toString();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [U] */
    public class g<U> implements l<V, U> {
        public final /* synthetic */ q90 a;

        public g(final q90 val$function) {
            this.a = val$function;
        }

        @Override // s32.l
        public s32<U> apply(u closer, V input) throws Exception {
            return s32.from(this.a.apply(input));
        }
    }

    /* JADX INFO: Add missing generic type declarations: [W, X] */
    public class h<W, X> implements q90<X, W> {
        public final /* synthetic */ o a;
        public final /* synthetic */ s32 b;

        public h(final s32 this$0, final o val$fallback) {
            this.a = val$fallback;
            this.b = this$0;
        }

        public String toString() {
            return this.a.toString();
        }

        /* JADX WARN: Incorrect types in method signature: (TX;)Llx8<TW;>; */
        @Override // defpackage.q90
        public lx8 apply(Throwable exception) throws Exception {
            return this.b.b.d(this.a, exception);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [W, X] */
    public class i<W, X> implements q90<X, W> {
        public final /* synthetic */ l a;
        public final /* synthetic */ s32 b;

        public i(final s32 this$0, final l val$fallback) {
            this.a = val$fallback;
            this.b = this$0;
        }

        public String toString() {
            return this.a.toString();
        }

        /* JADX WARN: Incorrect types in method signature: (TX;)Llx8<TW;>; */
        @Override // defpackage.q90
        public lx8 apply(Throwable exception) throws Exception {
            return this.b.b.c(this.a, exception);
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            s32 s32Var = s32.this;
            w wVar = w.WILL_CLOSE;
            w wVar2 = w.CLOSING;
            s32Var.checkAndUpdateState(wVar, wVar2);
            s32.this.close();
            s32.this.checkAndUpdateState(wVar2, w.CLOSED);
        }
    }

    public interface k<V> {
        s32<V> call(u closer) throws Exception;
    }

    public interface l<T, U> {
        s32<U> apply(u closer, @hzb T input) throws Exception;
    }

    public interface n<V> {
        @hzb
        V call(u closer) throws Exception;
    }

    public interface o<T, U> {
        @hzb
        U apply(u closer, @hzb T input) throws Exception;
    }

    @ma4("Use ClosingFuture.whenAllSucceed() or .whenAllComplete() instead.")
    public static class p {
        public final m a;
        public final boolean b;
        public final qk7<s32<?>> c;

        public class a implements Callable<V> {
            public final /* synthetic */ d a;
            public final /* synthetic */ p b;

            public a(final p this$0, final d val$combiningCallable) {
                this.a = val$combiningCallable;
                this.b = this$0;
            }

            @Override // java.util.concurrent.Callable
            @hzb
            public V call() throws Exception {
                return (V) new v(this.b.c, null).call(this.a, this.b.a);
            }

            public String toString() {
                return this.a.toString();
            }
        }

        public class b implements g90<V> {
            public final /* synthetic */ c a;
            public final /* synthetic */ p b;

            public b(final p this$0, final c val$combiningCallable) {
                this.a = val$combiningCallable;
                this.b = this$0;
            }

            @Override // defpackage.g90
            public lx8<V> call() throws Exception {
                return new v(this.b.c, null).callAsync(this.a, this.b.a);
            }

            public String toString() {
                return this.a.toString();
            }
        }

        public interface c<V> {
            s32<V> call(u closer, v peeker) throws Exception;
        }

        public interface d<V> {
            @hzb
            V call(u closer, v peeker) throws Exception;
        }

        public /* synthetic */ p(boolean z, Iterable iterable, b bVar) {
            this(z, iterable);
        }

        private np6.c<Object> futureCombiner() {
            return this.b ? np6.whenAllSucceed(inputFutures()) : np6.whenAllComplete(inputFutures());
        }

        private qk7<na6<?>> inputFutures() {
            return oa6.from(this.c).transform(new bn6() { // from class: t32
                @Override // defpackage.bn6
                public final Object apply(Object obj) {
                    return s32.b((s32) obj);
                }
            }).toList();
        }

        public <V> s32<V> call(final d<V> combiningCallable, Executor executor) {
            s32<V> s32Var = new s32<>(futureCombiner().call(new a(this, combiningCallable), executor), (b) null);
            s32Var.b.b(this.a, sia.directExecutor());
            return s32Var;
        }

        public <V> s32<V> callAsync(final c<V> combiningCallable, Executor executor) {
            s32<V> s32Var = new s32<>(futureCombiner().callAsync(new b(this, combiningCallable), executor), (b) null);
            s32Var.b.b(this.a, sia.directExecutor());
            return s32Var;
        }

        private p(boolean allMustSucceed, Iterable<? extends s32<?>> inputs) {
            this.a = new m(null);
            this.b = allMustSucceed;
            this.c = qk7.copyOf(inputs);
            Iterator<? extends s32<?>> it = inputs.iterator();
            while (it.hasNext()) {
                it.next().becomeSubsumedInto(this.a);
            }
        }
    }

    public static final class q<V1, V2> extends p {
        public final s32<V1> d;
        public final s32<V2> e;

        /* JADX INFO: Add missing generic type declarations: [U] */
        public class a<U> implements p.d<U> {
            public final /* synthetic */ d a;
            public final /* synthetic */ q b;

            public a(final q this$0, final d val$function) {
                this.a = val$function;
                this.b = this$0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // s32.p.d
            @hzb
            public U call(u uVar, v vVar) throws Exception {
                return (U) this.a.apply(uVar, vVar.getDone(this.b.d), vVar.getDone(this.b.e));
            }

            public String toString() {
                return this.a.toString();
            }
        }

        /* JADX INFO: Add missing generic type declarations: [U] */
        public class b<U> implements p.c<U> {
            public final /* synthetic */ c a;
            public final /* synthetic */ q b;

            public b(final q this$0, final c val$function) {
                this.a = val$function;
                this.b = this$0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // s32.p.c
            public s32<U> call(u closer, v peeker) throws Exception {
                return this.a.apply(closer, peeker.getDone(this.b.d), peeker.getDone(this.b.e));
            }

            public String toString() {
                return this.a.toString();
            }
        }

        public interface c<V1, V2, U> {
            s32<U> apply(u closer, @hzb V1 value1, @hzb V2 value2) throws Exception;
        }

        public interface d<V1, V2, U> {
            @hzb
            U apply(u closer, @hzb V1 value1, @hzb V2 value2) throws Exception;
        }

        public /* synthetic */ q(s32 s32Var, s32 s32Var2, b bVar) {
            this(s32Var, s32Var2);
        }

        public <U> s32<U> call(d<V1, V2, U> dVar, Executor executor) {
            return call(new a(this, dVar), executor);
        }

        public <U> s32<U> callAsync(c<V1, V2, U> cVar, Executor executor) {
            return callAsync(new b(this, cVar), executor);
        }

        private q(s32<V1> future1, s32<V2> future2) {
            super(true, qk7.of((s32<V2>) future1, future2), null);
            this.d = future1;
            this.e = future2;
        }
    }

    public static final class r<V1, V2, V3> extends p {
        public final s32<V1> d;
        public final s32<V2> e;
        public final s32<V3> f;

        /* JADX INFO: Add missing generic type declarations: [U] */
        public class a<U> implements p.d<U> {
            public final /* synthetic */ d a;
            public final /* synthetic */ r b;

            public a(final r this$0, final d val$function) {
                this.a = val$function;
                this.b = this$0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // s32.p.d
            @hzb
            public U call(u uVar, v vVar) throws Exception {
                return (U) this.a.apply(uVar, vVar.getDone(this.b.d), vVar.getDone(this.b.e), vVar.getDone(this.b.f));
            }

            public String toString() {
                return this.a.toString();
            }
        }

        /* JADX INFO: Add missing generic type declarations: [U] */
        public class b<U> implements p.c<U> {
            public final /* synthetic */ c a;
            public final /* synthetic */ r b;

            public b(final r this$0, final c val$function) {
                this.a = val$function;
                this.b = this$0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // s32.p.c
            public s32<U> call(u closer, v peeker) throws Exception {
                return this.a.apply(closer, peeker.getDone(this.b.d), peeker.getDone(this.b.e), peeker.getDone(this.b.f));
            }

            public String toString() {
                return this.a.toString();
            }
        }

        public interface c<V1, V2, V3, U> {
            s32<U> apply(u closer, @hzb V1 value1, @hzb V2 value2, @hzb V3 value3) throws Exception;
        }

        public interface d<V1, V2, V3, U> {
            @hzb
            U apply(u closer, @hzb V1 value1, @hzb V2 value2, @hzb V3 value3) throws Exception;
        }

        public /* synthetic */ r(s32 s32Var, s32 s32Var2, s32 s32Var3, b bVar) {
            this(s32Var, s32Var2, s32Var3);
        }

        public <U> s32<U> call(d<V1, V2, V3, U> dVar, Executor executor) {
            return call(new a(this, dVar), executor);
        }

        public <U> s32<U> callAsync(c<V1, V2, V3, U> cVar, Executor executor) {
            return callAsync(new b(this, cVar), executor);
        }

        private r(s32<V1> future1, s32<V2> future2, s32<V3> future3) {
            super(true, qk7.of((s32<V3>) future1, (s32<V3>) future2, future3), null);
            this.d = future1;
            this.e = future2;
            this.f = future3;
        }
    }

    public static final class s<V1, V2, V3, V4> extends p {
        public final s32<V1> d;
        public final s32<V2> e;
        public final s32<V3> f;
        public final s32<V4> g;

        /* JADX INFO: Add missing generic type declarations: [U] */
        public class a<U> implements p.d<U> {
            public final /* synthetic */ d a;
            public final /* synthetic */ s b;

            public a(final s this$0, final d val$function) {
                this.a = val$function;
                this.b = this$0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // s32.p.d
            @hzb
            public U call(u uVar, v vVar) throws Exception {
                return (U) this.a.apply(uVar, vVar.getDone(this.b.d), vVar.getDone(this.b.e), vVar.getDone(this.b.f), vVar.getDone(this.b.g));
            }

            public String toString() {
                return this.a.toString();
            }
        }

        /* JADX INFO: Add missing generic type declarations: [U] */
        public class b<U> implements p.c<U> {
            public final /* synthetic */ c a;
            public final /* synthetic */ s b;

            public b(final s this$0, final c val$function) {
                this.a = val$function;
                this.b = this$0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // s32.p.c
            public s32<U> call(u closer, v peeker) throws Exception {
                return this.a.apply(closer, peeker.getDone(this.b.d), peeker.getDone(this.b.e), peeker.getDone(this.b.f), peeker.getDone(this.b.g));
            }

            public String toString() {
                return this.a.toString();
            }
        }

        public interface c<V1, V2, V3, V4, U> {
            s32<U> apply(u closer, @hzb V1 value1, @hzb V2 value2, @hzb V3 value3, @hzb V4 value4) throws Exception;
        }

        public interface d<V1, V2, V3, V4, U> {
            @hzb
            U apply(u closer, @hzb V1 value1, @hzb V2 value2, @hzb V3 value3, @hzb V4 value4) throws Exception;
        }

        public /* synthetic */ s(s32 s32Var, s32 s32Var2, s32 s32Var3, s32 s32Var4, b bVar) {
            this(s32Var, s32Var2, s32Var3, s32Var4);
        }

        public <U> s32<U> call(d<V1, V2, V3, V4, U> dVar, Executor executor) {
            return call(new a(this, dVar), executor);
        }

        public <U> s32<U> callAsync(c<V1, V2, V3, V4, U> cVar, Executor executor) {
            return callAsync(new b(this, cVar), executor);
        }

        private s(s32<V1> future1, s32<V2> future2, s32<V3> future3, s32<V4> future4) {
            super(true, qk7.of((s32<V4>) future1, (s32<V4>) future2, (s32<V4>) future3, future4), null);
            this.d = future1;
            this.e = future2;
            this.f = future3;
            this.g = future4;
        }
    }

    public static final class t<V1, V2, V3, V4, V5> extends p {
        public final s32<V1> d;
        public final s32<V2> e;
        public final s32<V3> f;
        public final s32<V4> g;
        public final s32<V5> h;

        /* JADX INFO: Add missing generic type declarations: [U] */
        public class a<U> implements p.d<U> {
            public final /* synthetic */ d a;
            public final /* synthetic */ t b;

            public a(final t this$0, final d val$function) {
                this.a = val$function;
                this.b = this$0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // s32.p.d
            @hzb
            public U call(u uVar, v vVar) throws Exception {
                return (U) this.a.apply(uVar, vVar.getDone(this.b.d), vVar.getDone(this.b.e), vVar.getDone(this.b.f), vVar.getDone(this.b.g), vVar.getDone(this.b.h));
            }

            public String toString() {
                return this.a.toString();
            }
        }

        /* JADX INFO: Add missing generic type declarations: [U] */
        public class b<U> implements p.c<U> {
            public final /* synthetic */ c a;
            public final /* synthetic */ t b;

            public b(final t this$0, final c val$function) {
                this.a = val$function;
                this.b = this$0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // s32.p.c
            public s32<U> call(u closer, v peeker) throws Exception {
                return this.a.apply(closer, peeker.getDone(this.b.d), peeker.getDone(this.b.e), peeker.getDone(this.b.f), peeker.getDone(this.b.g), peeker.getDone(this.b.h));
            }

            public String toString() {
                return this.a.toString();
            }
        }

        public interface c<V1, V2, V3, V4, V5, U> {
            s32<U> apply(u closer, @hzb V1 value1, @hzb V2 value2, @hzb V3 value3, @hzb V4 value4, @hzb V5 value5) throws Exception;
        }

        public interface d<V1, V2, V3, V4, V5, U> {
            @hzb
            U apply(u closer, @hzb V1 value1, @hzb V2 value2, @hzb V3 value3, @hzb V4 value4, @hzb V5 value5) throws Exception;
        }

        public /* synthetic */ t(s32 s32Var, s32 s32Var2, s32 s32Var3, s32 s32Var4, s32 s32Var5, b bVar) {
            this(s32Var, s32Var2, s32Var3, s32Var4, s32Var5);
        }

        public <U> s32<U> call(d<V1, V2, V3, V4, V5, U> dVar, Executor executor) {
            return call(new a(this, dVar), executor);
        }

        public <U> s32<U> callAsync(c<V1, V2, V3, V4, V5, U> cVar, Executor executor) {
            return callAsync(new b(this, cVar), executor);
        }

        private t(s32<V1> future1, s32<V2> future2, s32<V3> future3, s32<V4> future4, s32<V5> future5) {
            super(true, qk7.of((s32<V5>) future1, (s32<V5>) future2, (s32<V5>) future3, (s32<V5>) future4, future5), null);
            this.d = future1;
            this.e = future2;
            this.f = future3;
            this.g = future4;
            this.h = future5;
        }
    }

    public static final class u {

        @zpd
        public final m a;

        public u(m list) {
            this.a = list;
        }

        @vn1
        @hzb
        public <C extends AutoCloseable> C eventuallyClose(@hzb C closeable, Executor closingExecutor) {
            bqc.checkNotNull(closingExecutor);
            if (closeable != null) {
                this.a.b(closeable, closingExecutor);
            }
            return closeable;
        }
    }

    public static final class v {
        public final qk7<s32<?>> a;
        public volatile boolean b;

        public /* synthetic */ v(qk7 qk7Var, b bVar) {
            this(qk7Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @hzb
        public <V> V call(p.d<V> combiner, m closeables) throws Exception {
            this.b = true;
            m mVar = new m(null);
            try {
                return combiner.call(mVar.a, this);
            } finally {
                closeables.b(mVar, sia.directExecutor());
                this.b = false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public <V> na6<V> callAsync(p.c<V> combiner, m closeables) throws Exception {
            this.b = true;
            m mVar = new m(null);
            try {
                s32<V> s32VarCall = combiner.call(mVar.a, this);
                s32VarCall.becomeSubsumedInto(closeables);
                return s32VarCall.c;
            } finally {
                closeables.b(mVar, sia.directExecutor());
                this.b = false;
            }
        }

        @hzb
        public final <D> D getDone(s32<D> s32Var) throws ExecutionException {
            bqc.checkState(this.b);
            bqc.checkArgument(this.a.contains(s32Var));
            return (D) np6.getDone(s32Var.c);
        }

        private v(qk7<s32<?>> futures) {
            this.a = (qk7) bqc.checkNotNull(futures);
        }
    }

    public enum w {
        OPEN,
        SUBSUMED,
        WILL_CLOSE,
        CLOSING,
        CLOSED,
        WILL_CREATE_VALUE_AND_CLOSER
    }

    public static final class x<V> {
        public final s32<? extends V> a;

        public x(s32<? extends V> closingFuture) {
            this.a = (s32) bqc.checkNotNull(closingFuture);
        }

        public void closeAsync() {
            this.a.close();
        }

        @hzb
        public V get() throws ExecutionException {
            return (V) np6.getDone(this.a.c);
        }
    }

    public interface y<V> {
        void accept(x<V> valueAndCloser);
    }

    public /* synthetic */ s32(lx8 lx8Var, b bVar) {
        this(lx8Var);
    }

    public static /* synthetic */ na6 b(s32 s32Var) {
        return s32Var.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void becomeSubsumedInto(m otherCloseables) {
        checkAndUpdateState(w.OPEN, w.SUBSUMED);
        otherCloseables.b(this.b, sia.directExecutor());
    }

    private <X extends Throwable, W extends V> s32<V> catchingAsyncMoreGeneric(Class<X> cls, l<? super X, W> lVar, Executor executor) {
        bqc.checkNotNull(lVar);
        return (s32<V>) derive(this.c.catchingAsync(cls, new i(this, lVar), executor));
    }

    private <X extends Throwable, W extends V> s32<V> catchingMoreGeneric(Class<X> cls, o<? super X, W> oVar, Executor executor) {
        bqc.checkNotNull(oVar);
        return (s32<V>) derive(this.c.catchingAsync(cls, new h(this, oVar), executor));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAndUpdateState(w oldState, w newState) {
        bqc.checkState(compareAndUpdateState(oldState, newState), "Expected state to be %s, but it was %s", oldState, newState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void close() {
        d.a().log(Level.FINER, "closing {0}", this);
        this.b.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void closeQuietly(@tv1 final AutoCloseable closeable, Executor executor) {
        if (closeable == null) {
            return;
        }
        try {
            executor.execute(new Runnable() { // from class: r32
                @Override // java.lang.Runnable
                public final void run() {
                    s32.lambda$closeQuietly$0(closeable);
                }
            });
        } catch (RejectedExecutionException e2) {
            uo8 uo8Var = d;
            Logger loggerA = uo8Var.a();
            Level level = Level.WARNING;
            if (loggerA.isLoggable(level)) {
                uo8Var.a().log(level, String.format("while submitting close to %s; will close inline", executor), (Throwable) e2);
            }
            closeQuietly(closeable, sia.directExecutor());
        }
    }

    private boolean compareAndUpdateState(w oldState, w newState) {
        return fra.a(this.a, oldState, newState);
    }

    private <U> s32<U> derive(na6<U> future) {
        s32<U> s32Var = new s32<>(future);
        becomeSubsumedInto(s32Var.b);
        return s32Var;
    }

    @Deprecated
    public static <C extends AutoCloseable> s32<C> eventuallyClosing(lx8<C> future, final Executor closingExecutor) {
        bqc.checkNotNull(closingExecutor);
        s32<C> s32Var = new s32<>(np6.nonCancellationPropagating(future));
        np6.addCallback(future, new d(closingExecutor), sia.directExecutor());
        return s32Var;
    }

    public static <V> s32<V> from(lx8<V> future) {
        return new s32<>(future);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$closeQuietly$0(AutoCloseable autoCloseable) {
        try {
            autoCloseable.close();
        } catch (Exception e2) {
            sfc.b(e2);
            d.a().log(Level.WARNING, "thrown by close()", (Throwable) e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <C, V extends C> void provideValueAndCloser(y<C> consumer, s32<V> closingFuture) {
        consumer.accept(new x<>(closingFuture));
    }

    public static <V> s32<V> submit(n<V> callable, Executor executor) {
        bqc.checkNotNull(callable);
        m mVar = new m(null);
        rsg rsgVarR = rsg.r(new b(callable, mVar));
        executor.execute(rsgVarR);
        return new s32<>(rsgVarR, mVar);
    }

    public static <V> s32<V> submitAsync(k<V> callable, Executor executor) {
        bqc.checkNotNull(callable);
        m mVar = new m(null);
        rsg rsgVarP = rsg.p(new c(callable, mVar));
        executor.execute(rsgVarP);
        return new s32<>(rsgVarP, mVar);
    }

    public static p whenAllComplete(Iterable<? extends s32<?>> futures) {
        return new p(false, futures, null);
    }

    public static p whenAllSucceed(Iterable<? extends s32<?>> futures) {
        return new p(true, futures, null);
    }

    public static <V, U> l<V, U> withoutCloser(final q90<V, U> function) {
        bqc.checkNotNull(function);
        return new g(function);
    }

    @vn1
    public boolean cancel(boolean mayInterruptIfRunning) {
        d.a().log(Level.FINER, "cancelling {0}", this);
        boolean zCancel = this.c.cancel(mayInterruptIfRunning);
        if (zCancel) {
            close();
        }
        return zCancel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <X extends Throwable> s32<V> catching(Class<X> exceptionType, o<? super X, ? extends V> fallback, Executor executor) {
        return catchingMoreGeneric(exceptionType, fallback, executor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <X extends Throwable> s32<V> catchingAsync(Class<X> exceptionType, l<? super X, ? extends V> fallback, Executor executor) {
        return catchingAsyncMoreGeneric(exceptionType, fallback, executor);
    }

    public void finalize() {
        if (this.a.get().equals(w.OPEN)) {
            d.a().log(Level.SEVERE, "Uh oh! An open ClosingFuture has leaked and will close: {0}", this);
            finishToFuture();
        }
    }

    public na6<V> finishToFuture() {
        if (compareAndUpdateState(w.OPEN, w.WILL_CLOSE)) {
            d.a().log(Level.FINER, "will close {0}", this);
            this.c.addListener(new j(), sia.directExecutor());
        } else {
            int iOrdinal = this.a.get().ordinal();
            if (iOrdinal == 0) {
                throw new AssertionError();
            }
            if (iOrdinal == 1) {
                throw new IllegalStateException("Cannot call finishToFuture() after deriving another step");
            }
            if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
                throw new IllegalStateException("Cannot call finishToFuture() twice");
            }
            if (iOrdinal == 5) {
                throw new IllegalStateException("Cannot call finishToFuture() after calling finishToValueAndCloser()");
            }
        }
        return this.c;
    }

    public void finishToValueAndCloser(final y<? super V> consumer, Executor executor) {
        bqc.checkNotNull(consumer);
        if (compareAndUpdateState(w.OPEN, w.WILL_CREATE_VALUE_AND_CLOSER)) {
            this.c.addListener(new a(this, consumer), executor);
            return;
        }
        int iOrdinal = this.a.get().ordinal();
        if (iOrdinal == 1) {
            throw new IllegalStateException("Cannot call finishToValueAndCloser() after deriving another step");
        }
        if (iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
            throw new IllegalStateException("Cannot call finishToValueAndCloser() after calling finishToFuture()");
        }
        if (iOrdinal == 5) {
            throw new IllegalStateException("Cannot call finishToValueAndCloser() twice");
        }
        throw new AssertionError(this.a);
    }

    @nkh
    public CountDownLatch i() {
        return this.b.e();
    }

    public lx8<?> statusFuture() {
        return np6.nonCancellationPropagating(this.c.transform(go6.constant(null), sia.directExecutor()));
    }

    public String toString() {
        return tia.toStringHelper(this).add(androidx.media3.exoplayer.offline.a.n, this.a.get()).addValue(this.c).toString();
    }

    public <U> s32<U> transform(final o<? super V, U> function, Executor executor) {
        bqc.checkNotNull(function);
        return derive(this.c.transformAsync(new e(this, function), executor));
    }

    public <U> s32<U> transformAsync(final l<? super V, U> function, Executor executor) {
        bqc.checkNotNull(function);
        return derive(this.c.transformAsync(new f(this, function), executor));
    }

    public static final class m extends IdentityHashMap<AutoCloseable, Executor> implements Closeable {
        public final u a;
        public volatile boolean b;

        @tv1
        public volatile CountDownLatch c;

        private m() {
            this.a = new u(this);
        }

        public void b(@tv1 AutoCloseable closeable, Executor executor) {
            bqc.checkNotNull(executor);
            if (closeable == null) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.b) {
                        s32.closeQuietly(closeable, executor);
                    } else {
                        put(closeable, executor);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public <V, U> na6<U> c(l<V, U> transformation, @hzb V input) throws Exception {
            m mVar = new m();
            try {
                s32<U> s32VarApply = transformation.apply(mVar.a, input);
                s32VarApply.becomeSubsumedInto(mVar);
                return s32VarApply.c;
            } finally {
                b(mVar, sia.directExecutor());
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.b) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.b) {
                        return;
                    }
                    this.b = true;
                    for (Map.Entry<AutoCloseable, Executor> entry : entrySet()) {
                        s32.closeQuietly(entry.getKey(), entry.getValue());
                    }
                    clear();
                    if (this.c != null) {
                        this.c.countDown();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public <V, U> lx8<U> d(o<? super V, U> transformation, @hzb V input) throws Exception {
            m mVar = new m();
            try {
                return np6.immediateFuture(transformation.apply(mVar.a, input));
            } finally {
                b(mVar, sia.directExecutor());
            }
        }

        public CountDownLatch e() {
            if (this.b) {
                return new CountDownLatch(0);
            }
            synchronized (this) {
                try {
                    if (this.b) {
                        return new CountDownLatch(0);
                    }
                    bqc.checkState(this.c == null);
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    this.c = countDownLatch;
                    return countDownLatch;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public /* synthetic */ m(b bVar) {
            this();
        }
    }

    private s32(lx8<V> future) {
        this(future, new m(null));
    }

    public static p whenAllComplete(s32<?> future1, s32<?>... moreFutures) {
        return whenAllComplete(dy8.asList(future1, moreFutures));
    }

    public static <V1, V2> q<V1, V2> whenAllSucceed(s32<V1> future1, s32<V2> future2) {
        return new q<>(future1, future2, null);
    }

    private s32(lx8<V> future, m closeables) {
        this.a = new AtomicReference<>(w.OPEN);
        this.c = na6.from(future);
        this.b = closeables;
    }

    public static <V1, V2, V3> r<V1, V2, V3> whenAllSucceed(s32<V1> future1, s32<V2> future2, s32<V3> future3) {
        return new r<>(future1, future2, future3, null);
    }

    public static <V1, V2, V3, V4> s<V1, V2, V3, V4> whenAllSucceed(s32<V1> future1, s32<V2> future2, s32<V3> future3, s32<V4> future4) {
        return new s<>(future1, future2, future3, future4, null);
    }

    public static <V1, V2, V3, V4, V5> t<V1, V2, V3, V4, V5> whenAllSucceed(s32<V1> future1, s32<V2> future2, s32<V3> future3, s32<V4> future4, s32<V5> future5) {
        return new t<>(future1, future2, future3, future4, future5, null);
    }

    public static p whenAllSucceed(s32<?> future1, s32<?> future2, s32<?> future3, s32<?> future4, s32<?> future5, s32<?> future6, s32<?>... moreFutures) {
        return whenAllSucceed(oa6.of(future1, future2, future3, future4, future5, future6).append(moreFutures));
    }
}
