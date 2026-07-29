package defpackage;

import android.graphics.Rect;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nTextInputServiceAndroid.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextInputServiceAndroid.android.kt\nandroidx/compose/ui/text/input/TextInputServiceAndroid\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,573:1\n1208#2:574\n1187#2,2:575\n728#3,2:577\n460#3,11:580\n1#4:579\n*S KotlinDebug\n*F\n+ 1 TextInputServiceAndroid.android.kt\nandroidx/compose/ui/text/input/TextInputServiceAndroid\n*L\n116#1:574\n116#1:575,2\n260#1:577,2\n324#1:580,11\n*E\n"})
@qz3(message = "Only exists to support the legacy TextInputService APIs. It is not used by any Compose code. A copy of this class in foundation is used by the legacy BasicTextField.")
@ddf(parameters = 0)
public final class q4g implements ugc {
    public static final int o = 8;

    @dza
    public final View a;

    @dza
    public final cr7 b;

    @dza
    public final Executor c;
    public boolean d;

    @dza
    public gm6<? super List<? extends go4>, u1h> e;

    @dza
    public gm6<? super sj7, u1h> f;

    @dza
    public v3g g;

    @dza
    public tj7 h;

    @dza
    public List<WeakReference<gcd>> i;

    @dza
    public final kk8 j;

    @k1b
    public Rect k;

    @dza
    public final fa3 l;

    @dza
    public final pqa<a> m;

    @k1b
    public Runnable n;

    public enum a {
        StartInput,
        StopInput,
        ShowKeyboard,
        HideKeyboard
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.StartInput.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.StopInput.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.ShowKeyboard.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.HideKeyboard.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public static final class c extends ah8 implements dm6<BaseInputConnection> {
        public c() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final BaseInputConnection invoke() {
            return new BaseInputConnection(q4g.this.getView(), false);
        }
    }

    public static final class d implements xq7 {
        public d() {
        }

        @Override // defpackage.xq7
        public void onConnectionClosed(@dza gcd gcdVar) {
            int size = q4g.this.i.size();
            for (int i = 0; i < size; i++) {
                if (t08.areEqual(((WeakReference) q4g.this.i.get(i)).get(), gcdVar)) {
                    q4g.this.i.remove(i);
                    return;
                }
            }
        }

        @Override // defpackage.xq7
        public void onEditCommands(@dza List<? extends go4> list) {
            q4g.this.e.invoke(list);
        }

        @Override // defpackage.xq7
        /* JADX INFO: renamed from: onImeAction-KlQnJC8, reason: not valid java name */
        public void mo3909onImeActionKlQnJC8(int i) {
            q4g.this.f.invoke(sj7.m4342boximpl(i));
        }

        @Override // defpackage.xq7
        public void onKeyEvent(@dza KeyEvent keyEvent) {
            q4g.this.getBaseInputConnection().sendKeyEvent(keyEvent);
        }

        @Override // defpackage.xq7
        public void onRequestCursorAnchorInfo(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
            q4g.this.l.requestUpdate(z, z2, z3, z4, z5, z6);
        }
    }

    public static final class e extends ah8 implements gm6<List<? extends go4>, u1h> {
        public static final e a = new e();

        public e() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(List<? extends go4> list) {
            invoke2(list);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza List<? extends go4> list) {
        }
    }

    public static final class f extends ah8 implements gm6<sj7, u1h> {
        public static final f a = new f();

