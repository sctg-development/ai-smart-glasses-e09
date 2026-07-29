package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.blankj.utilcode.util.f;
import com.google.android.material.R;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.awb;
import defpackage.fpd;
import defpackage.fqc;
import defpackage.kya;
import defpackage.l1b;
import defpackage.s7h;
import defpackage.snb;
import defpackage.te9;
import defpackage.xi9;
import defpackage.zh3;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public class RangeDateSelector implements DateSelector<awb<Long, Long>> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new c();

    @l1b
    public SimpleDateFormat C;

    @l1b
    public CharSequence a;
    public String b;
    public final String c = f.z;

    @l1b
    public Long d = null;

    @l1b
    public Long e = null;

    @l1b
    public Long f = null;

    @l1b
    public Long m = null;

    public class a extends com.google.android.material.datepicker.a {
        public final /* synthetic */ TextInputLayout C;
        public final /* synthetic */ TextInputLayout F;
        public final /* synthetic */ snb H;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, snb snbVar) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.C = textInputLayout2;
            this.F = textInputLayout3;
            this.H = snbVar;
        }

        @Override // com.google.android.material.datepicker.a
        public void c() {
            RangeDateSelector.this.f = null;
            RangeDateSelector.this.updateIfValidTextProposal(this.C, this.F, this.H);
        }

        @Override // com.google.android.material.datepicker.a
        public void d(@l1b Long l) {
            RangeDateSelector.this.f = l;
            RangeDateSelector.this.updateIfValidTextProposal(this.C, this.F, this.H);
        }
    }

    public class b extends com.google.android.material.datepicker.a {
        public final /* synthetic */ TextInputLayout C;
        public final /* synthetic */ TextInputLayout F;
        public final /* synthetic */ snb H;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, snb snbVar) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.C = textInputLayout2;
            this.F = textInputLayout3;
            this.H = snbVar;
        }

        @Override // com.google.android.material.datepicker.a
        public void c() {
            RangeDateSelector.this.m = null;
            RangeDateSelector.this.updateIfValidTextProposal(this.C, this.F, this.H);
        }

        @Override // com.google.android.material.datepicker.a
        public void d(@l1b Long l) {
            RangeDateSelector.this.m = l;
            RangeDateSelector.this.updateIfValidTextProposal(this.C, this.F, this.H);
        }
    }

    public class c implements Parcelable.Creator<RangeDateSelector> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @kya
        public RangeDateSelector createFromParcel(@kya Parcel parcel) {
            RangeDateSelector rangeDateSelector = new RangeDateSelector();
            rangeDateSelector.d = (Long) parcel.readValue(Long.class.getClassLoader());
            rangeDateSelector.e = (Long) parcel.readValue(Long.class.getClassLoader());
            return rangeDateSelector;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @kya
        public RangeDateSelector[] newArray(int i) {
            return new RangeDateSelector[i];
        }
    }

    private void clearInvalidRange(@kya TextInputLayout textInputLayout, @kya TextInputLayout textInputLayout2) {
        if (textInputLayout.getError() != null && this.b.contentEquals(textInputLayout.getError())) {
            textInputLayout.setError(null);
        }
        if (textInputLayout2.getError() == null || !f.z.contentEquals(textInputLayout2.getError())) {
            return;
        }
        textInputLayout2.setError(null);
    }

    private boolean isValidRange(long j, long j2) {
        return j <= j2;
    }

    private void setInvalidRange(@kya TextInputLayout textInputLayout, @kya TextInputLayout textInputLayout2) {
        textInputLayout.setError(this.b);
        textInputLayout2.setError(f.z);
    }

    private void updateError(@kya TextInputLayout textInputLayout, @kya TextInputLayout textInputLayout2) {
        if (!TextUtils.isEmpty(textInputLayout.getError())) {
            this.a = textInputLayout.getError();
        } else if (TextUtils.isEmpty(textInputLayout2.getError())) {
            this.a = null;
        } else {
            this.a = textInputLayout2.getError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateIfValidTextProposal(@kya TextInputLayout textInputLayout, @kya TextInputLayout textInputLayout2, @kya snb<awb<Long, Long>> snbVar) {
        Long l = this.f;
        if (l == null || this.m == null) {
            clearInvalidRange(textInputLayout, textInputLayout2);
            snbVar.onIncompleteSelectionChanged();
        } else if (isValidRange(l.longValue(), this.m.longValue())) {
            this.d = this.f;
            this.e = this.m;
            snbVar.onSelectionChanged(getSelection());
        } else {
            setInvalidRange(textInputLayout, textInputLayout2);
            snbVar.onIncompleteSelectionChanged();
        }
        updateError(textInputLayout, textInputLayout2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int getDefaultThemeResId(@kya Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return xi9.resolveOrThrow(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(R.dimen.mtrl_calendar_maximum_default_fullscreen_minor_axis) ? R.attr.materialCalendarTheme : R.attr.materialCalendarFullscreenTheme, MaterialDatePicker.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int getDefaultTitleResId() {
        return R.string.mtrl_picker_range_header_title;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @l1b
    public String getError() {
        if (TextUtils.isEmpty(this.a)) {
            return null;
        }
        return this.a.toString();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @kya
    public Collection<Long> getSelectedDays() {
        ArrayList arrayList = new ArrayList();
        Long l = this.d;
        if (l != null) {
            arrayList.add(l);
        }
        Long l2 = this.e;
        if (l2 != null) {
            arrayList.add(l2);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @kya
    public Collection<awb<Long, Long>> getSelectedRanges() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new awb(this.d, this.e));
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @kya
    public String getSelectionContentDescription(@kya Context context) {
        Resources resources = context.getResources();
        awb<String, String> awbVarA = zh3.a(this.d, this.e);
        String str = awbVarA.a;
        String string = str == null ? resources.getString(R.string.mtrl_picker_announce_current_selection_none) : str;
        String str2 = awbVarA.b;
        return resources.getString(R.string.mtrl_picker_announce_current_range_selection, string, str2 == null ? resources.getString(R.string.mtrl_picker_announce_current_selection_none) : str2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @kya
    public String getSelectionDisplayString(@kya Context context) {
        Resources resources = context.getResources();
        Long l = this.d;
        if (l == null && this.e == null) {
            return resources.getString(R.string.mtrl_picker_range_header_unselected);
        }
        Long l2 = this.e;
        if (l2 == null) {
            return resources.getString(R.string.mtrl_picker_range_header_only_start_selected, zh3.c(l.longValue()));
        }
        if (l == null) {
            return resources.getString(R.string.mtrl_picker_range_header_only_end_selected, zh3.c(l2.longValue()));
        }
        awb<String, String> awbVarA = zh3.a(l, l2);
        return resources.getString(R.string.mtrl_picker_range_header_selected, awbVarA.a, awbVarA.b);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean isSelectionComplete() {
        Long l = this.d;
        return (l == null || this.e == null || !isValidRange(l.longValue(), this.e.longValue())) ? false : true;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public View onCreateTextInputView(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, @l1b Bundle bundle, CalendarConstraints calendarConstraints, @kya snb<awb<Long, Long>> snbVar) {
        View viewInflate = layoutInflater.inflate(R.layout.mtrl_picker_text_input_date_range, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(R.id.mtrl_picker_text_input_range_start);
        TextInputLayout textInputLayout2 = (TextInputLayout) viewInflate.findViewById(R.id.mtrl_picker_text_input_range_end);
        textInputLayout.setErrorAccessibilityLiveRegion(0);
        textInputLayout2.setErrorAccessibilityLiveRegion(0);
        EditText editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        if (te9.isDateInputKeyboardMissingSeparatorCharacters()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        this.b = viewInflate.getResources().getString(R.string.mtrl_picker_invalid_range);
        SimpleDateFormat simpleDateFormatE = this.C;
        boolean z = simpleDateFormatE != null;
        if (!z) {
            simpleDateFormatE = s7h.e();
        }
        SimpleDateFormat simpleDateFormat = simpleDateFormatE;
        Long l = this.d;
        if (l != null) {
            editText.setText(simpleDateFormat.format(l));
            this.f = this.d;
        }
        Long l2 = this.e;
        if (l2 != null) {
            editText2.setText(simpleDateFormat.format(l2));
            this.m = this.e;
        }
        String pattern = z ? simpleDateFormat.toPattern() : s7h.f(viewInflate.getResources(), simpleDateFormat);
        textInputLayout.setPlaceholderText(pattern);
        textInputLayout2.setPlaceholderText(pattern);
        editText.addTextChangedListener(new a(pattern, simpleDateFormat, textInputLayout, calendarConstraints, textInputLayout, textInputLayout2, snbVar));
        editText2.addTextChangedListener(new b(pattern, simpleDateFormat, textInputLayout2, calendarConstraints, textInputLayout, textInputLayout2, snbVar));
        DateSelector.showKeyboardWithAutoHideBehavior(editText, editText2);
        return viewInflate;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void select(long j) {
        Long l = this.d;
        if (l == null) {
            this.d = Long.valueOf(j);
        } else if (this.e == null && isValidRange(l.longValue(), j)) {
            this.e = Long.valueOf(j);
        } else {
            this.e = null;
            this.d = Long.valueOf(j);
        }
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void setTextInputFormat(@l1b SimpleDateFormat simpleDateFormat) {
        this.C = simpleDateFormat;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@kya Parcel parcel, int i) {
        parcel.writeValue(this.d);
        parcel.writeValue(this.e);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.material.datepicker.DateSelector
    @kya
    public awb<Long, Long> getSelection() {
        return new awb<>(this.d, this.e);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void setSelection(@kya awb<Long, Long> awbVar) {
        Long l = awbVar.a;
        if (l != null && awbVar.b != null) {
            fqc.checkArgument(isValidRange(l.longValue(), awbVar.b.longValue()));
        }
        Long l2 = awbVar.a;
        this.d = l2 == null ? null : Long.valueOf(s7h.a(l2.longValue()));
        Long l3 = awbVar.b;
        this.e = l3 != null ? Long.valueOf(s7h.a(l3.longValue())) : null;
    }
}
