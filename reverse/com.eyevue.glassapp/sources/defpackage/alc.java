package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nPointerInputTestUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerInputTestUtil.kt\nandroidx/compose/ui/input/pointer/PointerInputTestUtilKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,158:1\n1#2:159\n33#3,6:160\n*S KotlinDebug\n*F\n+ 1 PointerInputTestUtil.kt\nandroidx/compose/ui/input/pointer/PointerInputTestUtilKt\n*L\n154#1:160,6\n*E\n"})
public final class alc {
    @dza
    public static final okc down(long j, long j2, float f, float f2, @k1b List<p77> list) {
        okc okcVar = new okc(mkc.m3286constructorimpl(j), j2, oib.Offset(f, f2), true, 1.0f, j2, oib.Offset(f, f2), false, false, 0, 0L, x5.g, (oo3) null);
        List<p77> list2 = list;
        return (list2 == null || list2.isEmpty()) ? okcVar : okcVar.m3601copyOHpmEuE((731 & 1) != 0 ? okcVar.a : 0L, (731 & 2) != 0 ? okcVar.b : 0L, (731 & 4) != 0 ? okcVar.c : 0L, (731 & 8) != 0 ? okcVar.d : false, (731 & 16) != 0 ? okcVar.f : 0L, (731 & 32) != 0 ? okcVar.g : 0L, (731 & 64) != 0 ? okcVar.h : false, (731 & 128) != 0 ? okcVar.i : 0, list, (731 & 512) != 0 ? okcVar.j : 0L);
    }

    public static /* synthetic */ okc down$default(long j, long j2, float f, float f2, List list, int i, Object obj) {
        if ((i & 2) != 0) {
            j2 = 0;
        }
        long j3 = j2;
        float f3 = (i & 4) != 0 ? 0.0f : f;
        float f4 = (i & 8) != 0 ? 0.0f : f2;
        if ((i & 16) != 0) {
            list = null;
        }
        return down(j, j3, f3, f4, list);
    }

    /* JADX INFO: renamed from: invokeOverAllPasses-H0pRuoY, reason: not valid java name */
    public static final void m177invokeOverAllPassesH0pRuoY(@dza an6<? super akc, ? super ckc, ? super xu7, u1h> an6Var, @dza akc akcVar, long j) {
        m181invokeOverPasseshUlJWOE(an6Var, akcVar, (List<? extends ckc>) t82.listOf((Object[]) new ckc[]{ckc.Initial, ckc.Main, ckc.Final}), j);
    }

