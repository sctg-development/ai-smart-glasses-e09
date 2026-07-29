package defpackage;

import android.view.View;
import android.view.autofill.AutofillManager;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@smd(26)
public final class sk0 extends AutofillManager.AutofillCallback {

    @dza
    public static final sk0 a = new sk0();
    public static final int b = 0;

    private sk0() {
    }

    @Override // android.view.autofill.AutofillManager.AutofillCallback
    public void onAutofillEvent(@dza View view, int i, int i2) {
        super.onAutofillEvent(view, i, i2);
    }

    @la4
    @o55
    public final void register(@dza po poVar) {
        poVar.getAutofillManager().registerCallback(this);
    }

    @la4
    @o55
    public final void unregister(@dza po poVar) {
        poVar.getAutofillManager().unregisterCallback(this);
    }
}
