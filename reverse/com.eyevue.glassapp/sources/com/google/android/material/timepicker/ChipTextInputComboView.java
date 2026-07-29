package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.android.material.R;
import com.google.android.material.chip.Chip;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.g6;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.o7g;
import defpackage.vfh;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {
    public final Chip a;
    public final TextInputLayout b;
    public final EditText c;
    public TextWatcher d;
    public TextView e;

    public class b extends o7g {
        public static final String b = "00";

        private b() {
        }

        @Override // defpackage.o7g, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.a.setText(ChipTextInputComboView.this.formatText("00"));
                return;
            }
            String text = ChipTextInputComboView.this.formatText(editable);
            Chip chip = ChipTextInputComboView.this.a;
            if (TextUtils.isEmpty(text)) {
                text = ChipTextInputComboView.this.formatText("00");
            }
            chip.setText(text);
        }
    }

    public ChipTextInputComboView(@kya Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String formatText(CharSequence charSequence) {
        return TimeModel.formatText(getResources(), charSequence);
    }

    private void updateHintLocales() {
        this.c.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
    }

    public void addInputFilter(InputFilter inputFilter) {
        InputFilter[] filters = this.c.getFilters();
        InputFilter[] inputFilterArr = (InputFilter[]) Arrays.copyOf(filters, filters.length + 1);
        inputFilterArr[filters.length] = inputFilter;
        this.c.setFilters(inputFilterArr);
    }

    @mkh
    public CharSequence c() {
        return this.a.getText();
    }

    public TextInputLayout getTextInput() {
        return this.b;
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.a.isChecked();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        updateHintLocales();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        this.a.setChecked(z);
        this.c.setVisibility(z ? 0 : 4);
        this.a.setVisibility(z ? 8 : 0);
        if (isChecked()) {
            jjh.requestFocusAndShowKeyboard(this.c);
        }
    }

    public void setChipDelegate(g6 g6Var) {
        vfh.setAccessibilityDelegate(this.a, g6Var);
    }

    public void setCursorVisible(boolean z) {
        this.c.setCursorVisible(z);
    }

    public void setHelperText(CharSequence charSequence) {
        this.e.setText(charSequence);
    }

    @Override // android.view.View
    public void setOnClickListener(@l1b View.OnClickListener onClickListener) {
        this.a.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        this.a.setTag(i, obj);
    }

    public void setText(CharSequence charSequence) {
        String text = formatText(charSequence);
        this.a.setText(text);
        if (TextUtils.isEmpty(text)) {
            return;
        }
        this.c.removeTextChangedListener(this.d);
        this.c.setText(text);
        this.c.addTextChangedListener(this.d);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.a.toggle();
    }

    public ChipTextInputComboView(@kya Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ChipTextInputComboView(@kya Context context, @l1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Chip chip = (Chip) layoutInflaterFrom.inflate(R.layout.material_time_chip, (ViewGroup) this, false);
        this.a = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) layoutInflaterFrom.inflate(R.layout.material_time_input, (ViewGroup) this, false);
        this.b = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.c = editText;
        editText.setVisibility(4);
        b bVar = new b();
        this.d = bVar;
        editText.addTextChangedListener(bVar);
        updateHintLocales();
        addView(chip);
        addView(textInputLayout);
        this.e = (TextView) findViewById(R.id.material_label);
        editText.setId(vfh.generateViewId());
        vfh.setLabelFor(this.e, editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }
}
