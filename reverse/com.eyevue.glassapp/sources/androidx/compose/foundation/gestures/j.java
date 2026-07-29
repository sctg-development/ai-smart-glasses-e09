package androidx.compose.foundation.gestures;

import defpackage.ah8;
import defpackage.dza;
import defpackage.gm6;
import defpackage.jng;
import defpackage.k1b;
import defpackage.kib;
import defpackage.ld8;
import defpackage.lq3;
import defpackage.p9f;
import defpackage.si3;
import defpackage.u55;
import defpackage.uy2;
import defpackage.xy2;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTransformable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transformable.kt\nandroidx/compose/foundation/gestures/TransformableKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,277:1\n101#2,2:278\n33#2,6:280\n103#2:286\n33#2,6:287\n101#2,2:293\n33#2,6:295\n103#2:301\n101#2,2:302\n33#2,6:304\n103#2:310\n*S KotlinDebug\n*F\n+ 1 Transformable.kt\nandroidx/compose/foundation/gestures/TransformableKt\n*L\n219#1:278,2\n219#1:280,6\n219#1:286\n253#1:287,6\n264#1:293,2\n264#1:295,6\n264#1:301\n265#1:302,2\n265#1:304,6\n265#1:310\n*E\n"})
public final class j {

    @si3(c = "androidx.compose.foundation.gestures.TransformableKt", f = "Transformable.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {216, lq3.j, 262}, m = "detectZoom", n = {"$this$detectZoom", "channel", "canPan", "panZoomLock", ld8.i, "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom", "$this$detectZoom", "channel", "canPan", "panZoomLock", ld8.i, "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom", "$this$detectZoom", "channel", "canPan", "event", "panZoomLock", ld8.i, "zoom", "pan", "pastTouchSlop", "touchSlop", "lockedToPanZoom", "canceled"}, s = {"L$0", "L$1", "L$2", "Z$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1", "L$0", "L$1", "L$2", "Z$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1", "L$0", "L$1", "L$2", "L$3", "Z$0", "F$0", "F$1", "J$0", "I$0", "F$2", "I$1", "I$2"})
    public static final class a extends xy2 {
        public float C;
        public long F;
        public int H;
        public int L;
        public int M;
        public /* synthetic */ Object N;
        public int Q;
        public Object a;
        public Object b;
        public Object c;
        public Object d;
        public boolean e;
        public float f;
        public float m;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.N = obj;
            this.Q |= Integer.MIN_VALUE;
            return j.detectZoom(null, false, null, null, this);
        }
    }

    public static final class b extends ah8 implements gm6<kib, Boolean> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ Boolean invoke(kib kibVar) {
            return m306invokek4lQ0M(kibVar.m2909unboximpl());
        }

        @dza
        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final Boolean m306invokek4lQ0M(long j) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:104:0x0143 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:105:0x013e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0132  */
    /* JADX WARN: Code duplicated, block: B:31:0x0140 A[LOOP:2: B:27:0x0130->B:31:0x0140, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0274 -> B:82:0x0280). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object detectZoom(defpackage.ll0 r29, boolean r30, defpackage.zr1<androidx.compose.foundation.gestures.i> r31, defpackage.gm6<? super defpackage.kib, java.lang.Boolean> r32, defpackage.uy2<? super defpackage.u1h> r33) {
        /*
            Method dump skipped, instruction units count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.j.detectZoom(ll0, boolean, zr1, gm6, uy2):java.lang.Object");
    }

    @dza
    public static final androidx.compose.ui.e transformable(@dza androidx.compose.ui.e eVar, @dza jng jngVar, boolean z, boolean z2) {
        return transformable(eVar, jngVar, b.a, z, z2);
    }

    public static /* synthetic */ androidx.compose.ui.e transformable$default(androidx.compose.ui.e eVar, jng jngVar, boolean z, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = true;
        }
        return transformable(eVar, jngVar, z, z2);
    }

    @dza
    @u55
    public static final androidx.compose.ui.e transformable(@dza androidx.compose.ui.e eVar, @dza jng jngVar, @dza gm6<? super kib, Boolean> gm6Var, boolean z, boolean z2) {
        return eVar.then(new TransformableElement(jngVar, gm6Var, z, z2));
    }

    public static /* synthetic */ androidx.compose.ui.e transformable$default(androidx.compose.ui.e eVar, jng jngVar, gm6 gm6Var, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        return transformable(eVar, jngVar, gm6Var, z, z2);
    }
}
