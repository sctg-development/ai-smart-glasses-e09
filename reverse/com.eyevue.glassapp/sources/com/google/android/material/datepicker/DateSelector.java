package com.google.android.material.datepicker;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.google.android.material.datepicker.DateSelector;
import defpackage.awb;
import defpackage.fpd;
import defpackage.jjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.qnf;
import defpackage.snb;
import defpackage.tkf;
import java.text.SimpleDateFormat;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public interface DateSelector<S> extends Parcelable {
    /* JADX INFO: Access modifiers changed from: private */
    static /* synthetic */ void lambda$showKeyboardWithAutoHideBehavior$0(EditText[] editTextArr, View view, boolean z) {
        for (EditText editText : editTextArr) {
            if (editText.hasFocus()) {
                return;
            }
        }
        jjh.hideKeyboard(view);
    }

    static void showKeyboardWithAutoHideBehavior(@kya final EditText... editTextArr) {
        if (editTextArr.length == 0) {
            return;
        }
        View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() { // from class: yh3
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                DateSelector.lambda$showKeyboardWithAutoHideBehavior$0(editTextArr, view, z);
            }
        };
        for (EditText editText : editTextArr) {
            editText.setOnFocusChangeListener(onFocusChangeListener);
        }
        jjh.requestFocusAndShowKeyboard(editTextArr[0]);
    }

    @qnf
    int getDefaultThemeResId(Context context);

    @tkf
    int getDefaultTitleResId();

    @l1b
    String getError();

    @kya
    Collection<Long> getSelectedDays();

    @kya
    Collection<awb<Long, Long>> getSelectedRanges();

    @l1b
    S getSelection();

    @kya
    String getSelectionContentDescription(@kya Context context);

    @kya
    String getSelectionDisplayString(Context context);

    boolean isSelectionComplete();

    @kya
    View onCreateTextInputView(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, @l1b Bundle bundle, @kya CalendarConstraints calendarConstraints, @kya snb<S> snbVar);

    void select(long j);

    void setSelection(@kya S s);

    void setTextInputFormat(@l1b SimpleDateFormat simpleDateFormat);
}
