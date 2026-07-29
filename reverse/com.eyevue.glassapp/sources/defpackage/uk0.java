package defpackage;

import android.view.autofill.AutofillId;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY})
public class uk0 {
    public final Object a;

    @smd(26)
    private uk0(@kya AutofillId autofillId) {
        this.a = autofillId;
    }

    @kya
    @smd(26)
    public static uk0 toAutofillIdCompat(@kya AutofillId autofillId) {
        return new uk0(autofillId);
    }

    @kya
    @smd(26)
    public AutofillId toAutofillId() {
        return (AutofillId) this.a;
    }
}