        public f() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(sj7 sj7Var) {
            m3910invokeKlQnJC8(sj7Var.m4348unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-KlQnJC8, reason: not valid java name */
        public final void m3910invokeKlQnJC8(int i) {
        }
    }

    public static final class g extends ah8 implements gm6<List<? extends go4>, u1h> {
        public static final g a = new g();

        public g() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(List<? extends go4> list) {
            invoke2(list);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza List<? extends go4> list) {
        }
    }

    public static final class h extends ah8 implements gm6<sj7, u1h> {
        public static final h a = new h();

        public h() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(sj7 sj7Var) {
            m3911invokeKlQnJC8(sj7Var.m4348unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-KlQnJC8, reason: not valid java name */
        public final void m3911invokeKlQnJC8(int i) {
        }
    }

    public q4g(@dza View view, @dza inc incVar, @dza cr7 cr7Var, @dza Executor executor) {
        this.a = view;
        this.b = cr7Var;
        this.c = executor;
        this.e = e.a;
        this.f = f.a;
        this.g = new v3g("", e6g.b.m1558getZerod9O1mEE(), (e6g) null, 4, (oo3) null);
        this.h = tj7.h.getDefault();
        this.i = new ArrayList();
        this.j = mm8.lazy(mq8.NONE, (dm6) new c());
        this.l = new fa3(incVar, cr7Var);
        this.m = new pqa<>(new a[16], 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseInputConnection getBaseInputConnection() {
        return (BaseInputConnection) this.j.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void processInputCommands() {
        gdd.h hVar = new gdd.h();
        gdd.h hVar2 = new gdd.h();
        pqa<a> pqaVar = this.m;
        int size = pqaVar.getSize();
        if (size > 0) {
            a[] content = pqaVar.getContent();
            int i = 0;
            do {
                processInputCommands$applyToState(content[i], hVar, hVar2);
                i++;
            } while (i < size);
        }
        this.m.clear();
        if (t08.areEqual(hVar.a, Boolean.TRUE)) {
            restartInputImmediately();
        }
        Boolean bool = (Boolean) hVar2.a;
        if (bool != null) {
            setKeyboardVisibleImmediately(bool.booleanValue());
        }
        if (t08.areEqual(hVar.a, Boolean.FALSE)) {
            restartInputImmediately();
        }
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v2, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r3v3, types: [T, java.lang.Boolean] */
    private static final void processInputCommands$applyToState(a aVar, gdd.h<Boolean> hVar, gdd.h<Boolean> hVar2) {
        int i = b.a[aVar.ordinal()];
        if (i == 1) {
            ?? r3 = Boolean.TRUE;
            hVar.a = r3;
            hVar2.a = r3;
        } else if (i == 2) {
            ?? r4 = Boolean.FALSE;
            hVar.a = r4;
            hVar2.a = r4;
        } else if ((i == 3 || i == 4) && !t08.areEqual(hVar.a, Boolean.FALSE)) {
            hVar2.a = Boolean.valueOf(aVar == a.ShowKeyboard);
        }
    }

    private final void restartInputImmediately() {
        this.b.restartInput();
    }

    private final void sendInputCommand(a aVar) {
        this.m.add(aVar);
        if (this.n == null) {
            Runnable runnable = new Runnable() { // from class: p4g
                @Override // java.lang.Runnable
                public final void run() {
                    q4g.sendInputCommand$lambda$1(this.a);
                }
            };
            this.c.execute(runnable);
            this.n = runnable;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sendInputCommand$lambda$1(q4g q4gVar) {
        q4gVar.n = null;
        q4gVar.processInputCommands();
    }

    private final void setKeyboardVisibleImmediately(boolean z) {
        if (z) {
            this.b.showSoftInput();
        } else {
            this.b.hideSoftInput();
        }
    }

    @k1b
    public final InputConnection createInputConnection(@dza EditorInfo editorInfo) {
        if (!this.d) {
            return null;
        }
        t4g.update(editorInfo, this.h, this.g);
        t4g.updateWithEmojiCompat(editorInfo);
        gcd gcdVar = new gcd(this.g, new d(), this.h.getAutoCorrect());
        this.i.add(new WeakReference<>(gcdVar));
        return gcdVar;
    }

    @dza
    public final v3g getState$ui_release() {
        return this.g;
    }

    @dza
    public final View getView() {
        return this.a;
    }

    @Override // defpackage.ugc
    public void hideSoftwareKeyboard() {
        sendInputCommand(a.HideKeyboard);
    }

    public final boolean isEditorFocused() {
        return this.d;
    }

    @Override // defpackage.ugc
    @qz3(message = "This method should not be called, used BringIntoViewRequester instead.")
    public void notifyFocusedRect(@dza ocd ocdVar) {
        Rect rect;
        this.k = new Rect(fq9.roundToInt(ocdVar.getLeft()), fq9.roundToInt(ocdVar.getTop()), fq9.roundToInt(ocdVar.getRight()), fq9.roundToInt(ocdVar.getBottom()));
        if (!this.i.isEmpty() || (rect = this.k) == null) {
            return;
        }
        this.a.requestRectangleOnScreen(new Rect(rect));
    }

    @Override // defpackage.ugc
    public void showSoftwareKeyboard() {
        sendInputCommand(a.ShowKeyboard);
    }

    @Override // defpackage.ugc
    public void startInput(@dza v3g v3gVar, @dza tj7 tj7Var, @dza gm6<? super List<? extends go4>, u1h> gm6Var, @dza gm6<? super sj7, u1h> gm6Var2) {
        this.d = true;
        this.g = v3gVar;
        this.h = tj7Var;
        this.e = gm6Var;
        this.f = gm6Var2;
        sendInputCommand(a.StartInput);
    }

    @Override // defpackage.ugc
    public void stopInput() {
        this.d = false;
        this.e = g.a;
        this.f = h.a;
        this.k = null;
        sendInputCommand(a.StopInput);
    }

    @Override // defpackage.ugc
    public void updateState(@k1b v3g v3gVar, @dza v3g v3gVar2) {
        boolean z = (e6g.m1546equalsimpl0(this.g.m4833getSelectiond9O1mEE(), v3gVar2.m4833getSelectiond9O1mEE()) && t08.areEqual(this.g.m4832getCompositionMzsxiRA(), v3gVar2.m4832getCompositionMzsxiRA())) ? false : true;
        this.g = v3gVar2;
        int size = this.i.size();
        for (int i = 0; i < size; i++) {
            gcd gcdVar = this.i.get(i).get();
            if (gcdVar != null) {
                gcdVar.setMTextFieldValue$ui_release(v3gVar2);
            }
        }
        this.l.invalidate();
        if (t08.areEqual(v3gVar, v3gVar2)) {
            if (z) {
                cr7 cr7Var = this.b;
                int iM1551getMinimpl = e6g.m1551getMinimpl(v3gVar2.m4833getSelectiond9O1mEE());
                int iM1550getMaximpl = e6g.m1550getMaximpl(v3gVar2.m4833getSelectiond9O1mEE());
                e6g e6gVarM4832getCompositionMzsxiRA = this.g.m4832getCompositionMzsxiRA();
                int iM1551getMinimpl2 = e6gVarM4832getCompositionMzsxiRA != null ? e6g.m1551getMinimpl(e6gVarM4832getCompositionMzsxiRA.m1557unboximpl()) : -1;
                e6g e6gVarM4832getCompositionMzsxiRA2 = this.g.m4832getCompositionMzsxiRA();
                cr7Var.updateSelection(iM1551getMinimpl, iM1550getMaximpl, iM1551getMinimpl2, e6gVarM4832getCompositionMzsxiRA2 != null ? e6g.m1550getMaximpl(e6gVarM4832getCompositionMzsxiRA2.m1557unboximpl()) : -1);
                return;
            }
            return;
        }
        if (v3gVar != null && (!t08.areEqual(v3gVar.getText(), v3gVar2.getText()) || (e6g.m1546equalsimpl0(v3gVar.m4833getSelectiond9O1mEE(), v3gVar2.m4833getSelectiond9O1mEE()) && !t08.areEqual(v3gVar.m4832getCompositionMzsxiRA(), v3gVar2.m4832getCompositionMzsxiRA())))) {
            restartInputImmediately();
            return;
        }
        int size2 = this.i.size();
        for (int i2 = 0; i2 < size2; i2++) {
            gcd gcdVar2 = this.i.get(i2).get();
            if (gcdVar2 != null) {
                gcdVar2.updateInputState(this.g, this.b);
            }
        }
    }

    @Override // defpackage.ugc
    public void updateTextLayoutResult(@dza v3g v3gVar, @dza pib pibVar, @dza d5g d5gVar, @dza gm6<? super nq9, u1h> gm6Var, @dza ocd ocdVar, @dza ocd ocdVar2) {
        this.l.updateTextLayoutResult(v3gVar, pibVar, d5gVar, gm6Var, ocdVar, ocdVar2);
    }

    @Override // defpackage.ugc
    public void startInput() {
        sendInputCommand(a.StartInput);
    }

    public /* synthetic */ q4g(View view, inc incVar, cr7 cr7Var, Executor executor, int i, oo3 oo3Var) {
        this(view, incVar, cr7Var, (i & 8) != 0 ? t4g.asExecutor(Choreographer.getInstance()) : executor);
    }

    public q4g(@dza View view, @dza inc incVar) {
        this(view, incVar, new er7(view), null, 8, null);
    }
}
