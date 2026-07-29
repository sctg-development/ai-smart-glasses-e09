package defpackage;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/5999")
@kza
public final class hw6 extends og6 {

    @nkh
    public static final xy8.k p = new c();
    public final xy8 g;
    public final xy8.f h;

    @i1b
    public xy8.d i;
    public xy8 j;

    @i1b
    public xy8.d k;
    public xy8 l;
    public ys2 m;
    public xy8.k n;
    public boolean o;

    public class a extends xy8 {
        public a() {
        }

        @Override // defpackage.xy8
        public void handleNameResolutionError(fhf fhfVar) {
            hw6.this.h.updateBalancingState(ys2.TRANSIENT_FAILURE, new xy8.e(xy8.g.withError(fhfVar)));
        }

        @Override // defpackage.xy8
        public void handleResolvedAddresses(xy8.i iVar) {
            throw new IllegalStateException("GracefulSwitchLoadBalancer must switch to a load balancing policy before handling ResolvedAddresses");
        }

        @Override // defpackage.xy8
        public void shutdown() {
        }
    }

    public class b extends pg6 {
        public xy8 a;

        public b() {
        }

        @Override // defpackage.pg6
        public xy8.f a() {
            return hw6.this.h;
        }

        @Override // defpackage.pg6, xy8.f
        public void updateBalancingState(ys2 ys2Var, xy8.k kVar) {
            if (this.a == hw6.this.l) {
                bqc.checkState(hw6.this.o, "there's pending lb while current lb has been out of READY");
                hw6.this.m = ys2Var;
                hw6.this.n = kVar;
                if (ys2Var == ys2.READY) {
                    hw6.this.swap();
                    return;
                }
                return;
            }
            if (this.a == hw6.this.j) {
                hw6.this.o = ys2Var == ys2.READY;
                if (hw6.this.o || hw6.this.l == hw6.this.g) {
                    hw6.this.h.updateBalancingState(ys2Var, kVar);
                } else {
                    hw6.this.swap();
                }
            }
        }
    }

    public class c extends xy8.k {
        @Override // xy8.k
        public xy8.g pickSubchannel(xy8.h hVar) {
            return xy8.g.withNoResult();
        }

        public String toString() {
            return "BUFFER_PICKER";
        }
    }

    public hw6(xy8.f fVar) {
        a aVar = new a();
        this.g = aVar;
        this.j = aVar;
        this.l = aVar;
        this.h = (xy8.f) bqc.checkNotNull(fVar, "helper");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void swap() {
        this.h.updateBalancingState(this.m, this.n);
        this.j.shutdown();
        this.j = this.l;
        this.i = this.k;
        this.l = this.g;
        this.k = null;
    }

    @Override // defpackage.og6
    public xy8 a() {
        xy8 xy8Var = this.l;
        return xy8Var == this.g ? this.j : xy8Var;
    }

    public String delegateType() {
        return a().getClass().getSimpleName();
    }

    @Override // defpackage.og6, defpackage.xy8
    @Deprecated
    public void handleSubchannelState(xy8.j jVar, zs2 zs2Var) {
        throw new UnsupportedOperationException("handleSubchannelState() is not supported by " + hw6.class.getName());
    }

    @Override // defpackage.og6, defpackage.xy8
    public void shutdown() {
        this.l.shutdown();
        this.j.shutdown();
    }

    public void switchTo(xy8.d dVar) {
        bqc.checkNotNull(dVar, "newBalancerFactory");
        if (dVar.equals(this.k)) {
            return;
        }
        this.l.shutdown();
        this.l = this.g;
        this.k = null;
        this.m = ys2.CONNECTING;
        this.n = p;
        if (dVar.equals(this.i)) {
            return;
        }
        b bVar = new b();
        xy8 xy8VarNewLoadBalancer = dVar.newLoadBalancer(bVar);
        bVar.a = xy8VarNewLoadBalancer;
        this.l = xy8VarNewLoadBalancer;
        this.k = dVar;
        if (this.o) {
            return;
        }
        swap();
    }
}
