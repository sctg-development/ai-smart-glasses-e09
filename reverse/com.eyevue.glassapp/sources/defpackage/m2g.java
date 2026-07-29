package defpackage;

import android.view.KeyEvent;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nTextFieldDecoratorModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDecoratorModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldState\n+ 4 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n*L\n1#1,768:1\n1#2:769\n314#3,6:770\n323#3:791\n261#4,15:776\n*S KotlinDebug\n*F\n+ 1 TextFieldDecoratorModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode\n*L\n619#1:770,6\n619#1:791\n619#1:776,15\n*E\n"})
public final class m2g extends ex3 implements sgc, qee, ob6, va6, cv6, wkc, fe8, sn2, aha, zgb, ni8 {
    public static final int C1 = 8;

    @k1b
    public s68 A1;

    @dza
    public final dm6<cad> B1;

    @dza
    public sng g1;

    @dza
    public h5g h1;

    @dza
    public n3g i1;

    @k1b
    public nr7 j1;
    public boolean k1;
    public boolean l1;

    @k1b
    public ye8 m1;
    public boolean n1;

    @dza
    public voa o1;

    @k1b
    public fqa<u1h> p1;

    @dza
    public final snf r1;

    @k1b
    public g97.a s1;

    @dza
    public ef8 u1;
    public boolean v1;

    @k1b
    public vsh w1;

    @k1b
    public s68 x1;

    @dza
    public final u2g y1;

    @dza
    public final r z1;

    @dza
    public final asf q1 = (asf) a(zrf.SuspendingPointerInputModifierNode(new w(null)));

    @dza
    public final jg4 t1 = (jg4) a(p2g.textFieldDragAndDropNode(new k(), new l(), new m(), (72 & 8) != 0 ? null : null, (72 & 16) != 0 ? null : new n(), (72 & 32) != 0 ? null : new o(), (72 & 64) != 0 ? null : null, (72 & 128) != 0 ? null : new p(), (72 & 256) != 0 ? null : new q()));

