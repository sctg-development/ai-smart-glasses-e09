package defpackage;

import android.os.Build;
import android.view.View;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class fr7 implements dr7 {
    public static final int d = 8;

    @dza
    public final View a;

    @dza
    public final kk8 b = mm8.lazy(mq8.NONE, (dm6) new a());

    @dza
    public final i8f c;

    public static final class a extends ah8 implements dm6<InputMethodManager> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final InputMethodManager invoke() {
            Object systemService = fr7.this.a.getContext().getSystemService("input_method");
            t08.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            return (InputMethodManager) systemService;
        }
    }

    public fr7(@dza View view) {
        this.a = view;
        this.c = new i8f(view);
    }

    private final InputMethodManager getImm() {
        return (InputMethodManager) this.b.getValue();
    }

    @Override // defpackage.dr7
    public void hideSoftInput() {
        this.c.hide();
    }

    @Override // defpackage.dr7
    public boolean isActive() {
        return getImm().isActive(this.a);
    }

    @Override // defpackage.dr7
    public void restartInput() {
        getImm().restartInput(this.a);
    }

    @Override // defpackage.dr7
    public void showSoftInput() {
        this.c.show();
    }

    @Override // defpackage.dr7
    public void startStylusHandwriting() {
        if (Build.VERSION.SDK_INT >= 34) {
            a10.a.startStylusHandwriting(getImm(), this.a);
        }
    }

    @Override // defpackage.dr7
    public void updateCursorAnchorInfo(@dza CursorAnchorInfo cursorAnchorInfo) {
        getImm().updateCursorAnchorInfo(this.a, cursorAnchorInfo);
    }

    @Override // defpackage.dr7
    public void updateExtractedText(int i, @dza ExtractedText extractedText) {
        getImm().updateExtractedText(this.a, i, extractedText);
    }

    @Override // defpackage.dr7
    public void updateSelection(int i, int i2, int i3, int i4) {
        getImm().updateSelection(this.a, i, i2, i3, i4);
    }
}
