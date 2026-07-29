package defpackage;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
public final class ux3 implements g8f {
    public static final int b = 0;

    @dza
    public final o4g a;

    public ux3(@dza o4g o4gVar) {
        this.a = o4gVar;
    }

    @dza
    public final o4g getTextInputService() {
        return this.a;
    }

    @Override // defpackage.g8f
    public void hide() {
        this.a.hideSoftwareKeyboard();
    }

    @Override // defpackage.g8f
    public void show() {
        this.a.showSoftwareKeyboard();
    }
}
