package defpackage;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public abstract class bqd<ReqT> implements d22 {

    @nkh
    public static final bda.i<String> A;

    @nkh
    public static final bda.i<String> B;
    public static final fhf C;
    public static Random D;
    public final hea<ReqT, ?> a;
    public final Executor b;
    public final ScheduledExecutorService d;
    public final bda e;

    @i1b
    public final mqd f;

    @i1b
    public final y67 g;
    public final boolean h;
    public final u j;
    public final long k;
    public final long l;

    @i1b
    public final e0 m;
    public z s;

    @i07("lock")
    public long t;
    public e22 u;

    @i07("lock")
    public v v;

    @i07("lock")
    public v w;
    public long x;
    public fhf y;
    public boolean z;
    public final Executor c = new xsf(new a());
    public final Object i = new Object();

    @i07("lock")
    public final fs7 n = new fs7();
    public volatile b0 o = new b0(new ArrayList(8), Collections.emptyList(), null, null, false, false, false, 0);
    public final AtomicBoolean p = new AtomicBoolean();
    public final AtomicInteger q = new AtomicInteger();
    public final AtomicInteger r = new AtomicInteger();

    public class a implements Thread.UncaughtExceptionHandler {
        public a() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            throw fhf.fromThrowable(th).withDescription("Uncaught exception in the SynchronizationContext. Re-thrown.").asRuntimeException();
        }
    }

    public class a0 implements s {
        public a0() {
        }

        @Override // bqd.s
        public void runWith(d0 d0Var) {
            d0Var.a.start(new c0(d0Var));
        }
    }

    public class b implements s {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // bqd.s
        public void runWith(d0 d0Var) {
            d0Var.a.setAuthority(this.a);
        }
    }

    public static final class b0 {
        public final boolean a;

        @i1b
        public final List<s> b;
        public final Collection<d0> c;
        public final Collection<d0> d;
        public final int e;

        @i1b
        public final d0 f;
        public final boolean g;
        public final boolean h;

        public b0(@i1b List<s> list, Collection<d0> collection, Collection<d0> collection2, @i1b d0 d0Var, boolean z, boolean z2, boolean z3, int i) {
            this.b = list;
            this.c = (Collection) bqc.checkNotNull(collection, "drainedSubstreams");
            this.f = d0Var;
            this.d = collection2;
            this.g = z;
            this.a = z2;
            this.h = z3;
            this.e = i;
            bqc.checkState(!z2 || list == null, "passThrough should imply buffer is null");
            bqc.checkState((z2 && d0Var == null) ? false : true, "passThrough should imply winningSubstream != null");
            bqc.checkState(!z2 || (collection.size() == 1 && collection.contains(d0Var)) || (collection.size() == 0 && d0Var.b), "passThrough should imply winningSubstream is drained");
            bqc.checkState((z && d0Var == null) ? false : true, "cancelled should imply committed");
        }

        @aw1
        public b0 a(d0 d0Var) {
            Collection collectionUnmodifiableCollection;
            bqc.checkState(!this.h, "hedging frozen");
            bqc.checkState(this.f == null, "already committed");
            if (this.d == null) {
                collectionUnmodifiableCollection = Collections.singleton(d0Var);
            } else {
                ArrayList arrayList = new ArrayList(this.d);
                arrayList.add(d0Var);
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
            }
            return new b0(this.b, this.c, collectionUnmodifiableCollection, this.f, this.g, this.a, this.h, this.e + 1);
        }

        @aw1
        public b0 b() {
            return new b0(this.b, this.c, this.d, this.f, true, this.a, this.h, this.e);
        }

        @aw1
        public b0 c(d0 d0Var) {
            List<s> list;
            boolean z;
            Collection collectionEmptyList;
            bqc.checkState(this.f == null, "Already committed");
            List<s> list2 = this.b;
            if (this.c.contains(d0Var)) {
                collectionEmptyList = Collections.singleton(d0Var);
                list = null;
                z = true;
            } else {
                list = list2;
                z = false;
                collectionEmptyList = Collections.emptyList();
            }
            return new b0(list, collectionEmptyList, this.d, d0Var, this.g, z, this.h, this.e);
        }

        @aw1
        public b0 d() {
            return this.h ? this : new b0(this.b, this.c, this.d, this.f, this.g, this.a, true, this.e);
        }

        @aw1
        public b0 e(d0 d0Var) {
            ArrayList arrayList = new ArrayList(this.d);
            arrayList.remove(d0Var);
            return new b0(this.b, this.c, Collections.unmodifiableCollection(arrayList), this.f, this.g, this.a, this.h, this.e);
        }

        @aw1
        public b0 f(d0 d0Var, d0 d0Var2) {
            ArrayList arrayList = new ArrayList(this.d);
            arrayList.remove(d0Var);
            arrayList.add(d0Var2);
            return new b0(this.b, this.c, Collections.unmodifiableCollection(arrayList), this.f, this.g, this.a, this.h, this.e);
        }

        @aw1
        public b0 g(d0 d0Var) {
            d0Var.b = true;
            if (!this.c.contains(d0Var)) {
                return this;
            }
            ArrayList arrayList = new ArrayList(this.c);
            arrayList.remove(d0Var);
            return new b0(this.b, Collections.unmodifiableCollection(arrayList), this.d, this.f, this.g, this.a, this.h, this.e);
        }

        @aw1
        public b0 h(d0 d0Var) {
            Collection collectionUnmodifiableCollection;
            bqc.checkState(!this.a, "Already passThrough");
            if (d0Var.b) {
                collectionUnmodifiableCollection = this.c;
            } else if (this.c.isEmpty()) {
                collectionUnmodifiableCollection = Collections.singletonList(d0Var);
            } else {
                ArrayList arrayList = new ArrayList(this.c);
                arrayList.add(d0Var);
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
            }
            Collection collection = collectionUnmodifiableCollection;
            d0 d0Var2 = this.f;
            boolean z = d0Var2 != null;
            List<s> list = this.b;
            if (z) {
                bqc.checkState(d0Var2 == d0Var, "Another RPC attempt has already committed");
                list = null;
            }
            return new b0(list, collection, this.d, this.f, this.g, z, this.h, this.e);
        }
    }

    public class c implements Runnable {
        public final /* synthetic */ Collection a;
        public final /* synthetic */ d0 b;
        public final /* synthetic */ Future c;
        public final /* synthetic */ Future d;

        public c(Collection collection, d0 d0Var, Future future, Future future2) {
            this.a = collection;
            this.b = d0Var;
            this.c = future;
            this.d = future2;
        }

        @Override // java.lang.Runnable
        public void run() {
            for (d0 d0Var : this.a) {
                if (d0Var != this.b) {
                    d0Var.a.cancel(bqd.C);
                }
            }
            Future future = this.c;
            if (future != null) {
                future.cancel(false);
            }
            Future future2 = this.d;
            if (future2 != null) {
                future2.cancel(false);
            }
            bqd.this.N();
        }
    }

    public final class c0 implements e22 {
        public static final /* synthetic */ boolean c = false;
        public final d0 a;

        public class a implements Runnable {
            public final /* synthetic */ bda a;

            public a(bda bdaVar) {
                this.a = bdaVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                bqd.this.u.headersRead(this.a);
            }
        }

        public class b implements Runnable {
            public final /* synthetic */ d0 a;

            public class a implements Runnable {
                public a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    b bVar = b.this;
                    bqd.this.drain(bVar.a);
                }
            }

            public b(d0 d0Var) {
                this.a = d0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                bqd.this.b.execute(new a());
            }
        }

        public class c implements Runnable {
            public c() {
            }

            @Override // java.lang.Runnable
            public void run() {
                bqd.this.z = true;
                bqd.this.u.closed(bqd.this.s.a, bqd.this.s.b, bqd.this.s.c);
            }
        }

        public class d implements Runnable {
            public final /* synthetic */ d0 a;

            public d(d0 d0Var) {
                this.a = d0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                bqd.this.drain(this.a);
            }
        }

        public class e implements Runnable {
            public final /* synthetic */ pif.a a;

            public e(pif.a aVar) {
                this.a = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                bqd.this.u.messagesAvailable(this.a);
            }
        }

        public class f implements Runnable {
            public f() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (bqd.this.z) {
                    return;
                }
                bqd.this.u.onReady();
            }
        }

        public c0(d0 d0Var) {
            this.a = d0Var;
        }

        @i1b
        private Integer getPushbackMills(bda bdaVar) {
            String str = (String) bdaVar.get(bqd.B);
            if (str == null) {
                return null;
            }
            try {
                return Integer.valueOf(str);
            } catch (NumberFormatException unused) {
                return -1;
            }
        }

        private w makeHedgingDecision(fhf fhfVar, bda bdaVar) {
            Integer pushbackMills = getPushbackMills(bdaVar);
            boolean zContains = bqd.this.g.c.contains(fhfVar.getCode());
            boolean z = (bqd.this.m == null || (!zContains && (pushbackMills == null || pushbackMills.intValue() >= 0))) ? false : !bqd.this.m.b();
            if (zContains && !z && !fhfVar.isOk() && pushbackMills != null && pushbackMills.intValue() > 0) {
                pushbackMills = 0;
            }
            return new w(zContains && !z, pushbackMills);
        }

        private y makeRetryDecision(fhf fhfVar, bda bdaVar) {
            long nanos = 0;
            boolean z = false;
            if (bqd.this.f == null) {
                return new y(false, 0L);
            }
            boolean zContains = bqd.this.f.f.contains(fhfVar.getCode());
            Integer pushbackMills = getPushbackMills(bdaVar);
            boolean z2 = (bqd.this.m == null || (!zContains && (pushbackMills == null || pushbackMills.intValue() >= 0))) ? false : !bqd.this.m.b();
            if (bqd.this.f.a > this.a.d + 1 && !z2) {
                if (pushbackMills == null) {
                    if (zContains) {
                        nanos = (long) (bqd.this.x * bqd.D.nextDouble());
                        bqd bqdVar = bqd.this;
                        bqdVar.x = Math.min((long) (bqdVar.x * bqd.this.f.d), bqd.this.f.c);
                        z = true;
                    }
                } else if (pushbackMills.intValue() >= 0) {
                    nanos = TimeUnit.MILLISECONDS.toNanos(pushbackMills.intValue());
                    bqd bqdVar2 = bqd.this;
                    bqdVar2.x = bqdVar2.f.b;
                    z = true;
                }
            }
            return new y(z, nanos);
        }

        @Override // defpackage.e22
        public void closed(fhf fhfVar, e22.a aVar, bda bdaVar) {
            v vVar;
            synchronized (bqd.this.i) {
                bqd bqdVar = bqd.this;
                bqdVar.o = bqdVar.o.g(this.a);
                bqd.this.n.append(fhfVar.getCode());
            }
            if (bqd.this.r.decrementAndGet() == Integer.MIN_VALUE) {
                bqd.this.c.execute(new c());
                return;
            }
            d0 d0Var = this.a;
            if (d0Var.c) {
                bqd.this.commitAndRun(d0Var);
                if (bqd.this.o.f == this.a) {
                    bqd.this.safeCloseMasterListener(fhfVar, aVar, bdaVar);
                    return;
                }
                return;
            }
            e22.a aVar2 = e22.a.MISCARRIED;
            if (aVar == aVar2 && bqd.this.q.incrementAndGet() > 1000) {
                bqd.this.commitAndRun(this.a);
                if (bqd.this.o.f == this.a) {
                    bqd.this.safeCloseMasterListener(fhf.s.withDescription("Too many transparent retries. Might be a bug in gRPC").withCause(fhfVar.asRuntimeException()), aVar, bdaVar);
                    return;
                }
                return;
            }
            if (bqd.this.o.f == null) {
                if (aVar == aVar2 || (aVar == e22.a.REFUSED && bqd.this.p.compareAndSet(false, true))) {
                    d0 d0VarCreateSubstream = bqd.this.createSubstream(this.a.d, true);
                    if (d0VarCreateSubstream == null) {
                        return;
                    }
                    if (bqd.this.h) {
                        synchronized (bqd.this.i) {
                            bqd bqdVar2 = bqd.this;
                            bqdVar2.o = bqdVar2.o.f(this.a, d0VarCreateSubstream);
                        }
                    }
                    bqd.this.b.execute(new d(d0VarCreateSubstream));
                    return;
                }
                if (aVar != e22.a.DROPPED) {
                    bqd.this.p.set(true);
                    if (bqd.this.h) {
                        w wVarMakeHedgingDecision = makeHedgingDecision(fhfVar, bdaVar);
                        if (wVarMakeHedgingDecision.a) {
                            bqd.this.pushbackHedging(wVarMakeHedgingDecision.b);
                        }
                        synchronized (bqd.this.i) {
                            try {
                                bqd bqdVar3 = bqd.this;
                                bqdVar3.o = bqdVar3.o.e(this.a);
                                if (wVarMakeHedgingDecision.a) {
                                    bqd bqdVar4 = bqd.this;
                                    if (!bqdVar4.hasPotentialHedging(bqdVar4.o)) {
                                        if (!bqd.this.o.d.isEmpty()) {
                                        }
                                    }
                                    return;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } else {
                        y yVarMakeRetryDecision = makeRetryDecision(fhfVar, bdaVar);
                        if (yVarMakeRetryDecision.a) {
                            d0 d0VarCreateSubstream2 = bqd.this.createSubstream(this.a.d + 1, false);
                            if (d0VarCreateSubstream2 == null) {
                                return;
                            }
                            synchronized (bqd.this.i) {
                                bqd bqdVar5 = bqd.this;
                                vVar = new v(bqdVar5.i);
                                bqdVar5.v = vVar;
                            }
                            vVar.c(bqd.this.d.schedule(new b(d0VarCreateSubstream2), yVarMakeRetryDecision.b, TimeUnit.NANOSECONDS));
                            return;
                        }
                    }
                } else if (bqd.this.h) {
                    bqd.this.freezeHedging();
                }
            }
            bqd.this.commitAndRun(this.a);
            if (bqd.this.o.f == this.a) {
                bqd.this.safeCloseMasterListener(fhfVar, aVar, bdaVar);
            }
        }

        @Override // defpackage.e22
        public void headersRead(bda bdaVar) {
            if (this.a.d > 0) {
                bda.i<String> iVar = bqd.A;
                bdaVar.discardAll(iVar);
                bdaVar.put(iVar, String.valueOf(this.a.d));
            }
            bqd.this.commitAndRun(this.a);
            if (bqd.this.o.f == this.a) {
                if (bqd.this.m != null) {
                    bqd.this.m.c();
                }
                bqd.this.c.execute(new a(bdaVar));
            }
        }

        @Override // defpackage.pif
        public void messagesAvailable(pif.a aVar) {
            b0 b0Var = bqd.this.o;
            bqc.checkState(b0Var.f != null, "Headers should be received prior to messages.");
            if (b0Var.f != this.a) {
                b07.b(aVar);
            } else {
                bqd.this.c.execute(new e(aVar));
            }
        }

        @Override // defpackage.pif
        public void onReady() {
            if (bqd.this.isReady()) {
                bqd.this.c.execute(new f());
            }
        }
    }

    public class d implements s {
        public final /* synthetic */ mo2 a;

        public d(mo2 mo2Var) {
            this.a = mo2Var;
        }

        @Override // bqd.s
        public void runWith(d0 d0Var) {
            d0Var.a.setCompressor(this.a);
        }
    }

    public static final class d0 {
        public d22 a;
        public boolean b;
        public boolean c;
        public final int d;

        public d0(int i) {
            this.d = i;
        }
    }

    public class e implements s {
        public final /* synthetic */ ii3 a;

        public e(ii3 ii3Var) {
            this.a = ii3Var;
        }

        @Override // bqd.s
        public void runWith(d0 d0Var) {
            d0Var.a.setDeadline(this.a);
        }
    }

    public static final class e0 {
        public static final int e = 1000;
        public final int a;
        public final int b;
        public final int c;
        public final AtomicInteger d;

        public e0(float f, float f2) {
            AtomicInteger atomicInteger = new AtomicInteger();
            this.d = atomicInteger;
            this.c = (int) (f2 * 1000.0f);
            int i = (int) (f * 1000.0f);
            this.a = i;
            this.b = i / 2;
            atomicInteger.set(i);
        }

        @nkh
        public boolean a() {
            return this.d.get() > this.b;
        }

        @nkh
        public boolean b() {
            int i;
            int i2;
            do {
                i = this.d.get();
                if (i == 0) {
                    return false;
                }
                i2 = i - 1000;
            } while (!this.d.compareAndSet(i, Math.max(i2, 0)));
            return i2 > this.b;
        }

        @nkh
        public void c() {
            int i;
            int i2;
            do {
                i = this.d.get();
                i2 = this.a;
                if (i == i2) {
                    return;
                }
            } while (!this.d.compareAndSet(i, Math.min(this.c + i, i2)));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e0)) {
                return false;
            }
            e0 e0Var = (e0) obj;
            return this.a == e0Var.a && this.c == e0Var.c;
        }

        public int hashCode() {
            return v3b.hashCode(Integer.valueOf(this.a), Integer.valueOf(this.c));
        }
    }

    public class f implements s {
        public final /* synthetic */ gk3 a;

        public f(gk3 gk3Var) {
            this.a = gk3Var;
        }

        @Override // bqd.s
        public void runWith(d0 d0Var) {
            d0Var.a.setDecompressorRegistry(this.a);
        }
    }

    public class g implements s {
        public g() {
        }

        @Override // bqd.s
        public void runWith(d0 d0Var) {
            d0Var.a.flush();
        }
    }

    public class h implements s {
        public final /* synthetic */ boolean a;

        public h(boolean z) {
            this.a = z;
        }

        @Override // bqd.s
        public void runWith(d0 d0Var) {
            d0Var.a.setFullStreamDecompression(this.a);
        }
    }

    public class i implements s {
        public i() {
        }

        @Override // bqd.s
        public void runWith(d0 d0Var) {
            d0Var.a.halfClose();
        }
    }

    public class j implements s {
        public final /* synthetic */ int a;

        public j(int i) {
            this.a = i;
        }

        @Override // bqd.s
        public void runWith(d0 d0Var) {
            d0Var.a.setMaxInboundMessageSize(this.a);
        }
    }

    public class k implements s {
        public final /* synthetic */ int a;

        public k(int i) {
            this.a = i;
        }

        @Override // bqd.s
        public void runWith(d0 d0Var) {
            d0Var.a.setMaxOutboundMessageSize(this.a);
        }
    }

    public class l implements s {
        public final /* synthetic */ boolean a;

        public l(boolean z) {
            this.a = z;
        }

        @Override // bqd.s
        public void runWith(d0 d0Var) {
            d0Var.a.setMessageCompression(this.a);
        }
    }

    public class m implements s {
        public m() {
        }

        @Override // bqd.s
        public void runWith(d0 d0Var) {
            d0Var.a.optimizeForDirectExecutor();
        }
    }

    public class n implements s {
        public final /* synthetic */ int a;

        public n(int i) {
            this.a = i;
        }

        @Override // bqd.s
        public void runWith(d0 d0Var) {
            d0Var.a.request(this.a);
        }
    }

    public class o implements s {
        public final /* synthetic */ Object a;

        public o(Object obj) {
            this.a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // bqd.s
        public void runWith(d0 d0Var) {
            d0Var.a.writeMessage(bqd.this.a.streamRequest(this.a));
            d0Var.a.flush();
        }
    }

    public class p extends f22.a {
        public final /* synthetic */ f22 a;

        public p(f22 f22Var) {
            this.a = f22Var;
        }

        @Override // f22.a
        public f22 newClientStreamTracer(f22.b bVar, bda bdaVar) {
            return this.a;
        }
    }

    public class q implements Runnable {
        public q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (bqd.this.z) {
                return;
            }
            bqd.this.u.onReady();
        }
    }

    public class r implements Runnable {
        public final /* synthetic */ fhf a;
        public final /* synthetic */ e22.a b;
        public final /* synthetic */ bda c;

        public r(fhf fhfVar, e22.a aVar, bda bdaVar) {
            this.a = fhfVar;
            this.b = aVar;
            this.c = bdaVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            bqd.this.z = true;
            bqd.this.u.closed(this.a, this.b, this.c);
        }
    }

    public interface s {
        void runWith(d0 d0Var);
    }

    public class t extends f22 {
        public final d0 b;

        @i07("lock")
        public long c;

        public t(d0 d0Var) {
            this.b = d0Var;
        }

        @Override // defpackage.vif
        public void outboundWireSize(long j) {
            if (bqd.this.o.f != null) {
                return;
            }
            synchronized (bqd.this.i) {
                try {
                    if (bqd.this.o.f == null && !this.b.b) {
                        long j2 = this.c + j;
                        this.c = j2;
                        if (j2 <= bqd.this.t) {
                            return;
                        }
                        if (this.c > bqd.this.k) {
                            this.b.c = true;
                        } else {
                            long jA = bqd.this.j.a(this.c - bqd.this.t);
                            bqd.this.t = this.c;
                            if (jA > bqd.this.l) {
                                this.b.c = true;
                            }
                        }
                        d0 d0Var = this.b;
                        Runnable runnableCommit = d0Var.c ? bqd.this.commit(d0Var) : null;
                        if (runnableCommit != null) {
                            runnableCommit.run();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final class u {
        public final AtomicLong a = new AtomicLong();

        @nkh
        public long a(long j) {
            return this.a.addAndGet(j);
        }
    }

    public static final class v {
        public final Object a;

        @i07("lock")
        public Future<?> b;

        @i07("lock")
        public boolean c;

        public v(Object obj) {
            this.a = obj;
        }

        @i07("lock")
        public boolean a() {
            return this.c;
        }

        @i07("lock")
        @tv1
        public Future<?> b() {
            this.c = true;
            return this.b;
        }

        public void c(Future<?> future) {
            synchronized (this.a) {
                try {
                    if (!this.c) {
                        this.b = future;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static final class w {
        public final boolean a;

        @i1b
        public final Integer b;

        public w(boolean z, @i1b Integer num) {
            this.a = z;
            this.b = num;
        }
    }

    public final class x implements Runnable {
        public final v a;

        public class a implements Runnable {
            public final /* synthetic */ d0 a;

            public a(d0 d0Var) {
                this.a = d0Var;
            }

            @Override // java.lang.Runnable
            public void run() {
                v vVar;
                boolean z;
                synchronized (bqd.this.i) {
                    try {
                        vVar = null;
                        if (x.this.a.a()) {
                            z = true;
                        } else {
                            bqd bqdVar = bqd.this;
                            bqdVar.o = bqdVar.o.a(this.a);
                            bqd bqdVar2 = bqd.this;
                            if (bqdVar2.hasPotentialHedging(bqdVar2.o) && (bqd.this.m == null || bqd.this.m.a())) {
                                bqd bqdVar3 = bqd.this;
                                vVar = new v(bqdVar3.i);
                                bqdVar3.w = vVar;
                            } else {
                                bqd bqdVar4 = bqd.this;
                                bqdVar4.o = bqdVar4.o.d();
                                bqd.this.w = null;
                            }
                            z = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    this.a.a.start(new c0(this.a));
                    this.a.a.cancel(fhf.f.withDescription("Unneeded hedging"));
                } else {
                    if (vVar != null) {
                        vVar.c(bqd.this.d.schedule(new x(vVar), bqd.this.g.b, TimeUnit.NANOSECONDS));
                    }
                    bqd.this.drain(this.a);
                }
            }
        }

        public x(v vVar) {
            this.a = vVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            bqd bqdVar = bqd.this;
            d0 d0VarCreateSubstream = bqdVar.createSubstream(bqdVar.o.e, false);
            if (d0VarCreateSubstream == null) {
                return;
            }
            bqd.this.b.execute(new a(d0VarCreateSubstream));
        }
    }

    public static final class y {
        public final boolean a;
        public final long b;

        public y(boolean z, long j) {
            this.a = z;
            this.b = j;
        }
    }

    public static final class z {
        public final fhf a;
        public final e22.a b;
        public final bda c;

        public z(fhf fhfVar, e22.a aVar, bda bdaVar) {
            this.a = fhfVar;
            this.b = aVar;
            this.c = bdaVar;
        }
    }

    static {
        bda.e<String> eVar = bda.f;
        A = bda.i.of("grpc-previous-rpc-attempts", eVar);
        B = bda.i.of("grpc-retry-pushback-ms", eVar);
        C = fhf.f.withDescription("Stream thrown away because RetriableStream committed");
        D = new Random();
    }

    public bqd(hea<ReqT, ?> heaVar, bda bdaVar, u uVar, long j2, long j3, Executor executor, ScheduledExecutorService scheduledExecutorService, @i1b mqd mqdVar, @i1b y67 y67Var, @i1b e0 e0Var) {
        this.a = heaVar;
        this.j = uVar;
        this.k = j2;
        this.l = j3;
        this.b = executor;
        this.d = scheduledExecutorService;
        this.e = bdaVar;
        this.f = mqdVar;
        if (mqdVar != null) {
            this.x = mqdVar.b;
        }
        this.g = y67Var;
        bqc.checkArgument(mqdVar == null || y67Var == null, "Should not provide both retryPolicy and hedgingPolicy");
        this.h = y67Var != null;
        this.m = e0Var;
    }

    @nkh
    public static void Q(Random random) {
        D = random;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @aw1
    @i1b
    public Runnable commit(d0 d0Var) {
        Future<?> future;
        Future<?> future2;
        synchronized (this.i) {
            try {
                if (this.o.f != null) {
                    return null;
                }
                Collection<d0> collection = this.o.c;
                this.o = this.o.c(d0Var);
                this.j.a(-this.t);
                v vVar = this.v;
                if (vVar != null) {
                    Future<?> futureB = vVar.b();
                    this.v = null;
                    future = futureB;
                } else {
                    future = null;
                }
                v vVar2 = this.w;
                if (vVar2 != null) {
                    Future<?> futureB2 = vVar2.b();
                    this.w = null;
                    future2 = futureB2;
                } else {
                    future2 = null;
                }
                return new c(collection, d0Var, future, future2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void commitAndRun(d0 d0Var) {
        Runnable runnableCommit = commit(d0Var);
        if (runnableCommit != null) {
            this.b.execute(runnableCommit);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @i1b
    public d0 createSubstream(int i2, boolean z2) {
        int i3;
        do {
            i3 = this.r.get();
            if (i3 < 0) {
                return null;
            }
        } while (!this.r.compareAndSet(i3, i3 + 1));
        d0 d0Var = new d0(i2);
        d0Var.a = M(R(this.e, i2), new p(new t(d0Var)), i2, z2);
        return d0Var;
    }

    private void delayOrExecute(s sVar) {
        Collection<d0> collection;
        synchronized (this.i) {
            try {
                if (!this.o.a) {
                    this.o.b.add(sVar);
                }
                collection = this.o.c;
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator<d0> it = collection.iterator();
        while (it.hasNext()) {
            sVar.runWith(it.next());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0088, code lost:
    
        r0 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0090, code lost:
    
        if (r0.hasNext() == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0092, code lost:
    
        r4 = (bqd.s) r0.next();
        r4.runWith(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x009d, code lost:
    
        if ((r4 instanceof bqd.a0) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x009f, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a0, code lost:
    
        r4 = r8.o;
        r5 = r4.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a4, code lost:
    
        if (r5 == null) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00a6, code lost:
    
        if (r5 == r9) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00ab, code lost:
    
        if (r4.g == false) goto L67;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void drain(bqd.d0 r9) {
        /*
            r8 = this;
            r0 = 0
            r1 = 0
            r2 = r0
            r3 = r1
        L4:
            java.lang.Object r4 = r8.i
            monitor-enter(r4)
            bqd$b0 r5 = r8.o     // Catch: java.lang.Throwable -> L11
            bqd$d0 r6 = r5.f     // Catch: java.lang.Throwable -> L11
            if (r6 == 0) goto L14
            if (r6 == r9) goto L14
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            goto L36
        L11:
            r9 = move-exception
            goto Lb0
        L14:
            boolean r6 = r5.g     // Catch: java.lang.Throwable -> L11
            if (r6 == 0) goto L1a
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            goto L36
        L1a:
            java.util.List<bqd$s> r6 = r5.b     // Catch: java.lang.Throwable -> L11
            int r6 = r6.size()     // Catch: java.lang.Throwable -> L11
            if (r0 != r6) goto L5b
            bqd$b0 r0 = r5.h(r9)     // Catch: java.lang.Throwable -> L11
            r8.o = r0     // Catch: java.lang.Throwable -> L11
            boolean r0 = r8.isReady()     // Catch: java.lang.Throwable -> L11
            if (r0 != 0) goto L30
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            return
        L30:
            bqd$q r1 = new bqd$q     // Catch: java.lang.Throwable -> L11
            r1.<init>()     // Catch: java.lang.Throwable -> L11
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
        L36:
            if (r1 == 0) goto L3e
            java.util.concurrent.Executor r9 = r8.c
            r9.execute(r1)
            return
        L3e:
            if (r2 != 0) goto L4a
            d22 r0 = r9.a
            bqd$c0 r1 = new bqd$c0
            r1.<init>(r9)
            r0.start(r1)
        L4a:
            d22 r0 = r9.a
            bqd$b0 r1 = r8.o
            bqd$d0 r1 = r1.f
            if (r1 != r9) goto L55
            fhf r9 = r8.y
            goto L57
        L55:
            fhf r9 = defpackage.bqd.C
        L57:
            r0.cancel(r9)
            return
        L5b:
            boolean r6 = r9.b     // Catch: java.lang.Throwable -> L11
            if (r6 == 0) goto L61
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            return
        L61:
            int r6 = r0 + 128
            java.util.List<bqd$s> r7 = r5.b     // Catch: java.lang.Throwable -> L11
            int r7 = r7.size()     // Catch: java.lang.Throwable -> L11
            int r6 = java.lang.Math.min(r6, r7)     // Catch: java.lang.Throwable -> L11
            if (r3 != 0) goto L7b
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L11
            java.util.List<bqd$s> r5 = r5.b     // Catch: java.lang.Throwable -> L11
            java.util.List r0 = r5.subList(r0, r6)     // Catch: java.lang.Throwable -> L11
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L11
            goto L87
        L7b:
            r3.clear()     // Catch: java.lang.Throwable -> L11
            java.util.List<bqd$s> r5 = r5.b     // Catch: java.lang.Throwable -> L11
            java.util.List r0 = r5.subList(r0, r6)     // Catch: java.lang.Throwable -> L11
            r3.addAll(r0)     // Catch: java.lang.Throwable -> L11
        L87:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            java.util.Iterator r0 = r3.iterator()
        L8c:
            boolean r4 = r0.hasNext()
            if (r4 == 0) goto Lad
            java.lang.Object r4 = r0.next()
            bqd$s r4 = (bqd.s) r4
            r4.runWith(r9)
            boolean r4 = r4 instanceof bqd.a0
            if (r4 == 0) goto La0
            r2 = 1
        La0:
            bqd$b0 r4 = r8.o
            bqd$d0 r5 = r4.f
            if (r5 == 0) goto La9
            if (r5 == r9) goto La9
            goto Lad
        La9:
            boolean r4 = r4.g
            if (r4 == 0) goto L8c
        Lad:
            r0 = r6
            goto L4
        Lb0:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L11
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bqd.drain(bqd$d0):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void freezeHedging() {
        Future<?> future;
        synchronized (this.i) {
            try {
                v vVar = this.w;
                future = null;
                if (vVar != null) {
                    Future<?> futureB = vVar.b();
                    this.w = null;
                    future = futureB;
                }
                this.o = this.o.d();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (future != null) {
            future.cancel(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @i07("lock")
    public boolean hasPotentialHedging(b0 b0Var) {
        return b0Var.f == null && b0Var.e < this.g.a && !b0Var.h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pushbackHedging(@i1b Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() < 0) {
            freezeHedging();
            return;
        }
        synchronized (this.i) {
            try {
                v vVar = this.w;
                if (vVar == null) {
                    return;
                }
                Future<?> futureB = vVar.b();
                v vVar2 = new v(this.i);
                this.w = vVar2;
                if (futureB != null) {
                    futureB.cancel(false);
                }
                vVar2.c(this.d.schedule(new x(vVar2), num.intValue(), TimeUnit.MILLISECONDS));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void safeCloseMasterListener(fhf fhfVar, e22.a aVar, bda bdaVar) {
        this.s = new z(fhfVar, aVar, bdaVar);
        if (this.r.addAndGet(Integer.MIN_VALUE) == Integer.MIN_VALUE) {
            this.c.execute(new r(fhfVar, aVar, bdaVar));
        }
    }

    public abstract d22 M(bda bdaVar, f22.a aVar, int i2, boolean z2);

    public abstract void N();

    @aw1
    @i1b
    public abstract fhf O();

    public final void P(ReqT reqt) {
        b0 b0Var = this.o;
        if (b0Var.a) {
            b0Var.f.a.writeMessage(this.a.streamRequest(reqt));
        } else {
            delayOrExecute(new o(reqt));
        }
    }

    @nkh
    public final bda R(bda bdaVar, int i2) {
        bda bdaVar2 = new bda();
        bdaVar2.merge(bdaVar);
        if (i2 > 0) {
            bdaVar2.put(A, String.valueOf(i2));
        }
        return bdaVar2;
    }

    @Override // defpackage.d22
    public void appendTimeoutInsight(fs7 fs7Var) {
        b0 b0Var;
        synchronized (this.i) {
            fs7Var.appendKeyValue("closed", this.n);
            b0Var = this.o;
        }
        if (b0Var.f != null) {
            fs7 fs7Var2 = new fs7();
            b0Var.f.a.appendTimeoutInsight(fs7Var2);
            fs7Var.appendKeyValue("committed", fs7Var2);
            return;
        }
        fs7 fs7Var3 = new fs7();
        for (d0 d0Var : b0Var.c) {
            fs7 fs7Var4 = new fs7();
            d0Var.a.appendTimeoutInsight(fs7Var4);
            fs7Var3.append(fs7Var4);
        }
        fs7Var.appendKeyValue(itg.C0, fs7Var3);
    }

    @Override // defpackage.d22
    public final void cancel(fhf fhfVar) {
        d0 d0Var;
        d0 d0Var2 = new d0(0);
        d0Var2.a = new uya();
        Runnable runnableCommit = commit(d0Var2);
        if (runnableCommit != null) {
            synchronized (this.i) {
                this.o = this.o.h(d0Var2);
            }
            runnableCommit.run();
            safeCloseMasterListener(fhfVar, e22.a.PROCESSED, new bda());
            return;
        }
        synchronized (this.i) {
            try {
                if (this.o.c.contains(this.o.f)) {
                    d0Var = this.o.f;
                } else {
                    this.y = fhfVar;
                    d0Var = null;
                }
                this.o = this.o.b();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (d0Var != null) {
            d0Var.a.cancel(fhfVar);
        }
    }

    @Override // defpackage.fif
    public final void flush() {
        b0 b0Var = this.o;
        if (b0Var.a) {
            b0Var.f.a.flush();
        } else {
            delayOrExecute(new g());
        }
    }

    @Override // defpackage.d22
    public final cc0 getAttributes() {
        return this.o.f != null ? this.o.f.a.getAttributes() : cc0.c;
    }

    @Override // defpackage.d22
    public final void halfClose() {
        delayOrExecute(new i());
    }

    @Override // defpackage.fif
    public final boolean isReady() {
        Iterator<d0> it = this.o.c.iterator();
        while (it.hasNext()) {
            if (it.next().a.isReady()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.fif
    public void optimizeForDirectExecutor() {
        delayOrExecute(new m());
    }

    @Override // defpackage.fif
    public final void request(int i2) {
        b0 b0Var = this.o;
        if (b0Var.a) {
            b0Var.f.a.request(i2);
        } else {
            delayOrExecute(new n(i2));
        }
    }

    @Override // defpackage.d22
    public final void setAuthority(String str) {
        delayOrExecute(new b(str));
    }

    @Override // defpackage.fif
    public final void setCompressor(mo2 mo2Var) {
        delayOrExecute(new d(mo2Var));
    }

    @Override // defpackage.d22
    public final void setDeadline(ii3 ii3Var) {
        delayOrExecute(new e(ii3Var));
    }

    @Override // defpackage.d22
    public final void setDecompressorRegistry(gk3 gk3Var) {
        delayOrExecute(new f(gk3Var));
    }

    @Override // defpackage.d22
    public final void setFullStreamDecompression(boolean z2) {
        delayOrExecute(new h(z2));
    }

    @Override // defpackage.d22
    public final void setMaxInboundMessageSize(int i2) {
        delayOrExecute(new j(i2));
    }

    @Override // defpackage.d22
    public final void setMaxOutboundMessageSize(int i2) {
        delayOrExecute(new k(i2));
    }

    @Override // defpackage.fif
    public final void setMessageCompression(boolean z2) {
        delayOrExecute(new l(z2));
    }

    @Override // defpackage.d22
    public final void start(e22 e22Var) {
        v vVar;
        e0 e0Var;
        this.u = e22Var;
        fhf fhfVarO = O();
        if (fhfVarO != null) {
            cancel(fhfVarO);
            return;
        }
        synchronized (this.i) {
            this.o.b.add(new a0());
        }
        d0 d0VarCreateSubstream = createSubstream(0, false);
        if (d0VarCreateSubstream == null) {
            return;
        }
        if (this.h) {
            synchronized (this.i) {
                try {
                    this.o = this.o.a(d0VarCreateSubstream);
                    if (hasPotentialHedging(this.o) && ((e0Var = this.m) == null || e0Var.a())) {
                        vVar = new v(this.i);
                        this.w = vVar;
                    } else {
                        vVar = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (vVar != null) {
                vVar.c(this.d.schedule(new x(vVar), this.g.b, TimeUnit.NANOSECONDS));
            }
        }
        drain(d0VarCreateSubstream);
    }

    @Override // defpackage.fif
    public final void writeMessage(InputStream inputStream) {
        throw new IllegalStateException("RetriableStream.writeMessage() should not be called directly");
    }
}
