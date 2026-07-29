package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface lde {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        @dza
        public static final lde b = new lde() { // from class: gde
            @Override // defpackage.lde
            public final fde adjust(ude udeVar) {
                return lde.a.None$lambda$0(udeVar);
            }
        };

        @dza
        public static final lde c = new lde() { // from class: hde
            @Override // defpackage.lde
            public final fde adjust(ude udeVar) {
                return lde.a.Character$lambda$1(udeVar);
            }
        };

        @dza
        public static final lde d = new lde() { // from class: ide
            @Override // defpackage.lde
            public final fde adjust(ude udeVar) {
                return lde.a.Word$lambda$2(udeVar);
            }
        };

        @dza
        public static final lde e = new lde() { // from class: jde
            @Override // defpackage.lde
            public final fde adjust(ude udeVar) {
                return lde.a.Paragraph$lambda$3(udeVar);
            }
        };

        @dza
        public static final lde f = new lde() { // from class: kde
            @Override // defpackage.lde
            public final fde adjust(ude udeVar) {
                return lde.a.CharacterWithWordAccelerate$lambda$4(udeVar);
            }
        };

        /* JADX INFO: renamed from: lde$a$a, reason: collision with other inner class name */
        public static final class C0501a implements pa1 {
            public static final C0501a a = new C0501a();

            @Override // defpackage.pa1
            /* JADX INFO: renamed from: getBoundary-fzxv0v0, reason: not valid java name */
            public final long mo3061getBoundaryfzxv0v0(@dza dde ddeVar, int i) {
                return gkf.getParagraphBoundary(ddeVar.getInputText(), i);
            }
        }

        public static final class b implements pa1 {
            public static final b a = new b();

            @Override // defpackage.pa1
            /* JADX INFO: renamed from: getBoundary-fzxv0v0 */
            public final long mo3061getBoundaryfzxv0v0(@dza dde ddeVar, int i) {
                return ddeVar.getTextLayoutResult().m1245getWordBoundaryjx7JFs(i);
            }
        }

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final fde Character$lambda$1(ude udeVar) {
            return mde.ensureAtLeastOneChar(b.adjust(udeVar), udeVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final fde CharacterWithWordAccelerate$lambda$4(ude udeVar) {
            fde.a end;
            fde.a aVarUpdateSelectionBoundary;
            fde.a start;
            fde.a end2;
            fde previousSelection = udeVar.getPreviousSelection();
            if (previousSelection == null) {
                return d.adjust(udeVar);
            }
            if (udeVar.isStartHandle()) {
                end = previousSelection.getStart();
                aVarUpdateSelectionBoundary = mde.updateSelectionBoundary(udeVar, udeVar.getStartInfo(), end);
                end2 = previousSelection.getEnd();
                start = aVarUpdateSelectionBoundary;
            } else {
                end = previousSelection.getEnd();
                aVarUpdateSelectionBoundary = mde.updateSelectionBoundary(udeVar, udeVar.getEndInfo(), end);
                start = previousSelection.getStart();
                end2 = aVarUpdateSelectionBoundary;
            }
            if (t08.areEqual(aVarUpdateSelectionBoundary, end)) {
                return previousSelection;
            }
            return mde.ensureAtLeastOneChar(new fde(start, end2, udeVar.getCrossStatus() == t83.CROSSED || (udeVar.getCrossStatus() == t83.COLLAPSED && start.getOffset() > end2.getOffset())), udeVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final fde None$lambda$0(ude udeVar) {
            return new fde(udeVar.getStartInfo().anchorForOffset(udeVar.getStartInfo().getRawStartHandleOffset()), udeVar.getEndInfo().anchorForOffset(udeVar.getEndInfo().getRawEndHandleOffset()), udeVar.getCrossStatus() == t83.CROSSED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final fde Paragraph$lambda$3(ude udeVar) {
            return mde.adjustToBoundaries(udeVar, C0501a.a);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final fde Word$lambda$2(ude udeVar) {
            return mde.adjustToBoundaries(udeVar, b.a);
        }

        @dza
        public final lde getCharacter() {
            return c;
        }

        @dza
        public final lde getCharacterWithWordAccelerate() {
            return f;
        }

        @dza
        public final lde getNone() {
            return b;
        }

        @dza
        public final lde getParagraph() {
            return e;
        }

        @dza
        public final lde getWord() {
            return d;
        }
    }

    @dza
    fde adjust(@dza ude udeVar);
}
