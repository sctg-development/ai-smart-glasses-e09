package com.google.android.material.timepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.R;
import com.google.android.material.button.MaterialButton;
import defpackage.fpd;
import defpackage.hbg;
import defpackage.kya;
import defpackage.l1b;
import defpackage.mkh;
import defpackage.nu7;
import defpackage.qnf;
import defpackage.rp9;
import defpackage.tkf;
import defpackage.ui4;
import defpackage.vfh;
import defpackage.vn1;
import defpackage.xi9;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class MaterialTimePicker extends DialogFragment implements TimePickerView.d {
    public static final int l1 = 0;
    public static final int m1 = 1;
    public static final String n1 = "TIME_PICKER_TIME_MODEL";
    public static final String o1 = "TIME_PICKER_INPUT_MODE";
    public static final String p1 = "TIME_PICKER_TITLE_RES";
    public static final String q1 = "TIME_PICKER_TITLE_TEXT";
    public static final String r1 = "TIME_PICKER_POSITIVE_BUTTON_TEXT_RES";
    public static final String s1 = "TIME_PICKER_POSITIVE_BUTTON_TEXT";
    public static final String t1 = "TIME_PICKER_NEGATIVE_BUTTON_TEXT_RES";
    public static final String u1 = "TIME_PICKER_NEGATIVE_BUTTON_TEXT";
    public static final String v1 = "TIME_PICKER_OVERRIDE_THEME_RES_ID";

    @l1b
    public e C;

    @l1b
    public hbg F;

    @ui4
    public int H;

    @ui4
    public int L;
    public CharSequence N;
    public CharSequence X;
    public CharSequence Z;
    public TimePickerView e;
    public ViewStub f;
    public MaterialButton g1;
    public Button h1;
    public TimeModel j1;

    @l1b
    public com.google.android.material.timepicker.c m;
    public final Set<View.OnClickListener> a = new LinkedHashSet();
    public final Set<View.OnClickListener> b = new LinkedHashSet();
    public final Set<DialogInterface.OnCancelListener> c = new LinkedHashSet();
    public final Set<DialogInterface.OnDismissListener> d = new LinkedHashSet();

    @tkf
    public int M = 0;

    @tkf
    public int Q = 0;

    @tkf
    public int Y = 0;
    public int i1 = 0;
    public int k1 = 0;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = MaterialTimePicker.this.a.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            MaterialTimePicker.this.dismiss();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Iterator it = MaterialTimePicker.this.b.iterator();
            while (it.hasNext()) {
                ((View.OnClickListener) it.next()).onClick(view);
            }
            MaterialTimePicker.this.dismiss();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MaterialTimePicker materialTimePicker = MaterialTimePicker.this;
            materialTimePicker.i1 = materialTimePicker.i1 == 0 ? 1 : 0;
            MaterialTimePicker materialTimePicker2 = MaterialTimePicker.this;
            materialTimePicker2.updateInputMode(materialTimePicker2.g1);
        }
    }

    public static final class d {

        @l1b
        public Integer b;
        public CharSequence d;
        public CharSequence f;
        public CharSequence h;
        public TimeModel a = new TimeModel();

        @tkf
        public int c = 0;

        @tkf
        public int e = 0;

        @tkf
        public int g = 0;
        public int i = 0;

        @kya
        public MaterialTimePicker build() {
            return MaterialTimePicker.newInstance(this);
        }

        @vn1
        @kya
        public d setHour(@nu7(from = 0, to = 23) int i) {
            this.a.setHourOfDay(i);
            return this;
        }

        @vn1
        @kya
        public d setInputMode(int i) {
            this.b = Integer.valueOf(i);
            return this;
        }

        @vn1
        @kya
        public d setMinute(@nu7(from = 0, to = 59) int i) {
            this.a.setMinute(i);
            return this;
        }

        @vn1
        @kya
        public d setNegativeButtonText(@tkf int i) {
            this.g = i;
            return this;
        }

        @vn1
        @kya
        public d setPositiveButtonText(@tkf int i) {
            this.e = i;
            return this;
        }

        @vn1
        @kya
        public d setTheme(@qnf int i) {
            this.i = i;
            return this;
        }

        @vn1
        @kya
        public d setTimeFormat(int i) {
            TimeModel timeModel = this.a;
            int i2 = timeModel.d;
            int i3 = timeModel.e;
            TimeModel timeModel2 = new TimeModel(i);
            this.a = timeModel2;
            timeModel2.setMinute(i3);
            this.a.setHourOfDay(i2);
            return this;
        }

        @vn1
        @kya
        public d setTitleText(@tkf int i) {
            this.c = i;
            return this;
        }

        @vn1
        @kya
        public d setNegativeButtonText(@l1b CharSequence charSequence) {
            this.h = charSequence;
            return this;
        }

        @vn1
        @kya
        public d setPositiveButtonText(@l1b CharSequence charSequence) {
            this.f = charSequence;
            return this;
        }

        @vn1
        @kya
        public d setTitleText(@l1b CharSequence charSequence) {
            this.d = charSequence;
            return this;
        }
    }

    private Pair<Integer, Integer> dataForMode(int i) {
        if (i == 0) {
            return new Pair<>(Integer.valueOf(this.H), Integer.valueOf(R.string.material_timepicker_text_input_mode_description));
        }
        if (i == 1) {
            return new Pair<>(Integer.valueOf(this.L), Integer.valueOf(R.string.material_timepicker_clock_mode_description));
        }
        throw new IllegalArgumentException("no icon for mode: " + i);
    }

    private int getThemeResId() {
        int i = this.k1;
        if (i != 0) {
            return i;
        }
        TypedValue typedValueResolve = xi9.resolve(requireContext(), R.attr.materialTimePickerTheme);
        if (typedValueResolve == null) {
            return 0;
        }
        return typedValueResolve.data;
    }

    private hbg initializeOrRetrieveActivePresenterForMode(int i, @kya TimePickerView timePickerView, @kya ViewStub viewStub) {
        if (i != 0) {
            if (this.C == null) {
                this.C = new e((LinearLayout) viewStub.inflate(), this.j1);
            }
            this.C.clearCheck();
            return this.C;
        }
        com.google.android.material.timepicker.c cVar = this.m;
        if (cVar == null) {
            cVar = new com.google.android.material.timepicker.c(timePickerView, this.j1);
        }
        this.m = cVar;
        return cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$0() {
        hbg hbgVar = this.F;
        if (hbgVar instanceof e) {
            ((e) hbgVar).resetChecked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @kya
    public static MaterialTimePicker newInstance(@kya d dVar) {
        MaterialTimePicker materialTimePicker = new MaterialTimePicker();
        Bundle bundle = new Bundle();
        bundle.putParcelable(n1, dVar.a);
        if (dVar.b != null) {
            bundle.putInt(o1, dVar.b.intValue());
        }
        bundle.putInt(p1, dVar.c);
        if (dVar.d != null) {
            bundle.putCharSequence(q1, dVar.d);
        }
        bundle.putInt(r1, dVar.e);
        if (dVar.f != null) {
            bundle.putCharSequence(s1, dVar.f);
        }
        bundle.putInt(t1, dVar.g);
        if (dVar.h != null) {
            bundle.putCharSequence(u1, dVar.h);
        }
        bundle.putInt(v1, dVar.i);
        materialTimePicker.setArguments(bundle);
        return materialTimePicker;
    }

    private void restoreState(@l1b Bundle bundle) {
        if (bundle == null) {
            return;
        }
        TimeModel timeModel = (TimeModel) bundle.getParcelable(n1);
        this.j1 = timeModel;
        if (timeModel == null) {
            this.j1 = new TimeModel();
        }
        this.i1 = bundle.getInt(o1, this.j1.c != 1 ? 0 : 1);
        this.M = bundle.getInt(p1, 0);
        this.N = bundle.getCharSequence(q1);
        this.Q = bundle.getInt(r1, 0);
        this.X = bundle.getCharSequence(s1);
        this.Y = bundle.getInt(t1, 0);
        this.Z = bundle.getCharSequence(u1);
        this.k1 = bundle.getInt(v1, 0);
    }

    private void updateCancelButtonVisibility() {
        Button button = this.h1;
        if (button != null) {
            button.setVisibility(isCancelable() ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateInputMode(MaterialButton materialButton) {
        if (materialButton == null || this.e == null || this.f == null) {
            return;
        }
        hbg hbgVar = this.F;
        if (hbgVar != null) {
            hbgVar.hide();
        }
        hbg hbgVarInitializeOrRetrieveActivePresenterForMode = initializeOrRetrieveActivePresenterForMode(this.i1, this.e, this.f);
        this.F = hbgVarInitializeOrRetrieveActivePresenterForMode;
        hbgVarInitializeOrRetrieveActivePresenterForMode.show();
        this.F.invalidate();
        Pair<Integer, Integer> pairDataForMode = dataForMode(this.i1);
        materialButton.setIconResource(((Integer) pairDataForMode.first).intValue());
        materialButton.setContentDescription(getResources().getString(((Integer) pairDataForMode.second).intValue()));
        materialButton.sendAccessibilityEvent(4);
    }

    public boolean addOnCancelListener(@kya DialogInterface.OnCancelListener onCancelListener) {
        return this.c.add(onCancelListener);
    }

    public boolean addOnDismissListener(@kya DialogInterface.OnDismissListener onDismissListener) {
        return this.d.add(onDismissListener);
    }

    public boolean addOnNegativeButtonClickListener(@kya View.OnClickListener onClickListener) {
        return this.b.add(onClickListener);
    }

    public boolean addOnPositiveButtonClickListener(@kya View.OnClickListener onClickListener) {
        return this.a.add(onClickListener);
    }

    public void clearOnCancelListeners() {
        this.c.clear();
    }

    public void clearOnDismissListeners() {
        this.d.clear();
    }

    public void clearOnNegativeButtonClickListeners() {
        this.b.clear();
    }

    public void clearOnPositiveButtonClickListeners() {
        this.a.clear();
    }

    @nu7(from = 0, to = 23)
    public int getHour() {
        return this.j1.d % 24;
    }

    public int getInputMode() {
        return this.i1;
    }

    @nu7(from = 0, to = 59)
    public int getMinute() {
        return this.j1.e;
    }

    @l1b
    public com.google.android.material.timepicker.c i() {
        return this.m;
    }

    @mkh
    public void j(@l1b hbg hbgVar) {
        this.F = hbgVar;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public final void onCancel(@kya DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnCancelListener> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@l1b Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        restoreState(bundle);
    }

    @Override // androidx.fragment.app.DialogFragment
    @kya
    public final Dialog onCreateDialog(@l1b Bundle bundle) {
        Dialog dialog = new Dialog(requireContext(), getThemeResId());
        Context context = dialog.getContext();
        int iResolveOrThrow = xi9.resolveOrThrow(context, R.attr.colorSurface, MaterialTimePicker.class.getCanonicalName());
        rp9 rp9Var = new rp9(context, null, R.attr.materialTimePickerStyle, R.style.Widget_MaterialComponents_TimePicker);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, R.styleable.MaterialTimePicker, R.attr.materialTimePickerStyle, R.style.Widget_MaterialComponents_TimePicker);
        this.L = typedArrayObtainStyledAttributes.getResourceId(R.styleable.MaterialTimePicker_clockIcon, 0);
        this.H = typedArrayObtainStyledAttributes.getResourceId(R.styleable.MaterialTimePicker_keyboardIcon, 0);
        typedArrayObtainStyledAttributes.recycle();
        rp9Var.initializeElevationOverlay(context);
        rp9Var.setFillColor(ColorStateList.valueOf(iResolveOrThrow));
        Window window = dialog.getWindow();
        window.setBackgroundDrawable(rp9Var);
        window.requestFeature(1);
        window.setLayout(-2, -2);
        rp9Var.setElevation(vfh.getElevation(window.getDecorView()));
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    @kya
    public final View onCreateView(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, @l1b Bundle bundle) {
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(R.layout.material_timepicker_dialog, viewGroup);
        TimePickerView timePickerView = (TimePickerView) viewGroup2.findViewById(R.id.material_timepicker_view);
        this.e = timePickerView;
        timePickerView.setOnDoubleTapListener(this);
        this.f = (ViewStub) viewGroup2.findViewById(R.id.material_textinput_timepicker);
        this.g1 = (MaterialButton) viewGroup2.findViewById(R.id.material_timepicker_mode_button);
        TextView textView = (TextView) viewGroup2.findViewById(R.id.header_title);
        int i = this.M;
        if (i != 0) {
            textView.setText(i);
        } else if (!TextUtils.isEmpty(this.N)) {
            textView.setText(this.N);
        }
        updateInputMode(this.g1);
        Button button = (Button) viewGroup2.findViewById(R.id.material_timepicker_ok_button);
        button.setOnClickListener(new a());
        int i2 = this.Q;
        if (i2 != 0) {
            button.setText(i2);
        } else if (!TextUtils.isEmpty(this.X)) {
            button.setText(this.X);
        }
        Button button2 = (Button) viewGroup2.findViewById(R.id.material_timepicker_cancel_button);
        this.h1 = button2;
        button2.setOnClickListener(new b());
        int i3 = this.Y;
        if (i3 != 0) {
            this.h1.setText(i3);
        } else if (!TextUtils.isEmpty(this.Z)) {
            this.h1.setText(this.Z);
        }
        updateCancelButtonVisibility();
        this.g1.setOnClickListener(new c());
        return viewGroup2;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.F = null;
        this.m = null;
        this.C = null;
        TimePickerView timePickerView = this.e;
        if (timePickerView != null) {
            timePickerView.setOnDoubleTapListener(null);
            this.e = null;
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@kya DialogInterface dialogInterface) {
        Iterator<DialogInterface.OnDismissListener> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().onDismiss(dialogInterface);
        }
        super.onDismiss(dialogInterface);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.d
    @fpd({fpd.a.LIBRARY_GROUP})
    public void onDoubleTap() {
        this.i1 = 1;
        updateInputMode(this.g1);
        this.C.resetChecked();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(@kya Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable(n1, this.j1);
        bundle.putInt(o1, this.i1);
        bundle.putInt(p1, this.M);
        bundle.putCharSequence(q1, this.N);
        bundle.putInt(r1, this.Q);
        bundle.putCharSequence(s1, this.X);
        bundle.putInt(t1, this.Y);
        bundle.putCharSequence(u1, this.Z);
        bundle.putInt(v1, this.k1);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@kya View view, @l1b Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.F instanceof e) {
            view.postDelayed(new Runnable() { // from class: xp9
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onViewCreated$0();
                }
            }, 100L);
        }
    }

    public boolean removeOnCancelListener(@kya DialogInterface.OnCancelListener onCancelListener) {
        return this.c.remove(onCancelListener);
    }

    public boolean removeOnDismissListener(@kya DialogInterface.OnDismissListener onDismissListener) {
        return this.d.remove(onDismissListener);
    }

    public boolean removeOnNegativeButtonClickListener(@kya View.OnClickListener onClickListener) {
        return this.b.remove(onClickListener);
    }

    public boolean removeOnPositiveButtonClickListener(@kya View.OnClickListener onClickListener) {
        return this.a.remove(onClickListener);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void setCancelable(boolean z) {
        super.setCancelable(z);
        updateCancelButtonVisibility();
    }

    public void setHour(@nu7(from = 0, to = 23) int i) {
        this.j1.setHour(i);
        hbg hbgVar = this.F;
        if (hbgVar != null) {
            hbgVar.invalidate();
        }
    }

    public void setMinute(@nu7(from = 0, to = 59) int i) {
        this.j1.setMinute(i);
        hbg hbgVar = this.F;
        if (hbgVar != null) {
            hbgVar.invalidate();
        }
    }
}
