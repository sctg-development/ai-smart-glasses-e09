package defpackage;

import java.net.SocketAddress;
import java.util.Collection;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class am1 implements h22 {
    public final h22 a;
    public final zl1 b;
    public final Executor c;

    public class a extends sf6 {
        public final sr2 a;
        public final String b;
        public volatile fhf d;

        @i07("this")
        public fhf e;

        @i07("this")
        public fhf f;
        public final AtomicInteger c = new AtomicInteger(ij1.f);
        public final dda.a g = new C0011a();

        /* JADX INFO: renamed from: am1$a$a, reason: collision with other inner class name */
        public class C0011a implements dda.a {
            public C0011a() {
            }

            @Override // dda.a
            public void onComplete() {
                if (a.this.c.decrementAndGet() == 0) {
                    a.this.maybeShutdown();
                }
            }
        }

        public class b extends zl1.b {
            public final /* synthetic */ hea a;
            public final /* synthetic */ bm1 b;

            public b(hea heaVar, bm1 bm1Var) {
                this.a = heaVar;
                this.b = bm1Var;
            }

            @Override // zl1.b
            public String getAuthority() {
                return (String) tia.firstNonNull(this.b.getAuthority(), a.this.b);
            }

            @Override // zl1.b
            public bm1 getCallOptions() {
                return this.b;
            }

            @Override // zl1.b
            public hea<?, ?> getMethodDescriptor() {
                return this.a;
            }

            @Override // zl1.b
            public jbe getSecurityLevel() {
                return (jbe) tia.firstNonNull((jbe) a.this.a.getAttributes().get(qz6.a), jbe.NONE);
            }

            @Override // zl1.b
            public cc0 getTransportAttrs() {
                return a.this.a.getAttributes();
            }
        }

        public a(sr2 sr2Var, String str) {
            this.a = (sr2) bqc.checkNotNull(sr2Var, "delegate");
            this.b = (String) bqc.checkNotNull(str, "authority");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void maybeShutdown() {
            synchronized (this) {
                try {
                    if (this.c.get() != 0) {
                        return;
                    }
                    fhf fhfVar = this.e;
                    fhf fhfVar2 = this.f;
                    this.e = null;
                    this.f = null;
                    if (fhfVar != null) {
                        super.shutdown(fhfVar);
                    }
                    if (fhfVar2 != null) {
                        super.shutdownNow(fhfVar2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.sf6
        public sr2 a() {
            return this.a;
        }

        @Override // defpackage.sf6, defpackage.g22
        public d22 newStream(hea<?, ?> heaVar, bda bdaVar, bm1 bm1Var, f22[] f22VarArr) {
            zl1 credentials = bm1Var.getCredentials();
            if (credentials == null) {
                credentials = am1.this.b;
            } else if (am1.this.b != null) {
                credentials = new tm2(am1.this.b, credentials);
            }
            if (credentials == null) {
                return this.c.get() >= 0 ? new fe5(this.d, f22VarArr) : this.a.newStream(heaVar, bdaVar, bm1Var, f22VarArr);
            }
            dda ddaVar = new dda(this.a, heaVar, bdaVar, bm1Var, this.g, f22VarArr);
            if (this.c.incrementAndGet() > 0) {
                this.g.onComplete();
                return new fe5(this.d, f22VarArr);
            }
            try {
                credentials.applyRequestMetadata(new b(heaVar, bm1Var), ((credentials instanceof ly7) && ((ly7) credentials).isSpecificExecutorRequired() && bm1Var.getExecutor() != null) ? bm1Var.getExecutor() : am1.this.c, ddaVar);
            } catch (Throwable th) {
                ddaVar.fail(fhf.m.withDescription("Credentials should use fail() instead of throwing exceptions").withCause(th));
            }
            return ddaVar.a();
        }

        @Override // defpackage.sf6, defpackage.pe9
        public void shutdown(fhf fhfVar) {
            bqc.checkNotNull(fhfVar, "status");
            synchronized (this) {
                try {
                    if (this.c.get() < 0) {
                        this.d = fhfVar;
                        this.c.addAndGet(Integer.MAX_VALUE);
                        if (this.c.get() != 0) {
                            this.e = fhfVar;
                        } else {
                            super.shutdown(fhfVar);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // defpackage.sf6, defpackage.pe9
        public void shutdownNow(fhf fhfVar) {
            bqc.checkNotNull(fhfVar, "status");
            synchronized (this) {
                try {
                    if (this.c.get() < 0) {
                        this.d = fhfVar;
                        this.c.addAndGet(Integer.MAX_VALUE);
                    } else if (this.f != null) {
                        return;
                    }
                    if (this.c.get() != 0) {
                        this.f = fhfVar;
                    } else {
                        super.shutdownNow(fhfVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public am1(h22 h22Var, zl1 zl1Var, Executor executor) {
        this.a = (h22) bqc.checkNotNull(h22Var, "delegate");
        this.b = zl1Var;
        this.c = (Executor) bqc.checkNotNull(executor, "appExecutor");
    }

    @Override // defpackage.h22, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }

    @Override // defpackage.h22
    public ScheduledExecutorService getScheduledExecutorService() {
        return this.a.getScheduledExecutorService();
    }

    @Override // defpackage.h22
    public Collection<Class<? extends SocketAddress>> getSupportedSocketAddressTypes() {
        return this.a.getSupportedSocketAddressTypes();
    }

    @Override // defpackage.h22
    public sr2 newClientTransport(SocketAddress socketAddress, h22.a aVar, os1 os1Var) {
        return new a(this.a.newClientTransport(socketAddress, aVar, os1Var), aVar.getAuthority());
    }

    @Override // defpackage.h22
    public h22.b swapChannelCredentials(ds1 ds1Var) {
        throw new UnsupportedOperationException();
    }
}
