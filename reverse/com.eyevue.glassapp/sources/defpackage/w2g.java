package defpackage;

import android.view.KeyEvent;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class w2g {
    public static final int m = 8;

    @dza
    public final dr8 a;

    @dza
    public final k3g b;

    @dza
    public final v3g c;
    public final boolean d;
    public final boolean e;

    @dza
    public final d6g f;

    @dza
    public final pib g;

    @k1b
    public final b1h h;

    @dza
    public final hi3 i;

    @dza
    public final he8 j;

    @dza
    public final gm6<v3g, u1h> k;
    public final int l;

    public static final class a extends ah8 implements gm6<v3g, u1h> {
        public static final a a = new a();

        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(v3g v3gVar) {
            invoke2(v3gVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza v3g v3gVar) {
        }
    }

    @p9f({"SMAP\nTextFieldKeyInput.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldKeyInput.kt\nandroidx/compose/foundation/text/TextFieldKeyInput$process$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,263:1\n1#2:264\n*E\n"})
    public static final class b extends ah8 implements gm6<f3g, u1h> {
        public final /* synthetic */ pd8 a;
        public final /* synthetic */ w2g b;
        public final /* synthetic */ gdd.a c;

        public static final class a extends ah8 implements gm6<f3g, u1h> {
            public static final a a = new a();

            public a() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(f3g f3gVar) {
                invoke2(f3gVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza f3g f3gVar) {
                f3gVar.moveCursorLeft();
            }
        }

        /* JADX INFO: renamed from: w2g$b$b, reason: collision with other inner class name */
        public static final class C0754b extends ah8 implements gm6<f3g, u1h> {
            public static final C0754b a = new C0754b();

            public C0754b() {
                super(1);
            }

            @Override // defpackage.gm6
            public /* bridge */ /* synthetic */ u1h invoke(f3g f3gVar) {
                invoke2(f3gVar);
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@dza f3g f3gVar) {
                f3gVar.moveCursorRight();
            }
        }

        public static final class c extends ah8 implements gm6<f3g, go4> {
            public static final c a = new c();

            public c() {
                super(1);
            }

            @Override // defpackage.gm6
            @k1b
            public final go4 invoke(@dza f3g f3gVar) {
                return new gy3(e6g.m1548getEndimpl(f3gVar.m3146getSelectiond9O1mEE()) - f3gVar.getPrecedingCharacterIndex(), 0);
            }
        }

        public static final class d extends ah8 implements gm6<f3g, go4> {
            public static final d a = new d();

            public d() {
                super(1);
            }

            @Override // defpackage.gm6
            @k1b
            public final go4 invoke(@dza f3g f3gVar) {
                int nextCharacterIndex = f3gVar.getNextCharacterIndex();
                if (nextCharacterIndex != -1) {
                    return new gy3(0, nextCharacterIndex - e6g.m1548getEndimpl(f3gVar.m3146getSelectiond9O1mEE()));
                }
                return null;
            }
        }

        public static final class e extends ah8 implements gm6<f3g, go4> {
            public static final e a = new e();

            public e() {
                super(1);
            }

            @Override // defpackage.gm6
            @k1b
            public final go4 invoke(@dza f3g f3gVar) {
                Integer previousWordOffset = f3gVar.getPreviousWordOffset();
                if (previousWordOffset == null) {
                    return null;
                }
                return new gy3(e6g.m1548getEndimpl(f3gVar.m3146getSelectiond9O1mEE()) - previousWordOffset.intValue(), 0);
            }
        }

        public static final class f extends ah8 implements gm6<f3g, go4> {
            public static final f a = new f();

            public f() {
                super(1);
            }

            @Override // defpackage.gm6
            @k1b
            public final go4 invoke(@dza f3g f3gVar) {
                Integer nextWordOffset = f3gVar.getNextWordOffset();
                if (nextWordOffset != null) {
                    return new gy3(0, nextWordOffset.intValue() - e6g.m1548getEndimpl(f3gVar.m3146getSelectiond9O1mEE()));
                }
                return null;
            }
        }

        public static final class g extends ah8 implements gm6<f3g, go4> {
            public static final g a = new g();

            public g() {
                super(1);
            }

            @Override // defpackage.gm6
            @k1b
            public final go4 invoke(@dza f3g f3gVar) {
                Integer lineStartByOffset = f3gVar.getLineStartByOffset();
                if (lineStartByOffset == null) {
                    return null;
                }
                return new gy3(e6g.m1548getEndimpl(f3gVar.m3146getSelectiond9O1mEE()) - lineStartByOffset.intValue(), 0);
            }
        }

        public static final class h extends ah8 implements gm6<f3g, go4> {
            public static final h a = new h();

            public h() {
                super(1);
            }

            @Override // defpackage.gm6
            @k1b
            public final go4 invoke(@dza f3g f3gVar) {
                Integer lineEndByOffset = f3gVar.getLineEndByOffset();
                if (lineEndByOffset != null) {
                    return new gy3(0, lineEndByOffset.intValue() - e6g.m1548getEndimpl(f3gVar.m3146getSelectiond9O1mEE()));
                }
                return null;
            }
        }

        public /* synthetic */ class i {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(pd8 pd8Var, w2g w2gVar, gdd.a aVar) {
            super(1);
            this.a = pd8Var;
            this.b = w2gVar;
            this.c = aVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(f3g f3gVar) {
            invoke2(f3gVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza f3g f3gVar) {
            v3g v3gVarUndo;
            v3g v3gVarRedo;
            switch (i.a[this.a.ordinal()]) {
                case 1:
                    this.b.getSelectionManager().copy$foundation_release(false);
                    break;
                case 2:
                    this.b.getSelectionManager().paste$foundation_release();
                    break;
                case 3:
                    this.b.getSelectionManager().cut$foundation_release();
                    break;
                case 4:
                    f3gVar.collapseLeftOr(a.a);
                    break;
                case 5:
                    f3gVar.collapseRightOr(C0754b.a);
                    break;
                case 6:
                    f3gVar.moveCursorLeftByWord();
                    break;
                case 7:
                    f3gVar.moveCursorRightByWord();
                    break;
                case 8:
                    f3gVar.moveCursorPrevByParagraph();
                    break;
                case 9:
                    f3gVar.moveCursorNextByParagraph();
                    break;
                case 10:
                    f3gVar.moveCursorUpByLine();
                    break;
                case 11:
                    f3gVar.moveCursorDownByLine();
                    break;
                case 12:
                    f3gVar.moveCursorUpByPage();
                    break;
                case 13:
                    f3gVar.moveCursorDownByPage();
                    break;
                case 14:
                    f3gVar.moveCursorToLineStart();
                    break;
                case 15:
                    f3gVar.moveCursorToLineEnd();
                    break;
                case 16:
                    f3gVar.moveCursorToLineLeftSide();
                    break;
                case 17:
                    f3gVar.moveCursorToLineRightSide();
                    break;
                case 18:
                    f3gVar.moveCursorToHome();
                    break;
                case 19:
                    f3gVar.moveCursorToEnd();
                    break;
                case 20:
                    List<go4> listDeleteIfSelectedOr = f3gVar.deleteIfSelectedOr(c.a);
                    if (listDeleteIfSelectedOr != null) {
                        this.b.apply(listDeleteIfSelectedOr);
                    }
                    break;
                case 21:
                    List<go4> listDeleteIfSelectedOr2 = f3gVar.deleteIfSelectedOr(d.a);
                    if (listDeleteIfSelectedOr2 != null) {
                        this.b.apply(listDeleteIfSelectedOr2);
                    }
                    break;
                case 22:
                    List<go4> listDeleteIfSelectedOr3 = f3gVar.deleteIfSelectedOr(e.a);
                    if (listDeleteIfSelectedOr3 != null) {
                        this.b.apply(listDeleteIfSelectedOr3);
                    }
                    break;
                case 23:
                    List<go4> listDeleteIfSelectedOr4 = f3gVar.deleteIfSelectedOr(f.a);
                    if (listDeleteIfSelectedOr4 != null) {
                        this.b.apply(listDeleteIfSelectedOr4);
                    }
                    break;
                case 24:
                    List<go4> listDeleteIfSelectedOr5 = f3gVar.deleteIfSelectedOr(g.a);
                    if (listDeleteIfSelectedOr5 != null) {
                        this.b.apply(listDeleteIfSelectedOr5);
                    }
                    break;
                case 25:
                    List<go4> listDeleteIfSelectedOr6 = f3gVar.deleteIfSelectedOr(h.a);
                    if (listDeleteIfSelectedOr6 != null) {
                        this.b.apply(listDeleteIfSelectedOr6);
                    }
                    break;
                case 26:
                    if (!this.b.getSingleLine()) {
                        this.b.apply(new ec2("\n", 1));
                    } else {
                        this.b.getState().getOnImeActionPerformed().invoke(sj7.m4342boximpl(this.b.l));
                    }
                    break;
                case 27:
                    if (!this.b.getSingleLine()) {
                        this.b.apply(new ec2("\t", 1));
                    } else {
                        this.c.a = false;
                    }
                    break;
                case 28:
                    f3gVar.selectAll();
                    break;
                case 29:
                    f3gVar.moveCursorLeft().selectMovement();
                    break;
                case 30:
                    f3gVar.moveCursorRight().selectMovement();
                    break;
                case 31:
                    f3gVar.moveCursorLeftByWord().selectMovement();
                    break;
                case 32:
                    f3gVar.moveCursorRightByWord().selectMovement();
                    break;
                case 33:
                    f3gVar.moveCursorPrevByParagraph().selectMovement();
                    break;
                case 34:
                    f3gVar.moveCursorNextByParagraph().selectMovement();
                    break;
                case 35:
                    f3gVar.moveCursorToLineStart().selectMovement();
                    break;
                case 36:
                    f3gVar.moveCursorToLineEnd().selectMovement();
                    break;
                case 37:
                    f3gVar.moveCursorToLineLeftSide().selectMovement();
                    break;
                case 38:
                    f3gVar.moveCursorToLineRightSide().selectMovement();
                    break;
                case 39:
                    f3gVar.moveCursorUpByLine().selectMovement();
                    break;
                case 40:
                    f3gVar.moveCursorDownByLine().selectMovement();
                    break;
                case 41:
                    f3gVar.moveCursorUpByPage().selectMovement();
                    break;
                case 42:
                    f3gVar.moveCursorDownByPage().selectMovement();
                    break;
                case 43:
                    f3gVar.moveCursorToHome().selectMovement();
                    break;
                case 44:
                    f3gVar.moveCursorToEnd().selectMovement();
                    break;
                case 45:
                    f3gVar.deselect();
                    break;
                case 46:
                    b1h undoManager = this.b.getUndoManager();
                    if (undoManager != null) {
                        undoManager.makeSnapshot(f3gVar.getValue());
                    }
                    b1h undoManager2 = this.b.getUndoManager();
                    if (undoManager2 != null && (v3gVarUndo = undoManager2.undo()) != null) {
                        this.b.k.invoke(v3gVarUndo);
                        break;
                    }
                    break;
                case 47:
                    b1h undoManager3 = this.b.getUndoManager();
                    if (undoManager3 != null && (v3gVarRedo = undoManager3.redo()) != null) {
                        this.b.k.invoke(v3gVarRedo);
                        break;
                    }
                    break;
                case 48:
                    ud8.showCharacterPalette();
                    break;
            }
        }
    }

    public /* synthetic */ w2g(dr8 dr8Var, k3g k3gVar, v3g v3gVar, boolean z, boolean z2, d6g d6gVar, pib pibVar, b1h b1hVar, hi3 hi3Var, he8 he8Var, gm6 gm6Var, int i, oo3 oo3Var) {
        this(dr8Var, k3gVar, v3gVar, z, z2, d6gVar, pibVar, b1hVar, hi3Var, he8Var, gm6Var, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void apply(List<? extends go4> list) {
        jo4 processor = this.a.getProcessor();
        List<? extends go4> mutableList = d92.toMutableList((Collection) list);
        mutableList.add(0, new cl5());
        this.k.invoke(processor.apply(mutableList));
    }

    private final void commandExecutionContext(gm6<? super f3g, u1h> gm6Var) {
        f3g f3gVar = new f3g(this.c, this.g, this.a.getLayoutResult(), this.f);
        gm6Var.invoke(f3gVar);
        if (e6g.m1546equalsimpl0(f3gVar.m3146getSelectiond9O1mEE(), this.c.m4833getSelectiond9O1mEE()) && t08.areEqual(f3gVar.getAnnotatedString(), this.c.getAnnotatedString())) {
            return;
        }
        this.k.invoke(f3gVar.getValue());
    }

    /* JADX INFO: renamed from: typedCommand-ZmokQxo, reason: not valid java name */
    private final ec2 m4998typedCommandZmokQxo(KeyEvent keyEvent) {
        Integer numM2182consumeZmokQxo;
        if (y2g.m5357isTypedEventZmokQxo(keyEvent) && (numM2182consumeZmokQxo = this.i.m2182consumeZmokQxo(keyEvent)) != null) {
            return new ec2(ikf.appendCodePointX(new StringBuilder(), numM2182consumeZmokQxo.intValue()).toString(), 1);
        }
        return null;
    }

    public final boolean getEditable() {
        return this.d;
    }

    @dza
    public final pib getOffsetMapping() {
        return this.g;
    }

    @dza
    public final d6g getPreparedSelectionState() {
        return this.f;
    }

    @dza
    public final k3g getSelectionManager() {
        return this.b;
    }

    public final boolean getSingleLine() {
        return this.e;
    }

    @dza
    public final dr8 getState() {
        return this.a;
    }

    @k1b
    public final b1h getUndoManager() {
        return this.h;
    }

    @dza
    public final v3g getValue() {
        return this.c;
    }

    /* JADX INFO: renamed from: process-ZmokQxo, reason: not valid java name */
    public final boolean m4999processZmokQxo(@dza KeyEvent keyEvent) {
        pd8 pd8VarMo2168mapZmokQxo;
        ec2 ec2VarM4998typedCommandZmokQxo = m4998typedCommandZmokQxo(keyEvent);
        if (ec2VarM4998typedCommandZmokQxo != null) {
            if (!this.d) {
                return false;
            }
            apply(ec2VarM4998typedCommandZmokQxo);
            this.f.resetCachedX();
            return true;
        }
        if (!vd8.m4838equalsimpl0(wd8.m5025getTypeZmokQxo(keyEvent), vd8.b.m4842getKeyDownCS__XNY()) || (pd8VarMo2168mapZmokQxo = this.j.mo2168mapZmokQxo(keyEvent)) == null || (pd8VarMo2168mapZmokQxo.getEditsText() && !this.d)) {
            return false;
        }
        gdd.a aVar = new gdd.a();
        aVar.a = true;
        commandExecutionContext(new b(pd8VarMo2168mapZmokQxo, this, aVar));
        b1h b1hVar = this.h;
        if (b1hVar != null) {
            b1hVar.forceNextSnapshot();
        }
        return aVar.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private w2g(dr8 dr8Var, k3g k3gVar, v3g v3gVar, boolean z, boolean z2, d6g d6gVar, pib pibVar, b1h b1hVar, hi3 hi3Var, he8 he8Var, gm6<? super v3g, u1h> gm6Var, int i) {
        this.a = dr8Var;
        this.b = k3gVar;
        this.c = v3gVar;
        this.d = z;
        this.e = z2;
        this.f = d6gVar;
        this.g = pibVar;
        this.h = b1hVar;
        this.i = hi3Var;
        this.j = he8Var;
        this.k = gm6Var;
        this.l = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void apply(go4 go4Var) {
        apply(s82.listOf(go4Var));
    }

    public /* synthetic */ w2g(dr8 dr8Var, k3g k3gVar, v3g v3gVar, boolean z, boolean z2, d6g d6gVar, pib pibVar, b1h b1hVar, hi3 hi3Var, he8 he8Var, gm6 gm6Var, int i, int i2, oo3 oo3Var) {
        this(dr8Var, k3gVar, (i2 & 4) != 0 ? new v3g((String) null, 0L, (e6g) null, 7, (oo3) null) : v3gVar, (i2 & 8) != 0 ? true : z, (i2 & 16) != 0 ? false : z2, d6gVar, (i2 & 64) != 0 ? pib.a.getIdentity() : pibVar, (i2 & 128) != 0 ? null : b1hVar, hi3Var, (i2 & 512) != 0 ? je8.getPlatformDefaultKeyMapping() : he8Var, (i2 & 1024) != 0 ? a.a : gm6Var, i, null);
    }
}
