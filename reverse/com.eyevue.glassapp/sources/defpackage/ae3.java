package defpackage;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothManager;
import android.content.ContentResolver;
import android.content.Context;
import android.location.LocationManager;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes5.dex */
@ee3
public final class ae3 {

    public static final class b implements p02.b {
        public Context a;

        private b() {
        }

        @Override // p02.b
        public p02 build() {
            ypc.checkBuilderRequirement(this.a, Context.class);
            return new c(this.a);
        }

        @Override // p02.b
        public b applicationContext(Context context) {
            this.a = (Context) ypc.checkNotNull(context);
            return this;
        }
    }

    public static final class c implements p02 {
        public c0d<e14> A;
        public c0d<d14.a> B;
        public c0d<swd> C;
        public c0d<p28> D;
        public c0d<sy7> E;
        public c0d<c5e> F;
        public c0d<g5e> G;
        public c0d<vu> H;
        public c0d<i5e> I;
        public c0d<k5e> J;
        public c0d<f5e> K;
        public c0d<q4e> L;
        public c0d<s4e> M;
        public c0d<p4e> N;
        public c0d<dz7> O;
        public c0d<e6e> P;
        public c0d<ExecutorService> Q;
        public c0d<p02.c> R;
        public c0d<mm0> S;
        public c0d<String[][]> T;
        public c0d<gw1> U;
        public c0d<hwd> V;
        public c0d<yvd> W;
        public final Context a;
        public final c b;
        public c0d<Context> c;
        public c0d<ContentResolver> d;
        public c0d<LocationManager> e;
        public c0d<iw1> f;
        public c0d<kw1> g;
        public c0d<Integer> h;
        public c0d<Boolean> i;
        public c0d<String[][]> j;
        public c0d<mw1> k;
        public c0d<Boolean> l;
        public c0d<w39> m;
        public c0d<y39> n;
        public c0d<BluetoothManager> o;
        public c0d<p71> p;
        public c0d<wvd> q;
        public c0d<ExecutorService> r;
        public c0d<e6e> s;
        public c0d<w12> t;
        public c0d<v12> u;
        public c0d<uvd> v;
        public c0d<t39> w;
        public c0d<q39> x;
        public c0d<c4b<Boolean>> y;
        public c0d<b22> z;

        public class a implements c0d<d14.a> {
            public a() {
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c0d
            public d14.a get() {
                return new f(c.this.b);
            }
        }

        private void initialize(Context context) {
            ld5 ld5VarCreate = ws7.create(context);
            this.c = ld5VarCreate;
            this.d = x02.create(ld5VarCreate);
            g12 g12VarCreate = g12.create(this.c);
            this.e = g12VarCreate;
            this.f = jw1.create(this.d, g12VarCreate);
            this.g = hd4.provider(lw1.create(this.c));
            this.h = n12.create(this.c);
            this.i = hd4.provider(f12.create(this.c));
            k12 k12VarCreate = k12.create(y02.create(), this.h, this.i);
            this.j = k12VarCreate;
            this.k = hd4.provider(nw1.create(this.g, k12VarCreate));
            this.l = d12.create(this.c, y02.create());
            this.m = x39.create(this.f, this.k, this.h, y02.create(), this.l);
            this.n = z39.create(this.f, this.k, this.l, this.i);
            u02 u02VarCreate = u02.create(this.c);
            this.o = u02VarCreate;
            this.p = q71.create(u02VarCreate);
            this.q = xvd.create(q02.create());
            c0d<ExecutorService> c0dVarProvider = hd4.provider(s02.create());
            this.r = c0dVarProvider;
            c0d<e6e> c0dVarProvider2 = hd4.provider(t02.create(c0dVarProvider));
            this.s = c0dVarProvider2;
            x12 x12VarCreate = x12.create(c0dVarProvider2);
            this.t = x12VarCreate;
            this.u = hd4.provider(x12VarCreate);
            this.v = vvd.create(this.c);
            i12 i12VarCreate = i12.create(y02.create(), v39.create(), this.m, this.n);
            this.w = i12VarCreate;
            this.x = r39.create(this.c, i12VarCreate);
            h12 h12VarCreate = h12.create(y02.create(), this.x);
            this.y = h12VarCreate;
            this.z = c22.create(this.q, this.v, h12VarCreate, this.w, v02.create());
            this.A = hd4.provider(f14.create());
            a aVar = new a();
            this.B = aVar;
            this.C = hd4.provider(twd.create(this.A, aVar));
            this.D = hd4.provider(e12.create(y02.create(), r28.create(), t28.create()));
            this.E = hd4.provider(ty7.create(z4e.create(), this.D));
            d5e d5eVarCreate = d5e.create(v02.create());
            this.F = d5eVarCreate;
            this.G = h5e.create(this.q, this.E, d5eVarCreate);
            wu wuVarCreate = wu.create(y02.create());
            this.H = wuVarCreate;
            this.I = j5e.create(this.q, this.E, this.F, wuVarCreate);
            this.J = l5e.create(this.q, this.E, this.F, this.H);
            this.K = hd4.provider(m12.create(y02.create(), this.G, this.I, this.J));
            r4e r4eVarCreate = r4e.create(this.q, this.w);
            this.L = r4eVarCreate;
            this.M = t4e.create(r4eVarCreate, v02.create());
            this.N = l12.create(y02.create(), this.L, this.M);
            this.O = ez7.create(this.C);
            this.P = hd4.provider(r02.create());
            c0d<ExecutorService> c0dVarProvider3 = hd4.provider(w02.create());
            this.Q = c0dVarProvider3;
            this.R = c12.create(this.r, this.P, c0dVarProvider3);
            this.S = nm0.create(this.q, this.H, this.E, this.O);
            j12 j12VarCreate = j12.create(y02.create(), this.h);
            this.T = j12VarCreate;
            this.U = hd4.provider(hw1.create(this.g, j12VarCreate));
            iwd iwdVarCreate = iwd.create(this.p, this.q, this.u, this.v, z4e.create(), this.w, this.z, this.C, this.K, this.N, this.O, this.s, this.R, this.S, this.k, this.U);
            this.V = iwdVarCreate;
            this.W = hd4.provider(iwdVarCreate);
        }

