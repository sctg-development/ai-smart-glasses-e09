package defpackage;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
@ce3
public final class fe3 {

    public static final class b implements yqg.a {
        public Context a;

        private b() {
        }

        @Override // yqg.a
        public yqg build() {
            aqc.checkBuilderRequirement(this.a, Context.class);
            return new c(this.a);
        }

        @Override // yqg.a
        public b setApplicationContext(Context context) {
            this.a = (Context) aqc.checkNotNull(context);
            return this;
        }
    }

    public static final class c extends yqg {
        public b0d<dzd> C;
        public b0d<g6e> F;
        public b0d<qxh> H;
        public b0d<at3> L;
        public b0d<w5h> M;
        public b0d<zwh> N;
        public b0d<xqg> Q;
        public final c a;
        public b0d<Executor> b;
        public b0d<Context> c;
        public b0d d;
        public b0d e;
        public b0d f;
        public b0d<String> m;

        private void initialize(Context context) {
            this.b = fd4.provider(f05.create());
            id5 id5VarCreate = us7.create(context);
            this.c = id5VarCreate;
            d63 d63VarCreate = d63.create(id5VarCreate, zag.create(), abg.create());
            this.d = d63VarCreate;
            this.e = fd4.provider(fda.create(this.c, d63VarCreate));
            this.f = o7e.create(this.c, ny4.create(), py4.create());
            this.m = fd4.provider(oy4.create(this.c));
            this.C = fd4.provider(ezd.create(zag.create(), abg.create(), qy4.create(), this.f, this.m));
            y6e y6eVarCreate = y6e.create(zag.create());
            this.F = y6eVarCreate;
            a7e a7eVarCreate = a7e.create(this.c, this.C, y6eVarCreate, abg.create());
            this.H = a7eVarCreate;
            b0d<Executor> b0dVar = this.b;
            b0d b0dVar2 = this.e;
            b0d<dzd> b0dVar3 = this.C;
            this.L = bt3.create(b0dVar, b0dVar2, a7eVarCreate, b0dVar3, b0dVar3);
            b0d<Context> b0dVar4 = this.c;
            b0d b0dVar5 = this.e;
            b0d<dzd> b0dVar6 = this.C;
            this.M = x5h.create(b0dVar4, b0dVar5, b0dVar6, this.H, this.b, b0dVar6, zag.create(), abg.create(), this.C);
            b0d<Executor> b0dVar7 = this.b;
            b0d<dzd> b0dVar8 = this.C;
            this.N = axh.create(b0dVar7, b0dVar8, this.H, b0dVar8);
            this.Q = fd4.provider(zqg.create(zag.create(), abg.create(), this.L, this.M, this.N));
        }

        @Override // defpackage.yqg
        public ky4 a() {
            return this.C.get();
        }

        @Override // defpackage.yqg
        public xqg b() {
            return this.Q.get();
        }

        private c(Context context) {
            this.a = this;
            initialize(context);
        }
    }

    private fe3() {
    }

    public static yqg.a builder() {
        return new b();
    }
}
