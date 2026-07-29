package defpackage;

import android.graphics.Rect;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.EditorInfo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class er8 implements rgc {
    public static final int n = 8;

    @dza
    public final View a;

    @dza
    public final dr7 b;

    @k1b
    public dr8 e;

    @k1b
    public k3g f;

    @k1b
    public bgh g;

    @k1b
    public Rect l;

    @dza
    public final wq8 m;

    @dza
    public gm6<? super List<? extends go4>, u1h> c = c.a;

    @dza
    public gm6<? super sj7, u1h> d = d.a;

    @dza
    public v3g h = new v3g("", e6g.b.m1558getZerod9O1mEE(), (e6g) null, 4, (oo3) null);

    @dza
    public tj7 i = tj7.h.getDefault();

    @dza
    public List<WeakReference<fcd>> j = new ArrayList();

    @dza
    public final kk8 k = mm8.lazy(mq8.NONE, (dm6) new a());

    public static final class a extends ah8 implements dm6<BaseInputConnection> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final BaseInputConnection invoke() {
            return new BaseInputConnection(er8.this.getView(), false);
        }
    }

    public static final class b implements yq7 {
        public b() {
        }

        @Override // defpackage.yq7
        public void onConnectionClosed(@dza fcd fcdVar) {
            int size = er8.this.j.size();
            for (int i = 0; i < size; i++) {
                if (t08.areEqual(((WeakReference) er8.this.j.get(i)).get(), fcdVar)) {
                    er8.this.j.remove(i);
                    return;
                }
            }
        }

        @Override // defpackage.yq7
        public void onEditCommands(@dza List<? extends go4> list) {
            er8.this.c.invoke(list);
        }

        @Override // defpackage.yq7
        /* JADX INFO: renamed from: onImeAction-KlQnJC8, reason: not valid java name */
        public void mo1725onImeActionKlQnJC8(int i) {
            er8.this.d.invoke(sj7.m4342boximpl(i));
        }

        @Override // defpackage.yq7
        public void onKeyEvent(@dza KeyEvent keyEvent) {
            er8.this.getBaseInputConnection().sendKeyEvent(keyEvent);
        }

        @Override // defpackage.yq7
        public void onRequestCursorAnchorInfo(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
            er8.this.m.requestUpdate(z, z2, z3, z4, z5, z6);
        }
    }

    public static final class c extends ah8 implements gm6<List<? extends go4>, u1h> {
        public static final c a = new c();

        public c() {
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

    public static final class d extends ah8 implements gm6<sj7, u1h> {
        public static final d a = new d();

        public d() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(sj7 sj7Var) {
            m1726invokeKlQnJC8(sj7Var.m4348unboximpl());
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke-KlQnJC8, reason: not valid java name */
        public final void m1726invokeKlQnJC8(int i) {
        }
    }

    public er8(@dza View view, @dza gm6<? super nq9, u1h> gm6Var, @dza dr7 dr7Var) {
        this.a = view;
        this.b = dr7Var;
        this.m = new wq8(gm6Var, dr7Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BaseInputConnection getBaseInputConnection() {
        return (BaseInputConnection) this.k.getValue();
    }

    private final void restartInputImmediately() {
        this.b.restartInput();
    }

    @k1b
    public final Rect getFocusedRect$foundation_release() {
        return this.l;
    }

    @dza
    public final v3g getState() {
        return this.h;
    }

    @dza
    public final View getView() {
        return this.a;
    }

    public final void notifyFocusedRect(@dza ocd ocdVar) {
        Rect rect;
        this.l = new Rect(fq9.roundToInt(ocdVar.getLeft()), fq9.roundToInt(ocdVar.getTop()), fq9.roundToInt(ocdVar.getRight()), fq9.roundToInt(ocdVar.getBottom()));
        if (!this.j.isEmpty() || (rect = this.l) == null) {
            return;
        }
        this.a.requestRectangleOnScreen(new Rect(rect));
    }

    public final void setFocusedRect$foundation_release(@k1b Rect rect) {
        this.l = rect;
    }

    public final void startInput(@dza v3g v3gVar, @k1b xq8.a aVar, @dza tj7 tj7Var, @dza gm6<? super List<? extends go4>, u1h> gm6Var, @dza gm6<? super sj7, u1h> gm6Var2) {
        this.h = v3gVar;
        this.i = tj7Var;
        this.c = gm6Var;
        this.d = gm6Var2;
        this.e = aVar != null ? aVar.getLegacyTextFieldState() : null;
        this.f = aVar != null ? aVar.getTextFieldSelectionManager() : null;
        this.g = aVar != null ? aVar.getViewConfiguration() : null;
    }

    public final void updateState(@k1b v3g v3gVar, @dza v3g v3gVar2) {
        boolean z = (e6g.m1546equalsimpl0(this.h.m4833getSelectiond9O1mEE(), v3gVar2.m4833getSelectiond9O1mEE()) && t08.areEqual(this.h.m4832getCompositionMzsxiRA(), v3gVar2.m4832getCompositionMzsxiRA())) ? false : true;
        this.h = v3gVar2;
        int size = this.j.size();
        for (int i = 0; i < size; i++) {
            fcd fcdVar = this.j.get(i).get();
            if (fcdVar != null) {
                fcdVar.setTextFieldValue$foundation_release(v3gVar2);
            }
        }
        this.m.invalidate();
        if (t08.areEqual(v3gVar, v3gVar2)) {
            if (z) {
                dr7 dr7Var = this.b;
                int iM1551getMinimpl = e6g.m1551getMinimpl(v3gVar2.m4833getSelectiond9O1mEE());
                int iM1550getMaximpl = e6g.m1550getMaximpl(v3gVar2.m4833getSelectiond9O1mEE());
                e6g e6gVarM4832getCompositionMzsxiRA = this.h.m4832getCompositionMzsxiRA();
                int iM1551getMinimpl2 = e6gVarM4832getCompositionMzsxiRA != null ? e6g.m1551getMinimpl(e6gVarM4832getCompositionMzsxiRA.m1557unboximpl()) : -1;
                e6g e6gVarM4832getCompositionMzsxiRA2 = this.h.m4832getCompositionMzsxiRA();
                dr7Var.updateSelection(iM1551getMinimpl, iM1550getMaximpl, iM1551getMinimpl2, e6gVarM4832getCompositionMzsxiRA2 != null ? e6g.m1550getMaximpl(e6gVarM4832getCompositionMzsxiRA2.m1557unboximpl()) : -1);
                return;
            }
            return;
        }
        if (v3gVar != null && (!t08.areEqual(v3gVar.getText(), v3gVar2.getText()) || (e6g.m1546equalsimpl0(v3gVar.m4833getSelectiond9O1mEE(), v3gVar2.m4833getSelectiond9O1mEE()) && !t08.areEqual(v3gVar.m4832getCompositionMzsxiRA(), v3gVar2.m4832getCompositionMzsxiRA())))) {
            restartInputImmediately();
            return;
        }
        int size2 = this.j.size();
        for (int i2 = 0; i2 < size2; i2++) {
            fcd fcdVar2 = this.j.get(i2).get();
            if (fcdVar2 != null) {
                fcdVar2.updateInputState(this.h, this.b);
            }
        }
    }

    public final void updateTextLayoutResult(@dza v3g v3gVar, @dza pib pibVar, @dza d5g d5gVar, @dza ocd ocdVar, @dza ocd ocdVar2) {
        this.m.updateTextLayoutResult(v3gVar, pibVar, d5gVar, ocdVar, ocdVar2);
    }

    @Override // defpackage.rgc
    @dza
    public fcd createInputConnection(@dza EditorInfo editorInfo) {
        ap4.m748updatepLxbY9I$default(editorInfo, this.h.getText(), this.h.m4833getSelectiond9O1mEE(), this.i, null, 8, null);
        yq8.updateWithEmojiCompat(editorInfo);
        fcd fcdVar = new fcd(this.h, new b(), this.i.getAutoCorrect(), this.e, this.f, this.g);
        this.j.add(new WeakReference<>(fcdVar));
        return fcdVar;
    }
}
