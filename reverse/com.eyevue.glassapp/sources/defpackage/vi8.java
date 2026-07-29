package defpackage;

import android.text.Layout;
import android.text.TextUtils;
import java.text.Bidi;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLayoutHelper.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LayoutHelper.android.kt\nandroidx/compose/ui/text/android/LayoutHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,422:1\n1#2:423\n1627#3,6:424\n1627#3,6:430\n*S KotlinDebug\n*F\n+ 1 LayoutHelper.android.kt\nandroidx/compose/ui/text/android/LayoutHelper\n*L\n281#1:424,6\n320#1:430,6\n*E\n"})
public final class vi8 {
    public static final int g = 8;

    @dza
    public final Layout a;

    @dza
    public final List<Integer> b;

    @dza
    public final List<Bidi> c;

    @dza
    public final boolean[] d;

    @k1b
    public char[] e;
    public final int f;

    @ddf(parameters = 1)
    public static final class a {
        public static final int d = 0;
        public final int a;
        public final int b;
        public final boolean c;

        public a(int i, int i2, boolean z) {
            this.a = i;
            this.b = i2;
            this.c = z;
        }

        public static /* synthetic */ a copy$default(a aVar, int i, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = aVar.a;
            }
            if ((i3 & 2) != 0) {
                i2 = aVar.b;
            }
            if ((i3 & 4) != 0) {
                z = aVar.c;
            }
            return aVar.copy(i, i2, z);
        }

        public final int component1() {
            return this.a;
        }

        public final int component2() {
            return this.b;
        }

        public final boolean component3() {
            return this.c;
        }

        @dza
        public final a copy(int i, int i2, boolean z) {
            return new a(i, i2, z);
        }

        public boolean equals(@k1b Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c;
        }

        public final int getEnd() {
            return this.b;
        }

        public final int getStart() {
            return this.a;
        }

        public int hashCode() {
            return (((Integer.hashCode(this.a) * 31) + Integer.hashCode(this.b)) * 31) + Boolean.hashCode(this.c);
        }

        public final boolean isRtl() {
            return this.c;
        }

