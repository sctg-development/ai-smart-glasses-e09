package defpackage;

import androidx.compose.ui.layout.n;

/* JADX INFO: loaded from: classes.dex */
public interface jj8 extends ww3 {

    public static final class a implements txa.f {
        public a() {
        }

        @Override // txa.f
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
        public final jy9 mo2480measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
            return jj8.this.mo236measure3p2s80s(nVar, fy9Var, j);
        }
    }

    public static final class b implements txa.f {
        public b() {
        }

        @Override // txa.f
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final jy9 mo2480measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
            return jj8.this.mo236measure3p2s80s(nVar, fy9Var, j);
        }
    }

    public static final class c implements txa.f {
        public c() {
        }

        @Override // txa.f
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final jy9 mo2480measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
            return jj8.this.mo236measure3p2s80s(nVar, fy9Var, j);
        }
    }

    public static final class d implements txa.f {
        public d() {
        }

        @Override // txa.f
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final jy9 mo2480measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
            return jj8.this.mo236measure3p2s80s(nVar, fy9Var, j);
        }
    }

    default int maxIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return txa.a.maxHeight$ui_release(new a(), n08Var, l08Var, i);
    }

    default int maxIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return txa.a.maxWidth$ui_release(new b(), n08Var, l08Var, i);
    }

    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j);

    default int minIntrinsicHeight(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return txa.a.minHeight$ui_release(new c(), n08Var, l08Var, i);
    }

    default int minIntrinsicWidth(@dza n08 n08Var, @dza l08 l08Var, int i) {
        return txa.a.minWidth$ui_release(new d(), n08Var, l08Var, i);
    }
}
