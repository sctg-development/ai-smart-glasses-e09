package defpackage;

import defpackage.ls0;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextPreparedSelection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/selection/BaseTextPreparedSelection\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,437:1\n73#1,8:438\n73#1,8:446\n73#1,8:454\n73#1,8:462\n73#1,8:470\n73#1,8:478\n73#1,8:486\n73#1,8:494\n73#1,8:502\n73#1,8:510\n73#1,8:518\n73#1,8:526\n73#1,6:534\n80#1:541\n73#1,8:542\n73#1,8:550\n73#1,8:558\n74#1,7:566\n74#1,7:573\n73#1,8:580\n73#1,8:588\n73#1,8:596\n73#1,8:604\n74#1,7:612\n1#2:540\n*S KotlinDebug\n*F\n+ 1 TextPreparedSelection.kt\nandroidx/compose/foundation/text/selection/BaseTextPreparedSelection\n*L\n91#1:438,8\n95#1:446,8\n99#1:454,8\n107#1:462,8\n118#1:470,8\n134#1:478,8\n158#1:486,8\n163#1:494,8\n168#1:502,8\n172#1:510,8\n176#1:518,8\n184#1:526,8\n194#1:534,6\n194#1:541\n200#1:542,8\n204#1:550,8\n212#1:558,8\n220#1:566,7\n224#1:573,7\n230#1:580,8\n236#1:588,8\n240#1:596,8\n248#1:604,8\n257#1:612,7\n*E\n"})
@ddf(parameters = 0)
public abstract class ls0<T extends ls0<T>> {

    @dza
    public static final a h = new a(null);
    public static final int i = 8;
    public static final int j = -1;

    @dza
    public final iz a;
    public final long b;

    @k1b
    public final d5g c;

    @dza
    public final pib d;

    @dza
    public final d6g e;
    public long f;

    @dza
    public iz g;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ ls0(iz izVar, long j2, d5g d5gVar, pib pibVar, d6g d6gVar, oo3 oo3Var) {
        this(izVar, j2, d5gVar, pibVar, d6gVar);
    }

    public static /* synthetic */ ls0 apply$default(ls0 ls0Var, Object obj, boolean z, gm6 gm6Var, int i2, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: apply");
        }
        if ((i2 & 1) != 0) {
            z = true;
        }
        if (z) {
            ls0Var.getState().resetCachedX();
        }
        if (ls0Var.getText$foundation_release().length() > 0) {
            gm6Var.invoke(obj);
        }
        t08.checkNotNull(obj, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return (ls0) obj;
    }

