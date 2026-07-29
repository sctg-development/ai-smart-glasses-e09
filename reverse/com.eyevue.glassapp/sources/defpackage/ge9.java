package defpackage;

import androidx.core.app.ActivityOptionsCompat;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
public final class ge9<I, O> extends rc<I> {
    public static final int c = 8;

    @dza
    public final sc<I> a;

    @dza
    public final bff<mc<I, O>> b;

    /* JADX WARN: Multi-variable type inference failed */
    public ge9(@dza sc<I> scVar, @dza bff<? extends mc<I, O>> bffVar) {
        this.a = scVar;
        this.b = bffVar;
    }

    @Override // defpackage.rc
    @dza
    public mc<I, ?> getContract() {
        return this.b.getValue();
    }

    @Override // defpackage.rc
    public void launch(I i, @k1b ActivityOptionsCompat activityOptionsCompat) {
        this.a.launch(i, activityOptionsCompat);
    }

    @Override // defpackage.rc
    @qz3(message = "Registration is automatically handled by rememberLauncherForActivityResult")
    public void unregister() {
        throw new UnsupportedOperationException("Registration is automatically handled by rememberLauncherForActivityResult");
    }
}
