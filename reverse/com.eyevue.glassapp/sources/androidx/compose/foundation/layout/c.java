package androidx.compose.foundation.layout;

import defpackage.a80;
import defpackage.ah8;
import defpackage.bk7;
import defpackage.cz3;
import defpackage.dza;
import defpackage.edf;
import defpackage.k1b;
import defpackage.om;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.t08;
import defpackage.ti8;
import defpackage.u1h;
import defpackage.wm6;
import defpackage.yf4;

/* JADX INFO: loaded from: classes.dex */
@bk7
@p9f({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,715:1\n706#1,2:721\n709#1,5:726\n706#1,2:731\n709#1,5:736\n706#1,2:744\n709#1,5:750\n706#1,2:758\n709#1,5:764\n706#1,2:772\n709#1,5:778\n706#1,2:786\n709#1,5:792\n148#2:716\n148#2:717\n13032#3,3:718\n13674#3,3:723\n13674#3,3:733\n13032#3,3:741\n13674#3,2:746\n13676#3:749\n13032#3,3:755\n13674#3,2:760\n13676#3:763\n13032#3,3:769\n13674#3,2:774\n13676#3:777\n13032#3,3:783\n13674#3,2:788\n13676#3:791\n13674#3,3:797\n26#4:748\n26#4:762\n26#4:776\n26#4:790\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement\n*L\n619#1:721,2\n619#1:726,5\n627#1:731,2\n627#1:736,5\n641#1:744,2\n641#1:750,5\n656#1:758,2\n656#1:764,5\n680#1:772,2\n680#1:778,5\n699#1:786,2\n699#1:792,5\n355#1:716\n367#1:717\n617#1:718,3\n619#1:723,3\n627#1:733,3\n639#1:741,3\n641#1:746,2\n641#1:749\n653#1:755,3\n656#1:760,2\n656#1:763\n670#1:769,3\n680#1:774,2\n680#1:777\n692#1:783,3\n699#1:788,2\n699#1:791\n707#1:797,3\n642#1:748\n657#1:762\n681#1:776\n700#1:790\n*E\n"})
public final class c {

    @dza
    public static final c a = new c();

    @dza
    public static final e b = new k();

    @dza
    public static final e c = new d();

    @dza
    public static final m d = new l();

    @dza
    public static final m e = new b();

    @dza
    public static final f f = new C0068c();

    @dza
    public static final f g = new i();

    @dza
    public static final f h = new h();

    @dza
    public static final f i = new g();
    public static final int j = 0;

    @p9f({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Absolute\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,715:1\n148#2:716\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Absolute\n*L\n556#1:716\n*E\n"})
    @bk7
    public static final class a {

        @dza
        public static final a a = new a();

        @dza
        public static final e b = new b();

        @dza
        public static final e c = new C0066a();

        @dza
        public static final e d = new C0067c();

        @dza
        public static final e e = new e();

        @dza
        public static final e f = new f();

        @dza
        public static final e g = new d();
        public static final int h = 0;

        /* JADX INFO: renamed from: androidx.compose.foundation.layout.c$a$a, reason: collision with other inner class name */
        public static final class C0066a implements e {
            @Override // androidx.compose.foundation.layout.c.e
            public void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza ti8 ti8Var, @dza int[] iArr2) {
                c.a.placeCenter$foundation_layout_release(i, iArr, iArr2, false);
            }

            @dza
            public String toString() {
                return "AbsoluteArrangement#Center";
            }
        }

        public static final class b implements e {
            @Override // androidx.compose.foundation.layout.c.e
            public void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza ti8 ti8Var, @dza int[] iArr2) {
                c.a.placeLeftOrTop$foundation_layout_release(iArr, iArr2, false);
            }

            @dza
            public String toString() {
                return "AbsoluteArrangement#Left";
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.layout.c$a$c, reason: collision with other inner class name */
        public static final class C0067c implements e {
            @Override // androidx.compose.foundation.layout.c.e
            public void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza ti8 ti8Var, @dza int[] iArr2) {
                c.a.placeRightOrBottom$foundation_layout_release(i, iArr, iArr2, false);
            }

            @dza
            public String toString() {
                return "AbsoluteArrangement#Right";
            }
        }

        public static final class d implements e {
            @Override // androidx.compose.foundation.layout.c.e
            public void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza ti8 ti8Var, @dza int[] iArr2) {
                c.a.placeSpaceAround$foundation_layout_release(i, iArr, iArr2, false);
            }

            @dza
            public String toString() {
                return "AbsoluteArrangement#SpaceAround";
            }
        }

        public static final class e implements e {
            @Override // androidx.compose.foundation.layout.c.e
            public void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza ti8 ti8Var, @dza int[] iArr2) {
                c.a.placeSpaceBetween$foundation_layout_release(i, iArr, iArr2, false);
            }

            @dza
            public String toString() {
                return "AbsoluteArrangement#SpaceBetween";
            }
        }

        public static final class f implements e {
            @Override // androidx.compose.foundation.layout.c.e
            public void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza ti8 ti8Var, @dza int[] iArr2) {
                c.a.placeSpaceEvenly$foundation_layout_release(i, iArr, iArr2, false);
            }

            @dza
            public String toString() {
                return "AbsoluteArrangement#SpaceEvenly";
            }
        }

        public static final class g extends ah8 implements wm6<Integer, ti8, Integer> {
            public final /* synthetic */ om.b a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(om.b bVar) {
                super(2);
                this.a = bVar;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ Integer invoke(Integer num, ti8 ti8Var) {
                return invoke(num.intValue(), ti8Var);
            }

            @dza
            public final Integer invoke(int i, @dza ti8 ti8Var) {
                return Integer.valueOf(this.a.align(0, i, ti8Var));
            }
        }

        public static final class h extends ah8 implements wm6<Integer, ti8, Integer> {
            public final /* synthetic */ om.b a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(om.b bVar) {
                super(2);
                this.a = bVar;
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ Integer invoke(Integer num, ti8 ti8Var) {
                return invoke(num.intValue(), ti8Var);
            }

            @dza
            public final Integer invoke(int i, @dza ti8 ti8Var) {
                return Integer.valueOf(this.a.align(0, i, ti8Var));
            }
        }

        public static final class i extends ah8 implements wm6<Integer, ti8, Integer> {
            public final /* synthetic */ om.c a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(om.c cVar) {
                super(2);
                this.a = cVar;
            }

            @dza
            public final Integer invoke(int i, @dza ti8 ti8Var) {
                return Integer.valueOf(this.a.align(0, i));
            }

            @Override // defpackage.wm6
            public /* bridge */ /* synthetic */ Integer invoke(Integer num, ti8 ti8Var) {
                return invoke(num.intValue(), ti8Var);
            }
        }

        private a() {
        }

        @edf
        public static /* synthetic */ void getCenter$annotations() {
        }

        @edf
        public static /* synthetic */ void getLeft$annotations() {
        }

        @edf
        public static /* synthetic */ void getRight$annotations() {
        }

        @edf
        public static /* synthetic */ void getSpaceAround$annotations() {
        }

        @edf
        public static /* synthetic */ void getSpaceBetween$annotations() {
        }

        @edf
        public static /* synthetic */ void getSpaceEvenly$annotations() {
        }

        @dza
        @edf
        public final e aligned(@dza om.b bVar) {
            return new j(yf4.m5426constructorimpl(0), false, new g(bVar), null);
        }

        @dza
        public final e getCenter() {
            return c;
        }

        @dza
        public final e getLeft() {
            return b;
        }

        @dza
        public final e getRight() {
            return d;
        }

        @dza
        public final e getSpaceAround() {
            return g;
        }

        @dza
        public final e getSpaceBetween() {
            return e;
        }

        @dza
        public final e getSpaceEvenly() {
            return f;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @dza
        @edf
        /* JADX INFO: renamed from: spacedBy-0680j_4, reason: not valid java name */
        public final f m353spacedBy0680j_4(float f2) {
            return new j(f2, false, null, 0 == true ? 1 : 0);
        }

        @dza
        @edf
        /* JADX INFO: renamed from: spacedBy-D5KLDUw, reason: not valid java name */
        public final e m354spacedByD5KLDUw(float f2, @dza om.b bVar) {
            return new j(f2, false, new h(bVar), null);
        }

        @dza
        @edf
        /* JADX INFO: renamed from: spacedBy-D5KLDUw, reason: not valid java name */
        public final m m355spacedByD5KLDUw(float f2, @dza om.c cVar) {
            return new j(f2, false, new i(cVar), null);
        }
    }

    public static final class b implements m {
        @Override // androidx.compose.foundation.layout.c.m
        public void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza int[] iArr2) {
            c.a.placeRightOrBottom$foundation_layout_release(i, iArr, iArr2, false);
        }

        @dza
        public String toString() {
            return "Arrangement#Bottom";
        }
    }

    public static final class d implements e {
        @Override // androidx.compose.foundation.layout.c.e
        public void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza ti8 ti8Var, @dza int[] iArr2) {
            if (ti8Var == ti8.Ltr) {
                c.a.placeRightOrBottom$foundation_layout_release(i, iArr, iArr2, false);
            } else {
                c.a.placeLeftOrTop$foundation_layout_release(iArr, iArr2, true);
            }
        }

        @dza
        public String toString() {
            return "Arrangement#End";
        }
    }

    @p9f({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Horizontal\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,715:1\n148#2:716\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Horizontal\n*L\n51#1:716\n*E\n"})
    @edf
    public interface e {

        public static final class a {
            @Deprecated
            /* JADX INFO: renamed from: getSpacing-D9Ej5fM, reason: not valid java name */
            public static float m358getSpacingD9Ej5fM(@dza e eVar) {
                return e.super.mo356getSpacingD9Ej5fM();
            }
        }

        void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza ti8 ti8Var, @dza int[] iArr2);

        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        default float mo356getSpacingD9Ej5fM() {
            return yf4.m5426constructorimpl(0);
        }
    }

    @p9f({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,715:1\n148#2:716\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$HorizontalOrVertical\n*L\n108#1:716\n*E\n"})
    @edf
    public interface f extends e, m {

        public static final class a {
            @Deprecated
            /* JADX INFO: renamed from: getSpacing-D9Ej5fM, reason: not valid java name */
            public static float m360getSpacingD9Ej5fM(@dza f fVar) {
                return f.super.mo356getSpacingD9Ej5fM();
            }
        }

        @Override // androidx.compose.foundation.layout.c.e, androidx.compose.foundation.layout.c.m
        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        default float mo356getSpacingD9Ej5fM() {
            return yf4.m5426constructorimpl(0);
        }
    }

    @p9f({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpacedAligned\n+ 2 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,715:1\n706#2,2:716\n709#2,5:721\n13674#3,3:718\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpacedAligned\n*L\n586#1:716,2\n586#1:721,5\n586#1:718,3\n*E\n"})
    @bk7
    public static final class j implements f {
        public static final int e = 0;
        public final float a;
        public final boolean b;

        @k1b
        public final wm6<Integer, ti8, Integer> c;
        public final float d;

        public /* synthetic */ j(float f, boolean z, wm6 wm6Var, oo3 oo3Var) {
            this(f, z, wm6Var);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: copy-8Feqmps$default, reason: not valid java name */
        public static /* synthetic */ j m361copy8Feqmps$default(j jVar, float f, boolean z, wm6 wm6Var, int i, Object obj) {
            if ((i & 1) != 0) {
                f = jVar.a;
            }
            if ((i & 2) != 0) {
                z = jVar.b;
            }
            if ((i & 4) != 0) {
                wm6Var = jVar.c;
            }
            return jVar.m363copy8Feqmps(f, z, wm6Var);
        }

        @Override // androidx.compose.foundation.layout.c.e
        public void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza ti8 ti8Var, @dza int[] iArr2) {
            int i2;
            int iMin;
            if (iArr.length == 0) {
                return;
            }
            int iMo642roundToPx0680j_4 = cz3Var.mo642roundToPx0680j_4(this.a);
            boolean z = this.b && ti8Var == ti8.Rtl;
            c cVar = c.a;
            if (z) {
                i2 = 0;
                iMin = 0;
                for (int length = iArr.length - 1; -1 < length; length--) {
                    int i3 = iArr[length];
                    int iMin2 = Math.min(i2, i - i3);
                    iArr2[length] = iMin2;
                    iMin = Math.min(iMo642roundToPx0680j_4, (i - iMin2) - i3);
                    i2 = iArr2[length] + i3 + iMin;
                }
            } else {
                int length2 = iArr.length;
                int i4 = 0;
                i2 = 0;
                iMin = 0;
                int i5 = 0;
                while (i4 < length2) {
                    int i6 = iArr[i4];
                    int iMin3 = Math.min(i2, i - i6);
                    iArr2[i5] = iMin3;
                    int iMin4 = Math.min(iMo642roundToPx0680j_4, (i - iMin3) - i6);
                    int i7 = iArr2[i5] + i6 + iMin4;
                    i4++;
                    i5++;
                    iMin = iMin4;
                    i2 = i7;
                }
            }
            int i8 = i2 - iMin;
            wm6<Integer, ti8, Integer> wm6Var = this.c;
            if (wm6Var == null || i8 >= i) {
                return;
            }
            int iIntValue = wm6Var.invoke(Integer.valueOf(i - i8), ti8Var).intValue();
            int length3 = iArr2.length;
            for (int i9 = 0; i9 < length3; i9++) {
                iArr2[i9] = iArr2[i9] + iIntValue;
            }
        }

        /* JADX INFO: renamed from: component1-D9Ej5fM, reason: not valid java name */
        public final float m362component1D9Ej5fM() {
            return this.a;
        }

        public final boolean component2() {
            return this.b;
        }

        @k1b
        public final wm6<Integer, ti8, Integer> component3() {
            return this.c;
        }

        @dza
        /* JADX INFO: renamed from: copy-8Feqmps, reason: not valid java name */
        public final j m363copy8Feqmps(float f, boolean z, @k1b wm6<? super Integer, ? super ti8, Integer> wm6Var) {
            return new j(f, z, wm6Var, null);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return yf4.m5431equalsimpl0(this.a, jVar.a) && this.b == jVar.b && t08.areEqual(this.c, jVar.c);
        }

        @k1b
        public final wm6<Integer, ti8, Integer> getAlignment() {
            return this.c;
        }

        public final boolean getRtlMirror() {
            return this.b;
        }

        /* JADX INFO: renamed from: getSpace-D9Ej5fM, reason: not valid java name */
        public final float m364getSpaceD9Ej5fM() {
            return this.a;
        }

        @Override // androidx.compose.foundation.layout.c.f, androidx.compose.foundation.layout.c.e, androidx.compose.foundation.layout.c.m
        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        public float mo356getSpacingD9Ej5fM() {
            return this.d;
        }

        public int hashCode() {
            int iM5432hashCodeimpl = ((yf4.m5432hashCodeimpl(this.a) * 31) + Boolean.hashCode(this.b)) * 31;
            wm6<Integer, ti8, Integer> wm6Var = this.c;
            return iM5432hashCodeimpl + (wm6Var == null ? 0 : wm6Var.hashCode());
        }

        @dza
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.b ? "" : "Absolute");
            sb.append("Arrangement#spacedAligned(");
            sb.append((Object) yf4.m5437toStringimpl(this.a));
            sb.append(", ");
            sb.append(this.c);
            sb.append(')');
            return sb.toString();
        }

        /* JADX WARN: Multi-variable type inference failed */
        private j(float f, boolean z, wm6<? super Integer, ? super ti8, Integer> wm6Var) {
            this.a = f;
            this.b = z;
            this.c = wm6Var;
            this.d = f;
        }

        @Override // androidx.compose.foundation.layout.c.m
        public void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza int[] iArr2) {
            arrange(cz3Var, i, iArr, ti8.Ltr, iArr2);
        }
    }

    public static final class k implements e {
        @Override // androidx.compose.foundation.layout.c.e
        public void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza ti8 ti8Var, @dza int[] iArr2) {
            if (ti8Var == ti8.Ltr) {
                c.a.placeLeftOrTop$foundation_layout_release(iArr, iArr2, false);
            } else {
                c.a.placeRightOrBottom$foundation_layout_release(i, iArr, iArr2, true);
            }
        }

        @dza
        public String toString() {
            return "Arrangement#Start";
        }
    }

    public static final class l implements m {
        @Override // androidx.compose.foundation.layout.c.m
        public void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza int[] iArr2) {
            c.a.placeLeftOrTop$foundation_layout_release(iArr, iArr2, false);
        }

        @dza
        public String toString() {
            return "Arrangement#Top";
        }
    }

    @p9f({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Vertical\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,715:1\n148#2:716\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Vertical\n*L\n80#1:716\n*E\n"})
    @edf
    public interface m {

        public static final class a {
            @Deprecated
            /* JADX INFO: renamed from: getSpacing-D9Ej5fM, reason: not valid java name */
            public static float m366getSpacingD9Ej5fM(@dza m mVar) {
                return m.super.mo356getSpacingD9Ej5fM();
            }
        }

        void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza int[] iArr2);

        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        default float mo356getSpacingD9Ej5fM() {
            return yf4.m5426constructorimpl(0);
        }
    }

    public static final class n extends ah8 implements wm6<Integer, ti8, Integer> {
        public final /* synthetic */ om.b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(om.b bVar) {
            super(2);
            this.a = bVar;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, ti8 ti8Var) {
            return invoke(num.intValue(), ti8Var);
        }

        @dza
        public final Integer invoke(int i, @dza ti8 ti8Var) {
            return Integer.valueOf(this.a.align(0, i, ti8Var));
        }
    }

    public static final class o extends ah8 implements wm6<Integer, ti8, Integer> {
        public final /* synthetic */ om.c a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(om.c cVar) {
            super(2);
            this.a = cVar;
        }

        @dza
        public final Integer invoke(int i, @dza ti8 ti8Var) {
            return Integer.valueOf(this.a.align(0, i));
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, ti8 ti8Var) {
            return invoke(num.intValue(), ti8Var);
        }
    }

    public static final class p extends ah8 implements wm6<Integer, ti8, Integer> {
        public static final p a = new p();

        public p() {
            super(2);
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, ti8 ti8Var) {
            return invoke(num.intValue(), ti8Var);
        }

        @dza
        public final Integer invoke(int i, @dza ti8 ti8Var) {
            return Integer.valueOf(om.a.getStart().align(0, i, ti8Var));
        }
    }

    public static final class q extends ah8 implements wm6<Integer, ti8, Integer> {
        public final /* synthetic */ om.b a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(om.b bVar) {
            super(2);
            this.a = bVar;
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, ti8 ti8Var) {
            return invoke(num.intValue(), ti8Var);
        }

        @dza
        public final Integer invoke(int i, @dza ti8 ti8Var) {
            return Integer.valueOf(this.a.align(0, i, ti8Var));
        }
    }

    public static final class r extends ah8 implements wm6<Integer, ti8, Integer> {
        public final /* synthetic */ om.c a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(om.c cVar) {
            super(2);
            this.a = cVar;
        }

        @dza
        public final Integer invoke(int i, @dza ti8 ti8Var) {
            return Integer.valueOf(this.a.align(0, i));
        }

        @Override // defpackage.wm6
        public /* bridge */ /* synthetic */ Integer invoke(Integer num, ti8 ti8Var) {
            return invoke(num.intValue(), ti8Var);
        }
    }

    private c() {
    }

    private final void forEachIndexed(int[] iArr, boolean z, wm6<? super Integer, ? super Integer, u1h> wm6Var) {
        if (!z) {
            int length = iArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length) {
                wm6Var.invoke(Integer.valueOf(i3), Integer.valueOf(iArr[i2]));
                i2++;
                i3++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            } else {
                wm6Var.invoke(Integer.valueOf(length2), Integer.valueOf(iArr[length2]));
            }
        }
    }

    @edf
    public static /* synthetic */ void getBottom$annotations() {
    }

    @edf
    public static /* synthetic */ void getCenter$annotations() {
    }

    @edf
    public static /* synthetic */ void getEnd$annotations() {
    }

    @edf
    public static /* synthetic */ void getSpaceAround$annotations() {
    }

    @edf
    public static /* synthetic */ void getSpaceBetween$annotations() {
    }

    @edf
    public static /* synthetic */ void getSpaceEvenly$annotations() {
    }

    @edf
    public static /* synthetic */ void getStart$annotations() {
    }

    @edf
    public static /* synthetic */ void getTop$annotations() {
    }

    @dza
    @edf
    public final e aligned(@dza om.b bVar) {
        return new j(yf4.m5426constructorimpl(0), true, new n(bVar), null);
    }

    @dza
    public final m getBottom() {
        return e;
    }

    @dza
    public final f getCenter() {
        return f;
    }

    @dza
    public final e getEnd() {
        return c;
    }

    @dza
    public final f getSpaceAround() {
        return i;
    }

    @dza
    public final f getSpaceBetween() {
        return h;
    }

    @dza
    public final f getSpaceEvenly() {
        return g;
    }

    @dza
    public final e getStart() {
        return b;
    }

    @dza
    public final m getTop() {
        return d;
    }

    public final void placeCenter$foundation_layout_release(int i2, @dza int[] iArr, @dza int[] iArr2, boolean z) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float f2 = (i2 - i4) / 2;
        if (!z) {
            int length = iArr.length;
            int i6 = 0;
            while (i3 < length) {
                int i7 = iArr[i3];
                iArr2[i6] = Math.round(f2);
                f2 += i7;
                i3++;
                i6++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i8 = iArr[length2];
            iArr2[length2] = Math.round(f2);
            f2 += i8;
        }
    }

    public final void placeLeftOrTop$foundation_layout_release(@dza int[] iArr, @dza int[] iArr2, boolean z) {
        int i2 = 0;
        if (!z) {
            int length = iArr.length;
            int i3 = 0;
            int i4 = 0;
            while (i2 < length) {
                int i5 = iArr[i2];
                iArr2[i3] = i4;
                i4 += i5;
                i2++;
                i3++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i6 = iArr[length2];
            iArr2[length2] = i2;
            i2 += i6;
        }
    }

    public final void placeRightOrBottom$foundation_layout_release(int i2, @dza int[] iArr, @dza int[] iArr2, boolean z) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        int i6 = i2 - i4;
        if (!z) {
            int length = iArr.length;
            int i7 = 0;
            while (i3 < length) {
                int i8 = iArr[i3];
                iArr2[i7] = i6;
                i6 += i8;
                i3++;
                i7++;
            }
            return;
        }
        int length2 = iArr.length;
        while (true) {
            length2--;
            if (-1 >= length2) {
                return;
            }
            int i9 = iArr[length2];
            iArr2[length2] = i6;
            i6 += i9;
        }
    }

    public final void placeSpaceAround$foundation_layout_release(int i2, @dza int[] iArr, @dza int[] iArr2, boolean z) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float length = !(iArr.length == 0) ? (i2 - i4) / iArr.length : 0.0f;
        float f2 = length / 2;
        if (z) {
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i6 = iArr[length2];
                iArr2[length2] = Math.round(f2);
                f2 += i6 + length;
            }
            return;
        }
        int length3 = iArr.length;
        int i7 = 0;
        while (i3 < length3) {
            int i8 = iArr[i3];
            iArr2[i7] = Math.round(f2);
            f2 += i8 + length;
            i3++;
            i7++;
        }
    }

    public final void placeSpaceBetween$foundation_layout_release(int i2, @dza int[] iArr, @dza int[] iArr2, boolean z) {
        if (iArr.length == 0) {
            return;
        }
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float fMax = (i2 - i4) / Math.max(a80.getLastIndex(iArr), 1);
        float f2 = (z && iArr.length == 1) ? fMax : 0.0f;
        if (z) {
            for (int length = iArr.length - 1; -1 < length; length--) {
                int i6 = iArr[length];
                iArr2[length] = Math.round(f2);
                f2 += i6 + fMax;
            }
            return;
        }
        int length2 = iArr.length;
        int i7 = 0;
        while (i3 < length2) {
            int i8 = iArr[i3];
            iArr2[i7] = Math.round(f2);
            f2 += i8 + fMax;
            i3++;
            i7++;
        }
    }

    public final void placeSpaceEvenly$foundation_layout_release(int i2, @dza int[] iArr, @dza int[] iArr2, boolean z) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 : iArr) {
            i4 += i5;
        }
        float length = (i2 - i4) / (iArr.length + 1);
        if (z) {
            float f2 = length;
            for (int length2 = iArr.length - 1; -1 < length2; length2--) {
                int i6 = iArr[length2];
                iArr2[length2] = Math.round(f2);
                f2 += i6 + length;
            }
            return;
        }
        int length3 = iArr.length;
        float f3 = length;
        int i7 = 0;
        while (i3 < length3) {
            int i8 = iArr[i3];
            iArr2[i7] = Math.round(f3);
            f3 += i8 + length;
            i3++;
            i7++;
        }
    }

    @dza
    @edf
    /* JADX INFO: renamed from: spacedBy-0680j_4, reason: not valid java name */
    public final f m350spacedBy0680j_4(float f2) {
        return new j(f2, true, p.a, null);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: spacedBy-D5KLDUw, reason: not valid java name */
    public final e m351spacedByD5KLDUw(float f2, @dza om.b bVar) {
        return new j(f2, true, new q(bVar), null);
    }

    @dza
    @edf
    /* JADX INFO: renamed from: spacedBy-D5KLDUw, reason: not valid java name */
    public final m m352spacedByD5KLDUw(float f2, @dza om.c cVar) {
        return new j(f2, false, new r(cVar), null);
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.c$c, reason: collision with other inner class name */
    @p9f({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Center$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,715:1\n148#2:716\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$Center$1\n*L\n191#1:716\n*E\n"})
    public static final class C0068c implements f {
        public final float a = yf4.m5426constructorimpl(0);

        @Override // androidx.compose.foundation.layout.c.e
        public void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza ti8 ti8Var, @dza int[] iArr2) {
            if (ti8Var == ti8.Ltr) {
                c.a.placeCenter$foundation_layout_release(i, iArr, iArr2, false);
            } else {
                c.a.placeCenter$foundation_layout_release(i, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.c.f, androidx.compose.foundation.layout.c.e, androidx.compose.foundation.layout.c.m
        /* JADX INFO: renamed from: getSpacing-D9Ej5fM, reason: not valid java name */
        public float mo356getSpacingD9Ej5fM() {
            return this.a;
        }

        @dza
        public String toString() {
            return "Arrangement#Center";
        }

        @Override // androidx.compose.foundation.layout.c.m
        public void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza int[] iArr2) {
            c.a.placeCenter$foundation_layout_release(i, iArr, iArr2, false);
        }
    }

    @p9f({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpaceAround$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,715:1\n148#2:716\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpaceAround$1\n*L\n279#1:716\n*E\n"})
    public static final class g implements f {
        public final float a = yf4.m5426constructorimpl(0);

        @Override // androidx.compose.foundation.layout.c.e
        public void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza ti8 ti8Var, @dza int[] iArr2) {
            if (ti8Var == ti8.Ltr) {
                c.a.placeSpaceAround$foundation_layout_release(i, iArr, iArr2, false);
            } else {
                c.a.placeSpaceAround$foundation_layout_release(i, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.c.f, androidx.compose.foundation.layout.c.e, androidx.compose.foundation.layout.c.m
        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        public float mo356getSpacingD9Ej5fM() {
            return this.a;
        }

        @dza
        public String toString() {
            return "Arrangement#SpaceAround";
        }

        @Override // androidx.compose.foundation.layout.c.m
        public void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza int[] iArr2) {
            c.a.placeSpaceAround$foundation_layout_release(i, iArr, iArr2, false);
        }
    }

    @p9f({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpaceBetween$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,715:1\n148#2:716\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpaceBetween$1\n*L\n249#1:716\n*E\n"})
    public static final class h implements f {
        public final float a = yf4.m5426constructorimpl(0);

        @Override // androidx.compose.foundation.layout.c.e
        public void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza ti8 ti8Var, @dza int[] iArr2) {
            if (ti8Var == ti8.Ltr) {
                c.a.placeSpaceBetween$foundation_layout_release(i, iArr, iArr2, false);
            } else {
                c.a.placeSpaceBetween$foundation_layout_release(i, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.c.f, androidx.compose.foundation.layout.c.e, androidx.compose.foundation.layout.c.m
        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        public float mo356getSpacingD9Ej5fM() {
            return this.a;
        }

        @dza
        public String toString() {
            return "Arrangement#SpaceBetween";
        }

        @Override // androidx.compose.foundation.layout.c.m
        public void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza int[] iArr2) {
            c.a.placeSpaceBetween$foundation_layout_release(i, iArr, iArr2, false);
        }
    }

    @p9f({"SMAP\nArrangement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpaceEvenly$1\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,715:1\n148#2:716\n*S KotlinDebug\n*F\n+ 1 Arrangement.kt\nandroidx/compose/foundation/layout/Arrangement$SpaceEvenly$1\n*L\n220#1:716\n*E\n"})
    public static final class i implements f {
        public final float a = yf4.m5426constructorimpl(0);

        @Override // androidx.compose.foundation.layout.c.e
        public void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza ti8 ti8Var, @dza int[] iArr2) {
            if (ti8Var == ti8.Ltr) {
                c.a.placeSpaceEvenly$foundation_layout_release(i, iArr, iArr2, false);
            } else {
                c.a.placeSpaceEvenly$foundation_layout_release(i, iArr, iArr2, true);
            }
        }

        @Override // androidx.compose.foundation.layout.c.f, androidx.compose.foundation.layout.c.e, androidx.compose.foundation.layout.c.m
        /* JADX INFO: renamed from: getSpacing-D9Ej5fM */
        public float mo356getSpacingD9Ej5fM() {
            return this.a;
        }

        @dza
        public String toString() {
            return "Arrangement#SpaceEvenly";
        }

        @Override // androidx.compose.foundation.layout.c.m
        public void arrange(@dza cz3 cz3Var, int i, @dza int[] iArr, @dza int[] iArr2) {
            c.a.placeSpaceEvenly$foundation_layout_release(i, iArr, iArr2, false);
        }
    }

    @dza
    @edf
    public final m aligned(@dza om.c cVar) {
        return new j(yf4.m5426constructorimpl(0), false, new o(cVar), null);
    }
}
