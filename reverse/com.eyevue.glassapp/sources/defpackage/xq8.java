package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nLegacyPlatformTextInputServiceAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LegacyPlatformTextInputServiceAdapter.kt\nandroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,80:1\n1#2:81\n*E\n"})
public abstract class xq8 implements ugc {
    public static final int b = 8;

    @k1b
    public a a;

    public interface a {
        @k1b
        ri8 getLayoutCoordinates();

        @k1b
        dr8 getLegacyTextFieldState();

        @k1b
        g8f getSoftwareKeyboardController();

        @k1b
        k3g getTextFieldSelectionManager();

        @dza
        bgh getViewConfiguration();

        @k1b
        s68 launchTextInputSession(@dza wm6<? super vgc, ? super uy2<?>, ? extends Object> wm6Var);
    }

    @k1b
    public final a a() {
        return this.a;
    }

    @Override // defpackage.ugc
    public final void hideSoftwareKeyboard() {
        g8f softwareKeyboardController;
        a aVar = this.a;
        if (aVar == null || (softwareKeyboardController = aVar.getSoftwareKeyboardController()) == null) {
            return;
        }
        softwareKeyboardController.hide();
    }

    public final void registerModifier(@dza a aVar) {
        if (this.a != null) {
            throw new IllegalStateException("Expected textInputModifierNode to be null");
        }
        this.a = aVar;
    }

    @Override // defpackage.ugc
    public final void showSoftwareKeyboard() {
        g8f softwareKeyboardController;
        a aVar = this.a;
        if (aVar == null || (softwareKeyboardController = aVar.getSoftwareKeyboardController()) == null) {
            return;
        }
        softwareKeyboardController.show();
    }

    public abstract void startStylusHandwriting();

    public final void unregisterModifier(@dza a aVar) {
        if (this.a == aVar) {
            this.a = null;
            return;
        }
        throw new IllegalStateException(("Expected textInputModifierNode to be " + aVar + " but was " + this.a).toString());
    }
}
