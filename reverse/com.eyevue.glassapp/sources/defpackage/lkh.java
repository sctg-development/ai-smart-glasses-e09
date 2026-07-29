package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nVisibilityThresholds.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VisibilityThresholds.kt\nandroidx/compose/animation/core/VisibilityThresholdsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,115:1\n168#2:116\n*S KotlinDebug\n*F\n+ 1 VisibilityThresholds.kt\nandroidx/compose/animation/core/VisibilityThresholdsKt\n*L\n68#1:116\n*E\n"})
public final class lkh {
    public static final float a = 0.1f;
    public static final float b = 0.5f;

    @dza
    public static final ocd c;

    @dza
    public static final Map<wtg<?, ?>, Float> d;

    static {
        Float fValueOf = Float.valueOf(0.5f);
        c = new ocd(0.5f, 0.5f, 0.5f, 0.5f);
        wtg<Integer, sy> vectorConverter = ibh.getVectorConverter(lt7.a);
        Float fValueOf2 = Float.valueOf(1.0f);
        zvb zvbVar = rtg.to(vectorConverter, fValueOf2);
        zvb zvbVar2 = rtg.to(ibh.getVectorConverter(xu7.b), fValueOf2);
        zvb zvbVar3 = rtg.to(ibh.getVectorConverter(gu7.b), fValueOf2);
        zvb zvbVar4 = rtg.to(ibh.getVectorConverter(ns5.a), Float.valueOf(0.01f));
        zvb zvbVar5 = rtg.to(ibh.getVectorConverter(ocd.e), fValueOf);
        zvb zvbVar6 = rtg.to(ibh.getVectorConverter(v3f.b), fValueOf);
        zvb zvbVar7 = rtg.to(ibh.getVectorConverter(kib.b), fValueOf);
        wtg<yf4, sy> vectorConverter2 = ibh.getVectorConverter(yf4.b);
        Float fValueOf3 = Float.valueOf(0.1f);
        d = pg9.mapOf(zvbVar, zvbVar2, zvbVar3, zvbVar4, zvbVar5, zvbVar6, zvbVar7, rtg.to(vectorConverter2, fValueOf3), rtg.to(ibh.getVectorConverter(bg4.b), fValueOf3));
    }

    public static final long getVisibilityThreshold(@dza gu7.a aVar) {
        return hu7.IntOffset(1, 1);
    }

    @dza
    public static final Map<wtg<?, ?>, Float> getVisibilityThresholdMap() {
        return d;
    }

    public static final long getVisibilityThreshold(@dza kib.a aVar) {
        return oib.Offset(0.5f, 0.5f);
    }

    public static final int getVisibilityThreshold(@dza lt7 lt7Var) {
        return 1;
    }

    public static final long getVisibilityThreshold(@dza bg4.a aVar) {
        yf4.a aVar2 = yf4.b;
        return ag4.m129DpOffsetYgX7TsA(getVisibilityThreshold(aVar2), getVisibilityThreshold(aVar2));
    }

    public static final long getVisibilityThreshold(@dza v3f.a aVar) {
        return c4f.Size(0.5f, 0.5f);
    }

    public static final long getVisibilityThreshold(@dza xu7.a aVar) {
        return yu7.IntSize(1, 1);
    }

    @dza
    public static final ocd getVisibilityThreshold(@dza ocd.a aVar) {
        return c;
    }

    public static final float getVisibilityThreshold(@dza yf4.a aVar) {
        return yf4.m5426constructorimpl(0.1f);
    }
}