    /* JADX INFO: renamed from: invokeOverAllPasses-H0pRuoY$default, reason: not valid java name */
    public static /* synthetic */ void m178invokeOverAllPassesH0pRuoY$default(an6 an6Var, akc akcVar, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = yu7.IntSize(Integer.MAX_VALUE, Integer.MAX_VALUE);
        }
        m177invokeOverAllPassesH0pRuoY(an6Var, akcVar, j);
    }

    /* JADX INFO: renamed from: invokeOverPass-hUlJWOE, reason: not valid java name */
    public static final void m179invokeOverPasshUlJWOE(@dza an6<? super akc, ? super ckc, ? super xu7, u1h> an6Var, @dza akc akcVar, @dza ckc ckcVar, long j) {
        m181invokeOverPasseshUlJWOE(an6Var, akcVar, (List<? extends ckc>) s82.listOf(ckcVar), j);
    }

    /* JADX INFO: renamed from: invokeOverPass-hUlJWOE$default, reason: not valid java name */
    public static /* synthetic */ void m180invokeOverPasshUlJWOE$default(an6 an6Var, akc akcVar, ckc ckcVar, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = yu7.IntSize(Integer.MAX_VALUE, Integer.MAX_VALUE);
        }
        m179invokeOverPasshUlJWOE(an6Var, akcVar, ckcVar, j);
    }

    /* JADX INFO: renamed from: invokeOverPasses-hUlJWOE, reason: not valid java name */
    public static final void m182invokeOverPasseshUlJWOE(@dza an6<? super akc, ? super ckc, ? super xu7, u1h> an6Var, @dza akc akcVar, @dza ckc[] ckcVarArr, long j) {
        m181invokeOverPasseshUlJWOE(an6Var, akcVar, (List<? extends ckc>) a80.toList(ckcVarArr), j);
    }

    /* JADX INFO: renamed from: invokeOverPasses-hUlJWOE$default, reason: not valid java name */
    public static /* synthetic */ void m184invokeOverPasseshUlJWOE$default(an6 an6Var, akc akcVar, ckc[] ckcVarArr, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = yu7.IntSize(Integer.MAX_VALUE, Integer.MAX_VALUE);
        }
        m182invokeOverPasseshUlJWOE((an6<? super akc, ? super ckc, ? super xu7, u1h>) an6Var, akcVar, ckcVarArr, j);
    }

    @dza
    public static final okc moveBy(@dza okc okcVar, long j, float f, float f2) {
        long jM3604getIdJ3iCeTQ = okcVar.m3604getIdJ3iCeTQ();
        long uptimeMillis = okcVar.getUptimeMillis();
        boolean pressed = okcVar.getPressed();
        return new okc(jM3604getIdJ3iCeTQ, okcVar.getUptimeMillis() + j, oib.Offset(kib.m2899getXimpl(okcVar.m3606getPositionF1C5BW0()) + f, kib.m2900getYimpl(okcVar.m3606getPositionF1C5BW0()) + f2), true, 1.0f, uptimeMillis, okcVar.m3606getPositionF1C5BW0(), pressed, false, 0, 0L, x5.g, (oo3) null);
    }

    public static /* synthetic */ okc moveBy$default(okc okcVar, long j, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            f2 = 0.0f;
        }
        return moveBy(okcVar, j, f, f2);
    }

    @dza
    public static final okc moveTo(@dza okc okcVar, long j, float f, float f2) {
        long jM3604getIdJ3iCeTQ = okcVar.m3604getIdJ3iCeTQ();
        long uptimeMillis = okcVar.getUptimeMillis();
        boolean pressed = okcVar.getPressed();
        return new okc(jM3604getIdJ3iCeTQ, j, oib.Offset(f, f2), true, 1.0f, uptimeMillis, okcVar.m3606getPositionF1C5BW0(), pressed, false, 0, 0L, x5.g, (oo3) null);
    }

    public static /* synthetic */ okc moveTo$default(okc okcVar, long j, float f, float f2, int i, Object obj) {
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            f2 = 0.0f;
        }
        return moveTo(okcVar, j, f, f2);
    }

    @dza
    public static final okc up(@dza okc okcVar, long j) {
        long jM3604getIdJ3iCeTQ = okcVar.m3604getIdJ3iCeTQ();
        long uptimeMillis = okcVar.getUptimeMillis();
        boolean pressed = okcVar.getPressed();
        return new okc(jM3604getIdJ3iCeTQ, j, okcVar.m3606getPositionF1C5BW0(), false, 1.0f, uptimeMillis, okcVar.m3606getPositionF1C5BW0(), pressed, false, 0, 0L, x5.g, (oo3) null);
    }

    /* JADX INFO: renamed from: invokeOverPasses-hUlJWOE, reason: not valid java name */
    public static final void m181invokeOverPasseshUlJWOE(@dza an6<? super akc, ? super ckc, ? super xu7, u1h> an6Var, @dza akc akcVar, @dza List<? extends ckc> list, long j) {
        if (akcVar.getChanges().isEmpty()) {
            throw new IllegalArgumentException("invokeOverPasses called with no changes");
        }
        if (list.isEmpty()) {
            throw new IllegalArgumentException("invokeOverPasses called with no passes");
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            an6Var.invoke(akcVar, list.get(i), xu7.m5240boximpl(j));
        }
    }

    /* JADX INFO: renamed from: invokeOverPasses-hUlJWOE$default, reason: not valid java name */
    public static /* synthetic */ void m183invokeOverPasseshUlJWOE$default(an6 an6Var, akc akcVar, List list, long j, int i, Object obj) {
        if ((i & 4) != 0) {
            j = yu7.IntSize(Integer.MAX_VALUE, Integer.MAX_VALUE);
        }
        m181invokeOverPasseshUlJWOE((an6<? super akc, ? super ckc, ? super xu7, u1h>) an6Var, akcVar, (List<? extends ckc>) list, j);
    }
}
