package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class c5e {
    public final e6e a;
    public final wfb<xwd, xwd> b;
    public final wfb<xwd, xwd> c = new e();
    public final wfb<xwd, xwd> d = new g();

    public class a implements wfb<xwd, xwd> {
        public final c4b<Long> b;
        public final /* synthetic */ e6e e;
        public final im6<xwd, xwd> a = c5e.c();
        public final im6<xwd, c4b<?>> c = new C0216a();
        public final im6<c4b<xwd>, c4b<xwd>> d = new b();

        /* JADX INFO: renamed from: c5e$a$a, reason: collision with other inner class name */
        public class C0216a implements im6<xwd, c4b<?>> {
            public C0216a() {
            }

            @Override // defpackage.im6
            public c4b<?> apply(xwd xwdVar) {
                return a.this.b;
            }
        }

        public class b implements im6<c4b<xwd>, c4b<xwd>> {
            public b() {
            }

            @Override // defpackage.im6
            public c4b<xwd> apply(c4b<xwd> c4bVar) {
                return c4bVar.take(1L);
            }
        }

        public class c implements im6<c4b<xwd>, deb<xwd>> {
            public c() {
            }

            @Override // defpackage.im6
            public deb<xwd> apply(c4b<xwd> c4bVar) {
                return c4bVar.window(c4bVar.switchMap(a.this.c)).flatMap(a.this.d).map(a.this.a);
            }
        }

        public a(e6e e6eVar) {
            this.e = e6eVar;
            this.b = c4b.timer(10L, TimeUnit.SECONDS, e6eVar);
        }

        @Override // defpackage.wfb
        /* JADX INFO: renamed from: apply */
        public deb<xwd> apply2(c4b<xwd> c4bVar) {
            return c4bVar.publish(new c());
        }
    }

    public class b implements wfb<xwd, xwd> {
        public final /* synthetic */ int a;
        public final /* synthetic */ long b;

        public class a implements im6<c4b<Object>, deb<?>> {
            public a() {
            }

            @Override // defpackage.im6
            public deb<?> apply(c4b<Object> c4bVar) {
                b bVar = b.this;
                return c4bVar.delay(bVar.b, TimeUnit.MILLISECONDS, c5e.this.a);
            }
        }

        public b(int i, long j) {
            this.a = i;
            this.b = j;
        }

        @Override // defpackage.wfb
        /* JADX INFO: renamed from: apply */
        public deb<xwd> apply2(c4b<xwd> c4bVar) {
            return c4bVar.take(this.a, TimeUnit.MILLISECONDS, c5e.this.a).repeatWhen(new a());
        }
    }

    public class c implements wfb<xwd, xwd> {
        public final /* synthetic */ wfb a;

        public class a implements im6<hz6<String, xwd>, c4b<xwd>> {
            public a() {
            }

            @Override // defpackage.im6
            public c4b<xwd> apply(hz6<String, xwd> hz6Var) {
                return hz6Var.compose(c.this.a);
            }
        }

        public class b implements im6<xwd, String> {
            public b() {
            }

            @Override // defpackage.im6
            public String apply(xwd xwdVar) {
                return xwdVar.getBluetoothDevice().getAddress();
            }
        }

        public c(wfb wfbVar) {
            this.a = wfbVar;
        }

        @Override // defpackage.wfb
        /* JADX INFO: renamed from: apply */
        public deb<xwd> apply2(c4b<xwd> c4bVar) {
            return c4bVar.groupBy(new b()).flatMap(new a());
        }
    }

    public class d implements im6<xwd, xwd> {
        @Override // defpackage.im6
        public xwd apply(xwd xwdVar) {
            return new xwd(xwdVar.getBluetoothDevice(), xwdVar.getRssi(), xwdVar.getTimestampNanos(), xwdVar.getScanRecord(), k4e.CALLBACK_TYPE_FIRST_MATCH, xwdVar.isConnectable());
        }
    }

    public class e implements wfb<xwd, xwd> {
        public e() {
        }

        @Override // defpackage.wfb
        /* JADX INFO: renamed from: apply */
        public deb<xwd> apply2(c4b<xwd> c4bVar) {
            return c4bVar.debounce(10L, TimeUnit.SECONDS, c5e.this.a).map(c5e.d());
        }
    }

    public class f implements im6<xwd, xwd> {
        @Override // defpackage.im6
        public xwd apply(xwd xwdVar) {
            return new xwd(xwdVar.getBluetoothDevice(), xwdVar.getRssi(), xwdVar.getTimestampNanos(), xwdVar.getScanRecord(), k4e.CALLBACK_TYPE_MATCH_LOST, xwdVar.isConnectable());
        }
    }

    public class g implements wfb<xwd, xwd> {

        public class a implements im6<c4b<xwd>, c4b<xwd>> {
            public a() {
            }

            @Override // defpackage.im6
            public c4b<xwd> apply(c4b<xwd> c4bVar) {
                return c4b.merge(c4bVar.compose(c5e.this.b), c4bVar.compose(c5e.this.c));
            }
        }

        public g() {
        }

        @Override // defpackage.wfb
        /* JADX INFO: renamed from: apply */
        public deb<xwd> apply2(c4b<xwd> c4bVar) {
            return c4bVar.publish(new a());
        }
    }

    @jp7
    public c5e(@esa(p02.g.a) e6e e6eVar) {
        this.a = e6eVar;
        this.b = new a(e6eVar);
    }

    public static im6<xwd, xwd> c() {
        return new d();
    }

    public static im6<xwd, xwd> d() {
        return new f();
    }

    private wfb<xwd, xwd> repeatedWindowTransformer(@nu7(from = 0, to = 4999) int i) {
        return new b(i, Math.max(TimeUnit.SECONDS.toMillis(5L) - ((long) i), 0L));
    }

    private wfb<xwd, xwd> scanModeBalancedTransformer() {
        return repeatedWindowTransformer(2500);
    }

    private wfb<xwd, xwd> scanModeLowPowerTransformer() {
        return repeatedWindowTransformer(500);
    }

    private static wfb<xwd, xwd> splitByAddressAndForEach(wfb<xwd, xwd> wfbVar) {
        return new c(wfbVar);
    }

    public wfb<xwd, xwd> a(int i) {
        if (i == 2) {
            return splitByAddressAndForEach(this.b);
        }
        if (i != 4) {
            return i != 6 ? cgb.identityTransformer() : splitByAddressAndForEach(this.d);
        }
        return splitByAddressAndForEach(this.c);
    }

    public wfb<xwd, xwd> b(int i) {
        if (i == -1) {
            zwd.w("Cannot emulate opportunistic scan mode since it is OS dependent - fallthrough to low power", new Object[0]);
        } else if (i != 0) {
            return i != 1 ? cgb.identityTransformer() : scanModeBalancedTransformer();
        }
        return scanModeLowPowerTransformer();
    }
}
