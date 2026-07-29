package defpackage;

import androidx.compose.ui.layout.t;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLazyStaggeredGridMeasure.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext\n+ 2 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/SpanRange\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,1334:1\n243#1:1340\n1009#2:1335\n1008#2:1336\n1007#2:1338\n1009#2:1341\n1008#2:1342\n1007#2:1344\n114#3:1337\n107#3:1339\n114#3:1343\n107#3:1345\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridMeasure.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureContext\n*L\n246#1:1340\n243#1:1335\n243#1:1336\n243#1:1338\n246#1:1341\n246#1:1342\n246#1:1344\n243#1:1337\n243#1:1339\n246#1:1343\n246#1:1345\n*E\n"})
public final class qp8 {
    public static final int s = 8;

    @dza
    public final fq8 a;

    @dza
    public final List<Integer> b;

    @dza
    public final ip8 c;

    @dza
    public final dq8 d;
    public final long e;
    public final boolean f;

    @dza
    public final en8 g;
    public final int h;
    public final long i;
    public final int j;
    public final int k;
    public final boolean l;
    public final int m;

    @dza
    public final r13 n;

    @dza
    public final ex6 o;

    @dza
    public final tp8 p;

    @dza
    public final op8 q;
    public final int r;

    public static final class a extends tp8 {
        public a(boolean z, ip8 ip8Var, en8 en8Var, dq8 dq8Var) {
            super(z, ip8Var, en8Var, dq8Var);
        }

        @Override // defpackage.tp8
        @dza
        /* JADX INFO: renamed from: createItem-pitSLOA, reason: not valid java name */
        public wp8 mo4001createItempitSLOA(int i, int i2, int i3, @dza Object obj, @k1b Object obj2, @dza List<? extends t> list, long j) {
            return new wp8(i, obj, list, qp8.this.isVertical(), qp8.this.getMainAxisSpacing(), i2, i3, qp8.this.getBeforeContentPadding(), qp8.this.getAfterContentPadding(), obj2, qp8.this.getState().getItemAnimator$foundation_release(), j, null);
        }
    }

    public /* synthetic */ qp8(fq8 fq8Var, List list, ip8 ip8Var, dq8 dq8Var, long j, boolean z, en8 en8Var, int i, long j2, int i2, int i3, boolean z2, int i4, r13 r13Var, ex6 ex6Var, oo3 oo3Var) {
        this(fq8Var, list, ip8Var, dq8Var, j, z, en8Var, i, j2, i2, i3, z2, i4, r13Var, ex6Var);
    }

    public final int getAfterContentPadding() {
        return this.k;
    }

    public final int getBeforeContentPadding() {
        return this.j;
    }

    /* JADX INFO: renamed from: getConstraints-msEJaDk, reason: not valid java name */
    public final long m3996getConstraintsmsEJaDk() {
        return this.e;
    }

    /* JADX INFO: renamed from: getContentOffset-nOcc-ac, reason: not valid java name */
    public final long m3997getContentOffsetnOccac() {
        return this.i;
    }

    @dza
    public final r13 getCoroutineScope() {
        return this.n;
    }

    @dza
    public final ex6 getGraphicsContext() {
        return this.o;
    }

    @dza
    public final ip8 getItemProvider() {
        return this.c;
    }

    public final int getLaneCount() {
        return this.r;
    }

    @dza
    public final op8 getLaneInfo() {
        return this.q;
    }

    /* JADX INFO: renamed from: getLaneInfo-SZVOQXA, reason: not valid java name */
    public final int m3998getLaneInfoSZVOQXA(long j) {
        int i = (int) (4294967295L & j);
        int i2 = (int) (j >> 32);
        if (i - i2 != 1) {
            return -2;
        }
        return i2;
    }

    public final int getMainAxisAvailableSize() {
        return this.h;
    }

    public final int getMainAxisSpacing() {
        return this.m;
    }

    @dza
    public final en8 getMeasureScope() {
        return this.g;
    }

    @dza
    public final tp8 getMeasuredItemProvider() {
        return this.p;
    }

    @dza
    public final List<Integer> getPinnedItems() {
        return this.b;
    }

    @dza
    public final dq8 getResolvedSlots() {
        return this.d;
    }

    public final boolean getReverseLayout() {
        return this.l;
    }

    /* JADX INFO: renamed from: getSpanRange-lOCCd4c, reason: not valid java name */
    public final long m3999getSpanRangelOCCd4c(@dza ip8 ip8Var, int i, int i2) {
        boolean zIsFullSpan = ip8Var.getSpanProvider().isFullSpan(i);
        int i3 = zIsFullSpan ? this.r : 1;
        if (zIsFullSpan) {
            i2 = 0;
        }
        return daf.m1285constructorimpl(i2, i3);
    }

    @dza
    public final fq8 getState() {
        return this.a;
    }

    public final boolean isFullSpan(@dza ip8 ip8Var, int i) {
        return ip8Var.getSpanProvider().isFullSpan(i);
    }

    /* JADX INFO: renamed from: isFullSpan-SZVOQXA, reason: not valid java name */
    public final boolean m4000isFullSpanSZVOQXA(long j) {
        return ((int) (4294967295L & j)) - ((int) (j >> 32)) != 1;
    }

    public final boolean isVertical() {
        return this.f;
    }

    private qp8(fq8 fq8Var, List<Integer> list, ip8 ip8Var, dq8 dq8Var, long j, boolean z, en8 en8Var, int i, long j2, int i2, int i3, boolean z2, int i4, r13 r13Var, ex6 ex6Var) {
        this.a = fq8Var;
        this.b = list;
        this.c = ip8Var;
        this.d = dq8Var;
        this.e = j;
        this.f = z;
        this.g = en8Var;
        this.h = i;
        this.i = j2;
        this.j = i2;
        this.k = i3;
        this.l = z2;
        this.m = i4;
        this.n = r13Var;
        this.o = ex6Var;
        this.p = new a(z, ip8Var, en8Var, dq8Var);
        this.q = fq8Var.getLaneInfo$foundation_release();
        this.r = dq8Var.getSizes().length;
    }
}
