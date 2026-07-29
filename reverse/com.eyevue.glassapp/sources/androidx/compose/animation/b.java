package androidx.compose.animation;

import androidx.compose.ui.layout.t;
import defpackage.a80;
import defpackage.ah8;
import defpackage.dza;
import defpackage.fy9;
import defpackage.gm6;
import defpackage.gu7;
import defpackage.iy9;
import defpackage.jy9;
import defpackage.l08;
import defpackage.lu7;
import defpackage.n08;
import defpackage.p9f;
import defpackage.t82;
import defpackage.ti8;
import defpackage.u1h;
import defpackage.xu7;
import defpackage.yu7;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentMeasurePolicy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,899:1\n69#2,6:900\n69#2,6:906\n317#2,8:940\n317#2,8:948\n317#2,8:956\n317#2,8:964\n14166#3,14:912\n14166#3,14:926\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentMeasurePolicy\n*L\n833#1:900,6\n844#1:906,6\n882#1:940,8\n887#1:948,8\n892#1:956,8\n897#1:964,8\n852#1:912,14\n857#1:926,14\n*E\n"})
public final class b implements iy9 {

    @dza
    public final d<?> a;

    @p9f({"SMAP\nAnimatedContent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentMeasurePolicy$measure$3\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,899:1\n13579#2,2:900\n*S KotlinDebug\n*F\n+ 1 AnimatedContent.kt\nandroidx/compose/animation/AnimatedContentMeasurePolicy$measure$3\n*L\n866#1:900,2\n*E\n"})
    public static final class a extends ah8 implements gm6<t.a, u1h> {
        public final /* synthetic */ t[] a;
        public final /* synthetic */ b b;
        public final /* synthetic */ int c;
        public final /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(t[] tVarArr, b bVar, int i, int i2) {
            super(1);
            this.a = tVarArr;
            this.b = bVar;
            this.c = i;
            this.d = i2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(t.a aVar) {
            invoke2(aVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza t.a aVar) {
            t[] tVarArr = this.a;
            b bVar = this.b;
            int i = this.c;
            int i2 = this.d;
            for (t tVar : tVarArr) {
                if (tVar != null) {
                    long jMo2526alignKFBX0sM = bVar.getRootScope().getContentAlignment().mo2526alignKFBX0sM(yu7.IntSize(tVar.getWidth(), tVar.getHeight()), yu7.IntSize(i, i2), ti8.Ltr);
                    t.a.place$default(aVar, tVar, gu7.m2079getXimpl(jMo2526alignKFBX0sM), gu7.m2080getYimpl(jMo2526alignKFBX0sM), 0.0f, 4, null);
                }
            }
        }
    }

    public b(@dza d<?> dVar) {
        this.a = dVar;
    }

    @dza
    public final d<?> getRootScope() {
        return this.a;
    }

    @Override // defpackage.iy9
    public int maxIntrinsicHeight(@dza n08 n08Var, @dza List<? extends l08> list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).maxIntrinsicHeight(i));
            int lastIndex = t82.getLastIndex(list);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i2).maxIntrinsicHeight(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.iy9
    public int maxIntrinsicWidth(@dza n08 n08Var, @dza List<? extends l08> list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).maxIntrinsicWidth(i));
            int lastIndex = t82.getLastIndex(list);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i2).maxIntrinsicWidth(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:68:0x0101  */
    /* JADX WARN: Code duplicated, block: B:79:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x00db A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.Iterator, ut7] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.Iterator, ut7] */
    @Override // defpackage.iy9
    @dza
    /* JADX INFO: renamed from: measure-3p2s80s, reason: not valid java name */
    public jy9 mo188measure3p2s80s(@dza androidx.compose.ui.layout.n nVar, @dza List<? extends fy9> list, long j) {
        t tVar;
        t tVar2;
        int i;
        int width;
        int lastIndex;
        int height;
        ?? it;
        t tVar3;
        int height2;
        int i2;
        int size = list.size();
        t[] tVarArr = new t[size];
        long jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
        int size2 = list.size();
        int height3 = 0;
        int i3 = 0;
        while (true) {
            tVar = null;
            if (i3 >= size2) {
                break;
            }
            fy9 fy9Var = list.get(i3);
            Object parentData = fy9Var.getParentData();
            d.a aVar = parentData instanceof d.a ? (d.a) parentData : null;
            if (aVar != null && aVar.isTarget()) {
                t tVarMo1911measureBRTryo0 = fy9Var.mo1911measureBRTryo0(j);
                long jIntSize = yu7.IntSize(tVarMo1911measureBRTryo0.getWidth(), tVarMo1911measureBRTryo0.getHeight());
                u1h u1hVar = u1h.a;
                tVarArr[i3] = tVarMo1911measureBRTryo0;
                jM5253getZeroYbymL2g = jIntSize;
            }
            i3++;
        }
        int size3 = list.size();
        for (int i4 = 0; i4 < size3; i4++) {
            fy9 fy9Var2 = list.get(i4);
            if (tVarArr[i4] == null) {
                tVarArr[i4] = fy9Var2.mo1911measureBRTryo0(j);
            }
        }
        if (!nVar.isLookingAhead()) {
            if (size == 0) {
                tVar2 = null;
            } else {
                tVar2 = tVarArr[0];
                int lastIndex2 = a80.getLastIndex(tVarArr);
                if (lastIndex2 != 0) {
                    int width2 = tVar2 != null ? tVar2.getWidth() : 0;
                    ?? it2 = new lu7(1, lastIndex2).iterator();
                    while (it2.hasNext()) {
                        t tVar4 = tVarArr[it2.nextInt()];
                        int width3 = tVar4 != null ? tVar4.getWidth() : 0;
                        if (width2 < width3) {
                            tVar2 = tVar4;
                            width2 = width3;
                        }
                    }
                }
            }
            if (tVar2 != null) {
                width = tVar2.getWidth();
            } else {
                i = 0;
            }
            if (nVar.isLookingAhead()) {
                height3 = xu7.m5247getHeightimpl(jM5253getZeroYbymL2g);
            } else {
                if (size != 0) {
                    tVar = tVarArr[0];
                    lastIndex = a80.getLastIndex(tVarArr);
                    if (lastIndex != 0) {
                        if (tVar != null) {
                            height = tVar.getHeight();
                        } else {
                            height = 0;
                        }
                        it = new lu7(1, lastIndex).iterator();
                        while (it.hasNext()) {
                            tVar3 = tVarArr[it.nextInt()];
                            if (tVar3 != null) {
                                height2 = tVar3.getHeight();
                            } else {
                                height2 = 0;
                            }
                            if (height < height2) {
                                tVar = tVar3;
                                height = height2;
                            }
                        }
                    }
                }
                if (tVar != null) {
                    height3 = tVar.getHeight();
                }
            }
            i2 = height3;
            if (!nVar.isLookingAhead()) {
                this.a.m213setMeasuredSizeozmzZPI$animation_release(yu7.IntSize(i, i2));
            }
            return androidx.compose.ui.layout.n.layout$default(nVar, i, i2, null, new a(tVarArr, this, i, i2), 4, null);
        }
        width = xu7.m5248getWidthimpl(jM5253getZeroYbymL2g);
        i = width;
        if (nVar.isLookingAhead()) {
            height3 = xu7.m5247getHeightimpl(jM5253getZeroYbymL2g);
        } else {
            if (size != 0) {
                tVar = tVarArr[0];
                lastIndex = a80.getLastIndex(tVarArr);
                if (lastIndex != 0) {
                    if (tVar != null) {
                        height = tVar.getHeight();
                    } else {
                        height = 0;
                    }
                    it = new lu7(1, lastIndex).iterator();
                    while (it.hasNext()) {
                        tVar3 = tVarArr[it.nextInt()];
                        if (tVar3 != null) {
                            height2 = tVar3.getHeight();
                        } else {
                            height2 = 0;
                        }
                        if (height < height2) {
                            tVar = tVar3;
                            height = height2;
                        }
                    }
                }
            }
            if (tVar != null) {
                height3 = tVar.getHeight();
            }
        }
        i2 = height3;
        if (!nVar.isLookingAhead()) {
            this.a.m213setMeasuredSizeozmzZPI$animation_release(yu7.IntSize(i, i2));
        }
        return androidx.compose.ui.layout.n.layout$default(nVar, i, i2, null, new a(tVarArr, this, i, i2), 4, null);
    }

    @Override // defpackage.iy9
    public int minIntrinsicHeight(@dza n08 n08Var, @dza List<? extends l08> list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).minIntrinsicHeight(i));
            int lastIndex = t82.getLastIndex(list);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i2).minIntrinsicHeight(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    @Override // defpackage.iy9
    public int minIntrinsicWidth(@dza n08 n08Var, @dza List<? extends l08> list, int i) {
        Integer numValueOf;
        if (!list.isEmpty()) {
            numValueOf = Integer.valueOf(list.get(0).minIntrinsicWidth(i));
            int lastIndex = t82.getLastIndex(list);
            int i2 = 1;
            if (1 <= lastIndex) {
                while (true) {
                    Integer numValueOf2 = Integer.valueOf(list.get(i2).minIntrinsicWidth(i));
                    if (numValueOf2.compareTo(numValueOf) > 0) {
                        numValueOf = numValueOf2;
                    }
                    if (i2 == lastIndex) {
                        break;
                    }
                    i2++;
                }
            }
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }
}
