package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nTextPreparedSelection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelection\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,545:1\n181#1,7:554\n181#1,7:561\n177#1,11:568\n177#1,11:579\n177#1,11:590\n177#1,11:601\n177#1,11:612\n177#1,11:623\n177#1,11:634\n177#1,11:645\n177#1,11:656\n177#1,11:667\n177#1,11:678\n177#1,11:689\n177#1,11:700\n177#1,11:711\n177#1,11:722\n177#1,11:733\n181#1,7:744\n181#1,7:751\n177#1,11:758\n177#1,11:769\n177#1,11:780\n177#1,11:791\n181#1,7:802\n602#2,8:546\n*S KotlinDebug\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelection\n*L\n135#1:554,7\n142#1:561,7\n197#1:568,11\n201#1:579,11\n205#1:590,11\n213#1:601,11\n224#1:612,11\n239#1:623,11\n262#1:634,11\n270#1:645,11\n278#1:656,11\n282#1:667,11\n286#1:678,11\n294#1:689,11\n305#1:700,11\n311#1:711,11\n315#1:722,11\n323#1:733,11\n333#1:744,7\n340#1:751,7\n347#1:758,11\n354#1:769,11\n358#1:780,11\n366#1:791,11\n375#1:802,7\n98#1:546,8\n*E\n"})
public final class e3g {

    @dza
    public static final a i = new a(null);
    public static final int j = 8;
    public static final int k = -1;

    @dza
    public final sng a;

    @k1b
    public final d5g b;
    public final boolean c;
    public final float d;

    @dza
    public final g3g e;

    @dza
    public final f2g f;
    public long g;

    @dza
    public final String h;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public e3g(@dza sng sngVar, @k1b d5g d5gVar, boolean z, float f, @dza g3g g3gVar) {
        this.a = sngVar;
        this.b = d5gVar;
        this.c = z;
        this.d = f;
        this.e = g3gVar;
        j6f.a aVar = j6f.e;
        j6f currentThreadSnapshot = aVar.getCurrentThreadSnapshot();
        gm6<Object, u1h> readObserver = currentThreadSnapshot != null ? currentThreadSnapshot.getReadObserver() : null;
        j6f j6fVarMakeCurrentNonObservable = aVar.makeCurrentNonObservable(currentThreadSnapshot);
        try {
            f2g visualText = sngVar.getVisualText();
            aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
            this.f = visualText;
            this.g = visualText.m1756getSelectiond9O1mEE();
            this.h = visualText.toString();
        } catch (Throwable th) {
            aVar.restoreNonObservable(currentThreadSnapshot, j6fVarMakeCurrentNonObservable, readObserver);
            throw th;
        }
    }

