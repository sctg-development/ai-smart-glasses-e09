package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nMultiParagraph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/MultiParagraph\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1145:1\n508#2,3:1146\n33#2,4:1149\n511#2:1153\n151#2,3:1154\n33#2,4:1157\n154#2,2:1161\n38#2:1163\n156#2:1164\n512#2,2:1165\n38#2:1167\n514#2:1168\n33#2,6:1170\n33#2,6:1176\n1#3:1169\n*S KotlinDebug\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/MultiParagraph\n*L\n372#1:1146,3\n372#1:1149,4\n372#1:1153\n374#1:1154,3\n374#1:1157,4\n374#1:1161,2\n374#1:1163\n374#1:1164\n372#1:1165,2\n372#1:1167\n372#1:1168\n400#1:1170,6\n417#1:1176,6\n*E\n"})
public final class ema {
    public static final int i = 8;

    @dza
    public final fma a;
    public final int b;
    public final boolean c;
    public final float d;
    public final float e;
    public final int f;

    @dza
    public final List<ocd> g;

    @dza
    public final List<kwb> h;

    public static final class a extends ah8 implements gm6<kwb, u1h> {
        public final /* synthetic */ long a;
        public final /* synthetic */ float[] b;
        public final /* synthetic */ gdd.f c;
        public final /* synthetic */ gdd.e d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, float[] fArr, gdd.f fVar, gdd.e eVar) {
            super(1);
            this.a = j;
            this.b = fArr;
            this.c = fVar;
            this.d = eVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(kwb kwbVar) {
            invoke2(kwbVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza kwb kwbVar) {
            long j = this.a;
            float[] fArr = this.b;
            gdd.f fVar = this.c;
            gdd.e eVar = this.d;
            long jTextRange = f6g.TextRange(kwbVar.toLocalIndex(kwbVar.getStartIndex() > e6g.m1551getMinimpl(j) ? kwbVar.getStartIndex() : e6g.m1551getMinimpl(j)), kwbVar.toLocalIndex(kwbVar.getEndIndex() < e6g.m1550getMaximpl(j) ? kwbVar.getEndIndex() : e6g.m1550getMaximpl(j)));
            kwbVar.getParagraph().mo2324fillBoundingBoxes8ffj60Q(jTextRange, fArr, fVar.a);
            int iM1549getLengthimpl = fVar.a + (e6g.m1549getLengthimpl(jTextRange) * 4);
            for (int i = fVar.a; i < iM1549getLengthimpl; i += 4) {
                int i2 = i + 1;
                float f = fArr[i2];
                float f2 = eVar.a;
                fArr[i2] = f + f2;
                int i3 = i + 3;
                fArr[i3] = fArr[i3] + f2;
            }
            fVar.a = iM1549getLengthimpl;
            eVar.a += kwbVar.getParagraph().getHeight();
        }
    }

    public static final class b extends ah8 implements gm6<kwb, u1h> {
        public final /* synthetic */ w1c a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(w1c w1cVar, int i, int i2) {
            super(1);
            this.a = w1cVar;
            this.b = i;
            this.c = i2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(kwb kwbVar) {
            invoke2(kwbVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza kwb kwbVar) {
            w1c.m4994addPathUv8p0NA$default(this.a, kwbVar.toGlobal(kwbVar.getParagraph().getPathForRange(kwbVar.toLocalIndex(this.b), kwbVar.toLocalIndex(this.c))), 0L, 2, null);
        }
    }

    public /* synthetic */ ema(iz izVar, s6g s6gVar, long j, cz3 cz3Var, lc6.b bVar, List list, int i2, boolean z, oo3 oo3Var) {
        this(izVar, s6gVar, j, cz3Var, bVar, (List<iz.c<efc>>) list, i2, z);
    }

    private final iz getAnnotatedString() {
        return this.a.getAnnotatedString();
    }

    public static /* synthetic */ int getLineEnd$default(ema emaVar, int i2, boolean z, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            z = false;
        }
        return emaVar.getLineEnd(i2, z);
    }

    /* JADX INFO: renamed from: paint-RPmYEkk$default, reason: not valid java name */
    public static /* synthetic */ void m1706paintRPmYEkk$default(ema emaVar, cp1 cp1Var, long j, dpe dpeVar, o1g o1gVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j = e92.b.m1620getUnspecified0d7_KjU();
        }
        emaVar.m1713paintRPmYEkk(cp1Var, j, (i2 & 4) != 0 ? null : dpeVar, (i2 & 8) != 0 ? null : o1gVar);
    }

    private final void requireIndexInRange(int i2) {
        if (i2 < 0 || i2 >= getAnnotatedString().getText().length()) {
            throw new IllegalArgumentException(("offset(" + i2 + ") is out of bounds [0, " + getAnnotatedString().length() + ')').toString());
        }
    }

    private final void requireIndexInRangeInclusiveEnd(int i2) {
        if (i2 < 0 || i2 > getAnnotatedString().getText().length()) {
            throw new IllegalArgumentException(("offset(" + i2 + ") is out of bounds [0, " + getAnnotatedString().length() + g2.l).toString());
        }
    }

    private final void requireLineIndexInRange(int i2) {
        if (i2 < 0 || i2 >= this.f) {
            throw new IllegalArgumentException(("lineIndex(" + i2 + ") is out of bounds [0, " + this.f + ')').toString());
        }
    }

    @dza
    /* JADX INFO: renamed from: fillBoundingBoxes-8ffj60Q, reason: not valid java name */
    public final float[] m1708fillBoundingBoxes8ffj60Q(long j, @dza float[] fArr, @nu7(from = 0) int i2) {
        requireIndexInRange(e6g.m1551getMinimpl(j));
        requireIndexInRangeInclusiveEnd(e6g.m1550getMaximpl(j));
        gdd.f fVar = new gdd.f();
        fVar.a = i2;
        hma.m2206findParagraphsByRangeSbBc2M(this.h, j, new a(j, fArr, fVar, new gdd.e()));
        return fArr;
    }

    @dza
    public final hnd getBidiRunDirection(int i2) {
        requireIndexInRangeInclusiveEnd(i2);
        kwb kwbVar = this.h.get(i2 == getAnnotatedString().length() ? t82.getLastIndex(this.h) : hma.findParagraphByIndex(this.h, i2));
        return kwbVar.getParagraph().getBidiRunDirection(kwbVar.toLocalIndex(i2));
    }

    @dza
    public final ocd getBoundingBox(int i2) {
        requireIndexInRange(i2);
        kwb kwbVar = this.h.get(hma.findParagraphByIndex(this.h, i2));
        return kwbVar.toGlobal(kwbVar.getParagraph().getBoundingBox(kwbVar.toLocalIndex(i2)));
    }

    @dza
    public final ocd getCursorRect(int i2) {
        requireIndexInRangeInclusiveEnd(i2);
        kwb kwbVar = this.h.get(i2 == getAnnotatedString().length() ? t82.getLastIndex(this.h) : hma.findParagraphByIndex(this.h, i2));
        return kwbVar.toGlobal(kwbVar.getParagraph().getCursorRect(kwbVar.toLocalIndex(i2)));
    }

    public final boolean getDidExceedMaxLines() {
        return this.c;
    }

    public final float getFirstBaseline() {
        if (this.h.isEmpty()) {
            return 0.0f;
        }
        return this.h.get(0).getParagraph().getFirstBaseline();
    }

    public final float getHeight() {
        return this.e;
    }

    public final float getHorizontalPosition(int i2, boolean z) {
        requireIndexInRangeInclusiveEnd(i2);
        kwb kwbVar = this.h.get(i2 == getAnnotatedString().length() ? t82.getLastIndex(this.h) : hma.findParagraphByIndex(this.h, i2));
        return kwbVar.getParagraph().getHorizontalPosition(kwbVar.toLocalIndex(i2), z);
    }

    @dza
    public final fma getIntrinsics() {
        return this.a;
    }

    public final float getLastBaseline() {
        if (this.h.isEmpty()) {
            return 0.0f;
        }
        kwb kwbVar = (kwb) d92.last((List) this.h);
        return kwbVar.toGlobalYPosition(kwbVar.getParagraph().getLastBaseline());
    }

    public final float getLineBaseline(int i2) {
        requireLineIndexInRange(i2);
        kwb kwbVar = this.h.get(hma.findParagraphByLineIndex(this.h, i2));
        return kwbVar.toGlobalYPosition(kwbVar.getParagraph().getLineBaseline(kwbVar.toLocalLineIndex(i2)));
    }

    public final float getLineBottom(int i2) {
        requireLineIndexInRange(i2);
        kwb kwbVar = this.h.get(hma.findParagraphByLineIndex(this.h, i2));
        return kwbVar.toGlobalYPosition(kwbVar.getParagraph().getLineBottom(kwbVar.toLocalLineIndex(i2)));
    }

    public final int getLineCount() {
        return this.f;
    }

    public final int getLineEnd(int i2, boolean z) {
        requireLineIndexInRange(i2);
        kwb kwbVar = this.h.get(hma.findParagraphByLineIndex(this.h, i2));
        return kwbVar.toGlobalIndex(kwbVar.getParagraph().getLineEnd(kwbVar.toLocalLineIndex(i2), z));
    }

    public final int getLineForOffset(int i2) {
        int iFindParagraphByIndex;
        if (i2 >= getAnnotatedString().length()) {
            iFindParagraphByIndex = t82.getLastIndex(this.h);
        } else {
            iFindParagraphByIndex = i2 < 0 ? 0 : hma.findParagraphByIndex(this.h, i2);
        }
        kwb kwbVar = this.h.get(iFindParagraphByIndex);
        return kwbVar.toGlobalLineIndex(kwbVar.getParagraph().getLineForOffset(kwbVar.toLocalIndex(i2)));
    }

    public final int getLineForVerticalPosition(float f) {
        kwb kwbVar = this.h.get(hma.findParagraphByY(this.h, f));
        return kwbVar.getLength() == 0 ? kwbVar.getStartLineIndex() : kwbVar.toGlobalLineIndex(kwbVar.getParagraph().getLineForVerticalPosition(kwbVar.toLocalYPosition(f)));
    }

    public final float getLineHeight(int i2) {
        requireLineIndexInRange(i2);
        kwb kwbVar = this.h.get(hma.findParagraphByLineIndex(this.h, i2));
        return kwbVar.getParagraph().getLineHeight(kwbVar.toLocalLineIndex(i2));
    }

    public final float getLineLeft(int i2) {
        requireLineIndexInRange(i2);
        kwb kwbVar = this.h.get(hma.findParagraphByLineIndex(this.h, i2));
        return kwbVar.getParagraph().getLineLeft(kwbVar.toLocalLineIndex(i2));
    }

    public final float getLineRight(int i2) {
        requireLineIndexInRange(i2);
        kwb kwbVar = this.h.get(hma.findParagraphByLineIndex(this.h, i2));
        return kwbVar.getParagraph().getLineRight(kwbVar.toLocalLineIndex(i2));
    }

    public final int getLineStart(int i2) {
        requireLineIndexInRange(i2);
        kwb kwbVar = this.h.get(hma.findParagraphByLineIndex(this.h, i2));
        return kwbVar.toGlobalIndex(kwbVar.getParagraph().getLineStart(kwbVar.toLocalLineIndex(i2)));
    }

    public final float getLineTop(int i2) {
        requireLineIndexInRange(i2);
        kwb kwbVar = this.h.get(hma.findParagraphByLineIndex(this.h, i2));
        return kwbVar.toGlobalYPosition(kwbVar.getParagraph().getLineTop(kwbVar.toLocalLineIndex(i2)));
    }

    public final float getLineWidth(int i2) {
        requireLineIndexInRange(i2);
        kwb kwbVar = this.h.get(hma.findParagraphByLineIndex(this.h, i2));
        return kwbVar.getParagraph().getLineWidth(kwbVar.toLocalLineIndex(i2));
    }

    public final float getMaxIntrinsicWidth() {
        return this.a.getMaxIntrinsicWidth();
    }

    public final int getMaxLines() {
        return this.b;
    }

    public final float getMinIntrinsicWidth() {
        return this.a.getMinIntrinsicWidth();
    }

    /* JADX INFO: renamed from: getOffsetForPosition-k-4lQ0M, reason: not valid java name */
    public final int m1709getOffsetForPositionk4lQ0M(long j) {
        kwb kwbVar = this.h.get(hma.findParagraphByY(this.h, kib.m2900getYimpl(j)));
        return kwbVar.getLength() == 0 ? kwbVar.getStartIndex() : kwbVar.toGlobalIndex(kwbVar.getParagraph().mo2325getOffsetForPositionk4lQ0M(kwbVar.m3013toLocalMKHz9U(j)));
    }

    @dza
    public final hnd getParagraphDirection(int i2) {
        requireIndexInRangeInclusiveEnd(i2);
        kwb kwbVar = this.h.get(i2 == getAnnotatedString().length() ? t82.getLastIndex(this.h) : hma.findParagraphByIndex(this.h, i2));
        return kwbVar.getParagraph().getParagraphDirection(kwbVar.toLocalIndex(i2));
    }

    @dza
    public final List<kwb> getParagraphInfoList$ui_text_release() {
        return this.h;
    }

    @dza
    public final w1c getPathForRange(int i2, int i3) {
        if (i2 >= 0 && i2 <= i3 && i3 <= getAnnotatedString().getText().length()) {
            if (i2 == i3) {
                return hu.Path();
            }
            w1c w1cVarPath = hu.Path();
            hma.m2206findParagraphsByRangeSbBc2M(this.h, f6g.TextRange(i2, i3), new b(w1cVarPath, i2, i3));
            return w1cVarPath;
        }
        throw new IllegalArgumentException(("Start(" + i2 + ") or End(" + i3 + ") is out of range [0.." + getAnnotatedString().getText().length() + "), or start > end!").toString());
    }

    @dza
    public final List<ocd> getPlaceholderRects() {
        return this.g;
    }

    /* JADX INFO: renamed from: getRangeForRect-8-6BmAI, reason: not valid java name */
    public final long m1710getRangeForRect86BmAI(@dza ocd ocdVar, int i2, @dza i4g i4gVar) {
        e6g.a aVar;
        e6g.a aVar2;
        int iFindParagraphByY = hma.findParagraphByY(this.h, ocdVar.getTop());
        if (this.h.get(iFindParagraphByY).getBottom() >= ocdVar.getBottom() || iFindParagraphByY == t82.getLastIndex(this.h)) {
            kwb kwbVar = this.h.get(iFindParagraphByY);
            return kwb.m3011toGlobalxdX6G0$default(kwbVar, kwbVar.getParagraph().mo2326getRangeForRect86BmAI(kwbVar.toLocal(ocdVar), i2, i4gVar), false, 1, null);
        }
        int iFindParagraphByY2 = hma.findParagraphByY(this.h, ocdVar.getBottom());
        long jM1558getZerod9O1mEE = e6g.b.m1558getZerod9O1mEE();
        while (true) {
            aVar = e6g.b;
            if (!e6g.m1546equalsimpl0(jM1558getZerod9O1mEE, aVar.m1558getZerod9O1mEE()) || iFindParagraphByY > iFindParagraphByY2) {
                break;
            }
            kwb kwbVar2 = this.h.get(iFindParagraphByY);
            jM1558getZerod9O1mEE = kwb.m3011toGlobalxdX6G0$default(kwbVar2, kwbVar2.getParagraph().mo2326getRangeForRect86BmAI(kwbVar2.toLocal(ocdVar), i2, i4gVar), false, 1, null);
            iFindParagraphByY++;
        }
        if (e6g.m1546equalsimpl0(jM1558getZerod9O1mEE, aVar.m1558getZerod9O1mEE())) {
            return aVar.m1558getZerod9O1mEE();
        }
        long jM1558getZerod9O1mEE2 = aVar.m1558getZerod9O1mEE();
        while (true) {
            aVar2 = e6g.b;
            if (!e6g.m1546equalsimpl0(jM1558getZerod9O1mEE2, aVar2.m1558getZerod9O1mEE()) || iFindParagraphByY > iFindParagraphByY2) {
                break;
            }
            kwb kwbVar3 = this.h.get(iFindParagraphByY2);
            jM1558getZerod9O1mEE2 = kwb.m3011toGlobalxdX6G0$default(kwbVar3, kwbVar3.getParagraph().mo2326getRangeForRect86BmAI(kwbVar3.toLocal(ocdVar), i2, i4gVar), false, 1, null);
            iFindParagraphByY2--;
        }
        return e6g.m1546equalsimpl0(jM1558getZerod9O1mEE2, aVar2.m1558getZerod9O1mEE()) ? jM1558getZerod9O1mEE : f6g.TextRange(e6g.m1553getStartimpl(jM1558getZerod9O1mEE), e6g.m1548getEndimpl(jM1558getZerod9O1mEE2));
    }

    public final float getWidth() {
        return this.d;
    }

    /* JADX INFO: renamed from: getWordBoundary--jx7JFs, reason: not valid java name */
    public final long m1711getWordBoundaryjx7JFs(int i2) {
        requireIndexInRangeInclusiveEnd(i2);
        kwb kwbVar = this.h.get(i2 == getAnnotatedString().length() ? t82.getLastIndex(this.h) : hma.findParagraphByIndex(this.h, i2));
        return kwbVar.m3012toGlobalxdX6G0(kwbVar.getParagraph().mo2327getWordBoundaryjx7JFs(kwbVar.toLocalIndex(i2)), false);
    }

    public final boolean isLineEllipsized(int i2) {
        requireLineIndexInRange(i2);
        return this.h.get(hma.findParagraphByLineIndex(this.h, i2)).getParagraph().isLineEllipsized(i2);
    }

    /* JADX INFO: renamed from: paint-LG529CI, reason: not valid java name */
    public final void m1712paintLG529CI(@dza cp1 cp1Var, long j, @k1b dpe dpeVar, @k1b o1g o1gVar, @k1b fi4 fi4Var, int i2) {
        cp1Var.save();
        List<kwb> list = this.h;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            kwb kwbVar = list.get(i3);
            kwbVar.getParagraph().mo2328paintLG529CI(cp1Var, j, dpeVar, o1gVar, fi4Var, i2);
            cp1Var.translate(0.0f, kwbVar.getParagraph().getHeight());
        }
        cp1Var.restore();
    }

