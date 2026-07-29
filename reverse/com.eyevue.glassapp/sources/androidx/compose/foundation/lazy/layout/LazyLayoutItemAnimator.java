package androidx.compose.foundation.lazy.layout;

import defpackage.a92;
import defpackage.ah8;
import defpackage.cqa;
import defpackage.d92;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dza;
import defpackage.eqa;
import defpackage.ex6;
import defpackage.gha;
import defpackage.gn8;
import defpackage.gu7;
import defpackage.gx6;
import defpackage.hn8;
import defpackage.hu7;
import defpackage.ix6;
import defpackage.k1b;
import defpackage.ku2;
import defpackage.lv2;
import defpackage.ms7;
import defpackage.n5e;
import defpackage.p5e;
import defpackage.p9f;
import defpackage.pm8;
import defpackage.q70;
import defpackage.r13;
import defpackage.t08;
import defpackage.th4;
import defpackage.u1h;
import defpackage.uh4;
import defpackage.wd2;
import defpackage.x82;
import defpackage.xm8;
import defpackage.xu7;
import defpackage.yu7;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nLazyLayoutItemAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 8 ScatterSet.kt\nandroidx/collection/ScatterSet\n*L\n1#1,572:1\n101#2,2:573\n33#2,6:575\n103#2:581\n33#2,4:607\n38#2:618\n33#2,6:621\n33#2,6:629\n33#2,6:669\n33#2,6:677\n33#2,6:718\n405#3,3:582\n363#3,6:585\n373#3,3:592\n376#3,2:596\n409#3,2:598\n379#3,6:600\n411#3:606\n418#3,3:685\n363#3,6:688\n373#3,3:695\n376#3,2:699\n422#3:701\n423#3:704\n379#3,6:705\n424#3:711\n1810#4:591\n1672#4:595\n1810#4:646\n1672#4:650\n1810#4:694\n1672#4:698\n1#5:611\n13579#6,2:612\n13579#6,2:614\n13579#6,2:616\n13644#6,3:654\n12744#6,2:657\n13579#6,2:683\n13579#6,2:702\n13644#6,3:712\n13644#6,3:715\n1011#7,2:619\n1002#7,2:627\n1011#7,2:667\n1002#7,2:675\n267#8,4:635\n237#8,7:639\n248#8,3:647\n251#8,2:651\n272#8:653\n273#8:659\n254#8,6:660\n274#8:666\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n*L\n89#1:573,2\n89#1:575,6\n89#1:581\n112#1:607,4\n112#1:618\n189#1:621,6\n199#1:629,6\n286#1:669,6\n310#1:677,6\n424#1:718,6\n110#1:582,3\n110#1:585,6\n110#1:592,3\n110#1:596,2\n110#1:598,2\n110#1:600,6\n110#1:606\n357#1:685,3\n357#1:688,6\n357#1:695,3\n357#1:699,2\n357#1:701\n357#1:704\n357#1:705,6\n357#1:711\n110#1:591\n110#1:595\n210#1:646\n210#1:650\n357#1:694\n357#1:698\n144#1:612,2\n158#1:614,2\n166#1:616,2\n223#1:654,3\n261#1:657,2\n346#1:683,2\n358#1:702,2\n382#1:712,3\n393#1:715,3\n188#1:619,2\n198#1:627,2\n285#1:667,2\n309#1:675,2\n210#1:635,4\n210#1:639,7\n210#1:647,3\n210#1:651,2\n210#1:653\n210#1:659\n210#1:660,6\n210#1:666\n*E\n"})
@ddf(parameters = 0)
public final class LazyLayoutItemAnimator<T extends gn8> {
    public static final int l = 8;

    @k1b
    public androidx.compose.foundation.lazy.layout.b b;
    public int c;

    @k1b
    public th4 j;

    @dza
    public final cqa<Object, LazyLayoutItemAnimator<T>.b> a = n5e.mutableScatterMapOf();

    @dza
    public final eqa<Object> d = p5e.mutableScatterSetOf();

    @dza
    public final List<T> e = new ArrayList();

    @dza
    public final List<T> f = new ArrayList();

    @dza
    public final List<T> g = new ArrayList();

    @dza
    public final List<T> h = new ArrayList();

    @dza
    public final List<androidx.compose.foundation.lazy.layout.a> i = new ArrayList();

    @dza
    public final androidx.compose.ui.e k = new DisplayingDisappearingItemsElement(this);

    public static final class DisplayingDisappearingItemsElement extends gha<a> {

        @dza
        public final LazyLayoutItemAnimator<?> c;

        public DisplayingDisappearingItemsElement(@dza LazyLayoutItemAnimator<?> lazyLayoutItemAnimator) {
            this.c = lazyLayoutItemAnimator;
        }