    public static /* synthetic */ int b(ls0 ls0Var, d5g d5gVar, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLineEndByOffsetForLayout");
        }
        if ((i3 & 1) != 0) {
            i2 = ls0Var.transformedMaxOffset();
        }
        return ls0Var.getLineEndByOffsetForLayout(d5gVar, i2);
    }

    public static /* synthetic */ int c(ls0 ls0Var, d5g d5gVar, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLineStartByOffsetForLayout");
        }
        if ((i3 & 1) != 0) {
            i2 = ls0Var.transformedMinOffset();
        }
        return ls0Var.getLineStartByOffsetForLayout(d5gVar, i2);
    }

    private final int charOffset(int i2) {
        return y6d.coerceAtMost(i2, getText$foundation_release().length() - 1);
    }

    public static /* synthetic */ int d(ls0 ls0Var, d5g d5gVar, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getNextWordOffsetForLayout");
        }
        if ((i3 & 1) != 0) {
            i2 = ls0Var.transformedEndOffset();
        }
        return ls0Var.getNextWordOffsetForLayout(d5gVar, i2);
    }

    public static /* synthetic */ int e(ls0 ls0Var, d5g d5gVar, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPrevWordOffset");
        }
        if ((i3 & 1) != 0) {
            i2 = ls0Var.transformedEndOffset();
        }
        return ls0Var.getPrevWordOffset(d5gVar, i2);
    }

    private final int getLineEndByOffsetForLayout(d5g d5gVar, int i2) {
        return this.d.transformedToOriginal(d5gVar.getLineEnd(d5gVar.getLineForOffset(i2), true));
    }

    private final int getLineStartByOffsetForLayout(d5g d5gVar, int i2) {
        return this.d.transformedToOriginal(d5gVar.getLineStart(d5gVar.getLineForOffset(i2)));
    }

    private final int getNextWordOffsetForLayout(d5g d5gVar, int i2) {
        while (i2 < this.a.length()) {
            long jM1245getWordBoundaryjx7JFs = d5gVar.m1245getWordBoundaryjx7JFs(charOffset(i2));
            if (e6g.m1548getEndimpl(jM1245getWordBoundaryjx7JFs) > i2) {
                return this.d.transformedToOriginal(e6g.m1548getEndimpl(jM1245getWordBoundaryjx7JFs));
            }
            i2++;
        }
        return this.a.length();
    }

    private final int getPrevWordOffset(d5g d5gVar, int i2) {
        while (i2 > 0) {
            long jM1245getWordBoundaryjx7JFs = d5gVar.m1245getWordBoundaryjx7JFs(charOffset(i2));
            if (e6g.m1553getStartimpl(jM1245getWordBoundaryjx7JFs) < i2) {
                return this.d.transformedToOriginal(e6g.m1553getStartimpl(jM1245getWordBoundaryjx7JFs));
            }
            i2--;
        }
        return 0;
    }

    private final boolean isLtr() {
        d5g d5gVar = this.c;
        return (d5gVar != null ? d5gVar.getParagraphDirection(transformedEndOffset()) : null) != hnd.Rtl;
    }

    private final int jumpByLinesOffset(d5g d5gVar, int i2) {
        int iTransformedEndOffset = transformedEndOffset();
        if (this.e.getCachedX() == null) {
            this.e.setCachedX(Float.valueOf(d5gVar.getCursorRect(iTransformedEndOffset).getLeft()));
        }
        int lineForOffset = d5gVar.getLineForOffset(iTransformedEndOffset) + i2;
        if (lineForOffset < 0) {
            return 0;
        }
        if (lineForOffset >= d5gVar.getLineCount()) {
            return getText$foundation_release().length();
        }
        float lineBottom = d5gVar.getLineBottom(lineForOffset) - 1;
        Float cachedX = this.e.getCachedX();
        t08.checkNotNull(cachedX);
        float fFloatValue = cachedX.floatValue();
        if ((isLtr() && fFloatValue >= d5gVar.getLineRight(lineForOffset)) || (!isLtr() && fFloatValue <= d5gVar.getLineLeft(lineForOffset))) {
            return d5gVar.getLineEnd(lineForOffset, true);
        }
        return this.d.transformedToOriginal(d5gVar.m1243getOffsetForPositionk4lQ0M(oib.Offset(cachedX.floatValue(), lineBottom)));
    }

    private final T moveCursorNext() {
        int nextCharacterIndex;
        getState().resetCachedX();
        if (getText$foundation_release().length() > 0 && (nextCharacterIndex = getNextCharacterIndex()) != -1) {
            f(nextCharacterIndex);
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    private final T moveCursorNextByWord() {
        Integer nextWordOffset;
        getState().resetCachedX();
        if (getText$foundation_release().length() > 0 && (nextWordOffset = getNextWordOffset()) != null) {
            f(nextWordOffset.intValue());
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    private final T moveCursorPrev() {
        int precedingCharacterIndex;
        getState().resetCachedX();
        if (getText$foundation_release().length() > 0 && (precedingCharacterIndex = getPrecedingCharacterIndex()) != -1) {
            f(precedingCharacterIndex);
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    private final T moveCursorPrevByWord() {
        Integer previousWordOffset;
        getState().resetCachedX();
        if (getText$foundation_release().length() > 0 && (previousWordOffset = getPreviousWordOffset()) != null) {
            f(previousWordOffset.intValue());
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    private final int transformedEndOffset() {
        return this.d.originalToTransformed(e6g.m1548getEndimpl(this.f));
    }

    private final int transformedMaxOffset() {
        return this.d.originalToTransformed(e6g.m1550getMaximpl(this.f));
    }

    private final int transformedMinOffset() {
        return this.d.originalToTransformed(e6g.m1551getMinimpl(this.f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public final <U> T a(U u, boolean z, @dza gm6<? super U, u1h> gm6Var) {
        if (z) {
            getState().resetCachedX();
        }
        if (getText$foundation_release().length() > 0) {
            gm6Var.invoke(u);
        }
        t08.checkNotNull(u, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return (T) u;
    }

    @dza
    public final T collapseLeftOr(@dza gm6<? super T, u1h> gm6Var) {
        getState().resetCachedX();
        if (getText$foundation_release().length() > 0) {
            if (e6g.m1547getCollapsedimpl(this.f)) {
                t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection.collapseLeftOr$lambda$4");
                gm6Var.invoke(this);
            } else if (isLtr()) {
                f(e6g.m1551getMinimpl(this.f));
            } else {
                f(e6g.m1550getMaximpl(this.f));
            }
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @dza
    public final T collapseRightOr(@dza gm6<? super T, u1h> gm6Var) {
        getState().resetCachedX();
        if (getText$foundation_release().length() > 0) {
            if (e6g.m1547getCollapsedimpl(this.f)) {
                t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection.collapseRightOr$lambda$5");
                gm6Var.invoke(this);
            } else if (isLtr()) {
                f(e6g.m1550getMaximpl(this.f));
            } else {
                f(e6g.m1551getMinimpl(this.f));
            }
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @dza
    public final T deselect() {
        getState().resetCachedX();
        if (getText$foundation_release().length() > 0) {
            f(e6g.m1548getEndimpl(this.f));
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final void f(int i2) {
        g(i2, i2);
    }

    public final void g(int i2, int i3) {
        this.f = f6g.TextRange(i2, i3);
    }

    @dza
    public final iz getAnnotatedString() {
        return this.g;
    }

    @k1b
    public final d5g getLayoutResult() {
        return this.c;
    }

    @k1b
    public final Integer getLineEndByOffset() {
        d5g d5gVar = this.c;
        if (d5gVar != null) {
            return Integer.valueOf(b(this, d5gVar, 0, 1, null));
        }
        return null;
    }

    @k1b
    public final Integer getLineStartByOffset() {
        d5g d5gVar = this.c;
        if (d5gVar != null) {
            return Integer.valueOf(c(this, d5gVar, 0, 1, null));
        }
        return null;
    }

    public final int getNextCharacterIndex() {
        return hkf.findFollowingBreak(this.g.getText(), e6g.m1548getEndimpl(this.f));
    }

    @k1b
    public final Integer getNextWordOffset() {
        d5g d5gVar = this.c;
        if (d5gVar != null) {
            return Integer.valueOf(d(this, d5gVar, 0, 1, null));
        }
        return null;
    }

    @dza
    public final pib getOffsetMapping() {
        return this.d;
    }

    /* JADX INFO: renamed from: getOriginalSelection-d9O1mEE, reason: not valid java name */
    public final long m3145getOriginalSelectiond9O1mEE() {
        return this.b;
    }

    @dza
    public final iz getOriginalText() {
        return this.a;
    }

    public final int getPrecedingCharacterIndex() {
        return hkf.findPrecedingBreak(this.g.getText(), e6g.m1548getEndimpl(this.f));
    }

    @k1b
    public final Integer getPreviousWordOffset() {
        d5g d5gVar = this.c;
        if (d5gVar != null) {
            return Integer.valueOf(e(this, d5gVar, 0, 1, null));
        }
        return null;
    }

    /* JADX INFO: renamed from: getSelection-d9O1mEE, reason: not valid java name */
    public final long m3146getSelectiond9O1mEE() {
        return this.f;
    }

    @dza
    public final d6g getState() {
        return this.e;
    }

    @dza
    public final String getText$foundation_release() {
        return this.g.getText();
    }

    @dza
    public final T moveCursorDownByLine() {
        d5g d5gVar;
        if (getText$foundation_release().length() > 0 && (d5gVar = this.c) != null) {
            f(jumpByLinesOffset(d5gVar, 1));
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @dza
    public final T moveCursorLeft() {
        getState().resetCachedX();
        if (getText$foundation_release().length() > 0) {
            if (isLtr()) {
                moveCursorPrev();
            } else {
                moveCursorNext();
            }
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @dza
    public final T moveCursorLeftByWord() {
        getState().resetCachedX();
        if (getText$foundation_release().length() > 0) {
            if (isLtr()) {
                moveCursorPrevByWord();
            } else {
                moveCursorNextByWord();
            }
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @dza
    public final T moveCursorNextByParagraph() {
        getState().resetCachedX();
        if (getText$foundation_release().length() > 0) {
            int iFindParagraphEnd = gkf.findParagraphEnd(getText$foundation_release(), e6g.m1550getMaximpl(this.f));
            if (iFindParagraphEnd == e6g.m1550getMaximpl(this.f) && iFindParagraphEnd != getText$foundation_release().length()) {
                iFindParagraphEnd = gkf.findParagraphEnd(getText$foundation_release(), iFindParagraphEnd + 1);
            }
            f(iFindParagraphEnd);
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @dza
    public final T moveCursorPrevByParagraph() {
        getState().resetCachedX();
        if (getText$foundation_release().length() > 0) {
            int iFindParagraphStart = gkf.findParagraphStart(getText$foundation_release(), e6g.m1551getMinimpl(this.f));
            if (iFindParagraphStart == e6g.m1551getMinimpl(this.f) && iFindParagraphStart != 0) {
                iFindParagraphStart = gkf.findParagraphStart(getText$foundation_release(), iFindParagraphStart - 1);
            }
            f(iFindParagraphStart);
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @dza
    public final T moveCursorRight() {
        getState().resetCachedX();
        if (getText$foundation_release().length() > 0) {
            if (isLtr()) {
                moveCursorNext();
            } else {
                moveCursorPrev();
            }
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @dza
    public final T moveCursorRightByWord() {
        getState().resetCachedX();
        if (getText$foundation_release().length() > 0) {
            if (isLtr()) {
                moveCursorNextByWord();
            } else {
                moveCursorPrevByWord();
            }
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @dza
    public final T moveCursorToEnd() {
        getState().resetCachedX();
        if (getText$foundation_release().length() > 0) {
            f(getText$foundation_release().length());
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @dza
    public final T moveCursorToHome() {
        getState().resetCachedX();
        if (getText$foundation_release().length() > 0) {
            f(0);
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @dza
    public final T moveCursorToLineEnd() {
        Integer lineEndByOffset;
        getState().resetCachedX();
        if (getText$foundation_release().length() > 0 && (lineEndByOffset = getLineEndByOffset()) != null) {
            f(lineEndByOffset.intValue());
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @dza
    public final T moveCursorToLineLeftSide() {
        getState().resetCachedX();
        if (getText$foundation_release().length() > 0) {
            if (isLtr()) {
                moveCursorToLineStart();
            } else {
                moveCursorToLineEnd();
            }
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @dza
    public final T moveCursorToLineRightSide() {
        getState().resetCachedX();
        if (getText$foundation_release().length() > 0) {
            if (isLtr()) {
                moveCursorToLineEnd();
            } else {
                moveCursorToLineStart();
            }
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @dza
    public final T moveCursorToLineStart() {
        Integer lineStartByOffset;
        getState().resetCachedX();
        if (getText$foundation_release().length() > 0 && (lineStartByOffset = getLineStartByOffset()) != null) {
            f(lineStartByOffset.intValue());
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @dza
    public final T moveCursorUpByLine() {
        d5g d5gVar;
        if (getText$foundation_release().length() > 0 && (d5gVar = this.c) != null) {
            f(jumpByLinesOffset(d5gVar, -1));
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @dza
    public final T selectAll() {
        getState().resetCachedX();
        if (getText$foundation_release().length() > 0) {
            g(0, getText$foundation_release().length());
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    @dza
    public final T selectMovement() {
        if (getText$foundation_release().length() > 0) {
            this.f = f6g.TextRange(e6g.m1553getStartimpl(this.b), e6g.m1548getEndimpl(this.f));
        }
        t08.checkNotNull(this, "null cannot be cast to non-null type T of androidx.compose.foundation.text.selection.BaseTextPreparedSelection");
        return this;
    }

    public final void setAnnotatedString(@dza iz izVar) {
        this.g = izVar;
    }

    /* JADX INFO: renamed from: setSelection-5zc-tL8, reason: not valid java name */
    public final void m3147setSelection5zctL8(long j2) {
        this.f = j2;
    }

    private ls0(iz izVar, long j2, d5g d5gVar, pib pibVar, d6g d6gVar) {
        this.a = izVar;
        this.b = j2;
        this.c = d5gVar;
        this.d = pibVar;
        this.e = d6gVar;
        this.f = j2;
        this.g = izVar;
    }
}
