package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.google.android.material.R;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.awb;
import defpackage.fpd;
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
public class SingleDateSelector implements DateSelector<Long> {
    public static final Parcelable.Creator<SingleDateSelector> CREATOR = new b();

    @l1b
    public CharSequence a;

    @l1b
    public Long b;

    @l1b
    public SimpleDateFormat c;

    public class a extends com.google.android.material.datepicker.a {
        public final /* synthetic */ snb C;
        public final /* synthetic */ TextInputLayout F;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, snb snbVar, TextInputLayout textInputLayout2) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.C = snbVar;
            this.F = textInputLayout2;
        }

        @Override // com.google.android.material.datepicker.a
        public void c() {
            SingleDateSelector.this.a = this.F.getError();
            this.C.onIncompleteSelectionChanged();
        }

        @Override // com.google.android.material.datepicker.a
        public void d(@l1b Long l) {
            if (l == null) {
                SingleDateSelector.this.clearSelection();
            } else {
                SingleDateSelector.this.select(l.longValue());
            }
            SingleDateSelector.this.a = null;
            this.C.onSelectionChanged(SingleDateSelector.this.getSelection());
        }
    }

    public class b implements Parcelable.Creator<SingleDateSelector> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @kya
        public SingleDateSelector createFromParcel(@kya Parcel parcel) {
            SingleDateSelector singleDateSelector = new SingleDateSelector();
            singleDateSelector.b = (Long) parcel.readValue(Long.class.getClassLoader());
            return singleDateSelector;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @kya
        public SingleDateSelector[] newArray(int i) {
            return new SingleDateSelector[i];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSelection() {
        this.b = null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int getDefaultThemeResId(Context context) {
        return xi9.resolveOrThrow(context, R.attr.materialCalendarTheme, MaterialDatePicker.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int getDefaultTitleResId() {
        return R.string.mtrl_picker_date_header_title;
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
        Long l = this.b;
        if (l != null) {
            arrayList.add(l);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @kya
    public Collection<awb<Long, Long>> getSelectedRanges() {
        return new ArrayList();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @kya
    public String getSelectionContentDescription(@kya Context context) {
        Resources resources = context.getResources();
        Long l = this.b;
        return resources.getString(R.string.mtrl_picker_announce_current_selection, l == null ? resources.getString(R.string.mtrl_picker_announce_current_selection_none) : zh3.m(l.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    @kya
    public String getSelectionDisplayString(@kya Context context) {
        Resources resources = context.getResources();
        Long l = this.b;
        if (l == null) {
            return resources.getString(R.string.mtrl_picker_date_header_unselected);
        }
        return resources.getString(R.string.mtrl_picker_date_header_selected, zh3.m(l.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean isSelectionComplete() {
        return this.b != null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public View onCreateTextInputView(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, @l1b Bundle bundle, CalendarConstraints calendarConstraints, @kya snb<Long> snbVar) {
        View viewInflate = layoutInflater.inflate(R.layout.mtrl_picker_text_input_date, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) viewInflate.findViewById(R.id.mtrl_picker_text_input_date);
        textInputLayout.setErrorAccessibilityLiveRegion(0);
        EditText editText = textInputLayout.getEditText();
        if (te9.isDateInputKeyboardMissingSeparatorCharacters()) {
            editText.setInputType(17);
        }
        SimpleDateFormat simpleDateFormatE = this.c;
        boolean z = simpleDateFormatE != null;
        if (!z) {
            simpleDateFormatE = s7h.e();
        }
        SimpleDateFormat simpleDateFormat = simpleDateFormatE;
        String pattern = z ? simpleDateFormat.toPattern() : s7h.f(viewInflate.getResources(), simpleDateFormat);
        textInputLayout.setPlaceholderText(pattern);
        Long l = this.b;
        if (l != null) {
            editText.setText(simpleDateFormat.format(l));
        }
        editText.addTextChangedListener(new a(pattern, simpleDateFormat, textInputLayout, calendarConstraints, snbVar, textInputLayout));
        DateSelector.showKeyboardWithAutoHideBehavior(editText);
        return viewInflate;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void select(long j) {
        this.b = Long.valueOf(j);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void setTextInputFormat(@l1b SimpleDateFormat simpleDateFormat) {
        this.c = simpleDateFormat;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@kya Parcel parcel, int i) {
        parcel.writeValue(this.b);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.google.android.material.datepicker.DateSelector
    @l1b
    public Long getSelection() {
        return this.b;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void setSelection(@l1b Long l) {
        this.b = l == null ? null : Long.valueOf(s7h.a(l.longValue()));
    }
}
