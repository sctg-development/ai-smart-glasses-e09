package defpackage;

import android.os.Build;
import android.os.CancellationSignal;
import android.view.KeyEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.HandwritingGesture;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.PreviewableHandwritingGesture;
import org.tensorflow.lite.schema.BuiltinOperator;

/* JADX INFO: loaded from: classes.dex */
public final class hv {
    public static final boolean a = false;

    @dza
    public static final String b = "AndroidTextInputSession";

    @dza
    public static final String[] c = {"*/*", "image/*", "video/*"};

    @si3(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt", f = "AndroidTextInputSession.android.kt", i = {}, l = {59}, m = "platformSpecificTextInputSession", n = {}, s = {})
    public static final class a extends xy2 {
        public /* synthetic */ Object a;
        public int b;

        public a(uy2<? super a> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.b |= Integer.MIN_VALUE;
            return hv.platformSpecificTextInputSession(null, null, null, null, null, null, null, null, this);
        }
    }

    @si3(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt", f = "AndroidTextInputSession.android.kt", i = {}, l = {82}, m = "platformSpecificTextInputSession", n = {}, s = {})
    public static final class b extends xy2 {
        public /* synthetic */ Object a;
        public int b;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.a = obj;
            this.b |= Integer.MIN_VALUE;
            return hv.platformSpecificTextInputSession(null, null, null, null, null, null, null, null, null, this);
        }
    }

    @p9f({"SMAP\nAndroidTextInputSession.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextInputSession.android.kt\nandroidx/compose/foundation/text/input/internal/AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,211:1\n1#2:212\n*E\n"})
    @si3(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3", f = "AndroidTextInputSession.android.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
    public static final class c extends yrf implements wm6<r13, uy2<?>, Object> {
        public final /* synthetic */ tj7 C;
        public final /* synthetic */ cad F;
        public final /* synthetic */ gm6<sj7, u1h> H;
        public final /* synthetic */ bgh L;
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ fqa<u1h> c;
        public final /* synthetic */ sng d;
        public final /* synthetic */ h5g e;
        public final /* synthetic */ rl2 f;
        public final /* synthetic */ vgc m;

        @si3(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$1", f = "AndroidTextInputSession.android.kt", i = {}, l = {84}, m = "invokeSuspend", n = {}, s = {})
        public static final class a extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ sng b;
            public final /* synthetic */ rl2 c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(sng sngVar, rl2 rl2Var, uy2<? super a> uy2Var) {
                super(2, uy2Var);
                this.b = sngVar;
                this.c = rl2Var;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void invokeSuspend$lambda$0(rl2 rl2Var, f2g f2gVar, f2g f2gVar2, boolean z) {
                long jM1756getSelectiond9O1mEE = f2gVar.m1756getSelectiond9O1mEE();
                long jM1756getSelectiond9O1mEE2 = f2gVar2.m1756getSelectiond9O1mEE();
                e6g e6gVarM1755getCompositionMzsxiRA = f2gVar.m1755getCompositionMzsxiRA();
                e6g e6gVarM1755getCompositionMzsxiRA2 = f2gVar2.m1755getCompositionMzsxiRA();
                if (z && f2gVar.m1755getCompositionMzsxiRA() != null && !f2gVar.contentEquals(f2gVar2)) {
                    rl2Var.restartInput();
                } else {
                    if (e6g.m1546equalsimpl0(jM1756getSelectiond9O1mEE, jM1756getSelectiond9O1mEE2) && t08.areEqual(e6gVarM1755getCompositionMzsxiRA, e6gVarM1755getCompositionMzsxiRA2)) {
                        return;
                    }
                    rl2Var.updateSelection(e6g.m1551getMinimpl(jM1756getSelectiond9O1mEE2), e6g.m1550getMaximpl(jM1756getSelectiond9O1mEE2), e6gVarM1755getCompositionMzsxiRA2 != null ? e6g.m1551getMinimpl(e6gVarM1755getCompositionMzsxiRA2.m1557unboximpl()) : -1, e6gVarM1755getCompositionMzsxiRA2 != null ? e6g.m1550getMaximpl(e6gVarM1755getCompositionMzsxiRA2.m1557unboximpl()) : -1);
                }
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new a(this.b, this.c, uy2Var);
            }

            @Override // defpackage.wm6
            @k1b
            public final Object invoke(@dza r13 r13Var, @k1b uy2<? super u1h> uy2Var) {
                return ((a) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
            }

            @Override // defpackage.wo0
            @k1b
            public final Object invokeSuspend(@dza Object obj) {
                Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
                int i = this.a;
                if (i == 0) {
                    opd.throwOnFailure(obj);
                    sng sngVar = this.b;
                    final rl2 rl2Var = this.c;
                    s3g.a aVar = new s3g.a() { // from class: jv
                        @Override // s3g.a
                        public final void onChange(f2g f2gVar, f2g f2gVar2, boolean z) {
                            hv.c.a.invokeSuspend$lambda$0(rl2Var, f2gVar, f2gVar2, z);
                        }
                    };
                    this.a = 1;
                    if (sngVar.collectImeNotifications(aVar, this) == coroutine_suspended) {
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

        @si3(c = "androidx.compose.foundation.text.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$2$1", f = "AndroidTextInputSession.android.kt", i = {}, l = {BuiltinOperator.MATRIX_SET_DIAG, 116}, m = "invokeSuspend", n = {}, s = {})
        public static final class b extends yrf implements wm6<r13, uy2<? super u1h>, Object> {
            public int a;
            public final /* synthetic */ fqa<u1h> b;
            public final /* synthetic */ rl2 c;

            public static final class a extends ah8 implements gm6<Long, u1h> {
                public static final a a = new a();

                public a() {
                    super(1);
                }

                @Override // defpackage.gm6
                public /* bridge */ /* synthetic */ u1h invoke(Long l) {
                    invoke(l.longValue());
                    return u1h.a;
                }

                public final void invoke(long j) {
                }
            }

            /* JADX INFO: renamed from: hv$c$b$b, reason: collision with other inner class name */
            public static final class C0410b<T> implements dv5 {
                public final /* synthetic */ rl2 a;

                public C0410b(rl2 rl2Var) {
                    this.a = rl2Var;
                }

                @Override // defpackage.dv5
                public /* bridge */ /* synthetic */ Object emit(Object obj, uy2 uy2Var) {
                    return emit((u1h) obj, (uy2<? super u1h>) uy2Var);
                }

                @k1b
                public final Object emit(@dza u1h u1hVar, @dza uy2<? super u1h> uy2Var) {
                    this.a.startStylusHandwriting();
                    return u1h.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(fqa<u1h> fqaVar, rl2 rl2Var, uy2<? super b> uy2Var) {
                super(2, uy2Var);
                this.b = fqaVar;
                this.c = rl2Var;
            }

            @Override // defpackage.wo0
            @dza
            public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
                return new b(this.b, this.c, uy2Var);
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
                if (i != 0) {
                    if (i == 1) {
                        opd.throwOnFailure(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        opd.throwOnFailure(obj);
                    }
                    throw new bg8();
                }
                opd.throwOnFailure(obj);
                a aVar = a.a;
                this.a = 1;
                if (gia.withFrameMillis(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                fqa<u1h> fqaVar = this.b;
                C0410b c0410b = new C0410b(this.c);
                this.a = 2;
                if (fqaVar.collect(c0410b, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                throw new bg8();
            }
        }

        /* JADX INFO: renamed from: hv$c$c, reason: collision with other inner class name */
        public static final class C0411c extends ah8 implements dm6<String> {
            public final /* synthetic */ sng a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0411c(sng sngVar) {
                super(0);
                this.a = sngVar;
            }

            @Override // defpackage.dm6
            @dza
            public final String invoke() {
                return "createInputConnection(value=\"" + ((Object) this.a.getVisualText()) + "\")";
            }
        }

        @p9f({"SMAP\nAndroidTextInputSession.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidTextInputSession.android.kt\nandroidx/compose/foundation/text/input/internal/AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1\n+ 2 TransformedTextFieldState.kt\nandroidx/compose/foundation/text/input/internal/TransformedTextFieldState\n+ 3 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n*L\n1#1,211:1\n318#2,2:212\n323#2:229\n261#3,15:214\n*S KotlinDebug\n*F\n+ 1 AndroidTextInputSession.android.kt\nandroidx/compose/foundation/text/input/internal/AndroidTextInputSession_androidKt$platformSpecificTextInputSession$3$3$textInputSession$1\n*L\n137#1:212,2\n137#1:229\n137#1:214,15\n*E\n"})
        public static final class d implements v4g {
            public final /* synthetic */ sng a;
            public final /* synthetic */ rl2 b;
            public final /* synthetic */ gm6<sj7, u1h> c;
            public final /* synthetic */ cad d;
            public final /* synthetic */ ga3 e;
            public final /* synthetic */ h5g f;
            public final /* synthetic */ bgh g;

            /* JADX WARN: Multi-variable type inference failed */
            public d(sng sngVar, rl2 rl2Var, gm6<? super sj7, u1h> gm6Var, cad cadVar, ga3 ga3Var, h5g h5gVar, bgh bghVar) {
                this.a = sngVar;
                this.b = rl2Var;
                this.c = gm6Var;
                this.d = cadVar;
                this.e = ga3Var;
                this.f = h5gVar;
                this.g = bghVar;
            }

            @Override // defpackage.v4g
            @dza
            public f2g getText() {
                return this.a.getVisualText();
            }

            @Override // defpackage.v4g
            public boolean onCommitContent(@dza bng bngVar) {
                cad cadVar = this.d;
                if (cadVar != null) {
                    return cadVar.onCommitContent(bngVar);
                }
                return false;
            }

            @Override // defpackage.v4g
            /* JADX INFO: renamed from: onImeAction-KlQnJC8, reason: not valid java name */
            public void mo2240onImeActionKlQnJC8(int i) {
                gm6<sj7, u1h> gm6Var = this.c;
                if (gm6Var != null) {
                    gm6Var.invoke(sj7.m4342boximpl(i));
                }
            }

            @Override // defpackage.v4g
            public int performHandwritingGesture(@dza HandwritingGesture handwritingGesture) {
                if (Build.VERSION.SDK_INT >= 34) {
                    return x37.a.performHandwritingGesture$foundation_release(this.a, handwritingGesture, this.f, this.g);
                }
                return 2;
            }

            @Override // defpackage.v4g
            public boolean previewHandwritingGesture(@dza PreviewableHandwritingGesture previewableHandwritingGesture, @k1b CancellationSignal cancellationSignal) {
                if (Build.VERSION.SDK_INT >= 34) {
                    return x37.a.previewHandwritingGesture$foundation_release(this.a, previewableHandwritingGesture, this.f, cancellationSignal);
                }
                return false;
            }

            @Override // defpackage.v4g
            public void requestCursorUpdates(int i) {
                this.e.requestUpdates(i);
            }

            @Override // defpackage.v4g
            public void requestEdit(@dza gm6<? super lo4, u1h> gm6Var) {
                sng sngVar = this.a;
                s3g s3gVar = sngVar.a;
                nr7 nr7Var = sngVar.b;
                q2g q2gVar = q2g.MergeIfPossible;
                s3gVar.getMainBuffer$foundation_release().getChangeTracker().clearChanges();
                gm6Var.invoke(s3gVar.getMainBuffer$foundation_release());
                s3gVar.commitEditAsUser(nr7Var, false, q2gVar);
            }

            @Override // defpackage.v4g
            public void sendKeyEvent(@dza KeyEvent keyEvent) {
                this.b.sendKeyEvent(keyEvent);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(fqa<u1h> fqaVar, sng sngVar, h5g h5gVar, rl2 rl2Var, vgc vgcVar, tj7 tj7Var, cad cadVar, gm6<? super sj7, u1h> gm6Var, bgh bghVar, uy2<? super c> uy2Var) {
            super(2, uy2Var);
            this.c = fqaVar;
            this.d = sngVar;
            this.e = h5gVar;
            this.f = rl2Var;
            this.m = vgcVar;
            this.C = tj7Var;
            this.F = cadVar;
            this.H = gm6Var;
            this.L = bghVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final InputConnection invokeSuspend$lambda$2(sng sngVar, tj7 tj7Var, cad cadVar, rl2 rl2Var, gm6 gm6Var, ga3 ga3Var, h5g h5gVar, bgh bghVar, EditorInfo editorInfo) {
            hv.a(null, new C0411c(sngVar), 1, null);
            d dVar = new d(sngVar, rl2Var, gm6Var, cadVar, ga3Var, h5gVar, bghVar);
            ap4.m747updatepLxbY9I(editorInfo, sngVar.getVisualText(), sngVar.getVisualText().m1756getSelectiond9O1mEE(), tj7Var, cadVar != null ? hv.c : null);
            return new wff(dVar, editorInfo);
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            c cVar = new c(this.c, this.d, this.e, this.f, this.m, this.C, this.F, this.H, this.L, uy2Var);
            cVar.b = obj;
            return cVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza r13 r13Var, @k1b uy2<?> uy2Var) {
            return ((c) create(r13Var, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                r13 r13Var = (r13) this.b;
                of1.launch$default(r13Var, null, v13.UNDISPATCHED, new a(this.d, this.f, null), 1, null);
                fqa<u1h> fqaVar = this.c;
                if (fqaVar != null) {
                    of1.launch$default(r13Var, null, null, new b(fqaVar, this.f, null), 3, null);
                }
                final ga3 ga3Var = new ga3(this.d, this.e, this.f, r13Var);
                vgc vgcVar = this.m;
                final sng sngVar = this.d;
                final tj7 tj7Var = this.C;
                final cad cadVar = this.F;
                final rl2 rl2Var = this.f;
                final gm6<sj7, u1h> gm6Var = this.H;
                final h5g h5gVar = this.e;
                final bgh bghVar = this.L;
                rgc rgcVar = new rgc() { // from class: iv
                    @Override // defpackage.rgc
                    public final InputConnection createInputConnection(EditorInfo editorInfo) {
                        return hv.c.invokeSuspend$lambda$2(sngVar, tj7Var, cadVar, rl2Var, gm6Var, ga3Var, h5gVar, bghVar, editorInfo);
                    }
                };
                this.a = 1;
                if (vgcVar.startInputMethod(rgcVar, this) == coroutine_suspended) {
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

    public static /* synthetic */ void a(String str, dm6 dm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = b;
        }
        logDebug(str, dm6Var);
    }

    @mkh
    public static /* synthetic */ void getTIA_DEBUG$annotations() {
    }

    private static final void logDebug(String str, dm6<String> dm6Var) {
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @k1b
    public static final Object platformSpecificTextInputSession(@dza vgc vgcVar, @dza sng sngVar, @dza h5g h5gVar, @dza tj7 tj7Var, @k1b cad cadVar, @k1b gm6<? super sj7, u1h> gm6Var, @k1b fqa<u1h> fqaVar, @k1b bgh bghVar, @dza uy2<?> uy2Var) {
        a aVar;
        if (uy2Var instanceof a) {
            aVar = (a) uy2Var;
            int i = aVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                aVar.b = i - Integer.MIN_VALUE;
            } else {
                aVar = new a(uy2Var);
            }
        } else {
            aVar = new a(uy2Var);
        }
        a aVar2 = aVar;
        Object obj = aVar2.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = aVar2.b;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            rl2 rl2VarComposeInputMethodManager = yl2.ComposeInputMethodManager(vgcVar.getView());
            aVar2.b = 1;
            if (platformSpecificTextInputSession(vgcVar, sngVar, h5gVar, tj7Var, cadVar, gm6Var, rl2VarComposeInputMethodManager, fqaVar, bghVar, aVar2) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
        }
        throw new bg8();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @k1b
    @mkh
    public static final Object platformSpecificTextInputSession(@dza vgc vgcVar, @dza sng sngVar, @dza h5g h5gVar, @dza tj7 tj7Var, @k1b cad cadVar, @k1b gm6<? super sj7, u1h> gm6Var, @dza rl2 rl2Var, @k1b fqa<u1h> fqaVar, @k1b bgh bghVar, @dza uy2<?> uy2Var) {
        b bVar;
        if (uy2Var instanceof b) {
            bVar = (b) uy2Var;
            int i = bVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.b = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(uy2Var);
            }
        } else {
            bVar = new b(uy2Var);
        }
        Object obj = bVar.a;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = bVar.b;
        if (i2 == 0) {
            opd.throwOnFailure(obj);
            c cVar = new c(fqaVar, sngVar, h5gVar, rl2Var, vgcVar, tj7Var, cadVar, gm6Var, bghVar, null);
            bVar.b = 1;
            if (s13.coroutineScope(cVar, bVar) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            opd.throwOnFailure(obj);
        }
        throw new bg8();
    }
}
