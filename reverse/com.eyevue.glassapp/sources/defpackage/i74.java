package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@ks2
public class i74 implements j74, k74 {
    public final ny0<d31> a;
    public final c4b<d31> b;
    public final c4b<Object> c;

    public class a implements tu2<Throwable> {
        public a() {
        }

        @Override // defpackage.tu2
        public void accept(Throwable th) {
            zwd.e(th, "Failed to monitor adapter state.", new Object[0]);
        }
    }

    public class b implements tu2<d31> {
        public b() {
        }

        @Override // defpackage.tu2
        public void accept(d31 d31Var) {
            zwd.v("An exception received, indicating that the adapter has became unusable.", new Object[0]);
        }
    }

    public class c implements im6<Boolean, d31> {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // defpackage.im6
        public d31 apply(Boolean bool) {
            return c31.adapterDisabled(this.a);
        }
    }

    public class d implements k8 {
        public final /* synthetic */ o84 a;

        public d(o84 o84Var) {
            this.a = o84Var;
        }

        @Override // defpackage.k8
        public void run() {
            this.a.dispose();
        }
    }

    public class e implements im6<d31, deb<?>> {
        public e() {
        }

        @Override // defpackage.im6
        public deb<?> apply(d31 d31Var) {
            return c4b.error(d31Var);
        }
    }

    public class f implements tqc<Boolean> {
        @Override // defpackage.tqc
        public boolean test(Boolean bool) {
            return !bool.booleanValue();
        }
    }

    public class g implements im6<uvd.b, Boolean> {
        @Override // defpackage.im6
        public Boolean apply(uvd.b bVar) {
            return Boolean.valueOf(bVar.isUsable());
        }
    }

    @jp7
    public i74(@esa(v14.a) String str, wvd wvdVar, c4b<uvd.b> c4bVar) {
        ny0<d31> ny0VarCreate = ny0.create();
        this.a = ny0VarCreate;
        c4b<d31> c4bVarAutoConnect = ny0VarCreate.firstElement().toObservable().doOnTerminate(new d(awaitAdapterNotUsable(wvdVar, c4bVar).map(new c(str)).doOnNext(new b()).subscribe(ny0VarCreate, new a()))).replay().autoConnect(0);
        this.b = c4bVarAutoConnect;
        this.c = c4bVarAutoConnect.flatMap(new e());
    }

    private static c4b<Boolean> awaitAdapterNotUsable(wvd wvdVar, c4b<uvd.b> c4bVar) {
        return c4bVar.map(new g()).startWithItem(Boolean.valueOf(wvdVar.isBluetoothEnabled())).filter(new f());
    }

    @Override // defpackage.k74
    public <T> c4b<T> asErrorOnlyObservable() {
        return (c4b<T>) this.c;
    }

    @Override // defpackage.k74
    public c4b<d31> asValueOnlyObservable() {
        return this.b;
    }

    @Override // defpackage.j74
    public void onDisconnectedException(c31 c31Var) {
        this.a.accept(c31Var);
    }

    @Override // defpackage.j74
    public void onGattConnectionStateException(i31 i31Var) {
        this.a.accept(i31Var);
    }
}
