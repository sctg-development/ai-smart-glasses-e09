package defpackage;

import android.graphics.Matrix;
import android.os.Build;
import android.view.inputmethod.CursorAnchorInfo;

/* JADX INFO: loaded from: classes.dex */
public final class ea3 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    private static final CursorAnchorInfo.Builder addCharacterBounds(CursorAnchorInfo.Builder builder, int i, int i2, d5g d5gVar, ocd ocdVar) {
        ?? r4;
        float[] fArr = new float[(i2 - i) * 4];
        d5gVar.getMultiParagraph().m1708fillBoundingBoxes8ffj60Q(f6g.TextRange(i, i2), fArr, 0);
        for (int i3 = i; i3 < i2; i3++) {
            int i4 = (i3 - i) * 4;
            ocd ocdVar2 = new ocd(fArr[i4], fArr[i4 + 1], fArr[i4 + 2], fArr[i4 + 3]);
            boolean zOverlaps = ocdVar.overlaps(ocdVar2);
            if (!vq8.containsInclusive(ocdVar, ocdVar2.getLeft(), ocdVar2.getTop()) || !vq8.containsInclusive(ocdVar, ocdVar2.getRight(), ocdVar2.getBottom())) {
                r4 = zOverlaps;
                r4 = (zOverlaps ? 1 : 0) | 2;
            }
            r4 = zOverlaps;
            if (d5gVar.getBidiRunDirection(i3) == hnd.Rtl) {
                r4 = (r4 == true ? 1 : 0) | 4;
            }
            builder.addCharacterBounds(i3, ocdVar2.getLeft(), ocdVar2.getTop(), ocdVar2.getRight(), ocdVar2.getBottom(), r4 == true ? 1 : 0);
        }
        return builder;
    }

    @dza
    /* JADX INFO: renamed from: build-vxqZcH0, reason: not valid java name */
    public static final CursorAnchorInfo m1636buildvxqZcH0(@dza CursorAnchorInfo.Builder builder, @dza CharSequence charSequence, long j, @k1b e6g e6gVar, @dza d5g d5gVar, @dza Matrix matrix, @dza ocd ocdVar, @dza ocd ocdVar2, boolean z, boolean z2, boolean z3, boolean z4) {
        builder.reset();
        builder.setMatrix(matrix);
        int iM1551getMinimpl = e6g.m1551getMinimpl(j);
        builder.setSelectionRange(iM1551getMinimpl, e6g.m1550getMaximpl(j));
        if (z) {
            setInsertionMarker(builder, iM1551getMinimpl, d5gVar, ocdVar);
        }
        if (z2) {
            int iM1551getMinimpl2 = e6gVar != null ? e6g.m1551getMinimpl(e6gVar.m1557unboximpl()) : -1;
            int iM1550getMaximpl = e6gVar != null ? e6g.m1550getMaximpl(e6gVar.m1557unboximpl()) : -1;
            if (iM1551getMinimpl2 >= 0 && iM1551getMinimpl2 < iM1550getMaximpl) {
                builder.setComposingText(iM1551getMinimpl2, charSequence.subSequence(iM1551getMinimpl2, iM1550getMaximpl));
                addCharacterBounds(builder, iM1551getMinimpl2, iM1550getMaximpl, d5gVar, ocdVar);
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 33 && z3) {
            z93.setEditorBoundsInfo(builder, ocdVar2);
        }
        if (i >= 34 && z4) {
            ca3.addVisibleLineBounds(builder, d5gVar, ocdVar);
        }
        return builder.build();
    }

    private static final CursorAnchorInfo.Builder setInsertionMarker(CursorAnchorInfo.Builder builder, int i, d5g d5gVar, ocd ocdVar) {
        if (i < 0) {
            return builder;
        }
        ocd cursorRect = d5gVar.getCursorRect(i);
        float fCoerceIn = y6d.coerceIn(cursorRect.getLeft(), 0.0f, xu7.m5248getWidthimpl(d5gVar.m1244getSizeYbymL2g()));
        boolean zContainsInclusive = vq8.containsInclusive(ocdVar, fCoerceIn, cursorRect.getTop());
        boolean zContainsInclusive2 = vq8.containsInclusive(ocdVar, fCoerceIn, cursorRect.getBottom());
        boolean z = d5gVar.getBidiRunDirection(i) == hnd.Rtl;
        int i2 = (zContainsInclusive || zContainsInclusive2) ? 1 : 0;
        if (!zContainsInclusive || !zContainsInclusive2) {
            i2 |= 2;
        }
        builder.setInsertionMarkerLocation(fCoerceIn, cursorRect.getTop(), cursorRect.getBottom(), cursorRect.getBottom(), z ? i2 | 4 : i2);
        return builder;
    }
}
