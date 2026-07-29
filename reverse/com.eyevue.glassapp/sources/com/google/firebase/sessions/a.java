package com.google.firebase.sessions;

import android.content.Context;
import defpackage.a0d;
import defpackage.ame;
import defpackage.avc;
import defpackage.bme;
import defpackage.bo5;
import defpackage.cne;
import defpackage.de3;
import defpackage.dne;
import defpackage.doe;
import defpackage.ene;
import defpackage.eoe;
import defpackage.eqc;
import defpackage.fne;
import defpackage.g40;
import defpackage.gd4;
import defpackage.gre;
import defpackage.hme;
import defpackage.hre;
import defpackage.ime;
import defpackage.ire;
import defpackage.j09;
import defpackage.jd5;
import defpackage.jl5;
import defpackage.jme;
import defpackage.jo5;
import defpackage.kbg;
import defpackage.kme;
import defpackage.l09;
import defpackage.lme;
import defpackage.mgd;
import defpackage.ngd;
import defpackage.nqg;
import defpackage.ogd;
import defpackage.q9h;
import defpackage.qgd;
import defpackage.qx4;
import defpackage.sg3;
import defpackage.sn5;
import defpackage.sx4;
import defpackage.vs7;
import defpackage.xle;
import defpackage.y03;
import defpackage.zle;
import defpackage.zuc;
import defpackage.zzc;

/* JADX INFO: loaded from: classes5.dex */
@de3
public final class a {

    public static final class b implements com.google.firebase.sessions.b.a {
        public Context a;
        public y03 b;
        public y03 c;
        public jl5 d;
        public sn5 e;
        public zzc<nqg> f;

        private b() {
        }

        @Override // com.google.firebase.sessions.b.a
        public com.google.firebase.sessions.b build() {
            eqc.checkBuilderRequirement(this.a, Context.class);
            eqc.checkBuilderRequirement(this.b, y03.class);
            eqc.checkBuilderRequirement(this.c, y03.class);
            eqc.checkBuilderRequirement(this.d, jl5.class);
            eqc.checkBuilderRequirement(this.e, sn5.class);
            eqc.checkBuilderRequirement(this.f, zzc.class);
            return new c(this.a, this.b, this.c, this.d, this.e, this.f);
        }

        @Override // com.google.firebase.sessions.b.a
        public /* bridge */ /* synthetic */ com.google.firebase.sessions.b.a transportFactoryProvider(zzc zzcVar) {
            return transportFactoryProvider((zzc<nqg>) zzcVar);
        }

        @Override // com.google.firebase.sessions.b.a
        public b appContext(Context context) {
            this.a = (Context) eqc.checkNotNull(context);
            return this;
        }

        @Override // com.google.firebase.sessions.b.a
        public b backgroundDispatcher(y03 y03Var) {
            this.b = (y03) eqc.checkNotNull(y03Var);
            return this;
        }

        @Override // com.google.firebase.sessions.b.a
        public b blockingDispatcher(y03 y03Var) {
            this.c = (y03) eqc.checkNotNull(y03Var);
            return this;
        }

        @Override // com.google.firebase.sessions.b.a
        public b firebaseApp(jl5 jl5Var) {
            this.d = (jl5) eqc.checkNotNull(jl5Var);
            return this;
        }

        @Override // com.google.firebase.sessions.b.a
        public b firebaseInstallationsApi(sn5 sn5Var) {
            this.e = (sn5) eqc.checkNotNull(sn5Var);
            return this;
        }

        @Override // com.google.firebase.sessions.b.a
        public b transportFactoryProvider(zzc<nqg> zzcVar) {
            this.f = (zzc) eqc.checkNotNull(zzcVar);
            return this;
        }
    }

    public static final class c implements com.google.firebase.sessions.b {
        public final c a;
        public a0d<jl5> b;
        public a0d<Context> c;
        public a0d<j09> d;
        public a0d<kbg> e;
        public a0d<sn5> f;
        public a0d<g40> g;
        public a0d<y03> h;
        public a0d<ngd> i;
        public a0d<y03> j;
        public a0d<sg3<xle>> k;
        public a0d<doe> l;
        public a0d<mgd> m;
        public a0d<ene> n;
        public a0d<q9h> o;
        public a0d<kme> p;
        public a0d<zzc<nqg>> q;
        public a0d<qx4> r;
        public a0d<ime> s;
        public a0d<ame> t;
        public a0d<sg3<zle>> u;
        public a0d<zuc> v;
        public a0d<hre> w;
        public a0d<cne> x;
        public a0d<bo5> y;