    @qz3(level = uz3.HIDDEN, message = "Use the new paint function that takes canvas as the only required parameter.")
    /* JADX INFO: renamed from: paint-RPmYEkk, reason: not valid java name */
    public final /* synthetic */ void m1713paintRPmYEkk(cp1 cp1Var, long j, dpe dpeVar, o1g o1gVar) {
        cp1Var.save();
        List<kwb> list = this.h;
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            kwb kwbVar = list.get(i2);
            kwbVar.getParagraph().mo2329paintRPmYEkk(cp1Var, j, dpeVar, o1gVar);
            cp1Var.translate(0.0f, kwbVar.getParagraph().getHeight());
        }
        cp1Var.restore();
    }

    /* JADX INFO: renamed from: paint-hn5TExg, reason: not valid java name */
    public final void m1714painthn5TExg(@dza cp1 cp1Var, @dza qc1 qc1Var, float f, @k1b dpe dpeVar, @k1b o1g o1gVar, @k1b fi4 fi4Var, int i2) {
        qt.m4008drawMultiParagraph7AXcY_I(this, cp1Var, qc1Var, f, dpeVar, o1gVar, fi4Var, i2);
    }

    public /* synthetic */ ema(fma fmaVar, long j, int i2, boolean z, oo3 oo3Var) {
        this(fmaVar, j, i2, z);
    }

    private ema(fma fmaVar, long j, int i2, boolean z) {
        boolean z2;
        int iM2961getMaxHeightimpl;
        this.a = fmaVar;
        this.b = i2;
        if (ku2.m2964getMinWidthimpl(j) == 0 && ku2.m2963getMinHeightimpl(j) == 0) {
            ArrayList arrayList = new ArrayList();
            List<lwb> infoList$ui_text_release = fmaVar.getInfoList$ui_text_release();
            int size = infoList$ui_text_release.size();
            int i3 = 0;
            int i4 = 0;
            float f = 0.0f;
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z2 = false;
                    break;
                }
                lwb lwbVar = infoList$ui_text_release.get(i5);
                mwb intrinsics = lwbVar.getIntrinsics();
                int iM2962getMaxWidthimpl = ku2.m2962getMaxWidthimpl(j);
                if (ku2.m2957getHasBoundedHeightimpl(j)) {
                    iM2961getMaxHeightimpl = y6d.coerceAtLeast(ku2.m2961getMaxHeightimpl(j) - owb.ceilToInt(f), i3);
                } else {
                    iM2961getMaxHeightimpl = ku2.m2961getMaxHeightimpl(j);
                }
                iwb iwbVarM3815Paragraph_EkL_Y = owb.m3815Paragraph_EkL_Y(intrinsics, nu2.Constraints$default(0, iM2962getMaxWidthimpl, 0, iM2961getMaxHeightimpl, 5, null), this.b - i4, z);
                float height = f + iwbVarM3815Paragraph_EkL_Y.getHeight();
                int lineCount = i4 + iwbVarM3815Paragraph_EkL_Y.getLineCount();
                List<lwb> list = infoList$ui_text_release;
                arrayList.add(new kwb(iwbVarM3815Paragraph_EkL_Y, lwbVar.getStartIndex(), lwbVar.getEndIndex(), i4, lineCount, f, height));
                if (iwbVarM3815Paragraph_EkL_Y.getDidExceedMaxLines() || (lineCount == this.b && i5 != t82.getLastIndex(this.a.getInfoList$ui_text_release()))) {
                    z2 = true;
                    i4 = lineCount;
                    f = height;
                    break;
                } else {
                    i5++;
                    i4 = lineCount;
                    f = height;
                    i3 = 0;
                    infoList$ui_text_release = list;
                }
            }
            this.e = f;
            this.f = i4;
            this.c = z2;
            this.h = arrayList;
            this.d = ku2.m2962getMaxWidthimpl(j);
            List<ocd> arrayList2 = new ArrayList<>(arrayList.size());
            int size2 = arrayList.size();
            for (int i6 = 0; i6 < size2; i6++) {
                kwb kwbVar = (kwb) arrayList.get(i6);
                List<ocd> placeholderRects = kwbVar.getParagraph().getPlaceholderRects();
                ArrayList arrayList3 = new ArrayList(placeholderRects.size());
                int size3 = placeholderRects.size();
                for (int i7 = 0; i7 < size3; i7++) {
                    ocd ocdVar = placeholderRects.get(i7);
                    arrayList3.add(ocdVar != null ? kwbVar.toGlobal(ocdVar) : null);
                }
                y82.addAll(arrayList2, arrayList3);
            }
            if (arrayList2.size() < this.a.getPlaceholders().size()) {
                int size4 = this.a.getPlaceholders().size() - arrayList2.size();
                ArrayList arrayList4 = new ArrayList(size4);
                for (int i8 = 0; i8 < size4; i8++) {
                    arrayList4.add(null);
                }
                arrayList2 = d92.plus((Collection) arrayList2, (Iterable) arrayList4);
            }
            this.g = arrayList2;
            return;
        }
        throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
    }

    public /* synthetic */ ema(fma fmaVar, long j, int i2, boolean z, int i3, oo3 oo3Var) {
        this(fmaVar, j, (i3 & 4) != 0 ? Integer.MAX_VALUE : i2, (i3 & 8) != 0 ? false : z, null);
    }

    public /* synthetic */ ema(fma fmaVar, int i2, boolean z, float f, int i3, oo3 oo3Var) {
        this(fmaVar, (i3 & 2) != 0 ? Integer.MAX_VALUE : i2, (i3 & 4) != 0 ? false : z, f);
    }

    @qz3(message = "MultiParagraph that takes maximum allowed width is deprecated, pass constraints instead.", replaceWith = @bkd(expression = "MultiParagraph(intrinsics, Constraints(maxWidth = ceil(width).toInt()), maxLines, ellipsis)", imports = {"kotlin.math.ceil", "androidx.compose.ui.unit.Constraints"}))
    public ema(@dza fma fmaVar, int i2, boolean z, float f) {
        this(fmaVar, nu2.Constraints$default(0, owb.ceilToInt(f), 0, 0, 13, null), i2, z, null);
    }

    public /* synthetic */ ema(iz izVar, s6g s6gVar, List list, int i2, boolean z, float f, cz3 cz3Var, fc6.b bVar, int i3, oo3 oo3Var) {
        this(izVar, s6gVar, (List<iz.c<efc>>) ((i3 & 4) != 0 ? t82.emptyList() : list), (i3 & 8) != 0 ? Integer.MAX_VALUE : i2, (i3 & 16) != 0 ? false : z, f, cz3Var, bVar);
    }

    @qz3(message = "Font.ResourceLoader is deprecated, use fontFamilyResolver instead", replaceWith = @bkd(expression = "MultiParagraph(annotatedString, style, placeholders, maxLines, ellipsis, width, density, fontFamilyResolver)", imports = {}))
    public ema(@dza iz izVar, @dza s6g s6gVar, @dza List<iz.c<efc>> list, int i2, boolean z, float f, @dza cz3 cz3Var, @dza fc6.b bVar) {
        this(new fma(izVar, s6gVar, list, cz3Var, dx3.createFontFamilyResolver(bVar)), nu2.Constraints$default(0, owb.ceilToInt(f), 0, 0, 13, null), i2, z, null);
    }

    public /* synthetic */ ema(iz izVar, s6g s6gVar, float f, cz3 cz3Var, lc6.b bVar, List list, int i2, boolean z, int i3, oo3 oo3Var) {
        this(izVar, s6gVar, f, cz3Var, bVar, (List<iz.c<efc>>) ((i3 & 32) != 0 ? t82.emptyList() : list), (i3 & 64) != 0 ? Integer.MAX_VALUE : i2, (i3 & 128) != 0 ? false : z);
    }

    @qz3(message = "MultiParagraph that takes maximum allowed width is deprecated, pass constraints instead.", replaceWith = @bkd(expression = "MultiParagraph(annotatedString, style, Constraints(maxWidth = ceil(width).toInt()), density, fontFamilyResolver, placeholders, maxLines, ellipsis)", imports = {"kotlin.math.ceil", "androidx.compose.ui.unit.Constraints"}))
    public ema(@dza iz izVar, @dza s6g s6gVar, float f, @dza cz3 cz3Var, @dza lc6.b bVar, @dza List<iz.c<efc>> list, int i2, boolean z) {
        this(new fma(izVar, s6gVar, list, cz3Var, bVar), nu2.Constraints$default(0, owb.ceilToInt(f), 0, 0, 13, null), i2, z, null);
    }

    public /* synthetic */ ema(iz izVar, s6g s6gVar, long j, cz3 cz3Var, lc6.b bVar, List list, int i2, boolean z, int i3, oo3 oo3Var) {
        this(izVar, s6gVar, j, cz3Var, bVar, (i3 & 32) != 0 ? t82.emptyList() : list, (i3 & 64) != 0 ? Integer.MAX_VALUE : i2, (i3 & 128) != 0 ? false : z, null);
    }

    private ema(iz izVar, s6g s6gVar, long j, cz3 cz3Var, lc6.b bVar, List<iz.c<efc>> list, int i2, boolean z) {
        this(new fma(izVar, s6gVar, list, cz3Var, bVar), j, i2, z, null);
    }
}
