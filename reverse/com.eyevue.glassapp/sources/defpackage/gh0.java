package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class gh0 {
    public final zy8 a;
    public final String b;

    @nkh
    public final class b {
        public final xy8.f a;
        public xy8 b;
        public yy8 c;

        public b(xy8.f fVar) {
            this.a = fVar;
            yy8 provider = gh0.this.a.getProvider(gh0.this.b);
            this.c = provider;
            if (provider != null) {
                this.b = provider.newLoadBalancer(fVar);
                return;
            }
            throw new IllegalStateException("Could not find policy '" + gh0.this.b + "'. Make sure its implementation is either registered to LoadBalancerRegistry or included in META-INF/services/io.grpc.LoadBalancerProvider from your jar files.");
        }

        @nkh
        public yy8 a() {
            return this.c;
        }

        public void b(fhf fhfVar) {
            getDelegate().handleNameResolutionError(fhfVar);
        }

        @Deprecated
        public void c(xy8.j jVar, zs2 zs2Var) {
            getDelegate().handleSubchannelState(jVar, zs2Var);
        }

        public void d() {
            getDelegate().requestConnection();
        }

        @nkh
        public void e(xy8 xy8Var) {
            this.b = xy8Var;
        }

        public void f() {
            this.b.shutdown();
            this.b = null;
        }

        public fhf g(xy8.i iVar) {
            hle.b bVar = (hle.b) iVar.getLoadBalancingPolicyConfig();
            if (bVar == null) {
                try {
                    gh0 gh0Var = gh0.this;
                    bVar = new hle.b(gh0Var.getProviderOrThrow(gh0Var.b, "using default policy"), null);
                } catch (f e) {
                    this.a.updateBalancingState(ys2.TRANSIENT_FAILURE, new d(fhf.s.withDescription(e.getMessage())));
                    this.b.shutdown();
                    this.c = null;
                    this.b = new e();
                    return fhf.e;
                }
            }
            if (this.c == null || !bVar.a.getPolicyName().equals(this.c.getPolicyName())) {
                this.a.updateBalancingState(ys2.CONNECTING, new c());
                this.b.shutdown();
                yy8 yy8Var = bVar.a;
                this.c = yy8Var;
                xy8 xy8Var = this.b;
                this.b = yy8Var.newLoadBalancer(this.a);
                this.a.getChannelLogger().log(os1.a.INFO, "Load balancer changed from {0} to {1}", xy8Var.getClass().getSimpleName(), this.b.getClass().getSimpleName());
            }
            Object obj = bVar.b;
            if (obj != null) {
                this.a.getChannelLogger().log(os1.a.DEBUG, "Load-balancing config: {0}", bVar.b);
            }
            return getDelegate().acceptResolvedAddresses(xy8.i.newBuilder().setAddresses(iVar.getAddresses()).setAttributes(iVar.getAttributes()).setLoadBalancingPolicyConfig(obj).build());
        }

        @nkh
        public xy8 getDelegate() {
            return this.b;
        }
    }

    public static final class c extends xy8.k {
        private c() {
        }

        @Override // xy8.k
        public xy8.g pickSubchannel(xy8.h hVar) {
            return xy8.g.withNoResult();
        }

        public String toString() {
            return tia.toStringHelper((Class<?>) c.class).toString();
        }
    }

    public static final class d extends xy8.k {
        public final fhf a;

        public d(fhf fhfVar) {
            this.a = fhfVar;
        }

        @Override // xy8.k
        public xy8.g pickSubchannel(xy8.h hVar) {
            return xy8.g.withError(this.a);
        }
    }

    public static final class e extends xy8 {
        private e() {
        }

        @Override // defpackage.xy8
        public fhf acceptResolvedAddresses(xy8.i iVar) {
            return fhf.e;
        }

        @Override // defpackage.xy8
        public void handleNameResolutionError(fhf fhfVar) {
        }

        @Override // defpackage.xy8
        @Deprecated
        public void handleResolvedAddresses(xy8.i iVar) {
        }

        @Override // defpackage.xy8
        public void shutdown() {
        }
    }

    @nkh
    public static final class f extends Exception {
        private static final long serialVersionUID = 1;

        private f(String str) {
            super(str);
        }
    }

    public gh0(String str) {
        this(zy8.getDefaultRegistry(), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public yy8 getProviderOrThrow(String str, String str2) throws f {
        yy8 provider = this.a.getProvider(str);
        if (provider != null) {
            return provider;
        }
        throw new f("Trying to load '" + str + "' because " + str2 + ", but it's unavailable");
    }

    @i1b
    public yra.c d(Map<String, ?> map) {
        List<hle.a> listUnwrapLoadBalancingConfigList;
        if (map != null) {
            try {
                listUnwrapLoadBalancingConfigList = hle.unwrapLoadBalancingConfigList(hle.getLoadBalancingConfigsFromServiceConfig(map));
            } catch (RuntimeException e2) {
                return yra.c.fromError(fhf.g.withDescription("can't parse load balancer configuration").withCause(e2));
            }
        } else {
            listUnwrapLoadBalancingConfigList = null;
        }
        if (listUnwrapLoadBalancingConfigList == null || listUnwrapLoadBalancingConfigList.isEmpty()) {
            return null;
        }
        return hle.selectLbPolicyFromList(listUnwrapLoadBalancingConfigList, this.a);
    }

    public b newLoadBalancer(xy8.f fVar) {
        return new b(fVar);
    }

    @nkh
    public gh0(zy8 zy8Var, String str) {
        this.a = (zy8) bqc.checkNotNull(zy8Var, "registry");
        this.b = (String) bqc.checkNotNull(str, "defaultPolicy");
    }
}