        private q39 locationServicesOkObservableApi23Factory() {
            return r39.newInstance(this.a, locationServicesStatus());
        }

        private t39 locationServicesStatus() {
            return i12.provideLocationServicesStatus(p02.d.n(), v39.create(), this.m, this.n);
        }

        private c4b<Boolean> namedObservableOfBoolean() {
            return h12.provideLocationServicesOkObservable(p02.d.n(), locationServicesOkObservableApi23Factory());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public wvd rxBleAdapterWrapper() {
            return new wvd(p02.d.f());
        }

        @Override // defpackage.p02
        public p39 locationServicesOkObservable() {
            return s39.newInstance(namedObservableOfBoolean());
        }

        @Override // defpackage.p02
        public yvd rxBleClient() {
            return this.W.get();
        }

        private c(Context context) {
            this.b = this;
            this.a = context;
            initialize(context);
        }
    }

    public static final class d implements tr2.a {
        public final c a;
        public final g b;
        public Boolean c;
        public Boolean d;
        public jcg e;

        @Override // tr2.a
        public tr2 build() {
            ypc.checkBuilderRequirement(this.c, Boolean.class);
            ypc.checkBuilderRequirement(this.d, Boolean.class);
            ypc.checkBuilderRequirement(this.e, jcg.class);
            return new e(this.a, this.b, this.c, this.d, this.e);
        }

        private d(c cVar, g gVar) {
            this.a = cVar;
            this.b = gVar;
        }

        @Override // tr2.a
        public d autoConnect(boolean z) {
            this.c = (Boolean) ypc.checkNotNull(Boolean.valueOf(z));
            return this;
        }

        @Override // tr2.a
        public d operationTimeout(jcg jcgVar) {
            this.e = (jcg) ypc.checkNotNull(jcgVar);
            return this;
        }

        @Override // tr2.a
        public d suppressOperationChecks(boolean z) {
            this.d = (Boolean) ypc.checkNotNull(Boolean.valueOf(z));
            return this;
        }
    }

    public static final class e implements tr2 {
        public c0d<kf7> A;
        public c0d<g74> B;
        public c0d C;
        public final Boolean a;
        public final c b;
        public final g c;
        public final e d;
        public c0d<l71> e;
        public c0d f;
        public c0d<vwd> g;
        public c0d<es2> h;
        public c0d<BluetoothGatt> i;
        public c0d<i69> j;
        public c0d<jcg> k;
        public c0d<lcg> l;
        public c0d<t8d> m;
        public c0d<ppb> n;
        public c0d o;
        public c0d p;
        public c0d q;
        public c0d r;
        public c0d<kwd> s;
        public c0d t;
        public c0d<x89> u;
        public c0d<Boolean> v;
        public c0d<nf7> w;
        public c0d<n69> x;
        public c0d<z9g> y;
        public c0d<mf7> z;

        private t21 bleConnectionCompat() {
            return new t21(this.b.a);
        }