        private void initialize(Context context, y03 y03Var, y03 y03Var2, jl5 jl5Var, sn5 sn5Var, zzc<nqg> zzcVar) {
            this.b = vs7.create(jl5Var);
            jd5 jd5VarCreate = vs7.create(context);
            this.c = jd5VarCreate;
            this.d = gd4.provider(l09.create(jd5VarCreate));
            this.e = gd4.provider(f.create());
            this.f = vs7.create(sn5Var);
            this.g = gd4.provider(com.google.firebase.sessions.c.create(this.b));
            jd5 jd5VarCreate2 = vs7.create(y03Var2);
            this.h = jd5VarCreate2;
            this.i = gd4.provider(ogd.create(this.g, jd5VarCreate2));
            this.j = vs7.create(y03Var);
            a0d<sg3<xle>> a0dVarProvider = gd4.provider(d.create(this.c, this.h));
            this.k = a0dVarProvider;
            a0d<doe> a0dVarProvider2 = gd4.provider(eoe.create(this.j, this.e, a0dVarProvider));
            this.l = a0dVarProvider2;
            a0d<mgd> a0dVarProvider3 = gd4.provider(qgd.create(this.e, this.f, this.g, this.i, a0dVarProvider2));
            this.m = a0dVarProvider3;
            this.n = gd4.provider(fne.create(this.d, a0dVarProvider3));
            a0d<q9h> a0dVarProvider4 = gd4.provider(g.create());
            this.o = a0dVarProvider4;
            this.p = gd4.provider(lme.create(this.e, a0dVarProvider4));
            jd5 jd5VarCreate3 = vs7.create(zzcVar);
            this.q = jd5VarCreate3;
            a0d<qx4> a0dVarProvider5 = gd4.provider(sx4.create(jd5VarCreate3));
            this.r = a0dVarProvider5;
            this.s = gd4.provider(jme.create(this.b, this.f, this.n, a0dVarProvider5, this.j));
            a0d<ame> a0dVarProvider6 = gd4.provider(bme.create(this.p));
            this.t = a0dVarProvider6;
            this.u = gd4.provider(e.create(this.c, this.h, a0dVarProvider6));
            a0d<zuc> a0dVarProvider7 = gd4.provider(avc.create(this.c, this.o));
            this.v = a0dVarProvider7;
            a0d<hre> a0dVarProvider8 = gd4.provider(ire.create(this.n, this.p, this.s, this.e, this.u, a0dVarProvider7, this.j));
            this.w = a0dVarProvider8;
            a0d<cne> a0dVarProvider9 = gd4.provider(dne.create(a0dVarProvider8));
            this.x = a0dVarProvider9;
            this.y = gd4.provider(jo5.create(this.b, this.n, this.j, a0dVarProvider9));
        }

        @Override // com.google.firebase.sessions.b
        public bo5 getFirebaseSessions() {
            return this.y.get();
        }

        @Override // com.google.firebase.sessions.b
        public hme getSessionFirelogPublisher() {
            return this.s.get();
        }

        @Override // com.google.firebase.sessions.b
        public kme getSessionGenerator() {
            return this.p.get();
        }

        @Override // com.google.firebase.sessions.b
        public ene getSessionsSettings() {
            return this.n.get();
        }

        @Override // com.google.firebase.sessions.b
        public gre getSharedSessionRepository() {
            return this.w.get();
        }

        private c(Context context, y03 y03Var, y03 y03Var2, jl5 jl5Var, sn5 sn5Var, zzc<nqg> zzcVar) {
            this.a = this;
            initialize(context, y03Var, y03Var2, jl5Var, sn5Var, zzcVar);
        }
    }

    private a() {
    }

    public static com.google.firebase.sessions.b.a builder() {
        return new b();
    }
}
