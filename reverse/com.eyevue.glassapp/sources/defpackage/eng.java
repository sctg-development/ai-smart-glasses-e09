package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTransformGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformGestureDetector.kt\nandroidx/compose/foundation/gestures/TransformGestureDetectorKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,255:1\n132#2,3:256\n33#2,4:259\n135#2,2:263\n38#2:265\n137#2:266\n33#2,6:267\n33#2,6:273\n33#2,6:279\n*S KotlinDebug\n*F\n+ 1 TransformGestureDetector.kt\nandroidx/compose/foundation/gestures/TransformGestureDetectorKt\n*L\n116#1:256,3\n116#1:259,4\n116#1:263,2\n116#1:265\n116#1:266\n131#1:267,6\n216#1:273,6\n242#1:279,6\n*E\n"})
public final class eng {

    @p9f({"SMAP\nTransformGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TransformGestureDetector.kt\nandroidx/compose/foundation/gestures/TransformGestureDetectorKt$detectTransformGestures$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,255:1\n101#2,2:256\n33#2,6:258\n103#2:264\n33#2,6:265\n101#2,2:271\n33#2,6:273\n103#2:279\n*S KotlinDebug\n*F\n+ 1 TransformGestureDetector.kt\nandroidx/compose/foundation/gestures/TransformGestureDetectorKt$detectTransformGestures$2\n*L\n62#1:256,2\n62#1:258,6\n62#1:264\n96#1:265,6\n103#1:271,2\n103#1:273,6\n103#1:279\n*E\n"})
    @si3(c = "androidx.compose.foundation.gestures.TransformGestureDetectorKt$detectTransformGestures$2", f = "TransformGestureDetector.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {59, 61}, m = "invokeSuspend", n = {"$this$awaitEachGesture", ld8.i, "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom", "$this$awaitEachGesture", ld8.i, "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom"}, s = {"L$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1", "L$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1"})
    public static final class a extends jpd implements wm6<ll0, uy2<? super u1h>, Object> {
        public /* synthetic */ Object C;
        public final /* synthetic */ boolean F;
        public final /* synthetic */ en6<kib, kib, Float, Float, u1h> H;
        public float a;
        public float b;
        public float c;
        public long d;
        public int e;
        public int f;
        public int m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(boolean z, en6<? super kib, ? super kib, ? super Float, ? super Float, u1h> en6Var, uy2<? super a> uy2Var) {
            super(2, uy2Var);
            this.F = z;
            this.H = en6Var;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            a aVar = new a(this.F, this.H, uy2Var);
            aVar.C = obj;
            return aVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza ll0 ll0Var, @k1b uy2<? super u1h> uy2Var) {
            return ((a) create(ll0Var, uy2Var)).invokeSuspend(u1h.a);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:22:0x00bb A[LOOP:0: B:18:0x00ab->B:22:0x00bb, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:75:0x00be A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:76:0x00b9 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x009d -> B:17:0x00a0). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.wo0
        @defpackage.k1b
        public final java.lang.Object invokeSuspend(@defpackage.dza java.lang.Object r26) {
            /*
                Method dump skipped, instruction units count: 442
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: eng.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: angle-k-4lQ0M, reason: not valid java name */
    private static final float m1719anglek4lQ0M(long j) {
        if (kib.m2899getXimpl(j) == 0.0f && kib.m2900getYimpl(j) == 0.0f) {
            return 0.0f;
        }
        return ((-((float) Math.atan2(kib.m2899getXimpl(j), kib.m2900getYimpl(j)))) * 180.0f) / 3.1415927f;
    }

    public static final long calculateCentroid(@dza akc akcVar, boolean z) {
        long jM2915getZeroF1C5BW0 = kib.b.m2915getZeroF1C5BW0();
        List<okc> changes = akcVar.getChanges();
        int size = changes.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            okc okcVar = changes.get(i2);
            if (okcVar.getPressed() && okcVar.getPreviousPressed()) {
                jM2915getZeroF1C5BW0 = kib.m2904plusMKHz9U(jM2915getZeroF1C5BW0, z ? okcVar.m3606getPositionF1C5BW0() : okcVar.m3607getPreviousPositionF1C5BW0());
                i++;
            }
        }
        return i == 0 ? kib.b.m2914getUnspecifiedF1C5BW0() : kib.m2894divtuRUvjQ(jM2915getZeroF1C5BW0, i);
    }

    public static /* synthetic */ long calculateCentroid$default(akc akcVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return calculateCentroid(akcVar, z);
    }

    public static final float calculateCentroidSize(@dza akc akcVar, boolean z) {
        long jCalculateCentroid = calculateCentroid(akcVar, z);
        float fM2897getDistanceimpl = 0.0f;
        if (kib.m2896equalsimpl0(jCalculateCentroid, kib.b.m2914getUnspecifiedF1C5BW0())) {
            return 0.0f;
        }
        List<okc> changes = akcVar.getChanges();
        int size = changes.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            okc okcVar = changes.get(i2);
            if (okcVar.getPressed() && okcVar.getPreviousPressed()) {
                fM2897getDistanceimpl += kib.m2897getDistanceimpl(kib.m2903minusMKHz9U(z ? okcVar.m3606getPositionF1C5BW0() : okcVar.m3607getPreviousPositionF1C5BW0(), jCalculateCentroid));
                i++;
            }
        }
        return fM2897getDistanceimpl / i;
    }

    public static /* synthetic */ float calculateCentroidSize$default(akc akcVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        return calculateCentroidSize(akcVar, z);
    }

    public static final long calculatePan(@dza akc akcVar) {
        long jCalculateCentroid = calculateCentroid(akcVar, true);
        kib.a aVar = kib.b;
        return kib.m2896equalsimpl0(jCalculateCentroid, aVar.m2914getUnspecifiedF1C5BW0()) ? aVar.m2915getZeroF1C5BW0() : kib.m2903minusMKHz9U(jCalculateCentroid, calculateCentroid(akcVar, false));
    }

    public static final float calculateRotation(@dza akc akcVar) {
        List<okc> changes = akcVar.getChanges();
        int size = changes.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = 1;
            if (i >= size) {
                break;
            }
            okc okcVar = changes.get(i);
            if (!okcVar.getPreviousPressed() || !okcVar.getPressed()) {
                i3 = 0;
            }
            i2 += i3;
            i++;
        }
        if (i2 < 2) {
            return 0.0f;
        }
        long jCalculateCentroid = calculateCentroid(akcVar, true);
        long jCalculateCentroid2 = calculateCentroid(akcVar, false);
        List<okc> changes2 = akcVar.getChanges();
        int size2 = changes2.size();
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i4 = 0; i4 < size2; i4++) {
            okc okcVar2 = changes2.get(i4);
            if (okcVar2.getPressed() && okcVar2.getPreviousPressed()) {
                long jM3606getPositionF1C5BW0 = okcVar2.m3606getPositionF1C5BW0();
                long jM2903minusMKHz9U = kib.m2903minusMKHz9U(okcVar2.m3607getPreviousPositionF1C5BW0(), jCalculateCentroid2);
                long jM2903minusMKHz9U2 = kib.m2903minusMKHz9U(jM3606getPositionF1C5BW0, jCalculateCentroid);
                float fM1719anglek4lQ0M = m1719anglek4lQ0M(jM2903minusMKHz9U2) - m1719anglek4lQ0M(jM2903minusMKHz9U);
                float fM2897getDistanceimpl = kib.m2897getDistanceimpl(kib.m2904plusMKHz9U(jM2903minusMKHz9U2, jM2903minusMKHz9U)) / 2.0f;
                if (fM1719anglek4lQ0M > 180.0f) {
                    fM1719anglek4lQ0M -= 360.0f;
                } else if (fM1719anglek4lQ0M < -180.0f) {
                    fM1719anglek4lQ0M += 360.0f;
                }
                f2 += fM1719anglek4lQ0M * fM2897getDistanceimpl;
                f += fM2897getDistanceimpl;
            }
        }
        if (f == 0.0f) {
            return 0.0f;
        }
        return f2 / f;
    }

    public static final float calculateZoom(@dza akc akcVar) {
        float fCalculateCentroidSize = calculateCentroidSize(akcVar, true);
        float fCalculateCentroidSize2 = calculateCentroidSize(akcVar, false);
        if (fCalculateCentroidSize == 0.0f || fCalculateCentroidSize2 == 0.0f) {
            return 1.0f;
        }
        return fCalculateCentroidSize / fCalculateCentroidSize2;
    }

    @k1b
    public static final Object detectTransformGestures(@dza zkc zkcVar, boolean z, @dza en6<? super kib, ? super kib, ? super Float, ? super Float, u1h> en6Var, @dza uy2<? super u1h> uy2Var) {
        Object objAwaitEachGesture = wd6.awaitEachGesture(zkcVar, new a(z, en6Var, null), uy2Var);
        return objAwaitEachGesture == w08.getCOROUTINE_SUSPENDED() ? objAwaitEachGesture : u1h.a;
    }

    public static /* synthetic */ Object detectTransformGestures$default(zkc zkcVar, boolean z, en6 en6Var, uy2 uy2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return detectTransformGestures(zkcVar, z, en6Var, uy2Var);
    }
}
