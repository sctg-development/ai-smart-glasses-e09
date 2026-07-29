package defpackage;

import android.view.KeyEvent;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nTextFieldKeyEventHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldKeyEventHandler.kt\nandroidx/compose/foundation/text/input/internal/TextFieldKeyEventHandler\n+ 2 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldState\n+ 3 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n+ 4 TextPreparedSelection.kt\nandroidx/compose/foundation/text/input/internal/selection/TextFieldPreparedSelection\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,265:1\n237#1,10:284\n247#1,5:435\n318#2,2:266\n323#2:283\n314#2,6:391\n323#2:412\n314#2,6:413\n323#2:434\n261#3,15:268\n261#3,15:397\n261#3,15:419\n115#4,8:294\n123#4,8:303\n115#4,16:311\n115#4,16:327\n115#4,16:343\n115#4,16:359\n115#4,16:375\n1#5:302\n*S KotlinDebug\n*F\n+ 1 TextFieldKeyEventHandler.kt\nandroidx/compose/foundation/text/input/internal/TextFieldKeyEventHandler\n*L\n112#1:284,10\n112#1:435,5\n93#1:266,2\n93#1:283\n177#1:391,6\n177#1:412\n188#1:413,6\n188#1:434\n93#1:268,15\n177#1:397,15\n188#1:419,15\n134#1:294,8\n134#1:303,8\n144#1:311,16\n152#1:327,16\n158#1:343,16\n164#1:359,16\n170#1:375,16\n*E\n"})
public abstract class u2g {
    public static final int d = 8;

    @dza
    public final g3g a = new g3g();

    @dza
    public final hi3 b = new hi3();

