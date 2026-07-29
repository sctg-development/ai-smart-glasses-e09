package defpackage;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;

/* JADX INFO: loaded from: classes5.dex */
public class br9 implements TextWatcher {
    public int a;
    public EditText b;
    public TextView c;
    public cmb d;

    public br9(int i, EditText editText, TextView textView, cmb cmbVar) {
        this.a = i;
        this.b = editText;
        this.c = textView;
        this.d = cmbVar;
        if (editText != null) {
            int iChineseLength = i - chineseLength(editText.getText().toString());
            cmb cmbVar2 = this.d;
            if (cmbVar2 == null) {
                this.c.setText(String.valueOf(iChineseLength));
            } else {
                String strOnCounterChange = cmbVar2.onCounterChange(i, iChineseLength);
                this.c.setText(strOnCounterChange == null ? "" : strOnCounterChange);
            }
        }
    }

    private int chineseLength(String str) {
        int i = 0;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        int i2 = 0;
        while (i < str.length()) {
            int i3 = i + 1;
            i2 = isChinese(str.substring(i, i3)) ? i2 + 2 : i2 + 1;
            i = i3;
        }
        return i2;
    }

    private boolean isChinese(String str) {
        Boolean bool = Boolean.TRUE;
        if (!TextUtils.isEmpty(str)) {
            int i = 0;
            while (i < str.length()) {
                int i2 = i + 1;
                if (!str.substring(i, i2).matches("[Α-￥]")) {
                    bool = Boolean.FALSE;
                }
                i = i2;
            }
        }
        return bool.booleanValue();
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        int selectionStart = this.b.getSelectionStart();
        int selectionEnd = this.b.getSelectionEnd();
        this.b.removeTextChangedListener(this);
        if (!TextUtils.isEmpty(editable)) {
            while (chineseLength(editable.toString()) > this.a) {
                editable.delete(selectionStart - 1, selectionEnd);
                selectionStart--;
                selectionEnd--;
            }
        }
        int iChineseLength = this.a - chineseLength(editable.toString());
        cmb cmbVar = this.d;
        if (cmbVar != null) {
            String strOnCounterChange = cmbVar.onCounterChange(this.a, iChineseLength);
            TextView textView = this.c;
            if (strOnCounterChange == null) {
                strOnCounterChange = "";
            }
            textView.setText(strOnCounterChange);
        } else {
            this.c.setText(String.valueOf(iChineseLength));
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
