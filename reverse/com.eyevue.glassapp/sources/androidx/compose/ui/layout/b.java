package androidx.compose.ui.layout;

import defpackage.ah8;
import defpackage.dza;
import defpackage.fy9;
import defpackage.gm6;
import defpackage.jj8;
import defpackage.jy9;
import defpackage.l08;
import defpackage.o40;
import defpackage.p40;
import defpackage.ri8;
import defpackage.txa;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
public interface b extends jj8 {

    public static final class a implements txa.a {
        public a() {
        }

        @Override // txa.a
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
        public final jy9 mo653measure3p2s80s(@dza p40 p40Var, @dza fy9 fy9Var, long j) {
            return b.this.mo234approachMeasure3p2s80s(p40Var, fy9Var, j);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.layout.b$b, reason: collision with other inner class name */
    public static final class C0103b implements txa.a {
        public C0103b() {
        }

        @Override // txa.a
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final jy9 mo653measure3p2s80s(@dza p40 p40Var, @dza fy9 fy9Var, long j) {
            return b.this.mo234approachMeasure3p2s80s(p40Var, fy9Var, j);
        }
    }

    public static final class c extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(t tVar) {
            super(1);
            this.a = tVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            t.a.place$default(aVar, this.a, 0, 0, 0.0f, 4, null);
        }
    }

    public static final class d implements txa.a {
        public d() {
        }

        @Override // txa.a
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final jy9 mo653measure3p2s80s(@dza p40 p40Var, @dza fy9 fy9Var, long j) {
            return b.this.mo234approachMeasure3p2s80s(p40Var, fy9Var, j);
        }
    }

    public static final class e implements txa.a {
        public e() {
        }

        @Override // txa.a
        @dza
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final jy9 mo653measure3p2s80s(@dza p40 p40Var, @dza fy9 fy9Var, long j) {
            return b.this.mo234approachMeasure3p2s80s(p40Var, fy9Var, j);
        }
    }

    @dza
    /* JADX INFO: renamed from: approachMeasure-3p2s80s */
    jy9 mo234approachMeasure3p2s80s(@dza p40 p40Var, @dza fy9 fy9Var, long j);

    /* JADX INFO: renamed from: isMeasurementApproachInProgress-ozmzZPI */
    boolean mo235isMeasurementApproachInProgressozmzZPI(long j);

    default boolean isPlacementApproachInProgress(@dza t.a aVar, @dza ri8 ri8Var) {
        return false;
    }

    default int maxApproachIntrinsicHeight(@dza o40 o40Var, @dza l08 l08Var, int i) {
        return txa.a.maxHeight$ui_release(new a(), o40Var, l08Var, i);
    }

    default int maxApproachIntrinsicWidth(@dza o40 o40Var, @dza l08 l08Var, int i) {
        return txa.a.maxWidth$ui_release(new C0103b(), o40Var, l08Var, i);
    }

    @Override // defpackage.jj8
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s */
    default jy9 mo236measure3p2s80s(@dza n nVar, @dza fy9 fy9Var, long j) {
        t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(j);
        return n.layout$default(nVar, tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight(), null, new c(tVarMo1911measureBRTryo0), 4, null);
    }

    default int minApproachIntrinsicHeight(@dza o40 o40Var, @dza l08 l08Var, int i) {
        return txa.a.minHeight$ui_release(new d(), o40Var, l08Var, i);
    }

    default int minApproachIntrinsicWidth(@dza o40 o40Var, @dza l08 l08Var, int i) {
        return txa.a.minWidth$ui_release(new e(), o40Var, l08Var, i);
    }
}
