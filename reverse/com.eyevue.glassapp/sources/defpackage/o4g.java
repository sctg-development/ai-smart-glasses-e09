package defpackage;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@qz3(message = "Use PlatformTextInputModifierNode instead.")
public class o4g {
    public static final int c = 8;

    @dza
    public final ugc a;

    @dza
    public final AtomicReference<u4g> b = new AtomicReference<>(null);

    public o4g(@dza ugc ugcVar) {
        this.a = ugcVar;
    }

    @k1b
    public final u4g getCurrentInputSession$ui_text_release() {
        return this.b.get();
    }

    @qz3(message = "Use SoftwareKeyboardController.hide or TextInputSession.hideSoftwareKeyboard instead.", replaceWith = @bkd(expression = "textInputSession.hideSoftwareKeyboard()", imports = {}))
    public final void hideSoftwareKeyboard() {
        this.a.hideSoftwareKeyboard();
    }

    @qz3(message = "Use SoftwareKeyboardController.show or TextInputSession.showSoftwareKeyboard instead.", replaceWith = @bkd(expression = "textInputSession.showSoftwareKeyboard()", imports = {}))
    public final void showSoftwareKeyboard() {
        if (getCurrentInputSession$ui_text_release() != null) {
            this.a.showSoftwareKeyboard();
        }
    }

    @dza
    public u4g startInput(@dza v3g v3gVar, @dza tj7 tj7Var, @dza gm6<? super List<? extends go4>, u1h> gm6Var, @dza gm6<? super sj7, u1h> gm6Var2) {
        this.a.startInput(v3gVar, tj7Var, gm6Var, gm6Var2);
        u4g u4gVar = new u4g(this, this.a);
        this.b.set(u4gVar);
        return u4gVar;
    }

    public void stopInput(@dza u4g u4gVar) {
        if (fra.a(this.b, u4gVar, null)) {
            this.a.stopInput();
        }
    }

    @cz7
    @fpd({fpd.a.LIBRARY_GROUP})
    public final void stopInput() {
        this.a.stopInput();
    }

    @cz7
    @fpd({fpd.a.LIBRARY_GROUP})
    public final void startInput() {
        this.a.startInput();
        this.b.set(new u4g(this, this.a));
    }
}
