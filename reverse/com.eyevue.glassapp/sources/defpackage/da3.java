package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: loaded from: classes.dex */
public final class da3 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [int] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r17v0, types: [android.view.inputmethod.CursorAnchorInfo$Builder] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    private static final CursorAnchorInfo.Builder addCharacterBounds(CursorAnchorInfo.Builder builder, int i, int i2, pib pibVar, d5g d5gVar, ocd ocdVar) {
        ?? r7;
        int i3 = i;
        int iOriginalToTransformed = pibVar.originalToTransformed(i3);
        int iOriginalToTransformed2 = pibVar.originalToTransformed(i2);
        float[] fArr = new float[(iOriginalToTransformed2 - iOriginalToTransformed) * 4];
        d5gVar.getMultiParagraph().m1708fillBoundingBoxes8ffj60Q(f6g.TextRange(iOriginalToTransformed, iOriginalToTransformed2), fArr, 0);
        while (i3 < i2) {
            int iOriginalToTransformed3 = pibVar.originalToTransformed(i3);
            int i4 = (iOriginalToTransformed3 - iOriginalToTransformed) * 4;
            ocd ocdVar2 = new ocd(fArr[i4], fArr[i4 + 1], fArr[i4 + 2], fArr[i4 + 3]);
            boolean zOverlaps = ocdVar.overlaps(ocdVar2);
            if (!containsInclusive(ocdVar, ocdVar2.getLeft(), ocdVar2.getTop()) || !containsInclusive(ocdVar, ocdVar2.getRight(), ocdVar2.getBottom())) {
                r7 = zOverlaps;
                r7 = (zOverlaps ? 1 : 0) | 2;
            }
            r7 = zOverlaps;
            builder.addCharacterBounds(i3, ocdVar2.getLeft(), ocdVar2.getTop(), ocdVar2.getRight(), ocdVar2.getBottom(), d5gVar.getBidiRunDirection(iOriginalToTransformed3) == hnd.Rtl ? r7 | 4 : r7);
            i3++;
        }
        return builder;
    }

    @qz3(message = "Only exists to support the legacy TextInputService APIs. It is not used by any Compose code. A copy of this function in foundation is used by the legacy BasicTextField.")
    @dza
    public static final CursorAnchorInfo build(@dza CursorAnchorInfo.Builder builder, @dza v3g v3gVar, @dza pib pibVar, @dza d5g d5gVar, @dza Matrix matrix, @dza ocd ocdVar, @dza ocd ocdVar2, boolean z, boolean z2, boolean z3, boolean z4) {
        builder.reset();
        builder.setMatrix(matrix);
        int iM1551getMinimpl = e6g.m1551getMinimpl(v3gVar.m4833getSelectiond9O1mEE());
        builder.setSelectionRange(iM1551getMinimpl, e6g.m1550getMaximpl(v3gVar.m4833getSelectiond9O1mEE()));
        if (z) {
            setInsertionMarker(builder, iM1551getMinimpl, pibVar, d5gVar, ocdVar);
        }
        if (z2) {
            e6g e6gVarM4832getCompositionMzsxiRA = v3gVar.m4832getCompositionMzsxiRA();
            int iM1551getMinimpl2 = e6gVarM4832getCompositionMzsxiRA != null ? e6g.m1551getMinimpl(e6gVarM4832getCompositionMzsxiRA.m1557unboximpl()) : -1;
            e6g e6gVarM4832getCompositionMzsxiRA2 = v3gVar.m4832getCompositionMzsxiRA();
            int iM1550getMaximpl = e6gVarM4832getCompositionMzsxiRA2 != null ? e6g.m1550getMaximpl(e6gVarM4832getCompositionMzsxiRA2.m1557unboximpl()) : -1;
            if (iM1551getMinimpl2 >= 0 && iM1551getMinimpl2 < iM1550getMaximpl) {
                builder.setComposingText(iM1551getMinimpl2, v3gVar.getText().subSequence(iM1551getMinimpl2, iM1550getMaximpl));
                addCharacterBounds(builder, iM1551getMinimpl2, iM1550getMaximpl, pibVar, d5gVar, ocdVar);
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 33 && z3) {
            y93.setEditorBoundsInfo(builder, ocdVar2);
        }
        if (i >= 34 && z4) {
            ba3.addVisibleLineBounds(builder, d5gVar, ocdVar);
        }
        return builder.build();
    }

    private static final boolean containsInclusive(ocd ocdVar, float f, float f2) {
        float left = ocdVar.getLeft();
        if (f <= ocdVar.getRight() && left <= f) {
            float top = ocdVar.getTop();
            if (f2 <= ocdVar.getBottom() && top <= f2) {
                return true;
            }
        }
        return false;
    }

    private static final CursorAnchorInfo.Builder setInsertionMarker(CursorAnchorInfo.Builder builder, int i, pib pibVar, d5g d5gVar, ocd ocdVar) {
        if (i < 0) {
            return builder;
        }
        int iOriginalToTransformed = pibVar.originalToTransformed(i);
        ocd cursorRect = d5gVar.getCursorRect(iOriginalToTransformed);
        float fCoerceIn = y6d.coerceIn(cursorRect.getLeft(), 0.0f, xu7.m5248getWidthimpl(d5gVar.m1244getSizeYbymL2g()));
        boolean zContainsInclusive = containsInclusive(ocdVar, fCoerceIn, cursorRect.getTop());
        boolean zContainsInclusive2 = containsInclusive(ocdVar, fCoerceIn, cursorRect.getBottom());
        boolean z = d5gVar.getBidiRunDirection(iOriginalToTransformed) == hnd.Rtl;
        int i2 = (zContainsInclusive || zContainsInclusive2) ? 1 : 0;
        if (!zContainsInclusive || !zContainsInclusive2) {
            i2 |= 2;
        }
        builder.setInsertionMarkerLocation(fCoerceIn, cursorRect.getTop(), cursorRect.getBottom(), cursorRect.getBottom(), z ? i2 | 4 : i2);
        return builder;
    }
}
