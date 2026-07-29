package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nTextInputService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextInputService.kt\nandroidx/compose/ui/text/input/TextInputSession\n*L\n1#1,375:1\n180#1,5:376\n180#1,5:381\n180#1,5:386\n180#1,5:391\n180#1,5:396\n*S KotlinDebug\n*F\n+ 1 TextInputService.kt\nandroidx/compose/ui/text/input/TextInputSession\n*L\n199#1:376,5\n223#1:381,5\n252#1:386,5\n272#1:391,5\n289#1:396,5\n*E\n"})
@qz3(message = "Use PlatformTextInputModifierNode instead.")
public final class u4g {
    public static final int c = 8;

    @dza
    public final o4g a;

    @dza
    public final ugc b;

    public u4g(@dza o4g o4gVar, @dza ugc ugcVar) {
        this.a = o4gVar;
        this.b = ugcVar;
    }

    private final boolean ensureOpenSession(dm6<u1h> dm6Var) {
        boolean zIsOpen = isOpen();
        if (zIsOpen) {
            dm6Var.invoke();
        }
        return zIsOpen;
    }

    public final void dispose() {
        this.a.stopInput(this);
    }

    public final boolean hideSoftwareKeyboard() {
        boolean zIsOpen = isOpen();
        if (zIsOpen) {
            this.b.hideSoftwareKeyboard();
        }
        return zIsOpen;
    }

    public final boolean isOpen() {
        return t08.areEqual(this.a.getCurrentInputSession$ui_text_release(), this);
    }

    public final boolean notifyFocusedRect(@dza ocd ocdVar) {
        boolean zIsOpen = isOpen();
        if (zIsOpen) {
            this.b.notifyFocusedRect(ocdVar);
        }
        return zIsOpen;
    }

    public final boolean showSoftwareKeyboard() {
        boolean zIsOpen = isOpen();
        if (zIsOpen) {
            this.b.showSoftwareKeyboard();
        }
        return zIsOpen;
    }

    public final boolean updateState(@k1b v3g v3gVar, @dza v3g v3gVar2) {
        boolean zIsOpen = isOpen();
        if (zIsOpen) {
            this.b.updateState(v3gVar, v3gVar2);
        }
        return zIsOpen;
    }

    public final boolean updateTextLayoutResult(@dza v3g v3gVar, @dza pib pibVar, @dza d5g d5gVar, @dza gm6<? super nq9, u1h> gm6Var, @dza ocd ocdVar, @dza ocd ocdVar2) {
        boolean zIsOpen = isOpen();
        if (zIsOpen) {
            this.b.updateTextLayoutResult(v3gVar, pibVar, d5gVar, gm6Var, ocdVar, ocdVar2);
        }
        return zIsOpen;
    }
}
