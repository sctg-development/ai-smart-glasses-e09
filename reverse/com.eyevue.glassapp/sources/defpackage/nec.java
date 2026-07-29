package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes6.dex */
public final class nec extends xy8 {
    public final xy8.f g;
    public xy8.j h;
    public ys2 i = ys2.IDLE;

    public class a implements xy8.l {
        public final /* synthetic */ xy8.j a;

        public a(xy8.j jVar) {
            this.a = jVar;
        }

        @Override // xy8.l
        public void onSubchannelState(zs2 zs2Var) {
            nec.this.processSubchannelState(this.a, zs2Var);
        }
    }

    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ys2.values().length];
            a = iArr;
            try {
                iArr[ys2.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ys2.CONNECTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ys2.READY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ys2.TRANSIENT_FAILURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static final class c {

        @i1b
        public final Boolean a;

        @i1b
        public final Long b;

        public c(@i1b Boolean bool) {
            this(bool, null);
        }

        public c(@i1b Boolean bool, @i1b Long l) {
            this.a = bool;
            this.b = l;
        }
    }

    public static final class d extends xy8.k {
        public final xy8.g a;

        public d(xy8.g gVar) {
            this.a = (xy8.g) bqc.checkNotNull(gVar, "result");
        }

        @Override // xy8.k
        public xy8.g pickSubchannel(xy8.h hVar) {
            return this.a;
        }

        public String toString() {
            return tia.toStringHelper((Class<?>) d.class).add("result", this.a).toString();
        }
    }

    public final class e extends xy8.k {
        public final xy8.j a;
        public final AtomicBoolean b = new AtomicBoolean(false);

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e.this.a.requestConnection();
            }
        }

        public e(xy8.j jVar) {
            this.a = (xy8.j) bqc.checkNotNull(jVar, "subchannel");
        }

        @Override // xy8.k
        public xy8.g pickSubchannel(xy8.h hVar) {
            if (this.b.compareAndSet(false, true)) {
                nec.this.g.getSynchronizationContext().execute(new a());
            }
            return xy8.g.withNoResult();
        }
    }

    public nec(xy8.f fVar) {
        this.g = (xy8.f) bqc.checkNotNull(fVar, "helper");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processSubchannelState(xy8.j jVar, zs2 zs2Var) {
        xy8.k eVar;
        xy8.k dVar;
        ys2 state = zs2Var.getState();
        if (state == ys2.SHUTDOWN) {
            return;
        }
        ys2 ys2Var = ys2.TRANSIENT_FAILURE;
        if (state == ys2Var || state == ys2.IDLE) {
            this.g.refreshNameResolution();
        }
        if (this.i == ys2Var) {
            if (state == ys2.CONNECTING) {
                return;
            }
            if (state == ys2.IDLE) {
                requestConnection();
                return;
            }
        }
        int i = b.a[state.ordinal()];
        if (i != 1) {
            if (i == 2) {
                dVar = new d(xy8.g.withNoResult());
            } else if (i == 3) {
                eVar = new d(xy8.g.withSubchannel(jVar));
            } else {
                if (i != 4) {
                    throw new IllegalArgumentException("Unsupported state:" + state);
                }
                dVar = new d(xy8.g.withError(zs2Var.getStatus()));
            }
            updateBalancingState(state, dVar);
        }
        eVar = new e(jVar);
        dVar = eVar;
        updateBalancingState(state, dVar);
    }

    private void updateBalancingState(ys2 ys2Var, xy8.k kVar) {
        this.i = ys2Var;
        this.g.updateBalancingState(ys2Var, kVar);
    }

    @Override // defpackage.xy8
    public fhf acceptResolvedAddresses(xy8.i iVar) {
        c cVar;
        Boolean bool;
        List<nw4> addresses = iVar.getAddresses();
        if (addresses.isEmpty()) {
            fhf fhfVarWithDescription = fhf.t.withDescription("NameResolver returned no usable address. addrs=" + iVar.getAddresses() + ", attrs=" + iVar.getAttributes());
            handleNameResolutionError(fhfVarWithDescription);
            return fhfVarWithDescription;
        }
        if ((iVar.getLoadBalancingPolicyConfig() instanceof c) && (bool = (cVar = (c) iVar.getLoadBalancingPolicyConfig()).a) != null && bool.booleanValue()) {
            ArrayList arrayList = new ArrayList(addresses);
            Collections.shuffle(arrayList, cVar.b != null ? new Random(cVar.b.longValue()) : new Random());
            addresses = arrayList;
        }
        xy8.j jVar = this.h;
        if (jVar == null) {
            xy8.j jVarCreateSubchannel = this.g.createSubchannel(xy8.b.newBuilder().setAddresses(addresses).build());
            jVarCreateSubchannel.start(new a(jVarCreateSubchannel));
            this.h = jVarCreateSubchannel;
            updateBalancingState(ys2.CONNECTING, new d(xy8.g.withSubchannel(jVarCreateSubchannel)));
            jVarCreateSubchannel.requestConnection();
        } else {
            jVar.updateAddresses(addresses);
        }
        return fhf.e;
    }

    @Override // defpackage.xy8
    public void handleNameResolutionError(fhf fhfVar) {
        xy8.j jVar = this.h;
        if (jVar != null) {
            jVar.shutdown();
            this.h = null;
        }
        updateBalancingState(ys2.TRANSIENT_FAILURE, new d(xy8.g.withError(fhfVar)));
    }

    @Override // defpackage.xy8
    public void requestConnection() {
        xy8.j jVar = this.h;
        if (jVar != null) {
            jVar.requestConnection();
        }
    }

    @Override // defpackage.xy8
    public void shutdown() {
        xy8.j jVar = this.h;
        if (jVar != null) {
            jVar.shutdown();
        }
    }
}
