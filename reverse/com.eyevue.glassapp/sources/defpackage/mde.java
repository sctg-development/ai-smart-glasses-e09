package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mde {

    public static final class a extends ah8 implements dm6<fde.a> {
        public final /* synthetic */ dde a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ ude d;
        public final /* synthetic */ kk8<Integer> e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(dde ddeVar, int i, int i2, ude udeVar, kk8<Integer> kk8Var) {
            super(0);
            this.a = ddeVar;
            this.b = i;
            this.c = i2;
            this.d = udeVar;
            this.e = kk8Var;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final fde.a invoke() {
            return mde.snapToWordBoundary(this.a, mde.updateSelectionBoundary$lambda$0(this.e), this.b, this.c, this.d.isStartHandle(), this.d.getCrossStatus() == t83.CROSSED);
        }
    }

    public static final class b extends ah8 implements dm6<Integer> {
        public final /* synthetic */ dde a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(dde ddeVar, int i) {
            super(0);
            this.a = ddeVar;
            this.b = i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Integer invoke() {
            return Integer.valueOf(this.a.getTextLayoutResult().getLineForOffset(this.b));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fde adjustToBoundaries(ude udeVar, pa1 pa1Var) {
        boolean z = udeVar.getCrossStatus() == t83.CROSSED;
        return new fde(anchorOnBoundary(udeVar.getStartInfo(), z, true, udeVar.getStartSlot(), pa1Var), anchorOnBoundary(udeVar.getEndInfo(), z, false, udeVar.getEndSlot(), pa1Var), z);
    }

    private static final fde.a anchorOnBoundary(dde ddeVar, boolean z, boolean z2, int i, pa1 pa1Var) {
        int rawStartHandleOffset = z2 ? ddeVar.getRawStartHandleOffset() : ddeVar.getRawEndHandleOffset();
        if (i != ddeVar.getSlot()) {
            return ddeVar.anchorForOffset(rawStartHandleOffset);
        }
        long jMo3061getBoundaryfzxv0v0 = pa1Var.mo3061getBoundaryfzxv0v0(ddeVar, rawStartHandleOffset);
        return ddeVar.anchorForOffset(z ^ z2 ? e6g.m1553getStartimpl(jMo3061getBoundaryfzxv0v0) : e6g.m1548getEndimpl(jMo3061getBoundaryfzxv0v0));
    }

    private static final fde.a changeOffset(fde.a aVar, dde ddeVar, int i) {
        return fde.a.copy$default(aVar, ddeVar.getTextLayoutResult().getBidiRunDirection(i), i, 0L, 4, null);
    }

    @dza
    public static final fde ensureAtLeastOneChar(@dza fde fdeVar, @dza ude udeVar) {
        if (wde.isCollapsed(fdeVar, udeVar)) {
            return (udeVar.getSize() > 1 || udeVar.getPreviousSelection() == null || udeVar.getCurrentInfo().getInputText().length() == 0) ? fdeVar : expandOneChar(fdeVar, udeVar);
        }
        return fdeVar;
    }

    private static final fde expandOneChar(fde fdeVar, ude udeVar) {
        dde currentInfo = udeVar.getCurrentInfo();
        String inputText = currentInfo.getInputText();
        int rawStartHandleOffset = currentInfo.getRawStartHandleOffset();
        int length = inputText.length();
        if (rawStartHandleOffset == 0) {
            int iFindFollowingBreak = hkf.findFollowingBreak(inputText, 0);
            return udeVar.isStartHandle() ? fde.copy$default(fdeVar, changeOffset(fdeVar.getStart(), currentInfo, iFindFollowingBreak), null, true, 2, null) : fde.copy$default(fdeVar, null, changeOffset(fdeVar.getEnd(), currentInfo, iFindFollowingBreak), false, 1, null);
        }
        if (rawStartHandleOffset == length) {
            int iFindPrecedingBreak = hkf.findPrecedingBreak(inputText, length);
            return udeVar.isStartHandle() ? fde.copy$default(fdeVar, changeOffset(fdeVar.getStart(), currentInfo, iFindPrecedingBreak), null, false, 2, null) : fde.copy$default(fdeVar, null, changeOffset(fdeVar.getEnd(), currentInfo, iFindPrecedingBreak), true, 1, null);
        }
        fde previousSelection = udeVar.getPreviousSelection();
        boolean z = previousSelection != null && previousSelection.getHandlesCrossed();
        int iFindPrecedingBreak2 = udeVar.isStartHandle() ^ z ? hkf.findPrecedingBreak(inputText, rawStartHandleOffset) : hkf.findFollowingBreak(inputText, rawStartHandleOffset);
        return udeVar.isStartHandle() ? fde.copy$default(fdeVar, changeOffset(fdeVar.getStart(), currentInfo, iFindPrecedingBreak2), null, z, 2, null) : fde.copy$default(fdeVar, null, changeOffset(fdeVar.getEnd(), currentInfo, iFindPrecedingBreak2), z, 1, null);
    }

    private static final boolean isExpanding(dde ddeVar, int i, boolean z) {
        if (ddeVar.getRawPreviousHandleOffset() == -1) {
            return true;
        }
        if (i == ddeVar.getRawPreviousHandleOffset()) {
            return false;
        }
        if (z ^ (ddeVar.getRawCrossStatus() == t83.CROSSED)) {
            if (i < ddeVar.getRawPreviousHandleOffset()) {
                return true;
            }
        } else if (i > ddeVar.getRawPreviousHandleOffset()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fde.a snapToWordBoundary(dde ddeVar, int i, int i2, int i3, boolean z, boolean z2) {
        int lineStart;
        int lineEnd$default;
        long jM1245getWordBoundaryjx7JFs = ddeVar.getTextLayoutResult().m1245getWordBoundaryjx7JFs(i2);
        if (ddeVar.getTextLayoutResult().getLineForOffset(e6g.m1553getStartimpl(jM1245getWordBoundaryjx7JFs)) == i) {
            lineStart = e6g.m1553getStartimpl(jM1245getWordBoundaryjx7JFs);
        } else {
            lineStart = i >= ddeVar.getTextLayoutResult().getLineCount() ? ddeVar.getTextLayoutResult().getLineStart(ddeVar.getTextLayoutResult().getLineCount() - 1) : ddeVar.getTextLayoutResult().getLineStart(i);
        }
        if (ddeVar.getTextLayoutResult().getLineForOffset(e6g.m1548getEndimpl(jM1245getWordBoundaryjx7JFs)) == i) {
            lineEnd$default = e6g.m1548getEndimpl(jM1245getWordBoundaryjx7JFs);
        } else {
            lineEnd$default = i >= ddeVar.getTextLayoutResult().getLineCount() ? d5g.getLineEnd$default(ddeVar.getTextLayoutResult(), ddeVar.getTextLayoutResult().getLineCount() - 1, false, 2, null) : d5g.getLineEnd$default(ddeVar.getTextLayoutResult(), i, false, 2, null);
        }
        if (lineStart == i3) {
            return ddeVar.anchorForOffset(lineEnd$default);
        }
        if (lineEnd$default == i3) {
            return ddeVar.anchorForOffset(lineStart);
        }
        if (!(z ^ z2) ? i2 >= lineStart : i2 > lineEnd$default) {
            lineStart = lineEnd$default;
        }
        return ddeVar.anchorForOffset(lineStart);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fde.a updateSelectionBoundary(ude udeVar, dde ddeVar, fde.a aVar) {
        int rawStartHandleOffset = udeVar.isStartHandle() ? ddeVar.getRawStartHandleOffset() : ddeVar.getRawEndHandleOffset();
        if ((udeVar.isStartHandle() ? udeVar.getStartSlot() : udeVar.getEndSlot()) != ddeVar.getSlot()) {
            return ddeVar.anchorForOffset(rawStartHandleOffset);
        }
        mq8 mq8Var = mq8.NONE;
        kk8 kk8VarLazy = mm8.lazy(mq8Var, (dm6) new b(ddeVar, rawStartHandleOffset));
        kk8 kk8VarLazy2 = mm8.lazy(mq8Var, (dm6) new a(ddeVar, rawStartHandleOffset, udeVar.isStartHandle() ? ddeVar.getRawEndHandleOffset() : ddeVar.getRawStartHandleOffset(), udeVar, kk8VarLazy));
        if (ddeVar.getSelectableId() != aVar.getSelectableId()) {
            return updateSelectionBoundary$lambda$1(kk8VarLazy2);
        }
        int rawPreviousHandleOffset = ddeVar.getRawPreviousHandleOffset();
        if (rawStartHandleOffset == rawPreviousHandleOffset) {
            return aVar;
        }
        if (updateSelectionBoundary$lambda$0(kk8VarLazy) != ddeVar.getTextLayoutResult().getLineForOffset(rawPreviousHandleOffset)) {
            return updateSelectionBoundary$lambda$1(kk8VarLazy2);
        }
        int offset = aVar.getOffset();
        long jM1245getWordBoundaryjx7JFs = ddeVar.getTextLayoutResult().m1245getWordBoundaryjx7JFs(offset);
        if (isExpanding(ddeVar, rawStartHandleOffset, udeVar.isStartHandle())) {
            return (offset == e6g.m1553getStartimpl(jM1245getWordBoundaryjx7JFs) || offset == e6g.m1548getEndimpl(jM1245getWordBoundaryjx7JFs)) ? updateSelectionBoundary$lambda$1(kk8VarLazy2) : ddeVar.anchorForOffset(rawStartHandleOffset);
        }
        return ddeVar.anchorForOffset(rawStartHandleOffset);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int updateSelectionBoundary$lambda$0(kk8<Integer> kk8Var) {
        return kk8Var.getValue().intValue();
    }

    private static final fde.a updateSelectionBoundary$lambda$1(kk8<fde.a> kk8Var) {
        return kk8Var.getValue();
    }
}
