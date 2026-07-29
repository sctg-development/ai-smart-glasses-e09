package defpackage;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class y37 {
    public static final int a = 10;
    public static final int b = 160;

    public static final class a implements go4 {
        public final /* synthetic */ go4[] a;

        public a(go4[] go4VarArr) {
            this.a = go4VarArr;
        }

        @Override // defpackage.go4
        public void applyTo(@dza mo4 mo4Var) {
            for (go4 go4Var : this.a) {
                go4Var.applyTo(mo4Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: adjustHandwritingDeleteGestureRange-72CqOWE, reason: not valid java name */
    public static final long m5366adjustHandwritingDeleteGestureRange72CqOWE(long j, CharSequence charSequence) {
        int iM1553getStartimpl = e6g.m1553getStartimpl(j);
        int iM1548getEndimpl = e6g.m1548getEndimpl(j);
        int iCodePointBefore = iM1553getStartimpl > 0 ? Character.codePointBefore(charSequence, iM1553getStartimpl) : 10;
        int iCodePointAt = iM1548getEndimpl < charSequence.length() ? Character.codePointAt(charSequence, iM1548getEndimpl) : 10;
        if (isWhitespaceExceptNewline(iCodePointBefore) && (isWhitespace(iCodePointAt) || isPunctuation(iCodePointAt))) {
            do {
                iM1553getStartimpl -= Character.charCount(iCodePointBefore);
                if (iM1553getStartimpl == 0) {
                    break;
                }
                iCodePointBefore = Character.codePointBefore(charSequence, iM1553getStartimpl);
            } while (isWhitespaceExceptNewline(iCodePointBefore));
            return f6g.TextRange(iM1553getStartimpl, iM1548getEndimpl);
        }
        if (!isWhitespaceExceptNewline(iCodePointAt)) {
            return j;
        }
        if (!isWhitespace(iCodePointBefore) && !isPunctuation(iCodePointBefore)) {
            return j;
        }
        do {
            iM1548getEndimpl += Character.charCount(iCodePointAt);
            if (iM1548getEndimpl == charSequence.length()) {
                break;
            }
            iCodePointAt = Character.codePointAt(charSequence, iM1548getEndimpl);
        } while (isWhitespaceExceptNewline(iCodePointAt));
        return f6g.TextRange(iM1553getStartimpl, iM1548getEndimpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final go4 compoundEditCommand(go4... go4VarArr) {
        return new a(go4VarArr);
    }

    /* JADX INFO: renamed from: enclosure-pWDy79M, reason: not valid java name */
    private static final long m5367enclosurepWDy79M(long j, long j2) {
        return f6g.TextRange(Math.min(e6g.m1553getStartimpl(j), e6g.m1553getStartimpl(j)), Math.max(e6g.m1548getEndimpl(j2), e6g.m1548getEndimpl(j2)));
    }

    /* JADX INFO: renamed from: getLineForHandwritingGesture-d-4ec7I, reason: not valid java name */
    private static final int m5368getLineForHandwritingGestured4ec7I(ema emaVar, long j, bgh bghVar) {
        float handwritingGestureLineMargin = bghVar != null ? bghVar.getHandwritingGestureLineMargin() : 0.0f;
        int lineForVerticalPosition = emaVar.getLineForVerticalPosition(kib.m2900getYimpl(j));
        if (kib.m2900getYimpl(j) < emaVar.getLineTop(lineForVerticalPosition) - handwritingGestureLineMargin || kib.m2900getYimpl(j) > emaVar.getLineBottom(lineForVerticalPosition) + handwritingGestureLineMargin || kib.m2899getXimpl(j) < (-handwritingGestureLineMargin) || kib.m2899getXimpl(j) > emaVar.getWidth() + handwritingGestureLineMargin) {
            return -1;
        }
        return lineForVerticalPosition;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getOffsetForHandwritingGesture-d-4ec7I, reason: not valid java name */
    public static final int m5370getOffsetForHandwritingGestured4ec7I(h5g h5gVar, long j, bgh bghVar) {
        ema multiParagraph;
        d5g layoutResult = h5gVar.getLayoutResult();
        if (layoutResult == null || (multiParagraph = layoutResult.getMultiParagraph()) == null) {
            return -1;
        }
        return m5371getOffsetForHandwritingGestureubNVwUQ(multiParagraph, j, h5gVar.getTextLayoutNodeCoordinates(), bghVar);
    }

    /* JADX INFO: renamed from: getOffsetForHandwritingGesture-ubNVwUQ, reason: not valid java name */
    private static final int m5371getOffsetForHandwritingGestureubNVwUQ(ema emaVar, long j, ri8 ri8Var, bgh bghVar) {
        long jMo1632screenToLocalMKHz9U;
        int iM5368getLineForHandwritingGestured4ec7I;
        if (ri8Var == null || (iM5368getLineForHandwritingGestured4ec7I = m5368getLineForHandwritingGestured4ec7I(emaVar, (jMo1632screenToLocalMKHz9U = ri8Var.mo1632screenToLocalMKHz9U(j)), bghVar)) == -1) {
            return -1;
        }
        return emaVar.m1709getOffsetForPositionk4lQ0M(kib.m2893copydBAh8RU$default(jMo1632screenToLocalMKHz9U, 0.0f, (emaVar.getLineTop(iM5368getLineForHandwritingGestured4ec7I) + emaVar.getLineBottom(iM5368getLineForHandwritingGestured4ec7I)) / 2.0f, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRangeForRemoveSpaceGesture-5iVPX68, reason: not valid java name */
    public static final long m5372getRangeForRemoveSpaceGesture5iVPX68(d5g d5gVar, long j, long j2, ri8 ri8Var, bgh bghVar) {
        if (d5gVar == null || ri8Var == null) {
            return e6g.b.m1558getZerod9O1mEE();
        }
        long jMo1632screenToLocalMKHz9U = ri8Var.mo1632screenToLocalMKHz9U(j);
        long jMo1632screenToLocalMKHz9U2 = ri8Var.mo1632screenToLocalMKHz9U(j2);
        int iM5368getLineForHandwritingGestured4ec7I = m5368getLineForHandwritingGestured4ec7I(d5gVar.getMultiParagraph(), jMo1632screenToLocalMKHz9U, bghVar);
        int iM5368getLineForHandwritingGestured4ec7I2 = m5368getLineForHandwritingGestured4ec7I(d5gVar.getMultiParagraph(), jMo1632screenToLocalMKHz9U2, bghVar);
        if (iM5368getLineForHandwritingGestured4ec7I != -1) {
            if (iM5368getLineForHandwritingGestured4ec7I2 != -1) {
                iM5368getLineForHandwritingGestured4ec7I = Math.min(iM5368getLineForHandwritingGestured4ec7I, iM5368getLineForHandwritingGestured4ec7I2);
            }
            iM5368getLineForHandwritingGestured4ec7I2 = iM5368getLineForHandwritingGestured4ec7I;
        } else if (iM5368getLineForHandwritingGestured4ec7I2 == -1) {
            return e6g.b.m1558getZerod9O1mEE();
        }
        float lineTop = (d5gVar.getLineTop(iM5368getLineForHandwritingGestured4ec7I2) + d5gVar.getLineBottom(iM5368getLineForHandwritingGestured4ec7I2)) / 2;
        return d5gVar.getMultiParagraph().m1710getRangeForRect86BmAI(new ocd(Math.min(kib.m2899getXimpl(jMo1632screenToLocalMKHz9U), kib.m2899getXimpl(jMo1632screenToLocalMKHz9U2)), lineTop - 0.1f, Math.max(kib.m2899getXimpl(jMo1632screenToLocalMKHz9U), kib.m2899getXimpl(jMo1632screenToLocalMKHz9U2)), lineTop + 0.1f), d4g.b.m1239getCharacterDRrd7Zo(), i4g.a.getAnyOverlap());
    }

    /* JADX INFO: renamed from: getRangeForScreenRect-O048IG0, reason: not valid java name */
    private static final long m5373getRangeForScreenRectO048IG0(ema emaVar, ocd ocdVar, ri8 ri8Var, int i, i4g i4gVar) {
        return (emaVar == null || ri8Var == null) ? e6g.b.m1558getZerod9O1mEE() : emaVar.m1710getRangeForRect86BmAI(ocdVar.m3564translatek4lQ0M(ri8Var.mo1632screenToLocalMKHz9U(kib.b.m2915getZeroF1C5BW0())), i, i4gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRangeForScreenRect-OH9lIzo, reason: not valid java name */
    public static final long m5375getRangeForScreenRectOH9lIzo(h5g h5gVar, ocd ocdVar, int i, i4g i4gVar) {
        d5g layoutResult = h5gVar.getLayoutResult();
        return m5373getRangeForScreenRectO048IG0(layoutResult != null ? layoutResult.getMultiParagraph() : null, ocdVar, h5gVar.getTextLayoutNodeCoordinates(), i, i4gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRangeForScreenRects-O048IG0, reason: not valid java name */
    public static final long m5377getRangeForScreenRectsO048IG0(h5g h5gVar, ocd ocdVar, ocd ocdVar2, int i, i4g i4gVar) {
        long jM5375getRangeForScreenRectOH9lIzo = m5375getRangeForScreenRectOH9lIzo(h5gVar, ocdVar, i, i4gVar);
        if (e6g.m1547getCollapsedimpl(jM5375getRangeForScreenRectOH9lIzo)) {
            return e6g.b.m1558getZerod9O1mEE();
        }
        long jM5375getRangeForScreenRectOH9lIzo2 = m5375getRangeForScreenRectOH9lIzo(h5gVar, ocdVar2, i, i4gVar);
        return e6g.m1547getCollapsedimpl(jM5375getRangeForScreenRectOH9lIzo2) ? e6g.b.m1558getZerod9O1mEE() : m5367enclosurepWDy79M(jM5375getRangeForScreenRectOH9lIzo, jM5375getRangeForScreenRectOH9lIzo2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isBiDiBoundary(d5g d5gVar, int i) {
        int lineForOffset = d5gVar.getLineForOffset(i);
        if (i == d5gVar.getLineStart(lineForOffset) || i == d5g.getLineEnd$default(d5gVar, lineForOffset, false, 2, null)) {
            return d5gVar.getParagraphDirection(i) != d5gVar.getBidiRunDirection(i);
        }
        return d5gVar.getBidiRunDirection(i) != d5gVar.getBidiRunDirection(i - 1);
    }

    private static final boolean isNewline(int i) {
        int type = Character.getType(i);
        return type == 14 || type == 13 || i == 10;
    }

    private static final boolean isPunctuation(int i) {
        int type = Character.getType(i);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    private static final boolean isWhitespace(int i) {
        return Character.isWhitespace(i) || i == 160;
    }

    private static final boolean isWhitespaceExceptNewline(int i) {
        return isWhitespace(i) && !isNewline(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long rangeOfWhitespaces(CharSequence charSequence, int i) {
        int iCharCount = i;
        while (iCharCount > 0) {
            int iCodePointBefore = v42.codePointBefore(charSequence, iCharCount);
            if (!isWhitespace(iCodePointBefore)) {
                break;
            }
            iCharCount -= Character.charCount(iCodePointBefore);
        }
        while (i < charSequence.length()) {
            int iCodePointAt = v42.codePointAt(charSequence, i);
            if (!isWhitespace(iCodePointAt)) {
                break;
            }
            i += v42.charCount(iCodePointAt);
        }
        return f6g.TextRange(iCharCount, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long toOffset(PointF pointF) {
        return oib.Offset(pointF.x, pointF.y);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getOffsetForHandwritingGesture-d-4ec7I, reason: not valid java name */
    public static final int m5369getOffsetForHandwritingGestured4ec7I(dr8 dr8Var, long j, bgh bghVar) {
        d5g value;
        ema multiParagraph;
        e5g layoutResult = dr8Var.getLayoutResult();
        if (layoutResult == null || (value = layoutResult.getValue()) == null || (multiParagraph = value.getMultiParagraph()) == null) {
            return -1;
        }
        return m5371getOffsetForHandwritingGestureubNVwUQ(multiParagraph, j, dr8Var.getLayoutCoordinates(), bghVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRangeForScreenRect-OH9lIzo, reason: not valid java name */
    public static final long m5374getRangeForScreenRectOH9lIzo(dr8 dr8Var, ocd ocdVar, int i, i4g i4gVar) {
        d5g value;
        e5g layoutResult = dr8Var.getLayoutResult();
        return m5373getRangeForScreenRectO048IG0((layoutResult == null || (value = layoutResult.getValue()) == null) ? null : value.getMultiParagraph(), ocdVar, dr8Var.getLayoutCoordinates(), i, i4gVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getRangeForScreenRects-O048IG0, reason: not valid java name */
    public static final long m5376getRangeForScreenRectsO048IG0(dr8 dr8Var, ocd ocdVar, ocd ocdVar2, int i, i4g i4gVar) {
        long jM5374getRangeForScreenRectOH9lIzo = m5374getRangeForScreenRectOH9lIzo(dr8Var, ocdVar, i, i4gVar);
        if (e6g.m1547getCollapsedimpl(jM5374getRangeForScreenRectOH9lIzo)) {
            return e6g.b.m1558getZerod9O1mEE();
        }
        long jM5374getRangeForScreenRectOH9lIzo2 = m5374getRangeForScreenRectOH9lIzo(dr8Var, ocdVar2, i, i4gVar);
        return e6g.m1547getCollapsedimpl(jM5374getRangeForScreenRectOH9lIzo2) ? e6g.b.m1558getZerod9O1mEE() : m5367enclosurepWDy79M(jM5374getRangeForScreenRectOH9lIzo, jM5374getRangeForScreenRectOH9lIzo2);
    }
}
