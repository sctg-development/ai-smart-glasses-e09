package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class b22 extends c4b<yvd.a> {
    public final wvd a;
    public final c4b<uvd.b> b;
    public final c4b<Boolean> c;
    public final t39 d;
    public final e6e e;

    public class a implements im6<Long, Boolean> {
        @Override // defpackage.im6
        public Boolean apply(Long l) {
            return Boolean.valueOf(l.longValue() == 0);
        }
    }

    public class b implements tqc<Long> {
        public final /* synthetic */ t39 a;

        public b(t39 t39Var) {
            this.a = t39Var;
        }

        @Override // defpackage.tqc
        public boolean test(Long l) {
            return !this.a.isLocationPermissionOk();
        }
    }

    public class c implements im6<uvd.b, c4b<yvd.a>> {
        public final /* synthetic */ c4b a;

        public class a implements im6<Boolean, yvd.a> {
            public a() {
            }

            @Override // defpackage.im6
            public yvd.a apply(Boolean bool) {
                return bool.booleanValue() ? yvd.a.READY : yvd.a.LOCATION_SERVICES_NOT_ENABLED;
            }
        }

        public c(c4b c4bVar) {
            this.a = c4bVar;
        }

        @Override // defpackage.im6
        public c4b<yvd.a> apply(uvd.b bVar) {
            return bVar != uvd.b.c ? c4b.just(yvd.a.BLUETOOTH_NOT_ENABLED) : this.a.map(new a());
        }
    }

    public class d implements im6<Boolean, c4b<yvd.a>> {
        public d() {
        }

        @Override // defpackage.im6
        public c4b<yvd.a> apply(Boolean bool) {
            b22 b22Var = b22.this;
            c4b<yvd.a> c4bVarDistinctUntilChanged = b22.a(b22Var.a, b22Var.b, b22Var.c).distinctUntilChanged();
            return bool.booleanValue() ? c4bVarDistinctUntilChanged.skip(1L) : c4bVarDistinctUntilChanged;
        }
    }

    @jp7
    public b22(wvd wvdVar, c4b<uvd.b> c4bVar, @esa(p02.e.a) c4b<Boolean> c4bVar2, t39 t39Var, @esa(p02.g.b) e6e e6eVar) {
        this.a = wvdVar;
        this.b = c4bVar;
        this.c = c4bVar2;
        this.d = t39Var;
        this.e = e6eVar;
    }

    @kya
    public static c4b<yvd.a> a(wvd wvdVar, c4b<uvd.b> c4bVar, c4b<Boolean> c4bVar2) {
        return c4bVar.startWithItem(wvdVar.isBluetoothEnabled() ? uvd.b.c : uvd.b.d).switchMap(new c(c4bVar2));
    }

    @kya
    private static oxe<Boolean> checkPermissionUntilGranted(t39 t39Var, e6e e6eVar) {
        return c4b.interval(0L, 1L, TimeUnit.SECONDS, e6eVar).takeWhile(new b(t39Var)).count().map(new a());
    }

    @Override // defpackage.c4b
    public void subscribeActual(wgb<? super yvd.a> wgbVar) {
        if (this.a.hasBluetoothAdapter()) {
            checkPermissionUntilGranted(this.d, this.e).flatMapObservable(new d()).subscribe(wgbVar);
        } else {
            wgbVar.onSubscribe(o84.empty());
            wgbVar.onComplete();
        }
    }
}