        private void initialize(Boolean bool, Boolean bool2, jcg jcgVar) {
            this.e = hd4.provider(m71.create());
            this.f = hd4.provider(l74.create(this.c.d, this.b.q, this.b.v));
            this.g = hd4.provider(wwd.create(this.b.P, this.e, this.f, vsa.create()));
            this.h = hd4.provider(fs2.create(this.c.d, this.f, this.b.Q, this.b.s));
            this.i = zr2.create(this.e);
            this.j = j69.create(as2.create());
            this.k = ws7.create(jcgVar);
            cs2 cs2VarCreate = cs2.create(v02.create(), this.k);
            this.l = cs2VarCreate;
            this.m = u8d.create(this.g, this.i, cs2VarCreate);
            qpb qpbVarCreate = qpb.create(this.g, this.i, this.j, this.l, this.b.s, v02.create(), this.m);
            this.n = qpbVarCreate;
            this.o = hd4.provider(lle.create(this.h, this.i, qpbVarCreate));
            this.p = hd4.provider(s04.create(this.h, this.n));
            this.q = hd4.provider(b0b.create(b12.create(), a12.create(), z02.create(), this.i, this.g, this.p));
            this.r = hd4.provider(lla.create(this.g, yr2.create()));
            zw3 zw3Var = new zw3();
            this.s = zw3Var;
            c0d c0dVarProvider = hd4.provider(gla.create(zw3Var, xr2.create()));
            this.t = c0dVarProvider;
            this.u = y89.create(this.h, c0dVarProvider, this.s, this.n);
            this.v = ws7.create(bool2);
            of7 of7VarCreate = of7.create(as2.create());
            this.w = of7VarCreate;
            this.x = o69.create(of7VarCreate);
            aag aagVarCreate = aag.create(this.w);
            this.y = aagVarCreate;
            bs2 bs2VarCreate = bs2.create(this.v, this.x, aagVarCreate);
            this.z = bs2VarCreate;
            this.A = lf7.create(bs2VarCreate);
            zw3.setDelegate(this.s, hd4.provider(lwd.create(this.h, this.g, this.i, this.o, this.q, this.r, this.p, this.n, this.u, this.b.s, this.A)));
            this.B = h74.create(this.g, this.e, this.c.d, this.b.o, this.b.s, this.c.k, this.c.j);
            this.C = hd4.provider(d74.create(this.b.u, this.B));
        }

        @Override // defpackage.tr2
        public lr2 connectOperation() {
            return mr2.newInstance(this.c.bluetoothDevice(), bleConnectionCompat(), this.g.get(), this.e.get(), this.c.namedTimeoutConfiguration(), this.a.booleanValue(), (qs2) this.c.j.get());
        }

        @Override // defpackage.tr2
        public Set<ss2> connectionSubscriptionWatchers() {
            return hne.newSetBuilder(3).add((ss2) this.r.get()).add((ss2) this.C.get()).add(this.h.get()).build();
        }

        @Override // defpackage.tr2
        public vwd gattCallback() {
            return this.g.get();
        }

        @Override // defpackage.tr2
        public jwd rxBleConnection() {
            return this.s.get();
        }

        private e(c cVar, g gVar, Boolean bool, Boolean bool2, jcg jcgVar) {
            this.d = this;
            this.b = cVar;
            this.c = gVar;
            this.a = bool;
            initialize(bool, bool2, jcgVar);
        }
    }

    public static final class f implements d14.a {
        public final c a;
        public String b;

        @Override // d14.a
        public d14 build() {
            ypc.checkBuilderRequirement(this.b, String.class);
            return new g(this.a, this.b);
        }

        private f(c cVar) {
            this.a = cVar;
        }

        @Override // d14.a
        public f macAddress(String str) {
            this.b = (String) ypc.checkNotNull(str);
            return this;
        }
    }

    public static final class g implements d14 {
        public final String a;
        public final c b;
        public final g c;
        public c0d<String> d;
        public c0d<BluetoothDevice> e;
        public c0d<tr2.a> f;
        public c0d<ht2> g;
        public c0d<ny0<jwd.d>> h;
        public c0d i;
        public c0d<qs2> j;
        public c0d<lcg> k;

        public class a implements c0d<tr2.a> {
            public a() {
            }

            @Override // defpackage.c0d
            public tr2.a get() {
                return new d(g.this.b, g.this.c);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public BluetoothDevice bluetoothDevice() {
            return w14.provideBluetoothDevice(this.a, this.b.rxBleAdapterWrapper());
        }

        private void initialize(String str) {
            ld5 ld5VarCreate = ws7.create(str);
            this.d = ld5VarCreate;
            this.e = w14.create(ld5VarCreate, this.b.q);
            this.f = new a();
            this.g = it2.create(this.b.u, this.f, this.b.P);
            c0d<ny0<jwd.d>> c0dVarProvider = hd4.provider(y14.create());
            this.h = c0dVarProvider;
            this.i = hd4.provider(rwd.create(this.e, this.g, c0dVarProvider, this.b.U));
            this.j = hd4.provider(x14.create(this.h));
            this.k = a24.create(v02.create());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public lcg namedTimeoutConfiguration() {
            return z14.providesConnectTimeoutConf(v02.provideComputationScheduler());
        }

        @Override // defpackage.d14
        public nwd provideDevice() {
            return (nwd) this.i.get();
        }

        private g(c cVar, String str) {
            this.c = this;
            this.b = cVar;
            this.a = str;
            initialize(str);
        }
    }

    private ae3() {
    }

    public static p02.b builder() {
        return new b();
    }
}
