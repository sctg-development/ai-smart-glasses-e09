package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;

/* JADX INFO: loaded from: classes5.dex */
public class zq9 implements TextWatcher {
    public int a;
    public EditText b;
    public TextView c;
    public cmb d;

    public zq9(int i, EditText editText, TextView textView, cmb cmbVar) {
        this.a = i;
        this.b = editText;
        this.c = textView;
        this.d = cmbVar;
        if (editText != null) {
            int length = i - editText.getText().toString().length();
            cmb cmbVar2 = this.d;
            if (cmbVar2 == null) {
                this.c.setText(String.valueOf(length));
            } else {
                String strOnCounterChange = cmbVar2.onCounterChange(i, length);
                this.c.setText(strOnCounterChange == null ? "" : strOnCounterChange);
            }
        }
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int selectionStart = this.b.getSelectionStart();
        int selectionEnd = this.b.getSelectionEnd();
        this.b.removeTextChangedListener(this);
        if (!TextUtils.isEmpty(editable)) {
            while (editable.toString().length() > this.a) {
                editable.delete(selectionStart - 1, selectionEnd);
                selectionStart--;
                selectionEnd--;
            }
        }
        int length = this.a - editable.toString().length();
        cmb cmbVar = this.d;
        if (cmbVar != null) {
            String strOnCounterChange = cmbVar.onCounterChange(this.a, length);
            TextView textView = this.c;
            if (strOnCounterChange == null) {
                strOnCounterChange = "";
            }
            textView.setText(strOnCounterChange);
        } else {
            this.c.setText(String.valueOf(length));
        }
        this.b.setSelection(selectionStart);
        this.b.addTextChangedListener(this);
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}
