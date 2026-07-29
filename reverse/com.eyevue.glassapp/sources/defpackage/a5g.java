package defpackage;

import android.graphics.RectF;
import android.text.Layout;

/* JADX INFO: loaded from: classes.dex */
public final class a5g {
    private static final float getCharacterLeftBounds(int i, int i2, float[] fArr) {
        return fArr[(i - i2) * 2];
    }

    private static final float getCharacterRightBounds(int i, int i2, float[] fArr) {
        return fArr[((i - i2) * 2) + 1];
    }

    private static final int getEndOffsetForRectWithinRun(vi8.a aVar, RectF rectF, int i, int i2, int i3, float f, float f2, float[] fArr, ybe ybeVar, wm6<? super RectF, ? super RectF, Boolean> wm6Var) {
        int start;
        int iNextEndBoundary;
        if (!horizontalOverlap(rectF, f, f2)) {
            return -1;
        }
        if ((aVar.isRtl() || rectF.right < f2) && (!aVar.isRtl() || rectF.left > f)) {
            start = aVar.getStart();
            int end = aVar.getEnd();
            while (end - start > 1) {
                int i4 = (end + start) / 2;
                float characterLeftBounds = getCharacterLeftBounds(i4, i, fArr);
                if ((aVar.isRtl() || characterLeftBounds <= rectF.right) && (!aVar.isRtl() || characterLeftBounds >= rectF.left)) {
                    start = i4;
                } else {
                    end = i4;
                }
            }
            if (aVar.isRtl()) {
                start = end;
            }
        } else {
            start = aVar.getEnd() - 1;
        }
        int iPreviousStartBoundary = ybeVar.previousStartBoundary(start + 1);
        if (iPreviousStartBoundary == -1 || (iNextEndBoundary = ybeVar.nextEndBoundary(iPreviousStartBoundary)) <= aVar.getStart()) {
            return -1;
        }
        int iCoerceAtLeast = y6d.coerceAtLeast(iPreviousStartBoundary, aVar.getStart());
        int iCoerceAtMost = y6d.coerceAtMost(iNextEndBoundary, aVar.getEnd());
        RectF rectF2 = new RectF(0.0f, i2, 0.0f, i3);
        while (true) {
            rectF2.left = aVar.isRtl() ? getCharacterLeftBounds(iCoerceAtMost - 1, i, fArr) : getCharacterLeftBounds(iCoerceAtLeast, i, fArr);
            rectF2.right = aVar.isRtl() ? getCharacterRightBounds(iCoerceAtLeast, i, fArr) : getCharacterRightBounds(iCoerceAtMost - 1, i, fArr);
            if (wm6Var.invoke(rectF2, rectF).booleanValue()) {
                return iCoerceAtMost;
            }
            iCoerceAtMost = ybeVar.previousEndBoundary(iCoerceAtMost);
            if (iCoerceAtMost == -1 || iCoerceAtMost <= aVar.getStart()) {
                return -1;
            }
            iCoerceAtLeast = y6d.coerceAtLeast(ybeVar.previousStartBoundary(iCoerceAtMost), aVar.getStart());
        }
    }

    @k1b
    public static final int[] getRangeForRect(@dza y4g y4gVar, @dza Layout layout, @dza vi8 vi8Var, @dza RectF rectF, int i, @dza wm6<? super RectF, ? super RectF, Boolean> wm6Var) {
        int i2;
        int i3;
        ybe owhVar = i == 1 ? new owh(y4gVar.getText(), y4gVar.getWordIterator()) : zbe.createGraphemeClusterSegmentFinder(y4gVar.getText(), y4gVar.getTextPaint());
        int lineForVertical = layout.getLineForVertical((int) rectF.top);
        if (rectF.top > y4gVar.getLineBottom(lineForVertical) && (lineForVertical = lineForVertical + 1) >= y4gVar.getLineCount()) {
            return null;
        }
        int i4 = lineForVertical;
        int lineForVertical2 = layout.getLineForVertical((int) rectF.bottom);
        if (lineForVertical2 == 0 && rectF.bottom < y4gVar.getLineTop(0)) {
            return null;
        }
        int startOrEndOffsetForRectWithinLine = getStartOrEndOffsetForRectWithinLine(y4gVar, layout, vi8Var, i4, rectF, owhVar, wm6Var, true);
        while (true) {
            i2 = i4;
            i3 = startOrEndOffsetForRectWithinLine;
            if (i3 != -1 || i2 >= lineForVertical2) {
                break;
            }
            i4 = i2 + 1;
            startOrEndOffsetForRectWithinLine = getStartOrEndOffsetForRectWithinLine(y4gVar, layout, vi8Var, i4, rectF, owhVar, wm6Var, true);
        }
        if (i3 == -1) {
            return null;
        }
        int startOrEndOffsetForRectWithinLine2 = getStartOrEndOffsetForRectWithinLine(y4gVar, layout, vi8Var, lineForVertical2, rectF, owhVar, wm6Var, false);
        while (startOrEndOffsetForRectWithinLine2 == -1 && i2 < lineForVertical2) {
            lineForVertical2--;
            startOrEndOffsetForRectWithinLine2 = getStartOrEndOffsetForRectWithinLine(y4gVar, layout, vi8Var, lineForVertical2, rectF, owhVar, wm6Var, false);
        }
        if (startOrEndOffsetForRectWithinLine2 == -1) {
            return null;
        }
        return new int[]{owhVar.previousStartBoundary(i3 + 1), owhVar.nextEndBoundary(startOrEndOffsetForRectWithinLine2 - 1)};
    }

