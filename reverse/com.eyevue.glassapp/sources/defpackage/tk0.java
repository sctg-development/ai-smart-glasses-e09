package defpackage;

import android.view.autofill.AutofillId;

/* JADX INFO: loaded from: classes3.dex */
public class tk0 {
    public final Object a;

    @smd(26)
    private tk0(@kya AutofillId autofillId) {
        this.a = autofillId;
    }

    @kya
    @smd(26)
    public static tk0 toAutofillIdCompat(@kya AutofillId autofillId) {
        return new tk0(autofillId);
    }

    @kya
    @smd(26)
    public AutofillId toAutofillId() {
        return (AutofillId) this.a;
    }
}