        @dza
        public String toString() {
            return "BidiRun(start=" + this.a + ", end=" + this.b + ", isRtl=" + this.c + ')';
        }
    }

    public vi8(@dza Layout layout) {
        this.a = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            int iIndexOf$default = zlf.indexOf$default(this.a.getText(), '\n', length, false, 4, (Object) null);
            length = iIndexOf$default < 0 ? this.a.getText().length() : iIndexOf$default + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < this.a.getText().length());
        this.b = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList2.add(null);
        }
        this.c = arrayList2;
        this.d = new boolean[this.b.size()];
        this.f = this.b.size();
    }

    private final float getDownstreamHorizontal(int i, boolean z) {
        int iCoerceAtMost = y6d.coerceAtMost(i, this.a.getLineEnd(this.a.getLineForOffset(i)));
        return z ? this.a.getPrimaryHorizontal(iCoerceAtMost) : this.a.getSecondaryHorizontal(iCoerceAtMost);
    }

    public static /* synthetic */ int getParagraphForOffset$default(vi8 vi8Var, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        return vi8Var.getParagraphForOffset(i, z);
    }

    private final int lineEndToVisibleEnd(int i, int i2) {
        while (i > i2 && isLineEndSpace(this.a.getText().charAt(i - 1))) {
            i--;
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    @k1b
    public final Bidi analyzeBidi(int i) {
        Bidi bidi;
        if (this.d[i]) {
            return this.c.get(i);
        }
        int iIntValue = i == 0 ? 0 : this.b.get(i - 1).intValue();
        int iIntValue2 = this.b.get(i).intValue();
        int i2 = iIntValue2 - iIntValue;
        char[] cArr = this.e;
        if (cArr == null || cArr.length < i2) {
            cArr = new char[i2];
        }
        char[] cArr2 = cArr;
        TextUtils.getChars(this.a.getText(), iIntValue, iIntValue2, cArr2, 0);
        if (Bidi.requiresBidi(cArr2, 0, i2)) {
            bidi = new Bidi(cArr2, 0, null, 0, i2, isRtlParagraph(i) ? 1 : 0);
            if (bidi.getRunCount() == 1) {
                bidi = null;
            }
        } else {
            bidi = null;
        }
        this.c.set(i, bidi);
        this.d[i] = true;
        if (bidi != null) {
            char[] cArr3 = this.e;
            cArr2 = cArr2 == cArr3 ? null : cArr3;
        }
        this.e = cArr2;
        return bidi;
    }

    public final float getHorizontalPosition(int i, boolean z, boolean z2) {
        int iLineEndToVisibleEnd = i;
        if (!z2) {
            return getDownstreamHorizontal(i, z);
        }
        int lineForOffset = pi8.getLineForOffset(this.a, iLineEndToVisibleEnd, z2);
        int lineStart = this.a.getLineStart(lineForOffset);
        int lineEnd = this.a.getLineEnd(lineForOffset);
        if (iLineEndToVisibleEnd != lineStart && iLineEndToVisibleEnd != lineEnd) {
            return getDownstreamHorizontal(i, z);
        }
        if (iLineEndToVisibleEnd == 0 || iLineEndToVisibleEnd == this.a.getText().length()) {
            return getDownstreamHorizontal(i, z);
        }
        int paragraphForOffset = getParagraphForOffset(iLineEndToVisibleEnd, z2);
        boolean zIsRtlParagraph = isRtlParagraph(paragraphForOffset);
        int iLineEndToVisibleEnd2 = lineEndToVisibleEnd(lineEnd, lineStart);
        int paragraphStart = getParagraphStart(paragraphForOffset);
        int i2 = lineStart - paragraphStart;
        int i3 = iLineEndToVisibleEnd2 - paragraphStart;
        Bidi bidiAnalyzeBidi = analyzeBidi(paragraphForOffset);
        Bidi bidiCreateLineBidi = bidiAnalyzeBidi != null ? bidiAnalyzeBidi.createLineBidi(i2, i3) : null;
        boolean z3 = false;
        if (bidiCreateLineBidi == null || bidiCreateLineBidi.getRunCount() == 1) {
            boolean zIsRtlCharAt = this.a.isRtlCharAt(lineStart);
            if (z || zIsRtlParagraph == zIsRtlCharAt) {
                zIsRtlParagraph = !zIsRtlParagraph;
            }
            if (iLineEndToVisibleEnd == lineStart) {
                z3 = zIsRtlParagraph;
            } else if (!zIsRtlParagraph) {
                z3 = true;
            }
            Layout layout = this.a;
            return z3 ? layout.getLineLeft(lineForOffset) : layout.getLineRight(lineForOffset);
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        a[] aVarArr = new a[runCount];
        for (int i4 = 0; i4 < runCount; i4++) {
            aVarArr[i4] = new a(bidiCreateLineBidi.getRunStart(i4) + lineStart, bidiCreateLineBidi.getRunLimit(i4) + lineStart, bidiCreateLineBidi.getRunLevel(i4) % 2 == 1);
        }
        int runCount2 = bidiCreateLineBidi.getRunCount();
        byte[] bArr = new byte[runCount2];
        for (int i5 = 0; i5 < runCount2; i5++) {
            bArr[i5] = (byte) bidiCreateLineBidi.getRunLevel(i5);
        }
        Bidi.reorderVisually(bArr, 0, aVarArr, 0, runCount);
        int i6 = -1;
        if (iLineEndToVisibleEnd == lineStart) {
            for (int i7 = 0; i7 < runCount; i7++) {
                if (aVarArr[i7].getStart() == iLineEndToVisibleEnd) {
                    i6 = i7;
                    break;
                }
            }
            a aVar = aVarArr[i6];
            if (z || zIsRtlParagraph == aVar.isRtl()) {
                zIsRtlParagraph = !zIsRtlParagraph;
            }
            if (i6 == 0 && zIsRtlParagraph) {
                return this.a.getLineLeft(lineForOffset);
            }
            if (i6 != a80.getLastIndex(aVarArr) || zIsRtlParagraph) {
                return zIsRtlParagraph ? this.a.getPrimaryHorizontal(aVarArr[i6 - 1].getStart()) : this.a.getPrimaryHorizontal(aVarArr[i6 + 1].getStart());
            }
            return this.a.getLineRight(lineForOffset);
        }
        if (iLineEndToVisibleEnd > iLineEndToVisibleEnd2) {
            iLineEndToVisibleEnd = lineEndToVisibleEnd(iLineEndToVisibleEnd, lineStart);
        }
        for (int i8 = 0; i8 < runCount; i8++) {
            if (aVarArr[i8].getEnd() == iLineEndToVisibleEnd) {
                i6 = i8;
                break;
            }
        }
        a aVar2 = aVarArr[i6];
        if (!z && zIsRtlParagraph != aVar2.isRtl()) {
            zIsRtlParagraph = !zIsRtlParagraph;
        }
        if (i6 == 0 && zIsRtlParagraph) {
            return this.a.getLineLeft(lineForOffset);
        }
        if (i6 != a80.getLastIndex(aVarArr) || zIsRtlParagraph) {
            return zIsRtlParagraph ? this.a.getPrimaryHorizontal(aVarArr[i6 - 1].getEnd()) : this.a.getPrimaryHorizontal(aVarArr[i6 + 1].getEnd());
        }
        return this.a.getLineRight(lineForOffset);
    }

    @dza
    public final Layout getLayout() {
        return this.a;
    }

    @dza
    public final a[] getLineBidiRuns$ui_text_release(int i) {
        Bidi bidiCreateLineBidi;
        int lineStart = this.a.getLineStart(i);
        int lineEnd = this.a.getLineEnd(i);
        int paragraphForOffset$default = getParagraphForOffset$default(this, lineStart, false, 2, null);
        int paragraphStart = getParagraphStart(paragraphForOffset$default);
        int i2 = lineStart - paragraphStart;
        int i3 = lineEnd - paragraphStart;
        Bidi bidiAnalyzeBidi = analyzeBidi(paragraphForOffset$default);
        if (bidiAnalyzeBidi == null || (bidiCreateLineBidi = bidiAnalyzeBidi.createLineBidi(i2, i3)) == null) {
            return new a[]{new a(lineStart, lineEnd, this.a.isRtlCharAt(lineStart))};
        }
        int runCount = bidiCreateLineBidi.getRunCount();
        a[] aVarArr = new a[runCount];
        for (int i4 = 0; i4 < runCount; i4++) {
            int runStart = bidiCreateLineBidi.getRunStart(i4) + lineStart;
            int runLimit = bidiCreateLineBidi.getRunLimit(i4) + lineStart;
            boolean z = true;
            if (bidiCreateLineBidi.getRunLevel(i4) % 2 != 1) {
                z = false;
            }
            aVarArr[i4] = new a(runStart, runLimit, z);
        }
        return aVarArr;
    }

    public final int getLineVisibleEnd(int i) {
        return lineEndToVisibleEnd(this.a.getLineEnd(i), this.a.getLineStart(i));
    }

    public final int getParagraphCount() {
        return this.f;
    }

    public final int getParagraphEnd(@nu7(from = 0) int i) {
        return this.b.get(i).intValue();
    }

    public final int getParagraphForOffset(@nu7(from = 0) int i, boolean z) {
        int iBinarySearch$default = t82.binarySearch$default(this.b, Integer.valueOf(i), 0, 0, 6, (Object) null);
        int i2 = iBinarySearch$default < 0 ? -(iBinarySearch$default + 1) : iBinarySearch$default + 1;
        if (z && i2 > 0) {
            int i3 = i2 - 1;
            if (i == this.b.get(i3).intValue()) {
                return i3;
            }
        }
        return i2;
    }

    public final int getParagraphStart(@nu7(from = 0) int i) {
        if (i == 0) {
            return 0;
        }
        return this.b.get(i - 1).intValue();
    }

    public final boolean isLineEndSpace(char c) {
        return c == ' ' || c == '\n' || c == 5760 || (t08.compare((int) c, 8192) >= 0 && t08.compare((int) c, 8202) <= 0 && c != 8199) || c == 8287 || c == 12288;
    }

    public final boolean isRtlParagraph(@nu7(from = 0) int i) {
        return this.a.getParagraphDirection(this.a.getLineForOffset(getParagraphStart(i))) == -1;
    }
}