    public static /* synthetic */ e3g a(e3g e3gVar, boolean z, gm6 gm6Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = true;
        }
        if (z) {
            e3gVar.e.resetCachedX();
        }
        if (e3gVar.h.length() > 0) {
            gm6Var.invoke(e3gVar);
        }
        return e3gVar;
    }

    private final e3g applyIfNotEmpty(boolean z, gm6<? super e3g, u1h> gm6Var) {
        if (z) {
            this.e.resetCachedX();
        }
        if (this.h.length() > 0) {
            gm6Var.invoke(this);
        }
        return this;
    }

    public static /* synthetic */ int b(e3g e3gVar, d5g d5gVar, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = e6g.m1550getMaximpl(e3gVar.g);
        }
        return e3gVar.getLineEndByOffsetForLayout(d5gVar, i2);
    }

    public static /* synthetic */ int c(e3g e3gVar, d5g d5gVar, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = e6g.m1551getMinimpl(e3gVar.g);
        }
        return e3gVar.getLineStartByOffsetForLayout(d5gVar, i2);
    }

    private final int charOffset(int i2) {
        return y6d.coerceAtMost(i2, this.h.length() - 1);
    }

    public static /* synthetic */ int d(e3g e3gVar, d5g d5gVar, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = e6g.m1548getEndimpl(e3gVar.g);
        }
        return e3gVar.getNextWordOffsetForLayout(d5gVar, i2);
    }

    public static /* synthetic */ int e(e3g e3gVar, d5g d5gVar, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = e6g.m1548getEndimpl(e3gVar.g);
        }
        return e3gVar.getPrevWordOffsetForLayout(d5gVar, i2);
    }

    private final int getLineEndByOffsetForLayout(d5g d5gVar, int i2) {
        return d5gVar.getLineEnd(d5gVar.getLineForOffset(i2), true);
    }

    private final int getLineStartByOffsetForLayout(d5g d5gVar, int i2) {
        return d5gVar.getLineStart(d5gVar.getLineForOffset(i2));
    }

    private final int getNextWordOffsetForLayout(d5g d5gVar, int i2) {
        while (i2 < this.f.length()) {
            long jM1245getWordBoundaryjx7JFs = d5gVar.m1245getWordBoundaryjx7JFs(charOffset(i2));
            if (e6g.m1548getEndimpl(jM1245getWordBoundaryjx7JFs) > i2) {
                return e6g.m1548getEndimpl(jM1245getWordBoundaryjx7JFs);
            }
            i2++;
        }
        return this.f.length();
    }

    private final int getPrevWordOffsetForLayout(d5g d5gVar, int i2) {
        while (i2 > 0) {
            long jM1245getWordBoundaryjx7JFs = d5gVar.m1245getWordBoundaryjx7JFs(charOffset(i2));
            if (e6g.m1553getStartimpl(jM1245getWordBoundaryjx7JFs) < i2) {
                return e6g.m1553getStartimpl(jM1245getWordBoundaryjx7JFs);
            }
            i2--;
        }
        return 0;
    }

    private final boolean isLtr() {
        hnd paragraphDirection;
        d5g d5gVar = this.b;
        return d5gVar == null || (paragraphDirection = d5gVar.getParagraphDirection(e6g.m1548getEndimpl(this.g))) == null || paragraphDirection == hnd.Ltr;
    }

    private final int jumpByLinesOffset(d5g d5gVar, int i2) {
        int iM1548getEndimpl = e6g.m1548getEndimpl(this.g);
        if (Float.isNaN(this.e.getCachedX())) {
            this.e.setCachedX(d5gVar.getCursorRect(iM1548getEndimpl).getLeft());
        }
        int lineForOffset = d5gVar.getLineForOffset(iM1548getEndimpl) + i2;
        if (lineForOffset < 0) {
            return 0;
        }
        if (lineForOffset >= d5gVar.getLineCount()) {
            return this.h.length();
        }
        float lineBottom = d5gVar.getLineBottom(lineForOffset) - 1;
        float cachedX = this.e.getCachedX();
        return ((!isLtr() || cachedX < d5gVar.getLineRight(lineForOffset)) && (isLtr() || cachedX > d5gVar.getLineLeft(lineForOffset))) ? d5gVar.m1243getOffsetForPositionk4lQ0M(oib.Offset(cachedX, lineBottom)) : d5gVar.getLineEnd(lineForOffset, true);
    }

    private final int jumpByPagesOffset(int i2) {
        int iM1548getEndimpl = e6g.m1548getEndimpl(this.f.m1756getSelectiond9O1mEE());
        if (this.b == null || Float.isNaN(this.d)) {
            return iM1548getEndimpl;
        }
        ocd ocdVarTranslate = this.b.getCursorRect(iM1548getEndimpl).translate(0.0f, this.d * i2);
        float lineBottom = this.b.getLineBottom(this.b.getLineForVerticalPosition(ocdVarTranslate.getTop()));
        return Math.abs(ocdVarTranslate.getTop() - lineBottom) > Math.abs(ocdVarTranslate.getBottom() - lineBottom) ? this.b.m1243getOffsetForPositionk4lQ0M(ocdVarTranslate.m3562getTopLeftF1C5BW0()) : this.b.m1243getOffsetForPositionk4lQ0M(ocdVarTranslate.m3555getBottomLeftF1C5BW0());
    }

    private final e3g moveCursorNext() {
        int iM1548getEndimpl;
        int iCalculateAdjacentCursorPosition;
        this.e.resetCachedX();
        if (this.h.length() > 0 && (iCalculateAdjacentCursorPosition = c6g.calculateAdjacentCursorPosition(this.h, (iM1548getEndimpl = e6g.m1548getEndimpl(this.g)), true, this.a)) != iM1548getEndimpl) {
            setCursor(iCalculateAdjacentCursorPosition);
        }
        return this;
    }

    private final e3g moveCursorNextByWord() {
        this.e.resetCachedX();
        if (this.h.length() > 0) {
            setCursor(getNextWordOffset());
        }
        return this;
    }

    private final e3g moveCursorPrev() {
        int iM1548getEndimpl;
        int iCalculateAdjacentCursorPosition;
        this.e.resetCachedX();
        if (this.h.length() > 0 && (iCalculateAdjacentCursorPosition = c6g.calculateAdjacentCursorPosition(this.h, (iM1548getEndimpl = e6g.m1548getEndimpl(this.g)), false, this.a)) != iM1548getEndimpl) {
            setCursor(iCalculateAdjacentCursorPosition);
        }
        return this;
    }

    private final e3g moveCursorPrevByWord() {
        this.e.resetCachedX();
        if (this.h.length() > 0) {
            setCursor(getPreviousWordOffset());
        }
        return this;
    }

    private final void setCursor(int i2) {
        this.g = f6g.TextRange(i2, i2);
    }

    @dza
    public final e3g collapseLeftOr(@dza gm6<? super e3g, u1h> gm6Var) {
        this.e.resetCachedX();
        if (this.h.length() > 0) {
            if (e6g.m1547getCollapsedimpl(this.g)) {
                gm6Var.invoke(this);
            } else if (isLtr()) {
                setCursor(e6g.m1551getMinimpl(this.g));
            } else {
                setCursor(e6g.m1550getMaximpl(this.g));
            }
        }
        return this;
    }

    @dza
    public final e3g collapseRightOr(@dza gm6<? super e3g, u1h> gm6Var) {
        this.e.resetCachedX();
        if (this.h.length() > 0) {
            if (e6g.m1547getCollapsedimpl(this.g)) {
                gm6Var.invoke(this);
            } else if (isLtr()) {
                setCursor(e6g.m1550getMaximpl(this.g));
            } else {
                setCursor(e6g.m1551getMinimpl(this.g));
            }
        }
        return this;
    }

    public final void deleteIfSelectedOr(@dza dm6<e6g> dm6Var) {
        if (!e6g.m1547getCollapsedimpl(m1520getSelectiond9O1mEE())) {
            sng.m4410replaceTextM8tDOmk$default(this.a, "", m1520getSelectiond9O1mEE(), null, !this.c, 4, null);
            return;
        }
        e6g e6gVarInvoke = dm6Var.invoke();
        if (e6gVarInvoke != null) {
            sng.m4410replaceTextM8tDOmk$default(this.a, "", e6gVarInvoke.m1557unboximpl(), null, !this.c, 4, null);
        }
    }

    @dza
    public final e3g deselect() {
        this.e.resetCachedX();
        if (this.h.length() > 0) {
            setCursor(e6g.m1548getEndimpl(this.g));
        }
        return this;
    }

    @dza
    public final f2g getInitialValue() {
        return this.f;
    }

    public final int getLineEndByOffset() {
        d5g d5gVar = this.b;
        return d5gVar != null ? b(this, d5gVar, 0, 1, null) : this.h.length();
    }

    public final int getLineStartByOffset() {
        d5g d5gVar = this.b;
        if (d5gVar != null) {
            return c(this, d5gVar, 0, 1, null);
        }
        return 0;
    }

    public final int getNextCharacterIndex() {
        return hkf.findFollowingBreak(this.h, e6g.m1548getEndimpl(this.g));
    }

    public final int getNextWordOffset() {
        d5g d5gVar = this.b;
        return d5gVar != null ? d(this, d5gVar, 0, 1, null) : this.h.length();
    }

    public final int getPrecedingCharacterIndex() {
        return hkf.findPrecedingBreak(this.h, e6g.m1548getEndimpl(this.g));
    }

    public final int getPreviousWordOffset() {
        d5g d5gVar = this.b;
        if (d5gVar != null) {
            return e(this, d5gVar, 0, 1, null);
        }
        return 0;
    }

    /* JADX INFO: renamed from: getSelection-d9O1mEE, reason: not valid java name */
    public final long m1520getSelectiond9O1mEE() {
        return this.g;
    }

    @dza
    public final e3g moveCursorDownByLine() {
        if (this.b != null && this.h.length() > 0) {
            d5g d5gVar = this.b;
            t08.checkNotNull(d5gVar);
            setCursor(jumpByLinesOffset(d5gVar, 1));
        }
        return this;
    }

    @dza
    public final e3g moveCursorDownByPage() {
        if (this.h.length() > 0) {
            setCursor(jumpByPagesOffset(1));
        }
        return this;
    }

    @dza
    public final e3g moveCursorLeft() {
        this.e.resetCachedX();
        if (this.h.length() > 0) {
            if (isLtr()) {
                moveCursorPrev();
            } else {
                moveCursorNext();
            }
        }
        return this;
    }

    @dza
    public final e3g moveCursorLeftByWord() {
        this.e.resetCachedX();
        if (this.h.length() > 0) {
            if (isLtr()) {
                moveCursorPrevByWord();
            } else {
                moveCursorNextByWord();
            }
        }
        return this;
    }

    @dza
    public final e3g moveCursorNextByParagraph() {
        this.e.resetCachedX();
        if (this.h.length() > 0) {
            int iFindParagraphEnd = gkf.findParagraphEnd(this.h, e6g.m1550getMaximpl(this.g));
            if (iFindParagraphEnd == e6g.m1550getMaximpl(this.g) && iFindParagraphEnd != this.h.length()) {
                iFindParagraphEnd = gkf.findParagraphEnd(this.h, iFindParagraphEnd + 1);
            }
            setCursor(iFindParagraphEnd);
        }
        return this;
    }

    @dza
    public final e3g moveCursorPrevByParagraph() {
        this.e.resetCachedX();
        if (this.h.length() > 0) {
            int iFindParagraphStart = gkf.findParagraphStart(this.h, e6g.m1551getMinimpl(this.g));
            if (iFindParagraphStart == e6g.m1551getMinimpl(this.g) && iFindParagraphStart != 0) {
                iFindParagraphStart = gkf.findParagraphStart(this.h, iFindParagraphStart - 1);
            }
            setCursor(iFindParagraphStart);
        }
        return this;
    }

    @dza
    public final e3g moveCursorRight() {
        this.e.resetCachedX();
        if (this.h.length() > 0) {
            if (isLtr()) {
                moveCursorNext();
            } else {
                moveCursorPrev();
            }
        }
        return this;
    }

    @dza
    public final e3g moveCursorRightByWord() {
        this.e.resetCachedX();
        if (this.h.length() > 0) {
            if (isLtr()) {
                moveCursorNextByWord();
            } else {
                moveCursorPrevByWord();
            }
        }
        return this;
    }

    @dza
    public final e3g moveCursorToEnd() {
        this.e.resetCachedX();
        if (this.h.length() > 0) {
            setCursor(this.h.length());
        }
        return this;
    }

    @dza
    public final e3g moveCursorToHome() {
        this.e.resetCachedX();
        if (this.h.length() > 0) {
            setCursor(0);
        }
        return this;
    }

    @dza
    public final e3g moveCursorToLineEnd() {
        this.e.resetCachedX();
        if (this.h.length() > 0) {
            setCursor(getLineEndByOffset());
        }
        return this;
    }

    @dza
    public final e3g moveCursorToLineLeftSide() {
        this.e.resetCachedX();
        if (this.h.length() > 0) {
            if (isLtr()) {
                moveCursorToLineStart();
            } else {
                moveCursorToLineEnd();
            }
        }
        return this;
    }

    @dza
    public final e3g moveCursorToLineRightSide() {
        this.e.resetCachedX();
        if (this.h.length() > 0) {
            if (isLtr()) {
                moveCursorToLineEnd();
            } else {
                moveCursorToLineStart();
            }
        }
        return this;
    }

    @dza
    public final e3g moveCursorToLineStart() {
        this.e.resetCachedX();
        if (this.h.length() > 0) {
            setCursor(getLineStartByOffset());
        }
        return this;
    }

    @dza
    public final e3g moveCursorUpByLine() {
        if (this.b != null && this.h.length() > 0) {
            d5g d5gVar = this.b;
            t08.checkNotNull(d5gVar);
            setCursor(jumpByLinesOffset(d5gVar, -1));
        }
        return this;
    }

    @dza
    public final e3g moveCursorUpByPage() {
        if (this.h.length() > 0) {
            setCursor(jumpByPagesOffset(-1));
        }
        return this;
    }

    @dza
    public final e3g selectAll() {
        this.e.resetCachedX();
        if (this.h.length() > 0) {
            this.g = f6g.TextRange(0, this.h.length());
        }
        return this;
    }

    @dza
    public final e3g selectMovement() {
        if (this.h.length() > 0) {
            this.g = f6g.TextRange(e6g.m1553getStartimpl(this.f.m1756getSelectiond9O1mEE()), e6g.m1548getEndimpl(this.g));
        }
        return this;
    }

    /* JADX INFO: renamed from: setSelection-5zc-tL8, reason: not valid java name */
    public final void m1521setSelection5zctL8(long j2) {
        this.g = j2;
    }
}
