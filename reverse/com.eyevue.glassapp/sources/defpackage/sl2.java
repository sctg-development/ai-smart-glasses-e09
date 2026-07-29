package defpackage;

import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nComposeInputMethodManager.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposeInputMethodManager.android.kt\nandroidx/compose/foundation/text/input/internal/ComposeInputMethodManagerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,217:1\n1#2:218\n*E\n"})
public abstract class sl2 implements rl2 {

    @dza
    public final View a;

    @k1b
    public InputMethodManager b;

    @dza
    public final i8f c;

    public sl2(@dza View view) {
        this.a = view;
        this.c = new i8f(view);
    }

    private final InputMethodManager createImm() {
        Object systemService = this.a.getContext().getSystemService("input_method");
        t08.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        return (InputMethodManager) systemService;
    }

    @dza
    public final View a() {
        return this.a;
    }

    @Override // defpackage.rl2
    public void acceptStylusHandwritingDelegation() {
    }

    @dza
    public final InputMethodManager b() {
        InputMethodManager inputMethodManager = this.b;
        if (inputMethodManager != null) {
            return inputMethodManager;
        }
        InputMethodManager inputMethodManagerCreateImm = createImm();
        this.b = inputMethodManagerCreateImm;
        return inputMethodManagerCreateImm;
    }

    @Override // defpackage.rl2
    public void hideSoftInput() {
        this.c.hide();
    }

    @Override // defpackage.rl2
    public void prepareStylusHandwritingDelegation() {
    }

    @Override // defpackage.rl2
    public void restartInput() {
        b().restartInput(this.a);
    }

    @Override // defpackage.rl2
    public void showSoftInput() {
        this.c.show();
    }

    @Override // defpackage.rl2
    public void startStylusHandwriting() {
    }

    @Override // defpackage.rl2
    public void updateCursorAnchorInfo(@dza CursorAnchorInfo cursorAnchorInfo) {
        b().updateCursorAnchorInfo(this.a, cursorAnchorInfo);
    }

    @Override // defpackage.rl2
    public void updateExtractedText(int i, @dza ExtractedText extractedText) {
        b().updateExtractedText(this.a, i, extractedText);
    }

    @Override // defpackage.rl2
    public void updateSelection(int i, int i2, int i3, int i4) {
        b().updateSelection(this.a, i, i2, i3, i4);
    }
}
