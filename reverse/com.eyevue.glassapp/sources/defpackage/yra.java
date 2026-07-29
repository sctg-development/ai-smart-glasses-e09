package defpackage;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/1770")
public abstract class yra {

    public class a extends e {
        public final /* synthetic */ f a;

        public a(f fVar) {
            this.a = fVar;
        }

        @Override // yra.e, yra.f
        public void onError(fhf fhfVar) {
            this.a.onError(fhfVar);
        }

        @Override // yra.e
        public void onResult(g gVar) {
            this.a.onAddresses(gVar.getAddresses(), gVar.getAttributes());
        }
    }

    @h55("https://github.com/grpc/grpc-java/issues/1770")
    public static final class b {
        public final int a;
        public final m0d b;
        public final xsf c;
        public final i d;

        @i1b
        public final ScheduledExecutorService e;

        @i1b
        public final os1 f;

        @i1b
        public final Executor g;

        @i1b
        public final String h;

        public static final class a {
            public Integer a;
            public m0d b;
            public xsf c;
            public i d;
            public ScheduledExecutorService e;
            public os1 f;
            public Executor g;
            public String h;

            public b build() {
                return new b(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, null);
            }

            @h55("https://github.com/grpc/grpc-java/issues/6438")
            public a setChannelLogger(os1 os1Var) {
                this.f = (os1) bqc.checkNotNull(os1Var);
                return this;
            }

            public a setDefaultPort(int i) {
                this.a = Integer.valueOf(i);
                return this;
            }

            public a setOffloadExecutor(Executor executor) {
                this.g = executor;
                return this;
            }

            @h55("https://github.com/grpc/grpc-java/issues/9406")
            public a setOverrideAuthority(String str) {
                this.h = str;
                return this;
            }

            public a setProxyDetector(m0d m0dVar) {
                this.b = (m0d) bqc.checkNotNull(m0dVar);
                return this;
            }

            @h55("https://github.com/grpc/grpc-java/issues/6454")
            public a setScheduledExecutorService(ScheduledExecutorService scheduledExecutorService) {
                this.e = (ScheduledExecutorService) bqc.checkNotNull(scheduledExecutorService);
                return this;
            }

            public a setServiceConfigParser(i iVar) {
                this.d = (i) bqc.checkNotNull(iVar);
                return this;
            }

            public a setSynchronizationContext(xsf xsfVar) {
                this.c = (xsf) bqc.checkNotNull(xsfVar);
                return this;
            }
        }

        public /* synthetic */ b(Integer num, m0d m0dVar, xsf xsfVar, i iVar, ScheduledExecutorService scheduledExecutorService, os1 os1Var, Executor executor, String str, a aVar) {
            this(num, m0dVar, xsfVar, iVar, scheduledExecutorService, os1Var, executor, str);
        }

        public static a newBuilder() {
            return new a();
        }

        @h55("https://github.com/grpc/grpc-java/issues/6438")
        public os1 getChannelLogger() {
            os1 os1Var = this.f;
            if (os1Var != null) {
                return os1Var;
            }
            throw new IllegalStateException("ChannelLogger is not set in Builder");
        }

        public int getDefaultPort() {
            return this.a;
        }

        @i1b
        public Executor getOffloadExecutor() {
            return this.g;
        }

        @h55("https://github.com/grpc/grpc-java/issues/9406")
        @i1b
        public String getOverrideAuthority() {
            return this.h;
        }

        public m0d getProxyDetector() {
            return this.b;
        }

        @h55("https://github.com/grpc/grpc-java/issues/6454")
        public ScheduledExecutorService getScheduledExecutorService() {
            ScheduledExecutorService scheduledExecutorService = this.e;
            if (scheduledExecutorService != null) {
                return scheduledExecutorService;
            }
            throw new IllegalStateException("ScheduledExecutorService not set in Builder");
        }

        public i getServiceConfigParser() {
            return this.d;
        }

        public xsf getSynchronizationContext() {
            return this.c;
        }

        public a toBuilder() {
            a aVar = new a();
            aVar.setDefaultPort(this.a);
            aVar.setProxyDetector(this.b);
            aVar.setSynchronizationContext(this.c);
            aVar.setServiceConfigParser(this.d);
            aVar.setScheduledExecutorService(this.e);
            aVar.setChannelLogger(this.f);
            aVar.setOffloadExecutor(this.g);
            aVar.setOverrideAuthority(this.h);
            return aVar;
        }

        public String toString() {
            return tia.toStringHelper(this).add("defaultPort", this.a).add("proxyDetector", this.b).add("syncContext", this.c).add("serviceConfigParser", this.d).add("scheduledExecutorService", this.e).add("channelLogger", this.f).add("executor", this.g).add("overrideAuthority", this.h).toString();
        }

