package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes6.dex */
public final class o02 {
    public static final Logger a = Logger.getLogger(o02.class.getName());

    @nkh
    public static boolean b;
    public static final bm1.c<g> c;

    public static final class b<T> implements Iterator<T> {
        public final BlockingQueue<Object> a = new ArrayBlockingQueue(3);
        public final e<T> b = new a();
        public final l02<?, T> c;
        public Object d;

        public final class a extends e<T> {
            public boolean a;

            public a() {
                super();
                this.a = false;
            }

            @Override // o02.e
            public void a() {
                b.this.c.request(1);
            }

            @Override // l02.a
            public void onClose(fhf fhfVar, bda bdaVar) {
                bqc.checkState(!this.a, "ClientCall already closed");
                if (fhfVar.isOk()) {
                    b.this.a.add(b.this);
                } else {
                    b.this.a.add(fhfVar.asRuntimeException(bdaVar));
                }
                this.a = true;
            }

            @Override // l02.a
            public void onHeaders(bda bdaVar) {
            }

            @Override // l02.a
            public void onMessage(T t) {
                bqc.checkState(!this.a, "ClientCall already closed");
                b.this.a.add(t);
            }
        }

        public b(l02<?, T> l02Var) {
            this.c = l02Var;
        }

        /* JADX WARN: Code duplicated, block: B:16:0x0024  */
        private Object waitForNext() throws Throwable {
            Object objTake;
            boolean z = false;
            while (true) {
                try {
                    objTake = this.a.take();
                    break;
                } catch (InterruptedException e) {
                    try {
                        this.c.cancel("Thread interrupted", e);
                        z = true;
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            }
            if (z) {
                Thread.currentThread().interrupt();
            }
            return objTake;
        }

        public e<T> c() {
            return this.b;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            Object obj;
            while (true) {
                obj = this.d;
                if (obj != null) {
                    break;
                }
                this.d = waitForNext();
            }
            if (!(obj instanceof nhf)) {
                return obj != this;
            }
            nhf nhfVar = (nhf) obj;
            throw nhfVar.getStatus().asRuntimeException(nhfVar.getTrailers());
        }

        @Override // java.util.Iterator
        public T next() {
            Object obj = this.d;
            if (!(obj instanceof nhf) && obj != this) {
                this.c.request(1);
            }
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            T t = (T) this.d;
            this.d = null;
            return t;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public static final class c<ReqT> extends n02<ReqT> {
        public boolean a;
        public final l02<ReqT, ?> b;
        public final boolean c;
        public Runnable d;
        public int e = 1;
        public boolean f = true;
        public boolean g = false;
        public boolean h = false;

        public c(l02<ReqT, ?> l02Var, boolean z) {
            this.b = l02Var;
            this.c = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void freeze() {
            this.a = true;
        }

        @Override // defpackage.n02
        public void cancel(@i1b String str, @i1b Throwable th) {
            this.b.cancel(str, th);
        }

        @Override // defpackage.dm1
        public void disableAutoInboundFlowControl() {
            disableAutoRequestWithInitial(1);
        }

        @Override // defpackage.n02
        public void disableAutoRequestWithInitial(int i) {
            if (this.a) {
                throw new IllegalStateException("Cannot disable auto flow control after call started. Use ClientResponseObserver");
            }
            bqc.checkArgument(i >= 0, "Initial requests must be non-negative");
            this.e = i;
            this.f = false;
        }

        @Override // defpackage.n02, defpackage.dm1
        public boolean isReady() {
            return this.b.isReady();
        }

        @Override // defpackage.sif
        public void onCompleted() {
            this.b.halfClose();
            this.h = true;
        }

        @Override // defpackage.sif
        public void onError(Throwable th) {
            this.b.cancel("Cancelled by client with StreamObserver.onError()", th);
            this.g = true;
        }

        @Override // defpackage.sif
        public void onNext(ReqT reqt) {
            bqc.checkState(!this.g, "Stream was terminated by error, no further calls are allowed");
            bqc.checkState(!this.h, "Stream is already completed, no further calls are allowed");
            this.b.sendMessage(reqt);
        }

        @Override // defpackage.n02, defpackage.dm1
        public void request(int i) {
            if (this.c || i != 1) {
                this.b.request(i);
            } else {
                this.b.request(2);
            }
        }

        @Override // defpackage.n02, defpackage.dm1
        public void setMessageCompression(boolean z) {
            this.b.setMessageCompression(z);
        }

        @Override // defpackage.n02, defpackage.dm1
        public void setOnReadyHandler(Runnable runnable) {
            if (this.a) {
                throw new IllegalStateException("Cannot alter onReadyHandler after call started. Use ClientResponseObserver");
            }
            this.d = runnable;
        }
    }

    public static final class d<RespT> extends q1<RespT> {
        public final l02<?, RespT> F;

        public d(l02<?, RespT> l02Var) {
            this.F = l02Var;
        }

        @Override // defpackage.q1
        public void l() {
            this.F.cancel("GrpcFuture was cancelled", null);
        }

        @Override // defpackage.q1
        public String n() {
            return tia.toStringHelper(this).add("clientCall", this.F).toString();
        }

        @Override // defpackage.q1
        public boolean set(@i1b RespT respt) {
            return super.set(respt);
        }

        @Override // defpackage.q1
        public boolean setException(Throwable th) {
            return super.setException(th);
        }
    }

    public static abstract class e<T> extends l02.a<T> {
        private e() {
        }

        public abstract void a();
    }

    public static final class f<ReqT, RespT> extends e<RespT> {
        public final sif<RespT> a;
        public final c<ReqT> b;
        public boolean c;

        public f(sif<RespT> sifVar, c<ReqT> cVar) {
            super();
            this.a = sifVar;
            this.b = cVar;
            if (sifVar instanceof z12) {
                ((z12) sifVar).beforeStart(cVar);
            }
            cVar.freeze();
        }

        @Override // o02.e
        public void a() {
            if (this.b.e > 0) {
                c<ReqT> cVar = this.b;
                cVar.request(cVar.e);
            }
        }

        @Override // l02.a
        public void onClose(fhf fhfVar, bda bdaVar) {
            if (fhfVar.isOk()) {
                this.a.onCompleted();
            } else {
                this.a.onError(fhfVar.asRuntimeException(bdaVar));
            }
        }

        @Override // l02.a
        public void onHeaders(bda bdaVar) {
        }

        @Override // l02.a
        public void onMessage(RespT respt) {
            if (this.c && !this.b.c) {
                throw fhf.s.withDescription("More than one responses received for unary or client-streaming call").asRuntimeException();
            }
            this.c = true;
            this.a.onNext(respt);
            if (this.b.c && this.b.f) {
                this.b.request(1);
            }
        }

        @Override // l02.a
        public void onReady() {
            if (this.b.d != null) {
                this.b.d.run();
            }
        }
    }

    public enum g {
        BLOCKING,
        FUTURE,
        ASYNC
    }

    public static final class h extends ConcurrentLinkedQueue<Runnable> implements Executor {
        public static final Logger b = Logger.getLogger(h.class.getName());
        public static final Object c = new Object();
        public volatile Object a;

        private static void runQuietly(Runnable runnable) {
            try {
                runnable.run();
            } catch (Throwable th) {
                b.log(Level.WARNING, "Runnable threw exception", th);
            }
        }

        private static void throwIfInterrupted() throws InterruptedException {
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            add(runnable);
            Object obj = this.a;
            if (obj != c) {
                LockSupport.unpark((Thread) obj);
            } else if (remove(runnable) && o02.b) {
                throw new RejectedExecutionException();
            }
        }

        public void shutdown() {
            this.a = c;
            while (true) {
                Runnable runnablePoll = poll();
                if (runnablePoll == null) {
                    return;
                } else {
                    runQuietly(runnablePoll);
                }
            }
        }

        public void waitAndDrain() throws InterruptedException {
            Runnable runnablePoll;
            throwIfInterrupted();
            Runnable runnablePoll2 = poll();
            if (runnablePoll2 == null) {
                this.a = Thread.currentThread();
                while (true) {
                    try {
                        runnablePoll = poll();
                        if (runnablePoll != null) {
                            break;
                        }
                        LockSupport.park(this);
                        throwIfInterrupted();
                    } catch (Throwable th) {
                        this.a = null;
                        throw th;
                    }
                }
                this.a = null;
                runnablePoll2 = runnablePoll;
            }
            do {
                runQuietly(runnablePoll2);
                runnablePoll2 = poll();
            } while (runnablePoll2 != null);
        }
    }

    public static final class i<RespT> extends e<RespT> {
        public final d<RespT> a;
        public RespT b;
        public boolean c;

        public i(d<RespT> dVar) {
            super();
            this.c = false;
            this.a = dVar;
        }

        @Override // o02.e
        public void a() {
            this.a.F.request(2);
        }

        @Override // l02.a
        public void onClose(fhf fhfVar, bda bdaVar) {
            if (!fhfVar.isOk()) {
                this.a.setException(fhfVar.asRuntimeException(bdaVar));
                return;
            }
            if (!this.c) {
                this.a.setException(fhf.s.withDescription("No value received for unary call").asRuntimeException(bdaVar));
            }
            this.a.set(this.b);
        }

        @Override // l02.a
        public void onHeaders(bda bdaVar) {
        }

        @Override // l02.a
        public void onMessage(RespT respt) {
            if (this.c) {
                throw fhf.s.withDescription("More than one value received for unary call").asRuntimeException();
            }
            this.b = respt;
            this.c = true;
        }
    }

    static {
        b = !hlf.isNullOrEmpty(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE")) && Boolean.parseBoolean(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"));
        c = bm1.c.create("internal-stub-type");
    }

    private o02() {
    }

    public static <ReqT, RespT> sif<ReqT> asyncBidiStreamingCall(l02<ReqT, RespT> l02Var, sif<RespT> sifVar) {
        bqc.checkNotNull(sifVar, "responseObserver");
        return asyncStreamingRequestCall(l02Var, sifVar, true);
    }

    public static <ReqT, RespT> sif<ReqT> asyncClientStreamingCall(l02<ReqT, RespT> l02Var, sif<RespT> sifVar) {
        bqc.checkNotNull(sifVar, "responseObserver");
        return asyncStreamingRequestCall(l02Var, sifVar, false);
    }

    public static <ReqT, RespT> void asyncServerStreamingCall(l02<ReqT, RespT> l02Var, ReqT reqt, sif<RespT> sifVar) {
        bqc.checkNotNull(sifVar, "responseObserver");
        asyncUnaryRequestCall(l02Var, reqt, sifVar, true);
    }

    private static <ReqT, RespT> sif<ReqT> asyncStreamingRequestCall(l02<ReqT, RespT> l02Var, sif<RespT> sifVar, boolean z) {
        c cVar = new c(l02Var, z);
        startCall(l02Var, new f(sifVar, cVar));
        return cVar;
    }

    public static <ReqT, RespT> void asyncUnaryCall(l02<ReqT, RespT> l02Var, ReqT reqt, sif<RespT> sifVar) {
        bqc.checkNotNull(sifVar, "responseObserver");
        asyncUnaryRequestCall(l02Var, reqt, sifVar, false);
    }

    private static <ReqT, RespT> void asyncUnaryRequestCall(l02<ReqT, RespT> l02Var, ReqT reqt, sif<RespT> sifVar, boolean z) {
        asyncUnaryRequestCall(l02Var, reqt, new f(sifVar, new c(l02Var, z)));
    }

    public static <ReqT, RespT> Iterator<RespT> blockingServerStreamingCall(l02<ReqT, RespT> l02Var, ReqT reqt) {
        b bVar = new b(l02Var);
        asyncUnaryRequestCall(l02Var, reqt, bVar.c());
        return bVar;
    }

    public static <ReqT, RespT> RespT blockingUnaryCall(l02<ReqT, RespT> l02Var, ReqT reqt) {
        try {
            return (RespT) getUnchecked(futureUnaryCall(l02Var, reqt));
        } catch (Error | RuntimeException e2) {
            throw cancelThrow(l02Var, e2);
        }
    }

    private static RuntimeException cancelThrow(l02<?, ?> l02Var, Throwable th) {
        try {
            l02Var.cancel(null, th);
        } catch (Error | RuntimeException e2) {
            a.log(Level.SEVERE, "RuntimeException encountered while closing call", e2);
        }
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (th instanceof Error) {
            throw ((Error) th);
        }
        throw new AssertionError(th);
    }

    public static <ReqT, RespT> lx8<RespT> futureUnaryCall(l02<ReqT, RespT> l02Var, ReqT reqt) {
        d dVar = new d(l02Var);
        asyncUnaryRequestCall(l02Var, reqt, new i(dVar));
        return dVar;
    }

    private static <V> V getUnchecked(Future<V> future) {
        try {
            return future.get();
        } catch (InterruptedException e2) {
            Thread.currentThread().interrupt();
            throw fhf.f.withDescription("Thread interrupted").withCause(e2).asRuntimeException();
        } catch (ExecutionException e3) {
            throw toStatusRuntimeException(e3.getCause());
        }
    }

    private static <ReqT, RespT> void startCall(l02<ReqT, RespT> l02Var, e<RespT> eVar) {
        l02Var.start(eVar, new bda());
        eVar.a();
    }

    private static nhf toStatusRuntimeException(Throwable th) {
        for (Throwable cause = (Throwable) bqc.checkNotNull(th, "t"); cause != null; cause = cause.getCause()) {
            if (cause instanceof ihf) {
                ihf ihfVar = (ihf) cause;
                return new nhf(ihfVar.getStatus(), ihfVar.getTrailers());
            }
            if (cause instanceof nhf) {
                nhf nhfVar = (nhf) cause;
                return new nhf(nhfVar.getStatus(), nhfVar.getTrailers());
            }
        }
        return fhf.g.withDescription("unexpected exception").withCause(th).asRuntimeException();
    }

    private static <ReqT, RespT> void asyncUnaryRequestCall(l02<ReqT, RespT> l02Var, ReqT reqt, e<RespT> eVar) {
        startCall(l02Var, eVar);
        try {
            l02Var.sendMessage(reqt);
            l02Var.halfClose();
        } catch (Error | RuntimeException e2) {
            throw cancelThrow(l02Var, e2);
        }
    }

    public static <ReqT, RespT> Iterator<RespT> blockingServerStreamingCall(as1 as1Var, hea<ReqT, RespT> heaVar, bm1 bm1Var, ReqT reqt) {
        l02 l02VarNewCall = as1Var.newCall(heaVar, bm1Var.withOption(c, g.BLOCKING));
        b bVar = new b(l02VarNewCall);
        asyncUnaryRequestCall(l02VarNewCall, reqt, bVar.c());
        return bVar;
    }

    public static <ReqT, RespT> RespT blockingUnaryCall(as1 as1Var, hea<ReqT, RespT> heaVar, bm1 bm1Var, ReqT reqt) throws Throwable {
        h hVar = new h();
        l02 l02VarNewCall = as1Var.newCall(heaVar, bm1Var.withOption(c, g.BLOCKING).withExecutor(hVar));
        boolean z = false;
        try {
            try {
                lx8 lx8VarFutureUnaryCall = futureUnaryCall(l02VarNewCall, reqt);
                while (!lx8VarFutureUnaryCall.isDone()) {
                    try {
                        hVar.waitAndDrain();
                    } catch (InterruptedException e2) {
                        try {
                            l02VarNewCall.cancel("Thread interrupted", e2);
                            z = true;
                        } catch (Error e3) {
                            e = e3;
                            throw cancelThrow(l02VarNewCall, e);
                        } catch (RuntimeException e4) {
                            e = e4;
                            throw cancelThrow(l02VarNewCall, e);
                        } catch (Throwable th) {
                            th = th;
                            z = true;
                            if (z) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    }
                }
                hVar.shutdown();
                RespT respt = (RespT) getUnchecked(lx8VarFutureUnaryCall);
                if (z) {
                    Thread.currentThread().interrupt();
                }
                return respt;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Error e5) {
            e = e5;
        } catch (RuntimeException e6) {
            e = e6;
        }
    }
}