    public static final class a extends ah8 implements dm6<Boolean> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            m2g.this.getTextFieldSelectionState().paste();
            return Boolean.TRUE;
        }
    }

    @p9f({"SMAP\nTextFieldDecoratorModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDecoratorModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode$applySemantics$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,768:1\n1#2:769\n*E\n"})
    public static final class b extends ah8 implements gm6<List<d5g>, Boolean> {
        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza List<d5g> list) {
            d5g layoutResult = m2g.this.getTextLayoutState().getLayoutResult();
            return Boolean.valueOf(layoutResult != null ? list.add(layoutResult) : false);
        }
    }

    public static final class c extends ah8 implements gm6<iz, Boolean> {
        public c() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza iz izVar) {
            if (!m2g.this.getEditable()) {
                return Boolean.FALSE;
            }
            m2g.this.getTextFieldState().replaceAll(izVar);
            return Boolean.TRUE;
        }
    }

    public static final class d extends ah8 implements gm6<iz, Boolean> {
        public d() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final Boolean invoke(@dza iz izVar) {
            if (!m2g.this.getEditable()) {
                return Boolean.FALSE;
            }
            sng.replaceSelectedText$default(m2g.this.getTextFieldState(), izVar, true, null, 4, null);
            return Boolean.TRUE;
        }
    }

    public static final class e extends ah8 implements an6<Integer, Integer, Boolean, Boolean> {
        public e() {
            super(3);
        }

        @Override // defpackage.an6
        public /* bridge */ /* synthetic */ Boolean invoke(Integer num, Integer num2, Boolean bool) {
            return invoke(num.intValue(), num2.intValue(), bool.booleanValue());
        }

        @dza
        public final Boolean invoke(int i, int i2, boolean z) {
            f2g untransformedText = z ? m2g.this.getTextFieldState().getUntransformedText() : m2g.this.getTextFieldState().getVisualText();
            long jM1756getSelectiond9O1mEE = untransformedText.m1756getSelectiond9O1mEE();
            if (!m2g.this.getEnabled() || Math.min(i, i2) < 0 || Math.max(i, i2) > untransformedText.length()) {
                return Boolean.FALSE;
            }
            if (i == e6g.m1553getStartimpl(jM1756getSelectiond9O1mEE) && i2 == e6g.m1548getEndimpl(jM1756getSelectiond9O1mEE)) {
                return Boolean.TRUE;
            }
            long jTextRange = f6g.TextRange(i, i2);
            if (z || i == i2) {
                m2g.this.getTextFieldSelectionState().updateTextToolbarState(w6g.None);
            } else {
                m2g.this.getTextFieldSelectionState().updateTextToolbarState(w6g.Selection);
            }
            if (z) {
                m2g.this.getTextFieldState().m4418selectUntransformedCharsIn5zctL8(jTextRange);
            } else {
                m2g.this.getTextFieldState().m4417selectCharsIn5zctL8(jTextRange);
            }
            return Boolean.TRUE;
        }
    }

    public static final class f extends ah8 implements dm6<Boolean> {
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i) {
            super(0);
            this.b = i;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            m2g.this.m3213onImeActionPerformedKlQnJC8(this.b);
            return Boolean.TRUE;
        }
    }

    public static final class g extends ah8 implements dm6<Boolean> {
        public g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            if (!m2g.this.isFocused()) {
                androidx.compose.ui.focus.n.requestFocus(m2g.this);
            } else if (!m2g.this.getReadOnly()) {
                m2g.this.requireKeyboardController().show();
            }
            return Boolean.TRUE;
        }
    }

    public static final class h extends ah8 implements dm6<Boolean> {
        public h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            if (!m2g.this.isFocused()) {
                androidx.compose.ui.focus.n.requestFocus(m2g.this);
            }
            m2g.this.getTextFieldSelectionState().updateTextToolbarState(w6g.Selection);
            return Boolean.TRUE;
        }
    }

    public static final class i extends ah8 implements dm6<Boolean> {
        public i() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            n3g.copy$default(m2g.this.getTextFieldSelectionState(), false, 1, null);
            return Boolean.TRUE;
        }
    }

    public static final class j extends ah8 implements dm6<Boolean> {
        public j() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            m2g.this.getTextFieldSelectionState().cut();
            return Boolean.TRUE;
        }
    }

    public static final class k extends ah8 implements dm6<Set<? extends v9a>> {
        public k() {
            super(0);
        }

        @Override // defpackage.dm6
        @dza
        public final Set<? extends v9a> invoke() {
            return ead.getReceiveContentConfiguration(m2g.this) != null ? l2g.b : l2g.a;
        }
    }

    @p9f({"SMAP\nTextFieldDecoratorModifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldDecoratorModifier.kt\nandroidx/compose/foundation/text/input/internal/TextFieldDecoratorModifierNode$dragAndDropNode$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,768:1\n1#2:769\n*E\n"})
    public static final class l extends ah8 implements wm6<j22, l22, Boolean> {
        public l() {
            super(2);
        }

        @Override // defpackage.wm6
        @dza
        public final Boolean invoke(@dza j22 j22Var, @dza l22 l22Var) {
            j22 clipEntry;
            m2g.this.emitDragExitEvent();
            m2g.this.getTextFieldSelectionState().clearHandleDragging();
            String plainText = cng.readPlainText(j22Var);
            cad receiveContentConfiguration = ead.getReceiveContentConfiguration(m2g.this);
            if (receiveContentConfiguration != null) {
                bng bngVarOnReceive = receiveContentConfiguration.getReceiveContentListener().onReceive(new bng(j22Var, l22Var, bng.a.b.m920getDragAndDropkB6V9T0(), null, 8, null));
                plainText = (bngVarOnReceive == null || (clipEntry = bngVarOnReceive.getClipEntry()) == null) ? null : cng.readPlainText(clipEntry);
            }
            String str = plainText;
            if (str != null) {
                sng.replaceSelectedText$default(m2g.this.getTextFieldState(), str, false, null, 6, null);
            }
            return Boolean.TRUE;
        }
    }

    public static final class m extends ah8 implements gm6<hg4, u1h> {
        public m() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(hg4 hg4Var) {
            invoke2(hg4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza hg4 hg4Var) {
            if (ead.getReceiveContentConfiguration(m2g.this) != null) {
                ng4.dragAndDropRequestPermission(m2g.this, hg4Var);
            }
        }
    }

    public static final class n extends ah8 implements gm6<hg4, u1h> {
        public n() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(hg4 hg4Var) {
            invoke2(hg4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza hg4 hg4Var) {
            had receiveContentListener;
            m2g m2gVar = m2g.this;
            g97.a aVar = new g97.a();
            m2g.this.getInteractionSource().tryEmit(aVar);
            m2gVar.s1 = aVar;
            cad receiveContentConfiguration = ead.getReceiveContentConfiguration(m2g.this);
            if (receiveContentConfiguration == null || (receiveContentListener = receiveContentConfiguration.getReceiveContentListener()) == null) {
                return;
            }
            receiveContentListener.onDragEnter();
        }
    }

    public static final class o extends ah8 implements gm6<kib, u1h> {
        public o() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(kib kibVar) {
            m3214invokek4lQ0M(kibVar.m2909unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-k-4lQ0M, reason: not valid java name */
        public final void m3214invokek4lQ0M(long j) {
            long jM2260fromWindowToDecorationUv8p0NA = i5g.m2260fromWindowToDecorationUv8p0NA(m2g.this.getTextLayoutState(), j);
            m2g.this.getTextFieldState().m4417selectCharsIn5zctL8(f6g.TextRange(h5g.m2131getOffsetForPosition3MmeM6k$default(m2g.this.getTextLayoutState(), jM2260fromWindowToDecorationUv8p0NA, false, 2, null)));
            m2g.this.getTextFieldSelectionState().m3347updateHandleDraggingUv8p0NA(s17.Cursor, jM2260fromWindowToDecorationUv8p0NA);
        }
    }

    public static final class p extends ah8 implements gm6<hg4, u1h> {
        public p() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(hg4 hg4Var) {
            invoke2(hg4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza hg4 hg4Var) {
            had receiveContentListener;
            m2g.this.emitDragExitEvent();
            m2g.this.getTextFieldSelectionState().clearHandleDragging();
            cad receiveContentConfiguration = ead.getReceiveContentConfiguration(m2g.this);
            if (receiveContentConfiguration == null || (receiveContentListener = receiveContentConfiguration.getReceiveContentListener()) == null) {
                return;
            }
            receiveContentListener.onDragExit();
        }
    }

    public static final class q extends ah8 implements gm6<hg4, u1h> {
        public q() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(hg4 hg4Var) {
            invoke2(hg4Var);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza hg4 hg4Var) {
            m2g.this.emitDragExitEvent();
        }
    }

    public static final class r implements af8 {
        public r() {
        }

        private final cb6 getFocusManager() {
            return (cb6) tn2.currentValueOf(m2g.this, yn2.getLocalFocusManager());
        }

        @Override // defpackage.af8
        /* JADX INFO: renamed from: defaultKeyboardAction-KlQnJC8 */
        public void mo120defaultKeyboardActionKlQnJC8(int i) {
            sj7.a aVar = sj7.b;
            if (sj7.m4345equalsimpl0(i, aVar.m4361getNexteUduSuo())) {
                getFocusManager().mo480moveFocus3ESFkO8(androidx.compose.ui.focus.c.b.m499getNextdhqQ8s());
            } else if (sj7.m4345equalsimpl0(i, aVar.m4363getPreviouseUduSuo())) {
                getFocusManager().mo480moveFocus3ESFkO8(androidx.compose.ui.focus.c.b.m500getPreviousdhqQ8s());
            } else if (sj7.m4345equalsimpl0(i, aVar.m4359getDoneeUduSuo())) {
                m2g.this.requireKeyboardController().hide();
            }
        }
    }

    @si3(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$onFocusChange$1", f = "TextFieldDecoratorModifier.kt", i = {}, l = {634}, m = "invokeSuspend", n = {}, s = {})
    public static final class s extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;

        public s(uy2<? super s> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return m2g.this.new s(uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((s) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                n3g textFieldSelectionState = m2g.this.getTextFieldSelectionState();
                this.a = 1;
                if (textFieldSelectionState.observeChanges(this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    public static final class t extends ah8 implements dm6<u1h> {
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public t(int i) {
            super(0);
            this.b = i;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            m2g.this.z1.mo120defaultKeyboardActionKlQnJC8(this.b);
        }
    }

    public static final class u extends ah8 implements dm6<u1h> {
        public u() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            m2g m2gVar = m2g.this;
            m2gVar.m3213onImeActionPerformedKlQnJC8(m2gVar.getKeyboardOptions().m1674getImeActionOrDefaulteUduSuo$foundation_release());
        }
    }

    public static final class v extends ah8 implements dm6<u1h> {
        public v() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            m2g m2gVar = m2g.this;
            m2gVar.w1 = (vsh) tn2.currentValueOf(m2gVar, yn2.getLocalWindowInfo());
            m2g.this.onFocusChange();
        }
    }

    @si3(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1", f = "TextFieldDecoratorModifier.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {})
    public static final class w extends yrf implements wm6<zkc, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;

        @si3(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1", f = "TextFieldDecoratorModifier.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ m2g c;
            public final /* synthetic */ zkc d;

            /* JADX INFO: renamed from: m2g$w$a$a, reason: collision with other inner class name */
            @si3(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$1", f = "TextFieldDecoratorModifier.kt", i = {}, l = {208}, m = "invokeSuspend", n = {}, s = {})
            public static final class C0524a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ n3g b;
                public final /* synthetic */ zkc c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0524a(n3g n3gVar, zkc zkcVar, uy2<? super C0524a> uy2Var) {
                    super(2, uy2Var);
                    this.b = n3gVar;
                    this.c = zkcVar;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new C0524a(this.b, this.c, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((C0524a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        n3g n3gVar = this.b;
                        zkc zkcVar = this.c;
                        this.a = 1;
                        if (n3gVar.detectTouchMode(zkcVar, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    return u1h.a;
                }
            }

            @si3(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$2", f = "TextFieldDecoratorModifier.kt", i = {}, l = {211}, m = "invokeSuspend", n = {}, s = {})
            public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ m2g b;
                public final /* synthetic */ n3g c;
                public final /* synthetic */ zkc d;
                public final /* synthetic */ dm6<u1h> e;

                /* JADX INFO: renamed from: m2g$w$a$b$a, reason: collision with other inner class name */
                public static final class C0525a extends ah8 implements dm6<u1h> {
                    public final /* synthetic */ m2g a;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C0525a(m2g m2gVar) {
                        super(0);
                        this.a = m2gVar;
                    }

                    @Override // defpackage.dm6
                    public /* bridge */ /* synthetic */ u1h invoke() {
                        invoke2();
                        return u1h.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        if (this.a.A1 != null) {
                            this.a.requireKeyboardController().show();
                        } else {
                            this.a.startInputSession(true);
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(m2g m2gVar, n3g n3gVar, zkc zkcVar, dm6<u1h> dm6Var, uy2<? super b> uy2Var) {
                    super(2, uy2Var);
                    this.b = m2gVar;
                    this.c = n3gVar;
                    this.d = zkcVar;
                    this.e = dm6Var;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new b(this.b, this.c, this.d, this.e, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((b) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        voa interactionSource = this.b.getInteractionSource();
                        n3g n3gVar = this.c;
                        zkc zkcVar = this.d;
                        dm6<u1h> dm6Var = this.e;
                        C0525a c0525a = new C0525a(this.b);
                        this.a = 1;
                        if (n3gVar.detectTextFieldTapGestures(zkcVar, interactionSource, dm6Var, c0525a, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    return u1h.a;
                }
            }

            @si3(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$pointerInputNode$1$1$1$3", f = "TextFieldDecoratorModifier.kt", i = {}, l = {225}, m = "invokeSuspend", n = {}, s = {})
            public static final class c extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
                public int a;
                public final /* synthetic */ n3g b;
                public final /* synthetic */ zkc c;
                public final /* synthetic */ dm6<u1h> d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(n3g n3gVar, zkc zkcVar, dm6<u1h> dm6Var, uy2<? super c> uy2Var) {
                    super(2, uy2Var);
                    this.b = n3gVar;
                    this.c = zkcVar;
                    this.d = dm6Var;
                }

                @Override // defpackage.wo0
                @dza
                public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                    return new c(this.b, this.c, this.d, uy2Var);
                }

                @Override // defpackage.wm6
                @k1b
                public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                    return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
                }

                @Override // defpackage.wo0
                @k1b
                public final Object invokeSuspend(@dza Object obj) {
                    Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                    int i = this.a;
                    if (i == 0) {
                        opd.throwOnFailure(obj);
                        n3g n3gVar = this.b;
                        zkc zkcVar = this.c;
                        dm6<u1h> dm6Var = this.d;
                        this.a = 1;
                        if (n3gVar.textFieldSelectionGestures(zkcVar, dm6Var, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    return u1h.a;
                }
            }

            public static final class d extends ah8 implements dm6<u1h> {
                public final /* synthetic */ n3g a;
                public final /* synthetic */ m2g b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(n3g n3gVar, m2g m2gVar) {
                    super(0);
                    this.a = n3gVar;
                    this.b = m2gVar;
                }

                @Override // defpackage.dm6
                public /* bridge */ /* synthetic */ u1h invoke() {
                    invoke2();
                    return u1h.a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    if (this.a.isFocused()) {
                        return;
                    }
                    androidx.compose.ui.focus.n.requestFocus(this.b);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(m2g m2gVar, zkc zkcVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = m2gVar;
                this.d = zkcVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                a aVar = new a(this.c, this.d, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                w08.getCOROUTINE_SUSPENDED();
                if (this.a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
                r13 r13Var = (r13) this.b;
                n3g textFieldSelectionState = this.c.getTextFieldSelectionState();
                m2g m2gVar = this.c;
                zkc zkcVar = this.d;
                d dVar = new d(textFieldSelectionState, m2gVar);
                v13 v13Var = v13.UNDISPATCHED;
                of1.launch$default(r13Var, null, v13Var, new C0524a(textFieldSelectionState, zkcVar, null), 1, null);
                of1.launch$default(r13Var, null, v13Var, new b(m2gVar, textFieldSelectionState, zkcVar, dVar, null), 1, null);
                of1.launch$default(r13Var, null, v13Var, new c(textFieldSelectionState, zkcVar, dVar, null), 1, null);
                return u1h.a;
            }
        }

        public w(uy2<? super w> uy2Var) {
            super(2, uy2Var);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            w wVar = m2g.this.new w(uy2Var);
            wVar.b = obj;
            return wVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza zkc zkcVar, @k1b uy2<? super u1h> uy2Var) {
            return ((w) create(zkcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                a aVar = new a(m2g.this, (zkc) this.b, null);
                this.a = 1;
                if (s13.coroutineScope(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    public static final class x extends ah8 implements dm6<cad> {
        public x() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @k1b
        public final cad invoke() {
            return ead.getReceiveContentConfiguration(m2g.this);
        }
    }

    @si3(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1", f = "TextFieldDecoratorModifier.kt", i = {}, l = {svg.h.q}, m = "invokeSuspend", n = {}, s = {})
    public static final class y extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
        public int a;
        public final /* synthetic */ cad c;

        @si3(c = "androidx.compose.foundation.text.input.internal.TextFieldDecoratorModifierNode$startInputSession$1$1", f = "TextFieldDecoratorModifier.kt", i = {}, l = {708}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<wgc, uy2<?>, Object> {
            public int a;
            public /* synthetic */ Object b;
            public final /* synthetic */ m2g c;
            public final /* synthetic */ cad d;

            /* JADX INFO: renamed from: m2g$y$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C0526a extends eo6 implements gm6<sj7, u1h> {
                public C0526a(Object obj) {
                    super(1, obj, m2g.class, "onImeActionPerformed", "onImeActionPerformed-KlQnJC8(I)V", 0);
                }

                @Override // defpackage.gm6
                public /* bridge */ /* synthetic */ u1h invoke(sj7 sj7Var) {
                    m3215invokeKlQnJC8(sj7Var.m4348unboximpl());
                    return u1h.a;
                }

                /* JADX INFO: renamed from: invoke-KlQnJC8, reason: not valid java name */
                public final void m3215invokeKlQnJC8(int i) {
                    ((m2g) this.receiver).m3213onImeActionPerformedKlQnJC8(i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(m2g m2gVar, cad cadVar, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.c = m2gVar;
                this.d = cadVar;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                a aVar = new a(this.c, this.d, uy2Var);
                aVar.b = obj;
                return aVar;
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza wgc wgcVar, @k1b uy2<?> uy2Var) {
                return ((a) create(wgcVar, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    wgc wgcVar = (wgc) this.b;
                    sng textFieldState = this.c.getTextFieldState();
                    h5g textLayoutState = this.c.getTextLayoutState();
                    tj7 imeOptions$foundation_release = this.c.getKeyboardOptions().toImeOptions$foundation_release(this.c.getSingleLine());
                    cad cadVar = this.d;
                    C0526a c0526a = new C0526a(this.c);
                    fqa stylusHandwritingTrigger = this.c.getStylusHandwritingTrigger();
                    bgh bghVar = (bgh) tn2.currentValueOf(this.c, yn2.getLocalViewConfiguration());
                    this.a = 1;
                    if (hv.platformSpecificTextInputSession(wgcVar, textFieldState, textLayoutState, imeOptions$foundation_release, cadVar, c0526a, stylusHandwritingTrigger, bghVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    opd.throwOnFailure(obj);
                }
                throw new bg8();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(cad cadVar, uy2<? super y> uy2Var) {
            super(2, uy2Var);
            this.c = cadVar;
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            return m2g.this.new y(this.c, uy2Var);
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
            return ((y) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                m2g m2gVar = m2g.this;
                a aVar = new a(m2gVar, this.c, null);
                this.a = 1;
                if (tgc.establishTextInputSession(m2gVar, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            throw new bg8();
        }
    }

    public static final class z extends ah8 implements dm6<Boolean> {
        public final /* synthetic */ ef8 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(ef8 ef8Var) {
            super(0);
            this.b = ef8Var;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            fqa stylusHandwritingTrigger;
            if (!m2g.this.isFocused()) {
                androidx.compose.ui.focus.n.requestFocus(m2g.this);
            }
            int iM1675getKeyboardTypePjHm6EE = this.b.m1675getKeyboardTypePjHm6EE();
            ff8.a aVar = ff8.b;
            if (!ff8.m1795equalsimpl0(iM1675getKeyboardTypePjHm6EE, aVar.m1814getPasswordPjHm6EE()) && !ff8.m1795equalsimpl0(this.b.m1675getKeyboardTypePjHm6EE(), aVar.m1813getNumberPasswordPjHm6EE()) && (stylusHandwritingTrigger = m2g.this.getStylusHandwritingTrigger()) != null) {
                stylusHandwritingTrigger.tryEmit(u1h.a);
            }
            return Boolean.TRUE;
        }
    }

    public m2g(@dza sng sngVar, @dza h5g h5gVar, @dza n3g n3gVar, @k1b nr7 nr7Var, boolean z2, boolean z3, @dza ef8 ef8Var, @k1b ye8 ye8Var, boolean z4, @dza voa voaVar) {
        this.g1 = sngVar;
        this.h1 = h5gVar;
        this.i1 = n3gVar;
        this.j1 = nr7Var;
        this.k1 = z2;
        this.l1 = z3;
        this.m1 = ye8Var;
        this.n1 = z4;
        this.o1 = voaVar;
        this.r1 = (snf) a(new snf(new z(ef8Var)));
        nr7 nr7Var2 = this.j1;
        this.u1 = ef8Var.fillUnspecifiedValuesWith$foundation_release(nr7Var2 != null ? nr7Var2.getKeyboardOptions() : null);
        this.y1 = v2g.createTextFieldKeyEventHandler();
        this.z1 = new r();
        this.B1 = new x();
    }

    private final void disposeInputSession() {
        s68 s68Var = this.A1;
        if (s68Var != null) {
            s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
        }
        this.A1 = null;
        fqa<u1h> stylusHandwritingTrigger = getStylusHandwritingTrigger();
        if (stylusHandwritingTrigger != null) {
            stylusHandwritingTrigger.resetReplayCache();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitDragExitEvent() {
        g97.a aVar = this.s1;
        if (aVar != null) {
            this.o1.tryEmit(new g97.b(aVar));
            this.s1 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getEditable() {
        return this.k1 && !this.l1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final fqa<u1h> getStylusHandwritingTrigger() {
        fqa<u1h> fqaVar = this.p1;
        if (fqaVar != null) {
            return fqaVar;
        }
        if (!unf.isStylusHandwritingSupported()) {
            return null;
        }
        fqa<u1h> fqaVarMutableSharedFlow$default = vqe.MutableSharedFlow$default(1, 0, pe1.DROP_LATEST, 2, null);
        this.p1 = fqaVarMutableSharedFlow$default;
        return fqaVarMutableSharedFlow$default;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isFocused() {
        vsh vshVar = this.w1;
        return this.v1 && (vshVar != null && vshVar.isWindowFocused());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFocusChange() {
        this.i1.setFocused(isFocused());
        if (isFocused() && this.x1 == null) {
            this.x1 = of1.launch$default(getCoroutineScope(), null, null, new s(null), 3, null);
        } else {
            if (isFocused()) {
                return;
            }
            s68 s68Var = this.x1;
            if (s68Var != null) {
                s68.a.cancel$default(s68Var, (CancellationException) null, 1, (Object) null);
            }
            this.x1 = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onImeActionPerformed-KlQnJC8, reason: not valid java name */
    public final void m3213onImeActionPerformedKlQnJC8(int i2) {
        ye8 ye8Var;
        sj7.a aVar = sj7.b;
        if (sj7.m4345equalsimpl0(i2, aVar.m4362getNoneeUduSuo()) || sj7.m4345equalsimpl0(i2, aVar.m4358getDefaulteUduSuo()) || (ye8Var = this.m1) == null) {
            this.z1.mo120defaultKeyboardActionKlQnJC8(i2);
        } else if (ye8Var != null) {
            ye8Var.onKeyboardAction(new t(i2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final g8f requireKeyboardController() {
        g8f g8fVar = (g8f) tn2.currentValueOf(this, yn2.getLocalSoftwareKeyboardController());
        if (g8fVar != null) {
            return g8fVar;
        }
        throw new IllegalStateException("No software keyboard controller");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startInputSession(boolean z2) {
        if (z2 || this.u1.getShowKeyboardOnFocusOrDefault$foundation_release()) {
            this.A1 = of1.launch$default(getCoroutineScope(), null, null, new y(ead.getReceiveContentConfiguration(this), null), 3, null);
        }
    }

    @Override // defpackage.qee
    public void applySemantics(@dza dfe dfeVar) {
        f2g outputText = this.g1.getOutputText();
        long jM1756getSelectiond9O1mEE = outputText.m1756getSelectiond9O1mEE();
        afe.setEditableText(dfeVar, new iz(outputText.toString(), null, null, 6, null));
        afe.m128setTextSelectionRangeFDrldGo(dfeVar, jM1756getSelectiond9O1mEE);
        if (!this.k1) {
            afe.disabled(dfeVar);
        }
        afe.setEditable(dfeVar, getEditable());
        afe.getTextLayoutResult$default(dfeVar, null, new b(), 1, null);
        if (getEditable()) {
            afe.setText$default(dfeVar, null, new c(), 1, null);
            afe.insertTextAtCursor$default(dfeVar, null, new d(), 1, null);
        }
        afe.setSelection$default(dfeVar, null, new e(), 1, null);
        int iM1674getImeActionOrDefaulteUduSuo$foundation_release = this.u1.m1674getImeActionOrDefaulteUduSuo$foundation_release();
        afe.m123onImeAction9UiTYpY$default(dfeVar, iM1674getImeActionOrDefaulteUduSuo$foundation_release, null, new f(iM1674getImeActionOrDefaulteUduSuo$foundation_release), 2, null);
        afe.onClick$default(dfeVar, null, new g(), 1, null);
        afe.onLongClick$default(dfeVar, null, new h(), 1, null);
        if (!e6g.m1547getCollapsedimpl(jM1756getSelectiond9O1mEE)) {
            afe.copyText$default(dfeVar, null, new i(), 1, null);
            if (this.k1 && !this.l1) {
                afe.cutText$default(dfeVar, null, new j(), 1, null);
            }
        }
        if (getEditable()) {
            afe.pasteText$default(dfeVar, null, new a(), 1, null);
        }
        nr7 nr7Var = this.j1;
        if (nr7Var != null) {
            nr7Var.applySemantics(dfeVar);
        }
    }

    public final boolean getEnabled() {
        return this.k1;
    }

    @k1b
    public final nr7 getFilter() {
        return this.j1;
    }

    @dza
    public final voa getInteractionSource() {
        return this.o1;
    }

    @k1b
    public final ye8 getKeyboardActionHandler() {
        return this.m1;
    }

    @dza
    public final ef8 getKeyboardOptions() {
        return this.u1;
    }

    public final boolean getReadOnly() {
        return this.l1;
    }

    @Override // defpackage.qee
    public boolean getShouldMergeDescendantSemantics() {
        return true;
    }

    public final boolean getSingleLine() {
        return this.n1;
    }

    @dza
    public final n3g getTextFieldSelectionState() {
        return this.i1;
    }

    @dza
    public final sng getTextFieldState() {
        return this.g1;
    }

    @dza
    public final h5g getTextLayoutState() {
        return this.h1;
    }

    @Override // androidx.compose.ui.e.d
    public void onAttach() {
        onObservedReadsChanged();
        this.i1.setReceiveContentConfiguration(this.B1);
    }

    @Override // defpackage.wkc
    public void onCancelPointerInput() {
        this.r1.onCancelPointerInput();
        this.q1.onCancelPointerInput();
    }

    @Override // androidx.compose.ui.e.d
    public void onDetach() {
        disposeInputSession();
        this.i1.setReceiveContentConfiguration(null);
    }

    @Override // defpackage.va6
    public void onFocusEvent(@dza qb6 qb6Var) {
        if (this.v1 == qb6Var.isFocused()) {
            return;
        }
        this.v1 = qb6Var.isFocused();
        onFocusChange();
        if (!qb6Var.isFocused()) {
            disposeInputSession();
            sng sngVar = this.g1;
            s3g s3gVar = sngVar.a;
            nr7 nr7Var = sngVar.b;
            q2g q2gVar = q2g.MergeIfPossible;
            s3gVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
            io4.finishComposingText(s3gVar.getMainBuffer$foundation_release());
            s3gVar.commitEditAsUser(nr7Var, true, q2gVar);
            this.g1.collapseSelectionToMax();
        } else if (getEditable()) {
            startInputSession(false);
        }
        this.r1.onFocusEvent(qb6Var);
    }

    @Override // defpackage.cv6
    public void onGloballyPositioned(@dza ri8 ri8Var) {
        this.h1.setDecoratorNodeCoordinates(ri8Var);
    }

    @Override // defpackage.fe8
    /* JADX INFO: renamed from: onKeyEvent-ZmokQxo */
    public boolean mo302onKeyEventZmokQxo(@dza KeyEvent keyEvent) {
        return this.y1.mo1905onKeyEvent6ptp14s(keyEvent, this.g1, this.h1, this.i1, this.k1 && !this.l1, this.n1, new u());
    }

    @Override // defpackage.zgb
    public void onObservedReadsChanged() {
        ahb.observeReads(this, new v());
    }

    @Override // defpackage.wkc
    /* JADX INFO: renamed from: onPointerEvent-H0pRuoY */
    public void mo288onPointerEventH0pRuoY(@dza akc akcVar, @dza ckc ckcVar, long j2) {
        this.r1.mo288onPointerEventH0pRuoY(akcVar, ckcVar, j2);
        this.q1.mo288onPointerEventH0pRuoY(akcVar, ckcVar, j2);
    }

    @Override // defpackage.fe8
    /* JADX INFO: renamed from: onPreKeyEvent-ZmokQxo */
    public boolean mo303onPreKeyEventZmokQxo(@dza KeyEvent keyEvent) {
        return this.y1.mo1906onPreKeyEventMyFupTE(keyEvent, this.g1, this.i1, (cb6) tn2.currentValueOf(this, yn2.getLocalFocusManager()), requireKeyboardController());
    }

    public final void setEnabled(boolean z2) {
        this.k1 = z2;
    }

    public final void setFilter(@k1b nr7 nr7Var) {
        this.j1 = nr7Var;
    }

    public final void setInteractionSource(@dza voa voaVar) {
        this.o1 = voaVar;
    }

    public final void setKeyboardActionHandler(@k1b ye8 ye8Var) {
        this.m1 = ye8Var;
    }

    public final void setReadOnly(boolean z2) {
        this.l1 = z2;
    }

    public final void setSingleLine(boolean z2) {
        this.n1 = z2;
    }

    public final void setTextFieldSelectionState(@dza n3g n3gVar) {
        this.i1 = n3gVar;
    }

    public final void setTextFieldState(@dza sng sngVar) {
        this.g1 = sngVar;
    }

    public final void setTextLayoutState(@dza h5g h5gVar) {
        this.h1 = h5gVar;
    }

    public final void updateNode(@dza sng sngVar, @dza h5g h5gVar, @dza n3g n3gVar, @k1b nr7 nr7Var, boolean z2, boolean z3, @dza ef8 ef8Var, @k1b ye8 ye8Var, boolean z4, @dza voa voaVar) {
        boolean z5 = this.k1;
        boolean z6 = z5 && !this.l1;
        boolean z7 = z2 && !z3;
        sng sngVar2 = this.g1;
        ef8 ef8Var2 = this.u1;
        n3g n3gVar2 = this.i1;
        voa voaVar2 = this.o1;
        this.g1 = sngVar;
        this.h1 = h5gVar;
        this.i1 = n3gVar;
        this.j1 = nr7Var;
        this.k1 = z2;
        this.l1 = z3;
        this.u1 = ef8Var.fillUnspecifiedValuesWith$foundation_release(nr7Var != null ? nr7Var.getKeyboardOptions() : null);
        this.m1 = ye8Var;
        this.n1 = z4;
        this.o1 = voaVar;
        if (z7 != z6 || !t08.areEqual(sngVar, sngVar2) || !t08.areEqual(this.u1, ef8Var2)) {
            if (z7 && isFocused()) {
                startInputSession(false);
            } else if (!z7) {
                disposeInputSession();
            }
        }
        if (z5 != z2) {
            ree.invalidateSemantics(this);
        }
        if (!t08.areEqual(n3gVar, n3gVar2)) {
            this.q1.resetPointerInputHandler();
            this.r1.resetPointerInputHandler();
            if (isAttached()) {
                n3gVar.setReceiveContentConfiguration(this.B1);
            }
        }
        if (t08.areEqual(voaVar, voaVar2)) {
            return;
        }
        this.q1.resetPointerInputHandler();
        this.r1.resetPointerInputHandler();
    }
}
