package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.R;
import com.google.android.material.button.MaterialButtonToggleGroup;
import defpackage.e02;
import defpackage.hbg;
import defpackage.i7;
import defpackage.jjh;
import defpackage.m92;
import defpackage.o7g;
import defpackage.r20;
import java.lang.reflect.Field;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class e implements TimePickerView.f, hbg {
    public final EditText C;
    public final EditText F;
    public MaterialButtonToggleGroup H;
    public final LinearLayout a;
    public final TimeModel b;
    public final TextWatcher c = new a();
    public final TextWatcher d = new b();
    public final ChipTextInputComboView e;
    public final ChipTextInputComboView f;
    public final com.google.android.material.timepicker.d m;

    public class a extends o7g {
        public a() {
        }

        @Override // defpackage.o7g, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    e.this.b.setMinute(0);
                } else {
                    e.this.b.setMinute(Integer.parseInt(editable.toString()));
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public class b extends o7g {
        public b() {
        }

        @Override // defpackage.o7g, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            try {
                if (TextUtils.isEmpty(editable)) {
                    e.this.b.setHour(0);
                } else {
                    e.this.b.setHour(Integer.parseInt(editable.toString()));
                }
            } catch (NumberFormatException unused) {
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            e.this.onSelectionChanged(((Integer) view.getTag(R.id.selection_type)).intValue());
        }
    }

    public class d extends e02 {
        public final /* synthetic */ TimeModel b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, int i, TimeModel timeModel) {
            super(context, i);
            this.b = timeModel;
        }

        @Override // defpackage.e02, defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            i7Var.setContentDescription(view.getResources().getString(this.b.getHourContentDescriptionResId(), String.valueOf(this.b.getHourForDisplay())));
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.timepicker.e$e, reason: collision with other inner class name */
    public class C0257e extends e02 {
        public final /* synthetic */ TimeModel b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0257e(Context context, int i, TimeModel timeModel) {
            super(context, i);
            this.b = timeModel;
        }

        @Override // defpackage.e02, defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            i7Var.setContentDescription(view.getResources().getString(R.string.material_minute_suffix, String.valueOf(this.b.e)));
        }
    }

    public e(LinearLayout linearLayout, TimeModel timeModel) {
        this.a = linearLayout;
        this.b = timeModel;
        Resources resources = linearLayout.getResources();
        ChipTextInputComboView chipTextInputComboView = (ChipTextInputComboView) linearLayout.findViewById(R.id.material_minute_text_input);
        this.e = chipTextInputComboView;
        ChipTextInputComboView chipTextInputComboView2 = (ChipTextInputComboView) linearLayout.findViewById(R.id.material_hour_text_input);
        this.f = chipTextInputComboView2;
        TextView textView = (TextView) chipTextInputComboView.findViewById(R.id.material_label);
        TextView textView2 = (TextView) chipTextInputComboView2.findViewById(R.id.material_label);
        textView.setText(resources.getString(R.string.material_timepicker_minute));
        textView2.setText(resources.getString(R.string.material_timepicker_hour));
        chipTextInputComboView.setTag(R.id.selection_type, 12);
        chipTextInputComboView2.setTag(R.id.selection_type, 10);
        if (timeModel.c == 0) {
            setupPeriodToggle();
        }
        c cVar = new c();
        chipTextInputComboView2.setOnClickListener(cVar);
        chipTextInputComboView.setOnClickListener(cVar);
        chipTextInputComboView2.addInputFilter(timeModel.getHourInputValidator());
        chipTextInputComboView.addInputFilter(timeModel.getMinuteInputValidator());
        this.C = chipTextInputComboView2.getTextInput().getEditText();
        this.F = chipTextInputComboView.getTextInput().getEditText();
        this.m = new com.google.android.material.timepicker.d(chipTextInputComboView2, chipTextInputComboView, timeModel);
        chipTextInputComboView2.setChipDelegate(new d(linearLayout.getContext(), R.string.material_hour_selection, timeModel));
        chipTextInputComboView.setChipDelegate(new C0257e(linearLayout.getContext(), R.string.material_minute_selection, timeModel));
        initialize();
    }

    private void addTextWatchers() {
        this.C.addTextChangedListener(this.d);
        this.F.addTextChangedListener(this.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupPeriodToggle$0(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z) {
        if (z) {
            this.b.setPeriod(i == R.id.material_clock_period_pm_button ? 1 : 0);
        }
    }

    private void removeTextWatchers() {
        this.C.removeTextChangedListener(this.d);
        this.F.removeTextChangedListener(this.c);
    }

    private static void setCursorDrawableColor(EditText editText, @m92 int i) {
        try {
            Context context = editText.getContext();
            Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
            declaredField.setAccessible(true);
            int i2 = declaredField.getInt(editText);
            Field declaredField2 = TextView.class.getDeclaredField("mEditor");
            declaredField2.setAccessible(true);
            Object obj = declaredField2.get(editText);
            Field declaredField3 = obj.getClass().getDeclaredField("mCursorDrawable");
            declaredField3.setAccessible(true);
            Drawable drawable = r20.getDrawable(context, i2);
            drawable.setColorFilter(i, PorterDuff.Mode.SRC_IN);
            declaredField3.set(obj, new Drawable[]{drawable, drawable});
        } catch (Throwable unused) {
        }
    }

    private void setTime(TimeModel timeModel) {
        removeTextWatchers();
        Locale locale = this.a.getResources().getConfiguration().locale;
        String str = String.format(locale, TimeModel.C, Integer.valueOf(timeModel.e));
        String str2 = String.format(locale, TimeModel.C, Integer.valueOf(timeModel.getHourForDisplay()));
        this.e.setText(str);
        this.f.setText(str2);
        addTextWatchers();
        updateSelection();
    }

    private void setupPeriodToggle() {
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this.a.findViewById(R.id.material_clock_period_toggle);
        this.H = materialButtonToggleGroup;
        materialButtonToggleGroup.addOnButtonCheckedListener(new MaterialButtonToggleGroup.d() { // from class: ibg
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.d
            public final void onButtonChecked(MaterialButtonToggleGroup materialButtonToggleGroup2, int i, boolean z) {
                this.a.lambda$setupPeriodToggle$0(materialButtonToggleGroup2, i, z);
            }
        });
        this.H.setVisibility(0);
        updateSelection();
    }

    private void updateSelection() {
        MaterialButtonToggleGroup materialButtonToggleGroup = this.H;
        if (materialButtonToggleGroup == null) {
            return;
        }
        materialButtonToggleGroup.check(this.b.m == 0 ? R.id.material_clock_period_am_button : R.id.material_clock_period_pm_button);
    }

    public void clearCheck() {
        this.e.setChecked(false);
        this.f.setChecked(false);
    }

    @Override // defpackage.hbg
    public void hide() {
        View focusedChild = this.a.getFocusedChild();
        if (focusedChild != null) {
            jjh.hideKeyboard(focusedChild);
        }
        this.a.setVisibility(8);
    }

    @Override // defpackage.hbg
    public void initialize() {
        addTextWatchers();
        setTime(this.b);
        this.m.bind();
    }

    @Override // defpackage.hbg
    public void invalidate() {
        setTime(this.b);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.f
    public void onSelectionChanged(int i) {
        this.b.f = i;
        this.e.setChecked(i == 12);
        this.f.setChecked(i == 10);
        updateSelection();
    }

    public void resetChecked() {
        this.e.setChecked(this.b.f == 12);
        this.f.setChecked(this.b.f == 10);
    }

    @Override // defpackage.hbg
    public void show() {
        this.a.setVisibility(0);
        onSelectionChanged(this.b.f);
    }
}