        private b(Integer num, m0d m0dVar, xsf xsfVar, i iVar, @i1b ScheduledExecutorService scheduledExecutorService, @i1b os1 os1Var, @i1b Executor executor, @i1b String str) {
            this.a = ((Integer) bqc.checkNotNull(num, "defaultPort not set")).intValue();
            this.b = (m0d) bqc.checkNotNull(m0dVar, "proxyDetector not set");
            this.c = (xsf) bqc.checkNotNull(xsfVar, "syncContext not set");
            this.d = (i) bqc.checkNotNull(iVar, "serviceConfigParser not set");
            this.e = scheduledExecutorService;
            this.f = os1Var;
            this.g = executor;
            this.h = str;
        }
    }

    @h55("https://github.com/grpc/grpc-java/issues/1770")
    public static abstract class d {
        public abstract String getDefaultScheme();

        public abstract yra newNameResolver(URI uri, b bVar);
    }

    @h55("https://github.com/grpc/grpc-java/issues/1770")
    public static abstract class e implements f {
        @Override // yra.f
        @Deprecated
        @xp7(imports = {"io.grpc.NameResolver.ResolutionResult"}, replacement = "this.onResult(ResolutionResult.newBuilder().setAddresses(servers).setAttributes(attributes).build())")
        public final void onAddresses(List<nw4> list, cc0 cc0Var) {
            onResult(g.newBuilder().setAddresses(list).setAttributes(cc0Var).build());
        }

        @Override // yra.f
        public abstract void onError(fhf fhfVar);

        public abstract void onResult(g gVar);
    }

    @h55("https://github.com/grpc/grpc-java/issues/1770")
    @e9g
    public interface f {
        void onAddresses(List<nw4> list, cc0 cc0Var);

        void onError(fhf fhfVar);
    }

    @h55("https://github.com/grpc/grpc-java/issues/1770")
    public static final class g {
        public final List<nw4> a;
        public final cc0 b;

        @i1b
        public final c c;

        @h55("https://github.com/grpc/grpc-java/issues/1770")
        public static final class a {
            public List<nw4> a = Collections.emptyList();
            public cc0 b = cc0.c;

            @i1b
            public c c;

            public g build() {
                return new g(this.a, this.b, this.c);
            }

            public a setAddresses(List<nw4> list) {
                this.a = list;
                return this;
            }

            public a setAttributes(cc0 cc0Var) {
                this.b = cc0Var;
                return this;
            }

            public a setServiceConfig(@i1b c cVar) {
                this.c = cVar;
                return this;
            }
        }

        public g(List<nw4> list, cc0 cc0Var, c cVar) {
            this.a = Collections.unmodifiableList(new ArrayList(list));
            this.b = (cc0) bqc.checkNotNull(cc0Var, "attributes");
            this.c = cVar;
        }

        public static a newBuilder() {
            return new a();
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return v3b.equal(this.a, gVar.a) && v3b.equal(this.b, gVar.b) && v3b.equal(this.c, gVar.c);
        }

        public List<nw4> getAddresses() {
            return this.a;
        }

        public cc0 getAttributes() {
            return this.b;
        }

        @i1b
        public c getServiceConfig() {
            return this.c;
        }

        public int hashCode() {
            return v3b.hashCode(this.a, this.b, this.c);
        }

        public a toBuilder() {
            return newBuilder().setAddresses(this.a).setAttributes(this.b).setServiceConfig(this.c);
        }

        public String toString() {
            return tia.toStringHelper(this).add("addresses", this.a).add("attributes", this.b).add(ha4.w, this.c).toString();
        }
    }

    @h55("https://github.com/grpc/grpc-java/issues/4972")
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface h {
    }

    @h55("https://github.com/grpc/grpc-java/issues/1770")
    public static abstract class i {
        public abstract c parseServiceConfig(Map<String, ?> map);
    }

    public abstract String getServiceAuthority();

    public void refresh() {
    }

    public abstract void shutdown();

    public void start(f fVar) {
        if (fVar instanceof e) {
            start((e) fVar);
        } else {
            start((e) new a(fVar));
        }
    }

    @h55("https://github.com/grpc/grpc-java/issues/1770")
    public static final class c {
        public static final /* synthetic */ boolean c = false;
        public final fhf a;
        public final Object b;

        private c(Object obj) {
            this.b = bqc.checkNotNull(obj, "config");
            this.a = null;
        }

        public static c fromConfig(Object obj) {
            return new c(obj);
        }

        public static c fromError(fhf fhfVar) {
            return new c(fhfVar);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            return v3b.equal(this.a, cVar.a) && v3b.equal(this.b, cVar.b);
        }

        @i1b
        public Object getConfig() {
            return this.b;
        }

        @i1b
        public fhf getError() {
            return this.a;
        }

        public int hashCode() {
            return v3b.hashCode(this.a, this.b);
        }

        public String toString() {
            return this.b != null ? tia.toStringHelper(this).add("config", this.b).toString() : tia.toStringHelper(this).add("error", this.a).toString();
        }

        private c(fhf fhfVar) {
            this.b = null;
            this.a = (fhf) bqc.checkNotNull(fhfVar, "status");
            bqc.checkArgument(!fhfVar.isOk(), "cannot use OK status: %s", fhfVar);
        }
    }

    public void start(e eVar) {
        start((f) eVar);
    }
}