        private final LazyLayoutItemAnimator<?> component1() {
            return this.c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ DisplayingDisappearingItemsElement copy$default(DisplayingDisappearingItemsElement displayingDisappearingItemsElement, LazyLayoutItemAnimator lazyLayoutItemAnimator, int i, Object obj) {
            if ((i & 1) != 0) {
                lazyLayoutItemAnimator = displayingDisappearingItemsElement.c;
            }
            return displayingDisappearingItemsElement.copy(lazyLayoutItemAnimator);
        }

        @dza
        public final DisplayingDisappearingItemsElement copy(@dza LazyLayoutItemAnimator<?> lazyLayoutItemAnimator) {
            return new DisplayingDisappearingItemsElement(lazyLayoutItemAnimator);
        }

        @Override // defpackage.gha
        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DisplayingDisappearingItemsElement) && t08.areEqual(this.c, ((DisplayingDisappearingItemsElement) obj).c);
        }

        @Override // defpackage.gha
        public int hashCode() {
            return this.c.hashCode();
        }

        @Override // defpackage.gha
        public void inspectableProperties(@dza ms7 ms7Var) {
            ms7Var.setName("DisplayingDisappearingItemsElement");
        }

        @dza
        public String toString() {
            return "DisplayingDisappearingItemsElement(animator=" + this.c + ')';
        }

        @Override // defpackage.gha
        @dza
        public a create() {
            return new a(this.c);
        }

