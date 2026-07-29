package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@bk7
public abstract class qc1 {

    @dza
    public static final a b = new a(null);
    public final long a;

    @p9f({"SMAP\nBrush.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Brush.kt\nandroidx/compose/ui/graphics/Brush$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,670:1\n1#2:671\n*E\n"})
    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: renamed from: horizontalGradient-8A-3gB4$default, reason: not valid java name */
        public static /* synthetic */ qc1 m3927horizontalGradient8A3gB4$default(a aVar, List list, float f, float f2, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                f = 0.0f;
            }
            if ((i2 & 4) != 0) {
                f2 = Float.POSITIVE_INFINITY;
            }
            if ((i2 & 8) != 0) {
                i = mag.b.m3261getClamp3opZhB0();
            }
            return aVar.m3937horizontalGradient8A3gB4((List<e92>) list, f, f2, i);
        }

        /* JADX INFO: renamed from: linearGradient-mHitzGk$default, reason: not valid java name */
        public static /* synthetic */ qc1 m3930linearGradientmHitzGk$default(a aVar, zvb[] zvbVarArr, long j, long j2, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                j = kib.b.m2915getZeroF1C5BW0();
            }
            long j3 = j;
            if ((i2 & 4) != 0) {
                j2 = kib.b.m2913getInfiniteF1C5BW0();
            }
            long j4 = j2;
            if ((i2 & 8) != 0) {
                i = mag.b.m3261getClamp3opZhB0();
            }
            return aVar.m3940linearGradientmHitzGk((zvb<Float, e92>[]) zvbVarArr, j3, j4, i);
        }

        /* JADX INFO: renamed from: radialGradient-P_Vx-Ks$default, reason: not valid java name */
        public static /* synthetic */ qc1 m3932radialGradientP_VxKs$default(a aVar, zvb[] zvbVarArr, long j, float f, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                j = kib.b.m2914getUnspecifiedF1C5BW0();
            }
            long j2 = j;
            if ((i2 & 4) != 0) {
                f = Float.POSITIVE_INFINITY;
            }
            float f2 = f;
            if ((i2 & 8) != 0) {
                i = mag.b.m3261getClamp3opZhB0();
            }
            return aVar.m3942radialGradientP_VxKs((zvb<Float, e92>[]) zvbVarArr, j2, f2, i);
        }

        /* JADX INFO: renamed from: sweepGradient-Uv8p0NA$default, reason: not valid java name */
        public static /* synthetic */ qc1 m3934sweepGradientUv8p0NA$default(a aVar, zvb[] zvbVarArr, long j, int i, Object obj) {
            if ((i & 2) != 0) {
                j = kib.b.m2914getUnspecifiedF1C5BW0();
            }
            return aVar.m3944sweepGradientUv8p0NA((zvb<Float, e92>[]) zvbVarArr, j);
        }

        /* JADX INFO: renamed from: verticalGradient-8A-3gB4$default, reason: not valid java name */
        public static /* synthetic */ qc1 m3935verticalGradient8A3gB4$default(a aVar, List list, float f, float f2, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                f = 0.0f;
            }
            if ((i2 & 4) != 0) {
                f2 = Float.POSITIVE_INFINITY;
            }
            if ((i2 & 8) != 0) {
                i = mag.b.m3261getClamp3opZhB0();
            }
            return aVar.m3945verticalGradient8A3gB4((List<e92>) list, f, f2, i);
        }

        @dza
        @edf
        /* JADX INFO: renamed from: horizontalGradient-8A-3gB4, reason: not valid java name */
        public final qc1 m3937horizontalGradient8A3gB4(@dza List<e92> list, float f, float f2, int i) {
            return m3939linearGradientmHitzGk(list, oib.Offset(f, 0.0f), oib.Offset(f2, 0.0f), i);
        }

        @dza
        @edf
        /* JADX INFO: renamed from: linearGradient-mHitzGk, reason: not valid java name */
        public final qc1 m3940linearGradientmHitzGk(@dza zvb<Float, e92>[] zvbVarArr, long j, long j2, int i) {
            ArrayList arrayList = new ArrayList(zvbVarArr.length);
            for (zvb<Float, e92> zvbVar : zvbVarArr) {
                arrayList.add(e92.m1574boximpl(zvbVar.getSecond().m1594unboximpl()));
            }
            ArrayList arrayList2 = new ArrayList(zvbVarArr.length);
            for (zvb<Float, e92> zvbVar2 : zvbVarArr) {
                arrayList2.add(Float.valueOf(zvbVar2.getFirst().floatValue()));
            }
            return new tt8(arrayList, arrayList2, j, j2, i, null);
        }

        @dza
        @edf
        /* JADX INFO: renamed from: radialGradient-P_Vx-Ks, reason: not valid java name */
        public final qc1 m3942radialGradientP_VxKs(@dza zvb<Float, e92>[] zvbVarArr, long j, float f, int i) {
            ArrayList arrayList = new ArrayList(zvbVarArr.length);
            for (zvb<Float, e92> zvbVar : zvbVarArr) {
                arrayList.add(e92.m1574boximpl(zvbVar.getSecond().m1594unboximpl()));
            }
            ArrayList arrayList2 = new ArrayList(zvbVarArr.length);
            for (zvb<Float, e92> zvbVar2 : zvbVarArr) {
                arrayList2.add(Float.valueOf(zvbVar2.getFirst().floatValue()));
            }
            return new h6d(arrayList, arrayList2, j, f, i, null);
        }

        @dza
        @edf
        /* JADX INFO: renamed from: sweepGradient-Uv8p0NA, reason: not valid java name */
        public final qc1 m3944sweepGradientUv8p0NA(@dza zvb<Float, e92>[] zvbVarArr, long j) {
            ArrayList arrayList = new ArrayList(zvbVarArr.length);
            for (zvb<Float, e92> zvbVar : zvbVarArr) {
                arrayList.add(e92.m1574boximpl(zvbVar.getSecond().m1594unboximpl()));
            }
            ArrayList arrayList2 = new ArrayList(zvbVarArr.length);
            for (zvb<Float, e92> zvbVar2 : zvbVarArr) {
                arrayList2.add(Float.valueOf(zvbVar2.getFirst().floatValue()));
            }
            return new csf(j, arrayList, arrayList2, null);
        }

        @dza
        @edf
        /* JADX INFO: renamed from: verticalGradient-8A-3gB4, reason: not valid java name */
        public final qc1 m3945verticalGradient8A3gB4(@dza List<e92> list, float f, float f2, int i) {
            return m3939linearGradientmHitzGk(list, oib.Offset(0.0f, f), oib.Offset(0.0f, f2), i);
        }

        private a() {
        }

        @dza
        @edf
        /* JADX INFO: renamed from: horizontalGradient-8A-3gB4, reason: not valid java name */
        public final qc1 m3938horizontalGradient8A3gB4(@dza zvb<Float, e92>[] zvbVarArr, float f, float f2, int i) {
            return m3940linearGradientmHitzGk((zvb<Float, e92>[]) Arrays.copyOf(zvbVarArr, zvbVarArr.length), oib.Offset(f, 0.0f), oib.Offset(f2, 0.0f), i);
        }

        @dza
        @edf
        /* JADX INFO: renamed from: verticalGradient-8A-3gB4, reason: not valid java name */
        public final qc1 m3946verticalGradient8A3gB4(@dza zvb<Float, e92>[] zvbVarArr, float f, float f2, int i) {
            return m3940linearGradientmHitzGk((zvb<Float, e92>[]) Arrays.copyOf(zvbVarArr, zvbVarArr.length), oib.Offset(0.0f, f), oib.Offset(0.0f, f2), i);
        }

        /* JADX INFO: renamed from: horizontalGradient-8A-3gB4$default, reason: not valid java name */
        public static /* synthetic */ qc1 m3928horizontalGradient8A3gB4$default(a aVar, zvb[] zvbVarArr, float f, float f2, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                f = 0.0f;
            }
            if ((i2 & 4) != 0) {
                f2 = Float.POSITIVE_INFINITY;
            }
            if ((i2 & 8) != 0) {
                i = mag.b.m3261getClamp3opZhB0();
            }
            return aVar.m3938horizontalGradient8A3gB4((zvb<Float, e92>[]) zvbVarArr, f, f2, i);
        }

        /* JADX INFO: renamed from: sweepGradient-Uv8p0NA$default, reason: not valid java name */
        public static /* synthetic */ qc1 m3933sweepGradientUv8p0NA$default(a aVar, List list, long j, int i, Object obj) {
            if ((i & 2) != 0) {
                j = kib.b.m2914getUnspecifiedF1C5BW0();
            }
            return aVar.m3943sweepGradientUv8p0NA((List<e92>) list, j);
        }

        /* JADX INFO: renamed from: verticalGradient-8A-3gB4$default, reason: not valid java name */
        public static /* synthetic */ qc1 m3936verticalGradient8A3gB4$default(a aVar, zvb[] zvbVarArr, float f, float f2, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                f = 0.0f;
            }
            if ((i2 & 4) != 0) {
                f2 = Float.POSITIVE_INFINITY;
            }
            if ((i2 & 8) != 0) {
                i = mag.b.m3261getClamp3opZhB0();
            }
            return aVar.m3946verticalGradient8A3gB4((zvb<Float, e92>[]) zvbVarArr, f, f2, i);
        }

        /* JADX INFO: renamed from: radialGradient-P_Vx-Ks$default, reason: not valid java name */
        public static /* synthetic */ qc1 m3931radialGradientP_VxKs$default(a aVar, List list, long j, float f, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                j = kib.b.m2914getUnspecifiedF1C5BW0();
            }
            long j2 = j;
            if ((i2 & 4) != 0) {
                f = Float.POSITIVE_INFINITY;
            }
            float f2 = f;
            if ((i2 & 8) != 0) {
                i = mag.b.m3261getClamp3opZhB0();
            }
            return aVar.m3941radialGradientP_VxKs((List<e92>) list, j2, f2, i);
        }

        @dza
        @edf
        /* JADX INFO: renamed from: linearGradient-mHitzGk, reason: not valid java name */
        public final qc1 m3939linearGradientmHitzGk(@dza List<e92> list, long j, long j2, int i) {
            return new tt8(list, null, j, j2, i, null);
        }

        @dza
        @edf
        /* JADX INFO: renamed from: radialGradient-P_Vx-Ks, reason: not valid java name */
        public final qc1 m3941radialGradientP_VxKs(@dza List<e92> list, long j, float f, int i) {
            return new h6d(list, null, j, f, i, null);
        }

        @dza
        @edf
        /* JADX INFO: renamed from: sweepGradient-Uv8p0NA, reason: not valid java name */
        public final qc1 m3943sweepGradientUv8p0NA(@dza List<e92> list, long j) {
            return new csf(j, list, null, null);
        }

        /* JADX INFO: renamed from: linearGradient-mHitzGk$default, reason: not valid java name */
        public static /* synthetic */ qc1 m3929linearGradientmHitzGk$default(a aVar, List list, long j, long j2, int i, int i2, Object obj) {
            if ((i2 & 2) != 0) {
                j = kib.b.m2915getZeroF1C5BW0();
            }
            long j3 = j;
            if ((i2 & 4) != 0) {
                j2 = kib.b.m2913getInfiniteF1C5BW0();
            }
            long j4 = j2;
            if ((i2 & 8) != 0) {
                i = mag.b.m3261getClamp3opZhB0();
            }
            return aVar.m3939linearGradientmHitzGk((List<e92>) list, j3, j4, i);
        }
    }

    public /* synthetic */ qc1(oo3 oo3Var) {
        this();
    }

    /* JADX INFO: renamed from: applyTo-Pq9zytI */
    public abstract void mo3827applyToPq9zytI(long j, @dza pvb pvbVar, float f);

    /* JADX INFO: renamed from: getIntrinsicSize-NH-jbRc */
    public long mo2138getIntrinsicSizeNHjbRc() {
        return this.a;
    }

    private qc1() {
        this.a = v3f.b.m4826getUnspecifiedNHjbRc();
    }
}