    private static final int getStartOffsetForRectWithinRun(vi8.a aVar, RectF rectF, int i, int i2, int i3, float f, float f2, float[] fArr, ybe ybeVar, wm6<? super RectF, ? super RectF, Boolean> wm6Var) {
        int start;
        int iPreviousStartBoundary;
        if (!horizontalOverlap(rectF, f, f2)) {
            return -1;
        }
        if ((aVar.isRtl() || rectF.left > f) && (!aVar.isRtl() || rectF.right < f2)) {
            start = aVar.getStart();
            int end = aVar.getEnd();
            while (end - start > 1) {
                int i4 = (end + start) / 2;
                float characterLeftBounds = getCharacterLeftBounds(i4, i, fArr);
                if ((aVar.isRtl() || characterLeftBounds <= rectF.left) && (!aVar.isRtl() || characterLeftBounds >= rectF.right)) {
                    start = i4;
                } else {
                    end = i4;
                }
            }
            if (aVar.isRtl()) {
                start = end;
            }
        } else {
            start = aVar.getStart();
        }
        int iNextEndBoundary = ybeVar.nextEndBoundary(start);
        if (iNextEndBoundary == -1 || (iPreviousStartBoundary = ybeVar.previousStartBoundary(iNextEndBoundary)) >= aVar.getEnd()) {
            return -1;
        }
        int iCoerceAtLeast = y6d.coerceAtLeast(iPreviousStartBoundary, aVar.getStart());
        int iCoerceAtMost = y6d.coerceAtMost(iNextEndBoundary, aVar.getEnd());
        RectF rectF2 = new RectF(0.0f, i2, 0.0f, i3);
        while (true) {
            rectF2.left = aVar.isRtl() ? getCharacterLeftBounds(iCoerceAtMost - 1, i, fArr) : getCharacterLeftBounds(iCoerceAtLeast, i, fArr);
            rectF2.right = aVar.isRtl() ? getCharacterRightBounds(iCoerceAtLeast, i, fArr) : getCharacterRightBounds(iCoerceAtMost - 1, i, fArr);
            if (wm6Var.invoke(rectF2, rectF).booleanValue()) {
                return iCoerceAtLeast;
            }
            iCoerceAtLeast = ybeVar.nextStartBoundary(iCoerceAtLeast);
            if (iCoerceAtLeast == -1 || iCoerceAtLeast >= aVar.getEnd()) {
                return -1;
            }
            iCoerceAtMost = y6d.coerceAtMost(ybeVar.nextEndBoundary(iCoerceAtLeast), aVar.getEnd());
        }
    }

    private static final int getStartOrEndOffsetForRectWithinLine(y4g y4gVar, Layout layout, vi8 vi8Var, int i, RectF rectF, ybe ybeVar, wm6<? super RectF, ? super RectF, Boolean> wm6Var, boolean z) {
        int lineTop = layout.getLineTop(i);
        int lineBottom = layout.getLineBottom(i);
        int lineStart = layout.getLineStart(i);
        int lineEnd = layout.getLineEnd(i);
        if (lineStart == lineEnd) {
            return -1;
        }
        float[] fArr = new float[(lineEnd - lineStart) * 2];
        y4gVar.fillLineHorizontalBounds$ui_text_release(i, fArr);
        vi8.a[] lineBidiRuns$ui_text_release = vi8Var.getLineBidiRuns$ui_text_release(i);
        ju7 indices = z ? a80.getIndices(lineBidiRuns$ui_text_release) : y6d.downTo(a80.getLastIndex(lineBidiRuns$ui_text_release), 0);
        int first = indices.getFirst();
        int last = indices.getLast();
        int step = indices.getStep();
        if ((step <= 0 || first > last) && (step >= 0 || last > first)) {
            return -1;
        }
        int i2 = first;
        while (true) {
            vi8.a aVar = lineBidiRuns$ui_text_release[i2];
            float characterLeftBounds = aVar.isRtl() ? getCharacterLeftBounds(aVar.getEnd() - 1, lineStart, fArr) : getCharacterLeftBounds(aVar.getStart(), lineStart, fArr);
            float characterRightBounds = aVar.isRtl() ? getCharacterRightBounds(aVar.getStart(), lineStart, fArr) : getCharacterRightBounds(aVar.getEnd() - 1, lineStart, fArr);
            int startOffsetForRectWithinRun = z ? getStartOffsetForRectWithinRun(aVar, rectF, lineStart, lineTop, lineBottom, characterLeftBounds, characterRightBounds, fArr, ybeVar, wm6Var) : getEndOffsetForRectWithinRun(aVar, rectF, lineStart, lineTop, lineBottom, characterLeftBounds, characterRightBounds, fArr, ybeVar, wm6Var);
            if (startOffsetForRectWithinRun >= 0) {
                return startOffsetForRectWithinRun;
            }
            if (i2 == last) {
                return -1;
            }
            i2 += step;
            last = last;
            lineBidiRuns$ui_text_release = lineBidiRuns$ui_text_release;
        }
    }

    private static final boolean horizontalOverlap(RectF rectF, float f, float f2) {
        return f2 >= rectF.left && f <= rectF.right;
    }
}
