package defpackage;

import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 1)
@smd(26)
public final class rk0 {

    @dza
    public static final rk0 a = new rk0();
    public static final int b = 0;

    private rk0() {
    }

    @la4
    @smd(26)
    @k1b
    public final AutofillId getAutofillId(@dza ViewStructure viewStructure) {
        return viewStructure.getAutofillId();
    }

    @la4
    @smd(26)
    public final boolean isDate(@dza AutofillValue autofillValue) {
        return autofillValue.isDate();
    }

    @la4
    @smd(26)
    public final boolean isList(@dza AutofillValue autofillValue) {
        return autofillValue.isList();
    }

    @la4
    @smd(26)
    public final boolean isText(@dza AutofillValue autofillValue) {
        return autofillValue.isText();
    }

    @la4
    @smd(26)
    public final boolean isToggle(@dza AutofillValue autofillValue) {
        return autofillValue.isToggle();
    }

    @la4
    @smd(26)
    public final void setAutofillHints(@dza ViewStructure viewStructure, @dza String[] strArr) {
        viewStructure.setAutofillHints(strArr);
    }

    @la4
    @smd(26)
    public final void setAutofillId(@dza ViewStructure viewStructure, @dza AutofillId autofillId, int i) {
        viewStructure.setAutofillId(autofillId, i);
    }

    @la4
    @smd(26)
    public final void setAutofillType(@dza ViewStructure viewStructure, int i) {
        viewStructure.setAutofillType(i);
    }

    @la4
    @smd(26)
    @dza
    public final CharSequence textValue(@dza AutofillValue autofillValue) {
        return autofillValue.getTextValue();
    }
}