    @dza
    public final he8 c = je8.getPlatformDefaultKeyMapping();

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[pd8.values().length];
            try {
                iArr[pd8.COPY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[pd8.PASTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[pd8.CUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[pd8.LEFT_CHAR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[pd8.RIGHT_CHAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[pd8.LEFT_WORD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[pd8.RIGHT_WORD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[pd8.PREV_PARAGRAPH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[pd8.NEXT_PARAGRAPH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[pd8.UP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[pd8.DOWN.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[pd8.PAGE_UP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[pd8.PAGE_DOWN.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[pd8.LINE_START.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[pd8.LINE_END.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[pd8.LINE_LEFT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[pd8.LINE_RIGHT.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[pd8.HOME.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[pd8.END.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[pd8.DELETE_PREV_CHAR.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[pd8.DELETE_NEXT_CHAR.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[pd8.DELETE_PREV_WORD.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[pd8.DELETE_NEXT_WORD.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[pd8.DELETE_FROM_LINE_START.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[pd8.DELETE_TO_LINE_END.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[pd8.NEW_LINE.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[pd8.TAB.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[pd8.SELECT_ALL.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                iArr[pd8.SELECT_LEFT_CHAR.ordinal()] = 29;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                iArr[pd8.SELECT_RIGHT_CHAR.ordinal()] = 30;
            } catch (NoSuchFieldError unused30) {
            }
            try {
                iArr[pd8.SELECT_LEFT_WORD.ordinal()] = 31;
            } catch (NoSuchFieldError unused31) {
            }
            try {
                iArr[pd8.SELECT_RIGHT_WORD.ordinal()] = 32;
            } catch (NoSuchFieldError unused32) {
            }
            try {
                iArr[pd8.SELECT_PREV_PARAGRAPH.ordinal()] = 33;
            } catch (NoSuchFieldError unused33) {
            }
            try {
                iArr[pd8.SELECT_NEXT_PARAGRAPH.ordinal()] = 34;
            } catch (NoSuchFieldError unused34) {
            }
            try {
                iArr[pd8.SELECT_LINE_START.ordinal()] = 35;
            } catch (NoSuchFieldError unused35) {
            }
            try {
                iArr[pd8.SELECT_LINE_END.ordinal()] = 36;
            } catch (NoSuchFieldError unused36) {
            }
            try {
                iArr[pd8.SELECT_LINE_LEFT.ordinal()] = 37;
            } catch (NoSuchFieldError unused37) {
            }
            try {
                iArr[pd8.SELECT_LINE_RIGHT.ordinal()] = 38;
            } catch (NoSuchFieldError unused38) {
            }
            try {
                iArr[pd8.SELECT_UP.ordinal()] = 39;
            } catch (NoSuchFieldError unused39) {
            }
            try {
                iArr[pd8.SELECT_DOWN.ordinal()] = 40;
            } catch (NoSuchFieldError unused40) {
            }
            try {
                iArr[pd8.SELECT_PAGE_UP.ordinal()] = 41;
            } catch (NoSuchFieldError unused41) {
            }
            try {
                iArr[pd8.SELECT_PAGE_DOWN.ordinal()] = 42;
            } catch (NoSuchFieldError unused42) {
            }
            try {
                iArr[pd8.SELECT_HOME.ordinal()] = 43;
            } catch (NoSuchFieldError unused43) {
            }
            try {
                iArr[pd8.SELECT_END.ordinal()] = 44;
            } catch (NoSuchFieldError unused44) {
            }
            try {
                iArr[pd8.DESELECT.ordinal()] = 45;
            } catch (NoSuchFieldError unused45) {
            }
            try {
                iArr[pd8.UNDO.ordinal()] = 46;
            } catch (NoSuchFieldError unused46) {
            }
            try {
                iArr[pd8.REDO.ordinal()] = 47;
            } catch (NoSuchFieldError unused47) {
            }
            try {
                iArr[pd8.CHARACTER_PALETTE.ordinal()] = 48;
            } catch (NoSuchFieldError unused48) {
            }
            a = iArr;
        }
    }

    public static final class b extends ah8 implements gm6<e3g, u1h> {
        public static final b a = new b();

        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(e3g e3gVar) {
            invoke2(e3gVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza e3g e3gVar) {
            e3gVar.moveCursorLeft();
        }
    }

    public static final class c extends ah8 implements gm6<e3g, u1h> {
        public static final c a = new c();

        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(e3g e3gVar) {
            invoke2(e3gVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza e3g e3gVar) {
            e3gVar.moveCursorRight();
        }
    }

    private final float getVisibleTextLayoutHeight(h5g h5gVar) {
        ri8 textLayoutNodeCoordinates = h5gVar.getTextLayoutNodeCoordinates();
        if (textLayoutNodeCoordinates != null) {
            ocd ocdVarLocalBoundingBoxOf$default = null;
            if (!textLayoutNodeCoordinates.isAttached()) {
                textLayoutNodeCoordinates = null;
            }
            if (textLayoutNodeCoordinates != null) {
                ri8 decoratorNodeCoordinates = h5gVar.getDecoratorNodeCoordinates();
                if (decoratorNodeCoordinates != null) {
                    if (!decoratorNodeCoordinates.isAttached()) {
                        decoratorNodeCoordinates = null;
                    }
                    if (decoratorNodeCoordinates != null) {
                        ocdVarLocalBoundingBoxOf$default = ri8.localBoundingBoxOf$default(decoratorNodeCoordinates, textLayoutNodeCoordinates, false, 2, null);
                    }
                }
                if (ocdVarLocalBoundingBoxOf$default != null) {
                    return v3f.m4815getHeightimpl(ocdVarLocalBoundingBoxOf$default.m3560getSizeNHjbRc());
                }
            }
        }
        return Float.NaN;
    }

    private final void preparedSelectionContext(sng sngVar, h5g h5gVar, boolean z, gm6<? super e3g, u1h> gm6Var) {
        e3g e3gVar = new e3g(sngVar, h5gVar.getLayoutResult(), z, getVisibleTextLayoutHeight(h5gVar), this.a);
        gm6Var.invoke(e3gVar);
        if (e6g.m1546equalsimpl0(e3gVar.m1520getSelectiond9O1mEE(), e3gVar.getInitialValue().m1756getSelectiond9O1mEE())) {
            return;
        }
        sngVar.m4417selectCharsIn5zctL8(e3gVar.m1520getSelectiond9O1mEE());
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: onKeyEvent-6ptp14s */
    public boolean mo1905onKeyEvent6ptp14s(@dza KeyEvent keyEvent, @dza sng sngVar, @dza h5g h5gVar, @dza n3g n3gVar, boolean z, boolean z2, @dza dm6<u1h> dm6Var) {
        e6g e6gVarM1541boximpl;
        Integer numM2182consumeZmokQxo;
        boolean z3 = false;
        if (!vd8.m4838equalsimpl0(wd8.m5025getTypeZmokQxo(keyEvent), vd8.b.m4842getKeyDownCS__XNY())) {
            return false;
        }
        if (y2g.m5357isTypedEventZmokQxo(keyEvent) && (numM2182consumeZmokQxo = this.b.m2182consumeZmokQxo(keyEvent)) != null) {
            String string = ikf.appendCodePointX(new StringBuilder(2), numM2182consumeZmokQxo.intValue()).toString();
            if (!z) {
                return false;
            }
            boolean z4 = !v2g.m4802isFromSoftKeyboardZmokQxo(keyEvent);
            s3g s3gVar = sngVar.a;
            nr7 nr7Var = sngVar.b;
            q2g q2gVar = q2g.MergeIfPossible;
            s3gVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
            lo4 mainBuffer$foundation_release = s3gVar.getMainBuffer$foundation_release();
            mainBuffer$foundation_release.commitComposition();
            io4.commitText(mainBuffer$foundation_release, string, 1);
            s3gVar.commitEditAsUser(nr7Var, z4, q2gVar);
            this.a.resetCachedX();
            return true;
        }
        pd8 pd8VarMo2168mapZmokQxo = this.c.mo2168mapZmokQxo(keyEvent);
        if (pd8VarMo2168mapZmokQxo != null && (!pd8VarMo2168mapZmokQxo.getEditsText() || z)) {
            e3g e3gVar = new e3g(sngVar, h5gVar.getLayoutResult(), v2g.m4802isFromSoftKeyboardZmokQxo(keyEvent), getVisibleTextLayoutHeight(h5gVar), this.a);
            switch (a.a[pd8VarMo2168mapZmokQxo.ordinal()]) {
                case 1:
                    n3gVar.copy(false);
                    z3 = true;
                    break;
                case 2:
                    n3gVar.paste();
                    z3 = true;
                    break;
                case 3:
                    n3gVar.cut();
                    z3 = true;
                    break;
                case 4:
                    e3gVar.collapseLeftOr(b.a);
                    z3 = true;
                    break;
                case 5:
                    e3gVar.collapseRightOr(c.a);
                    z3 = true;
                    break;
                case 6:
                    e3gVar.moveCursorLeftByWord();
                    z3 = true;
                    break;
                case 7:
                    e3gVar.moveCursorRightByWord();
                    z3 = true;
                    break;
                case 8:
                    e3gVar.moveCursorPrevByParagraph();
                    z3 = true;
                    break;
                case 9:
                    e3gVar.moveCursorNextByParagraph();
                    z3 = true;
                    break;
                case 10:
                    e3gVar.moveCursorUpByLine();
                    z3 = true;
                    break;
                case 11:
                    e3gVar.moveCursorDownByLine();
                    z3 = true;
                    break;
                case 12:
                    e3gVar.moveCursorUpByPage();
                    z3 = true;
                    break;
                case 13:
                    e3gVar.moveCursorDownByPage();
                    z3 = true;
                    break;
                case 14:
                    e3gVar.moveCursorToLineStart();
                    z3 = true;
                    break;
                case 15:
                    e3gVar.moveCursorToLineEnd();
                    z3 = true;
                    break;
                case 16:
                    e3gVar.moveCursorToLineLeftSide();
                    z3 = true;
                    break;
                case 17:
                    e3gVar.moveCursorToLineRightSide();
                    z3 = true;
                    break;
                case 18:
                    e3gVar.moveCursorToHome();
                    z3 = true;
                    break;
                case 19:
                    e3gVar.moveCursorToEnd();
                    z3 = true;
                    break;
                case 20:
                    if (e6g.m1547getCollapsedimpl(e3gVar.m1520getSelectiond9O1mEE())) {
                        Integer numValueOf = Integer.valueOf(e3gVar.getPrecedingCharacterIndex());
                        if (numValueOf.intValue() == -1) {
                            numValueOf = null;
                        }
                        e6gVarM1541boximpl = numValueOf != null ? e6g.m1541boximpl(f6g.TextRange(numValueOf.intValue(), e6g.m1548getEndimpl(e3gVar.m1520getSelectiond9O1mEE()))) : null;
                        if (e6gVarM1541boximpl != null) {
                            sng.m4410replaceTextM8tDOmk$default(e3gVar.a, "", e6gVarM1541boximpl.m1557unboximpl(), null, !e3gVar.c, 4, null);
                        }
                    } else {
                        sng.m4410replaceTextM8tDOmk$default(e3gVar.a, "", e3gVar.m1520getSelectiond9O1mEE(), null, !e3gVar.c, 4, null);
                    }
                    z3 = true;
                    break;
                case 21:
                    if (e6g.m1547getCollapsedimpl(e3gVar.m1520getSelectiond9O1mEE())) {
                        Integer numValueOf2 = Integer.valueOf(e3gVar.getNextCharacterIndex());
                        if (numValueOf2.intValue() == -1) {
                            numValueOf2 = null;
                        }
                        e6gVarM1541boximpl = numValueOf2 != null ? e6g.m1541boximpl(f6g.TextRange(e6g.m1553getStartimpl(e3gVar.m1520getSelectiond9O1mEE()), numValueOf2.intValue())) : null;
                        if (e6gVarM1541boximpl != null) {
                            sng.m4410replaceTextM8tDOmk$default(e3gVar.a, "", e6gVarM1541boximpl.m1557unboximpl(), null, !e3gVar.c, 4, null);
                        }
                    } else {
                        sng.m4410replaceTextM8tDOmk$default(e3gVar.a, "", e3gVar.m1520getSelectiond9O1mEE(), null, !e3gVar.c, 4, null);
                    }
                    z3 = true;
                    break;
                case 22:
                    if (e6g.m1547getCollapsedimpl(e3gVar.m1520getSelectiond9O1mEE())) {
                        sng.m4410replaceTextM8tDOmk$default(e3gVar.a, "", f6g.TextRange(e3gVar.getPreviousWordOffset(), e6g.m1548getEndimpl(e3gVar.m1520getSelectiond9O1mEE())), null, !e3gVar.c, 4, null);
                    } else {
                        sng.m4410replaceTextM8tDOmk$default(e3gVar.a, "", e3gVar.m1520getSelectiond9O1mEE(), null, !e3gVar.c, 4, null);
                    }
                    z3 = true;
                    break;
                case 23:
                    if (e6g.m1547getCollapsedimpl(e3gVar.m1520getSelectiond9O1mEE())) {
                        sng.m4410replaceTextM8tDOmk$default(e3gVar.a, "", f6g.TextRange(e6g.m1553getStartimpl(e3gVar.m1520getSelectiond9O1mEE()), e3gVar.getNextWordOffset()), null, !e3gVar.c, 4, null);
                    } else {
                        sng.m4410replaceTextM8tDOmk$default(e3gVar.a, "", e3gVar.m1520getSelectiond9O1mEE(), null, !e3gVar.c, 4, null);
                    }
                    z3 = true;
                    break;
                case 24:
                    if (e6g.m1547getCollapsedimpl(e3gVar.m1520getSelectiond9O1mEE())) {
                        sng.m4410replaceTextM8tDOmk$default(e3gVar.a, "", f6g.TextRange(e3gVar.getLineStartByOffset(), e6g.m1548getEndimpl(e3gVar.m1520getSelectiond9O1mEE())), null, !e3gVar.c, 4, null);
                    } else {
                        sng.m4410replaceTextM8tDOmk$default(e3gVar.a, "", e3gVar.m1520getSelectiond9O1mEE(), null, !e3gVar.c, 4, null);
                    }
                    z3 = true;
                    break;
                case 25:
                    if (e6g.m1547getCollapsedimpl(e3gVar.m1520getSelectiond9O1mEE())) {
                        sng.m4410replaceTextM8tDOmk$default(e3gVar.a, "", f6g.TextRange(e6g.m1553getStartimpl(e3gVar.m1520getSelectiond9O1mEE()), e3gVar.getLineEndByOffset()), null, !e3gVar.c, 4, null);
                    } else {
                        sng.m4410replaceTextM8tDOmk$default(e3gVar.a, "", e3gVar.m1520getSelectiond9O1mEE(), null, !e3gVar.c, 4, null);
                    }
                    z3 = true;
                    break;
                case 26:
                    if (z2) {
                        dm6Var.invoke();
                    } else {
                        s3g s3gVar2 = sngVar.a;
                        nr7 nr7Var2 = sngVar.b;
                        q2g q2gVar2 = q2g.MergeIfPossible;
                        s3gVar2.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
                        lo4 mainBuffer$foundation_release2 = s3gVar2.getMainBuffer$foundation_release();
                        mainBuffer$foundation_release2.commitComposition();
                        io4.commitText(mainBuffer$foundation_release2, "\n", 1);
                        s3gVar2.commitEditAsUser(nr7Var2, true, q2gVar2);
                    }
                    z3 = true;
                    break;
                case 27:
                    if (!z2) {
                        s3g s3gVar3 = sngVar.a;
                        nr7 nr7Var3 = sngVar.b;
                        q2g q2gVar3 = q2g.MergeIfPossible;
                        s3gVar3.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
                        lo4 mainBuffer$foundation_release3 = s3gVar3.getMainBuffer$foundation_release();
                        mainBuffer$foundation_release3.commitComposition();
                        io4.commitText(mainBuffer$foundation_release3, "\t", 1);
                        s3gVar3.commitEditAsUser(nr7Var3, true, q2gVar3);
                        z3 = true;
                    }
                    break;
                case 28:
                    e3gVar.selectAll();
                    z3 = true;
                    break;
                case 29:
                    e3gVar.moveCursorLeft().selectMovement();
                    z3 = true;
                    break;
                case 30:
                    e3gVar.moveCursorRight().selectMovement();
                    z3 = true;
                    break;
                case 31:
                    e3gVar.moveCursorLeftByWord().selectMovement();
                    z3 = true;
                    break;
                case 32:
                    e3gVar.moveCursorRightByWord().selectMovement();
                    z3 = true;
                    break;
                case 33:
                    e3gVar.moveCursorPrevByParagraph().selectMovement();
                    z3 = true;
                    break;
                case 34:
                    e3gVar.moveCursorNextByParagraph().selectMovement();
                    z3 = true;
                    break;
                case 35:
                    e3gVar.moveCursorToLineStart().selectMovement();
                    z3 = true;
                    break;
                case 36:
                    e3gVar.moveCursorToLineEnd().selectMovement();
                    z3 = true;
                    break;
                case 37:
                    e3gVar.moveCursorToLineLeftSide().selectMovement();
                    z3 = true;
                    break;
                case 38:
                    e3gVar.moveCursorToLineRightSide().selectMovement();
                    z3 = true;
                    break;
                case 39:
                    e3gVar.moveCursorUpByLine().selectMovement();
                    z3 = true;
                    break;
                case 40:
                    e3gVar.moveCursorDownByLine().selectMovement();
                    z3 = true;
                    break;
                case 41:
                    e3gVar.moveCursorUpByPage().selectMovement();
                    z3 = true;
                    break;
                case 42:
                    e3gVar.moveCursorDownByPage().selectMovement();
                    z3 = true;
                    break;
                case 43:
                    e3gVar.moveCursorToHome().selectMovement();
                    z3 = true;
                    break;
                case 44:
                    e3gVar.moveCursorToEnd().selectMovement();
                    z3 = true;
                    break;
                case 45:
                    e3gVar.deselect();
                    z3 = true;
                    break;
                case 46:
                    sngVar.undo();
                    z3 = true;
                    break;
                case 47:
                    sngVar.redo();
                    z3 = true;
                    break;
                case 48:
                    ud8.showCharacterPalette();
                    z3 = true;
                    break;
                default:
                    z3 = true;
                    break;
            }
            if (!e6g.m1546equalsimpl0(e3gVar.m1520getSelectiond9O1mEE(), e3gVar.getInitialValue().m1756getSelectiond9O1mEE())) {
                sngVar.m4417selectCharsIn5zctL8(e3gVar.m1520getSelectiond9O1mEE());
            }
        }
        return z3;
    }

    /* JADX INFO: renamed from: onPreKeyEvent-MyFupTE */
    public boolean mo1906onPreKeyEventMyFupTE(@dza KeyEvent keyEvent, @dza sng sngVar, @dza n3g n3gVar, @dza cb6 cb6Var, @dza g8f g8fVar) {
        if (e6g.m1547getCollapsedimpl(sngVar.getVisualText().m1756getSelectiond9O1mEE()) || !ud8.m4655cancelsTextSelectionZmokQxo(keyEvent)) {
            return false;
        }
        n3gVar.deselect();
        return true;
    }
}