        @Override // defpackage.gha
        public void update(@dza a aVar) {
            aVar.setAnimator(this.c);
        }
    }

    @p9f({"SMAP\nLazyLayoutItemAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsNode\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n*L\n1#1,572:1\n33#2,4:573\n38#2:584\n128#3,7:577\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$DisplayingDisappearingItemsNode\n*L\n538#1:573,4\n538#1:584\n542#1:577,7\n*E\n"})
    public static final class a extends androidx.compose.ui.e.d implements th4 {

        @dza
        public LazyLayoutItemAnimator<?> X;

        public a(@dza LazyLayoutItemAnimator<?> lazyLayoutItemAnimator) {
            this.X = lazyLayoutItemAnimator;
        }

        private final LazyLayoutItemAnimator<?> component1() {
            return this.X;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ a copy$default(a aVar, LazyLayoutItemAnimator lazyLayoutItemAnimator, int i, Object obj) {
            if ((i & 1) != 0) {
                lazyLayoutItemAnimator = aVar.X;
            }
            return aVar.copy(lazyLayoutItemAnimator);
        }

        @dza
        public final a copy(@dza LazyLayoutItemAnimator<?> lazyLayoutItemAnimator) {
            return new a(lazyLayoutItemAnimator);
        }

        @Override // defpackage.th4
        public void draw(@dza lv2 lv2Var) {
            List list = this.X.i;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                androidx.compose.foundation.lazy.layout.a aVar = (androidx.compose.foundation.lazy.layout.a) list.get(i);
                gx6 layer = aVar.getLayer();
                if (layer != null) {
                    float fM2079getXimpl = gu7.m2079getXimpl(aVar.m438getFinalOffsetnOccac());
                    float fM2080getYimpl = gu7.m2080getYimpl(aVar.m438getFinalOffsetnOccac());
                    float fM2079getXimpl2 = fM2079getXimpl - gu7.m2079getXimpl(layer.m2100getTopLeftnOccac());
                    float fM2080getYimpl2 = fM2080getYimpl - gu7.m2080getYimpl(layer.m2100getTopLeftnOccac());
                    lv2Var.getDrawContext().getTransform().translate(fM2079getXimpl2, fM2080getYimpl2);
                    try {
                        ix6.drawLayer(lv2Var, layer);
                        lv2Var.getDrawContext().getTransform().translate(-fM2079getXimpl2, -fM2080getYimpl2);
                    } catch (Throwable th) {
                        lv2Var.getDrawContext().getTransform().translate(-fM2079getXimpl2, -fM2080getYimpl2);
                        throw th;
                    }
                }
            }
            lv2Var.drawContent();
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && t08.areEqual(this.X, ((a) obj).X);
        }

        public int hashCode() {
            return this.X.hashCode();
        }

        @Override // androidx.compose.ui.e.d
        public void onAttach() {
            this.X.j = this;
        }

        @Override // androidx.compose.ui.e.d
        public void onDetach() {
            this.X.reset();
        }

        public final void setAnimator(@dza LazyLayoutItemAnimator<?> lazyLayoutItemAnimator) {
            if (t08.areEqual(this.X, lazyLayoutItemAnimator) || !getNode().isAttached()) {
                return;
            }
            this.X.reset();
            lazyLayoutItemAnimator.j = this;
            this.X = lazyLayoutItemAnimator;
        }

        @dza
        public String toString() {
            return "DisplayingDisappearingItemsNode(animator=" + this.X + ')';
        }
    }

    @p9f({"SMAP\nLazyLayoutItemAnimator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$ItemInfo\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,572:1\n12744#2,2:573\n*S KotlinDebug\n*F\n+ 1 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator$ItemInfo\n*L\n468#1:573,2\n*E\n"})
    public final class b {

        @k1b
        public ku2 b;
        public int c;
        public int d;
        public int f;
        public int g;

        @dza
        public androidx.compose.foundation.lazy.layout.a[] a = xm8.a;
        public int e = 1;

        public static final class a extends ah8 implements dm6<u1h> {
            public final /* synthetic */ LazyLayoutItemAnimator<T> a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LazyLayoutItemAnimator<T> lazyLayoutItemAnimator) {
                super(0);
                this.a = lazyLayoutItemAnimator;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                th4 th4Var = this.a.j;
                if (th4Var != null) {
                    uh4.invalidateDraw(th4Var);
                }
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ u1h invoke() {
                invoke2();
                return u1h.a;
            }
        }

        public b() {
        }

        private final boolean isRunningPlacement() {
            for (androidx.compose.foundation.lazy.layout.a aVar : this.a) {
                if (aVar != null && aVar.isRunningMovingAwayAnimation()) {
                    return true;
                }
            }
            return false;
        }

        public static /* synthetic */ void updateAnimation$default(b bVar, gn8 gn8Var, r13 r13Var, ex6 ex6Var, int i, int i2, int i3, int i4, Object obj) {
            if ((i4 & 32) != 0) {
                i3 = LazyLayoutItemAnimator.this.getCrossAxisOffset(gn8Var);
            }
            bVar.updateAnimation(gn8Var, r13Var, ex6Var, i, i2, i3);
        }

        @dza
        public final androidx.compose.foundation.lazy.layout.a[] getAnimations() {
            return this.a;
        }

        @k1b
        /* JADX INFO: renamed from: getConstraints-DWUhwKw, reason: not valid java name */
        public final ku2 m433getConstraintsDWUhwKw() {
            return this.b;
        }

        public final int getCrossAxisOffset() {
            return this.c;
        }

        public final int getLane() {
            return this.d;
        }

        public final int getLayoutMaxOffset() {
            return this.g;
        }

        public final int getLayoutMinOffset() {
            return this.f;
        }

        public final int getSpan() {
            return this.e;
        }

        /* JADX INFO: renamed from: setConstraints-_Sx5XlM, reason: not valid java name */
        public final void m434setConstraints_Sx5XlM(@k1b ku2 ku2Var) {
            this.b = ku2Var;
        }

        public final void setCrossAxisOffset(int i) {
            this.c = i;
        }

        public final void setLane(int i) {
            this.d = i;
        }

        public final void setSpan(int i) {
            this.e = i;
        }

        public final void updateAnimation(@dza T t, @dza r13 r13Var, @dza ex6 ex6Var, int i, int i2, int i3) {
            if (!isRunningPlacement()) {
                this.f = i;
                this.g = i2;
            }
            int length = this.a.length;
            for (int placeablesCount = t.getPlaceablesCount(); placeablesCount < length; placeablesCount++) {
                androidx.compose.foundation.lazy.layout.a aVar = this.a[placeablesCount];
                if (aVar != null) {
                    aVar.release();
                }
            }
            if (this.a.length != t.getPlaceablesCount()) {
                Object[] objArrCopyOf = Arrays.copyOf(this.a, t.getPlaceablesCount());
                t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
                this.a = (androidx.compose.foundation.lazy.layout.a[]) objArrCopyOf;
            }
            this.b = ku2.m2950boximpl(t.mo1986getConstraintsmsEJaDk());
            this.c = i3;
            this.d = t.getLane();
            this.e = t.getSpan();
            int placeablesCount2 = t.getPlaceablesCount();
            LazyLayoutItemAnimator<T> lazyLayoutItemAnimator = LazyLayoutItemAnimator.this;
            for (int i4 = 0; i4 < placeablesCount2; i4++) {
                pm8 specs = xm8.getSpecs(t.getParentData(i4));
                if (specs == null) {
                    androidx.compose.foundation.lazy.layout.a aVar2 = this.a[i4];
                    if (aVar2 != null) {
                        aVar2.release();
                    }
                    this.a[i4] = null;
                } else {
                    androidx.compose.foundation.lazy.layout.a aVar3 = this.a[i4];
                    if (aVar3 == null) {
                        aVar3 = new androidx.compose.foundation.lazy.layout.a(r13Var, ex6Var, new a(lazyLayoutItemAnimator));
                        this.a[i4] = aVar3;
                    }
                    aVar3.setFadeInSpec(specs.getFadeInSpec());
                    aVar3.setPlacementSpec(specs.getPlacementSpec());
                    aVar3.setFadeOutSpec(specs.getFadeOutSpec());
                }
            }
        }
    }

    @p9f({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n*L\n1#1,328:1\n198#2:329\n*E\n"})
    public static final class c<T> implements Comparator {
        public final /* synthetic */ androidx.compose.foundation.lazy.layout.b a;

        public c(androidx.compose.foundation.lazy.layout.b bVar) {
            this.a = bVar;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return wd2.compareValues(Integer.valueOf(this.a.getIndex(((gn8) t).getKey())), Integer.valueOf(this.a.getIndex(((gn8) t2).getKey())));
        }
    }

    @p9f({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n*L\n1#1,328:1\n309#2:329\n*E\n"})
    public static final class d<T> implements Comparator {
        public final /* synthetic */ androidx.compose.foundation.lazy.layout.b a;

        public d(androidx.compose.foundation.lazy.layout.b bVar) {
            this.a = bVar;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return wd2.compareValues(Integer.valueOf(this.a.getIndex(((gn8) t).getKey())), Integer.valueOf(this.a.getIndex(((gn8) t2).getKey())));
        }
    }

    @p9f({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n*L\n1#1,328:1\n188#2:329\n*E\n"})
    public static final class e<T> implements Comparator {
        public final /* synthetic */ androidx.compose.foundation.lazy.layout.b a;

        public e(androidx.compose.foundation.lazy.layout.b bVar) {
            this.a = bVar;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return wd2.compareValues(Integer.valueOf(this.a.getIndex(((gn8) t2).getKey())), Integer.valueOf(this.a.getIndex(((gn8) t).getKey())));
        }
    }

    @p9f({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareByDescending$1\n+ 2 LazyLayoutItemAnimator.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutItemAnimator\n*L\n1#1,328:1\n285#2:329\n*E\n"})
    public static final class f<T> implements Comparator {
        public final /* synthetic */ androidx.compose.foundation.lazy.layout.b a;

        public f(androidx.compose.foundation.lazy.layout.b bVar) {
            this.a = bVar;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return wd2.compareValues(Integer.valueOf(this.a.getIndex(((gn8) t2).getKey())), Integer.valueOf(this.a.getIndex(((gn8) t).getKey())));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(LazyLayoutItemAnimator lazyLayoutItemAnimator, gn8 gn8Var, int i, b bVar, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            LazyLayoutItemAnimator<T>.b bVar2 = lazyLayoutItemAnimator.a.get(gn8Var.getKey());
            t08.checkNotNull(bVar2);
            bVar = bVar2;
        }
        lazyLayoutItemAnimator.initializeAnimation(gn8Var, i, bVar);
    }

    public static /* synthetic */ void b(LazyLayoutItemAnimator lazyLayoutItemAnimator, gn8 gn8Var, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        lazyLayoutItemAnimator.startPlacementAnimationsIfNeeded(gn8Var, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getCrossAxisOffset(gn8 gn8Var) {
        long jMo1987getOffsetBjo55l4 = gn8Var.mo1987getOffsetBjo55l4(0);
        return !gn8Var.isVertical() ? gu7.m2080getYimpl(jMo1987getOffsetBjo55l4) : gu7.m2079getXimpl(jMo1987getOffsetBjo55l4);
    }

    private final boolean getHasAnimations(T t) {
        int placeablesCount = t.getPlaceablesCount();
        for (int i = 0; i < placeablesCount; i++) {
            if (xm8.getSpecs(t.getParentData(i)) != null) {
                return true;
            }
        }
        return false;
    }

    private final int getMainAxisOffset(gn8 gn8Var) {
        long jMo1987getOffsetBjo55l4 = gn8Var.mo1987getOffsetBjo55l4(0);
        return gn8Var.isVertical() ? gu7.m2080getYimpl(jMo1987getOffsetBjo55l4) : gu7.m2079getXimpl(jMo1987getOffsetBjo55l4);
    }

    private final void initializeAnimation(T t, int i, LazyLayoutItemAnimator<T>.b bVar) {
        int i2 = 0;
        long jMo1987getOffsetBjo55l4 = t.mo1987getOffsetBjo55l4(0);
        long jM2075copyiSbpLlY$default = t.isVertical() ? gu7.m2075copyiSbpLlY$default(jMo1987getOffsetBjo55l4, 0, i, 1, null) : gu7.m2075copyiSbpLlY$default(jMo1987getOffsetBjo55l4, i, 0, 2, null);
        androidx.compose.foundation.lazy.layout.a[] animations = bVar.getAnimations();
        int length = animations.length;
        int i3 = 0;
        while (i2 < length) {
            androidx.compose.foundation.lazy.layout.a aVar = animations[i2];
            int i4 = i3 + 1;
            if (aVar != null) {
                aVar.m444setRawOffsetgyyYBs(gu7.m2083plusqkQi6aY(jM2075copyiSbpLlY$default, gu7.m2082minusqkQi6aY(t.mo1987getOffsetBjo55l4(i3), jMo1987getOffsetBjo55l4)));
            }
            i2++;
            i3 = i4;
        }
    }

    private final void removeInfoForKey(Object obj) {
        androidx.compose.foundation.lazy.layout.a[] animations;
        LazyLayoutItemAnimator<T>.b bVarRemove = this.a.remove(obj);
        if (bVarRemove == null || (animations = bVarRemove.getAnimations()) == null) {
            return;
        }
        for (androidx.compose.foundation.lazy.layout.a aVar : animations) {
            if (aVar != null) {
                aVar.release();
            }
        }
    }

    private final void startPlacementAnimationsIfNeeded(T t, boolean z) {
        LazyLayoutItemAnimator<T>.b bVar = this.a.get(t.getKey());
        t08.checkNotNull(bVar);
        androidx.compose.foundation.lazy.layout.a[] animations = bVar.getAnimations();
        int length = animations.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            androidx.compose.foundation.lazy.layout.a aVar = animations[i];
            int i3 = i2 + 1;
            if (aVar != null) {
                long jMo1987getOffsetBjo55l4 = t.mo1987getOffsetBjo55l4(i2);
                long jM441getRawOffsetnOccac = aVar.m441getRawOffsetnOccac();
                if (!gu7.m2078equalsimpl0(jM441getRawOffsetnOccac, androidx.compose.foundation.lazy.layout.a.s.m445getNotInitializednOccac()) && !gu7.m2078equalsimpl0(jM441getRawOffsetnOccac, jMo1987getOffsetBjo55l4)) {
                    aVar.m437animatePlacementDeltaar5cAso(gu7.m2082minusqkQi6aY(jMo1987getOffsetBjo55l4, jM441getRawOffsetnOccac), z);
                }
                aVar.m444setRawOffsetgyyYBs(jMo1987getOffsetBjo55l4);
            }
            i++;
            i2 = i3;
        }
    }

    private final int updateAndReturnOffsetFor(int[] iArr, T t) {
        int lane = t.getLane();
        int span = t.getSpan() + lane;
        int iMax = 0;
        while (lane < span) {
            int mainAxisSizeWithSpacings = iArr[lane] + t.getMainAxisSizeWithSpacings();
            iArr[lane] = mainAxisSizeWithSpacings;
            iMax = Math.max(iMax, mainAxisSizeWithSpacings);
            lane++;
        }
        return iMax;
    }

    @k1b
    public final androidx.compose.foundation.lazy.layout.a getAnimation(@dza Object obj, int i) {
        androidx.compose.foundation.lazy.layout.a[] animations;
        LazyLayoutItemAnimator<T>.b bVar = this.a.get(obj);
        if (bVar == null || (animations = bVar.getAnimations()) == null) {
            return null;
        }
        return animations[i];
    }

    /* JADX INFO: renamed from: getMinSizeToFitDisappearingItems-YbymL2g, reason: not valid java name */
    public final long m432getMinSizeToFitDisappearingItemsYbymL2g() {
        long jM5253getZeroYbymL2g = xu7.b.m5253getZeroYbymL2g();
        List<androidx.compose.foundation.lazy.layout.a> list = this.i;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            androidx.compose.foundation.lazy.layout.a aVar = list.get(i);
            gx6 layer = aVar.getLayer();
            if (layer != null) {
                jM5253getZeroYbymL2g = yu7.IntSize(Math.max(xu7.m5248getWidthimpl(jM5253getZeroYbymL2g), gu7.m2079getXimpl(aVar.m441getRawOffsetnOccac()) + xu7.m5248getWidthimpl(layer.m2098getSizeYbymL2g())), Math.max(xu7.m5247getHeightimpl(jM5253getZeroYbymL2g), gu7.m2080getYimpl(aVar.m441getRawOffsetnOccac()) + xu7.m5247getHeightimpl(layer.m2098getSizeYbymL2g())));
            }
        }
        return jM5253getZeroYbymL2g;
    }

    @dza
    public final androidx.compose.ui.e getModifier() {
        return this.k;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onMeasured(int i, int i2, int i3, @dza List<T> list, @dza androidx.compose.foundation.lazy.layout.b bVar, @dza hn8<T> hn8Var, boolean z, boolean z2, int i4, boolean z3, int i5, int i6, @dza r13 r13Var, @dza ex6 ex6Var) {
        androidx.compose.foundation.lazy.layout.b bVar2;
        androidx.compose.foundation.lazy.layout.b bVar3;
        int[] iArr;
        int[] iArr2;
        long[] jArr;
        Object[] objArr;
        long[] jArr2;
        Object[] objArr2;
        int[] iArr3;
        androidx.compose.foundation.lazy.layout.a[] aVarArr;
        int i7;
        androidx.compose.foundation.lazy.layout.b bVar4;
        androidx.compose.foundation.lazy.layout.b bVar5;
        long[] jArr3;
        Object[] objArr3;
        List<T> list2 = list;
        androidx.compose.foundation.lazy.layout.b bVar6 = this.b;
        this.b = bVar;
        int size = list.size();
        int i8 = 0;
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                if (!this.a.isEmpty()) {
                    break;
                }
                reset();
                return;
            } else if (getHasAnimations(list2.get(i9))) {
                break;
            } else {
                i9++;
            }
        }
        int i10 = this.c;
        gn8 gn8Var = (gn8) d92.firstOrNull((List) list);
        this.c = gn8Var != null ? gn8Var.getIndex() : 0;
        long jIntOffset = z ? hu7.IntOffset(0, i) : hu7.IntOffset(i, 0);
        boolean z4 = z2 || !z3;
        cqa<Object, LazyLayoutItemAnimator<T>.b> cqaVar = this.a;
        Object[] objArr4 = cqaVar.b;
        long[] jArr4 = cqaVar.a;
        int length = jArr4.length - 2;
        boolean z5 = z4;
        if (length >= 0) {
            while (true) {
                long j = jArr4[i8];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i8 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j & 255) < 128) {
                            this.d.add(objArr4[(i8 << 3) + i12]);
                        }
                        j >>= 8;
                        i12++;
                        objArr4 = objArr4;
                        jArr4 = jArr4;
                    }
                    jArr3 = jArr4;
                    objArr3 = objArr4;
                    if (i11 != 8) {
                        break;
                    }
                } else {
                    jArr3 = jArr4;
                    objArr3 = objArr4;
                }
                if (i8 == length) {
                    break;
                }
                i8++;
                objArr4 = objArr3;
                jArr4 = jArr3;
            }
        }
        int size2 = list.size();
        int i13 = 0;
        while (i13 < size2) {
            T t = list2.get(i13);
            this.d.remove(t.getKey());
            if (getHasAnimations(t)) {
                LazyLayoutItemAnimator<T>.b bVar7 = this.a.get(t.getKey());
                int index = bVar6 != null ? bVar6.getIndex(t.getKey()) : -1;
                boolean z6 = index == -1 && bVar6 != null;
                if (bVar7 == null) {
                    LazyLayoutItemAnimator<T>.b bVar8 = new b();
                    b.updateAnimation$default(bVar8, t, r13Var, ex6Var, i5, i6, 0, 32, null);
                    this.a.set(t.getKey(), bVar8);
                    if (t.getIndex() == index || index == -1) {
                        long jMo1987getOffsetBjo55l4 = t.mo1987getOffsetBjo55l4(0);
                        initializeAnimation(t, t.isVertical() ? gu7.m2080getYimpl(jMo1987getOffsetBjo55l4) : gu7.m2079getXimpl(jMo1987getOffsetBjo55l4), bVar8);
                        if (z6) {
                            androidx.compose.foundation.lazy.layout.a[] animations = bVar8.getAnimations();
                            for (androidx.compose.foundation.lazy.layout.a aVar : animations) {
                                if (aVar != null) {
                                    aVar.animateAppearance();
                                    u1h u1hVar = u1h.a;
                                }
                            }
                        }
                    } else if (index < i10) {
                        this.e.add(t);
                    } else {
                        this.f.add(t);
                    }
                } else if (z5) {
                    b.updateAnimation$default(bVar7, t, r13Var, ex6Var, i5, i6, 0, 32, null);
                    androidx.compose.foundation.lazy.layout.a[] animations2 = bVar7.getAnimations();
                    int length2 = animations2.length;
                    int i14 = 0;
                    while (i14 < length2) {
                        int i15 = size2;
                        androidx.compose.foundation.lazy.layout.a aVar2 = animations2[i14];
                        if (aVar2 != null) {
                            bVar5 = bVar6;
                            if (!gu7.m2078equalsimpl0(aVar2.m441getRawOffsetnOccac(), androidx.compose.foundation.lazy.layout.a.s.m445getNotInitializednOccac())) {
                                aVar2.m444setRawOffsetgyyYBs(gu7.m2083plusqkQi6aY(aVar2.m441getRawOffsetnOccac(), jIntOffset));
                            }
                        } else {
                            bVar5 = bVar6;
                        }
                        i14++;
                        size2 = i15;
                        bVar6 = bVar5;
                    }
                    i7 = size2;
                    bVar4 = bVar6;
                    if (z6) {
                        for (androidx.compose.foundation.lazy.layout.a aVar3 : bVar7.getAnimations()) {
                            if (aVar3 != null) {
                                if (aVar3.isDisappearanceAnimationInProgress()) {
                                    this.i.remove(aVar3);
                                    th4 th4Var = this.j;
                                    if (th4Var != null) {
                                        uh4.invalidateDraw(th4Var);
                                        u1h u1hVar2 = u1h.a;
                                    }
                                }
                                aVar3.animateAppearance();
                            }
                        }
                    }
                    b(this, t, false, 2, null);
                }
                i7 = size2;
                bVar4 = bVar6;
            } else {
                i7 = size2;
                bVar4 = bVar6;
                removeInfoForKey(t.getKey());
            }
            i13++;
            list2 = list;
            size2 = i7;
            bVar6 = bVar4;
        }
        int i16 = i4;
        androidx.compose.foundation.lazy.layout.b bVar9 = bVar6;
        int[] iArr4 = new int[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            iArr4[i17] = 0;
        }
        if (!z5 || bVar9 == null) {
            bVar2 = bVar9;
        } else {
            if (this.e.isEmpty()) {
                bVar2 = bVar9;
            } else {
                List<T> list3 = this.e;
                if (list3.size() > 1) {
                    bVar2 = bVar9;
                    x82.sortWith(list3, new e(bVar2));
                } else {
                    bVar2 = bVar9;
                }
                List<T> list4 = this.e;
                int size3 = list4.size();
                for (int i18 = 0; i18 < size3; i18++) {
                    T t2 = list4.get(i18);
                    a(this, t2, i5 - updateAndReturnOffsetFor(iArr4, t2), null, 4, null);
                    b(this, t2, false, 2, null);
                }
                q70.fill$default(iArr4, 0, 0, 0, 6, (Object) null);
            }
            if (!this.f.isEmpty()) {
                List<T> list5 = this.f;
                if (list5.size() > 1) {
                    x82.sortWith(list5, new c(bVar2));
                }
                List<T> list6 = this.f;
                int size4 = list6.size();
                for (int i19 = 0; i19 < size4; i19++) {
                    T t3 = list6.get(i19);
                    a(this, t3, (i6 + updateAndReturnOffsetFor(iArr4, t3)) - t3.getMainAxisSizeWithSpacings(), null, 4, null);
                    b(this, t3, false, 2, null);
                }
                q70.fill$default(iArr4, 0, 0, 0, 6, (Object) null);
            }
        }
        eqa<Object> eqaVar = this.d;
        Object[] objArr5 = eqaVar.b;
        long[] jArr5 = eqaVar.a;
        int length3 = jArr5.length - 2;
        if (length3 >= 0) {
            int i20 = 0;
            while (true) {
                long j2 = jArr5[i20];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i21 = 8 - ((~(i20 - length3)) >>> 31);
                    int i22 = 0;
                    while (i22 < i21) {
                        if ((j2 & 255) < 128) {
                            Object obj = objArr5[(i20 << 3) + i22];
                            LazyLayoutItemAnimator<T>.b bVar10 = this.a.get(obj);
                            t08.checkNotNull(bVar10);
                            LazyLayoutItemAnimator<T>.b bVar11 = bVar10;
                            int index2 = bVar.getIndex(obj);
                            jArr2 = jArr5;
                            bVar11.setSpan(Math.min(i16, bVar11.getSpan()));
                            objArr2 = objArr5;
                            bVar11.setLane(Math.min(i16 - bVar11.getSpan(), bVar11.getLane()));
                            if (index2 == -1) {
                                androidx.compose.foundation.lazy.layout.a[] animations3 = bVar11.getAnimations();
                                int length4 = animations3.length;
                                int i23 = 0;
                                boolean z7 = false;
                                int i24 = 0;
                                while (i23 < length4) {
                                    androidx.compose.foundation.lazy.layout.a aVar4 = animations3[i23];
                                    int i25 = i24 + 1;
                                    if (aVar4 != null) {
                                        if (aVar4.isDisappearanceAnimationInProgress()) {
                                            aVarArr = animations3;
                                        } else {
                                            if (aVar4.isDisappearanceAnimationFinished()) {
                                                aVar4.release();
                                                bVar11.getAnimations()[i24] = null;
                                                aVarArr = animations3;
                                                this.i.remove(aVar4);
                                                th4 th4Var2 = this.j;
                                                if (th4Var2 != null) {
                                                    uh4.invalidateDraw(th4Var2);
                                                    u1h u1hVar3 = u1h.a;
                                                }
                                            } else {
                                                aVarArr = animations3;
                                                if (aVar4.getLayer() != null) {
                                                    aVar4.animateDisappearance();
                                                }
                                                if (aVar4.isDisappearanceAnimationInProgress()) {
                                                    this.i.add(aVar4);
                                                    th4 th4Var3 = this.j;
                                                    if (th4Var3 != null) {
                                                        uh4.invalidateDraw(th4Var3);
                                                        u1h u1hVar4 = u1h.a;
                                                    }
                                                } else {
                                                    aVar4.release();
                                                    bVar11.getAnimations()[i24] = null;
                                                }
                                            }
                                            i23++;
                                            i24 = i25;
                                            animations3 = aVarArr;
                                        }
                                        z7 = true;
                                        i23++;
                                        i24 = i25;
                                        animations3 = aVarArr;
                                    } else {
                                        aVarArr = animations3;
                                    }
                                    i23++;
                                    i24 = i25;
                                    animations3 = aVarArr;
                                }
                                if (!z7) {
                                    removeInfoForKey(obj);
                                }
                            } else {
                                ku2 ku2VarM433getConstraintsDWUhwKw = bVar11.m433getConstraintsDWUhwKw();
                                t08.checkNotNull(ku2VarM433getConstraintsDWUhwKw);
                                gn8 gn8VarMo2217getAndMeasurehBUhpc = hn8Var.mo2217getAndMeasurehBUhpc(index2, bVar11.getLane(), bVar11.getSpan(), ku2VarM433getConstraintsDWUhwKw.m2968unboximpl());
                                gn8VarMo2217getAndMeasurehBUhpc.setNonScrollableItem(true);
                                androidx.compose.foundation.lazy.layout.a[] animations4 = bVar11.getAnimations();
                                int length5 = animations4.length;
                                iArr3 = iArr4;
                                int i26 = 0;
                                while (true) {
                                    if (i26 < length5) {
                                        androidx.compose.foundation.lazy.layout.a aVar5 = animations4[i26];
                                        int i27 = length5;
                                        if (aVar5 != null && aVar5.isPlacementAnimationInProgress()) {
                                        }
                                        i26++;
                                        animations4 = animations4;
                                        length5 = i27;
                                    } else if (bVar2 != null && index2 == bVar2.getIndex(obj)) {
                                        removeInfoForKey(obj);
                                    }
                                    bVar11.updateAnimation(gn8VarMo2217getAndMeasurehBUhpc, r13Var, ex6Var, i5, i6, bVar11.getCrossAxisOffset());
                                    if (index2 < this.c) {
                                        this.g.add((T) gn8VarMo2217getAndMeasurehBUhpc);
                                    } else {
                                        this.h.add((T) gn8VarMo2217getAndMeasurehBUhpc);
                                    }
                                }
                            }
                            j2 >>= 8;
                            i22++;
                            jArr5 = jArr2;
                            i16 = i4;
                            iArr4 = iArr3;
                            objArr5 = objArr2;
                        } else {
                            jArr2 = jArr5;
                            objArr2 = objArr5;
                        }
                        iArr3 = iArr4;
                        j2 >>= 8;
                        i22++;
                        jArr5 = jArr2;
                        i16 = i4;
                        iArr4 = iArr3;
                        objArr5 = objArr2;
                    }
                    bVar3 = bVar;
                    jArr = jArr5;
                    objArr = objArr5;
                    iArr = iArr4;
                    if (i21 != 8) {
                        break;
                    }
                } else {
                    bVar3 = bVar;
                    jArr = jArr5;
                    objArr = objArr5;
                    iArr = iArr4;
                }
                if (i20 == length3) {
                    break;
                }
                i20++;
                jArr5 = jArr;
                i16 = i4;
                iArr4 = iArr;
                objArr5 = objArr;
            }
        } else {
            bVar3 = bVar;
            iArr = iArr4;
        }
        if (this.g.isEmpty()) {
            iArr2 = iArr;
        } else {
            List<T> list7 = this.g;
            if (list7.size() > 1) {
                x82.sortWith(list7, new f(bVar3));
            }
            List<T> list8 = this.g;
            int size5 = list8.size();
            int i28 = 0;
            while (i28 < size5) {
                T t4 = list8.get(i28);
                LazyLayoutItemAnimator<T>.b bVar12 = this.a.get(t4.getKey());
                t08.checkNotNull(bVar12);
                LazyLayoutItemAnimator<T>.b bVar13 = bVar12;
                int[] iArr5 = iArr;
                t4.position((z2 ? getMainAxisOffset((gn8) d92.first((List) list)) : bVar13.getLayoutMinOffset()) - updateAndReturnOffsetFor(iArr5, t4), bVar13.getCrossAxisOffset(), i2, i3);
                if (z5) {
                    startPlacementAnimationsIfNeeded(t4, true);
                }
                i28++;
                iArr = iArr5;
            }
            iArr2 = iArr;
            q70.fill$default(iArr2, 0, 0, 0, 6, (Object) null);
        }
        if (!this.h.isEmpty()) {
            List<T> list9 = this.h;
            if (list9.size() > 1) {
                x82.sortWith(list9, new d(bVar3));
            }
            List<T> list10 = this.h;
            int size6 = list10.size();
            for (int i29 = 0; i29 < size6; i29++) {
                T t5 = list10.get(i29);
                LazyLayoutItemAnimator<T>.b bVar14 = this.a.get(t5.getKey());
                t08.checkNotNull(bVar14);
                LazyLayoutItemAnimator<T>.b bVar15 = bVar14;
                t5.position((z2 ? getMainAxisOffset((gn8) d92.last((List) list)) : bVar15.getLayoutMaxOffset() - t5.getMainAxisSizeWithSpacings()) + updateAndReturnOffsetFor(iArr2, t5), bVar15.getCrossAxisOffset(), i2, i3);
                if (z5) {
                    startPlacementAnimationsIfNeeded(t5, true);
                }
            }
        }
        List<T> list11 = this.g;
        a92.reverse(list11);
        u1h u1hVar5 = u1h.a;
        list.addAll(0, list11);
        list.addAll(this.h);
        this.e.clear();
        this.f.clear();
        this.g.clear();
        this.h.clear();
        this.d.clear();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0059 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x005b A[LOOP:0: B:7:0x0015->B:22:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:0x005e A[EDGE_INSN: B:27:0x005e->B:23:0x005e BREAK  A[LOOP:0: B:7:0x0015->B:22:0x005b], SYNTHETIC] */
    public final void reset() {
        if (this.a.isNotEmpty()) {
            cqa<Object, LazyLayoutItemAnimator<T>.b> cqaVar = this.a;
            Object[] objArr = cqaVar.c;
            long[] jArr = cqaVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                for (androidx.compose.foundation.lazy.layout.a aVar : ((b) objArr[(i << 3) + i3]).getAnimations()) {
                                    if (aVar != null) {
                                        aVar.release();
                                    }
                                }
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
            this.a.clear();
        }
        this.b = androidx.compose.foundation.lazy.layout.b.a;
        this.c = -1;
    }
}
