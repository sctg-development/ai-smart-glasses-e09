package com.google.android.material.timepicker;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.R;
import defpackage.b15;
import defpackage.e02;
import defpackage.gx2;
import defpackage.hbg;
import defpackage.i7;

/* JADX INFO: loaded from: classes4.dex */
public class c implements ClockHandView.c, TimePickerView.f, TimePickerView.e, ClockHandView.b, hbg {
    public static final int F = 30;
    public static final int H = 6;
    public final TimePickerView a;
    public final TimeModel b;
    public float c;
    public float d;
    public boolean e = false;
    public static final String[] f = {"12", "1", b15.Y4, b15.Z4, "4", "5", "6", "7", "8", "9", "10", "11"};
    public static final String[] m = {"00", "1", b15.Y4, b15.Z4, "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23"};
    public static final String[] C = {"00", "5", "10", "15", "20", "25", "30", "35", "40", "45", "50", "55"};

    public class a extends e02 {
        public a(Context context, int i) {
            super(context, i);
        }

        @Override // defpackage.e02, defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            i7Var.setContentDescription(view.getResources().getString(c.this.b.getHourContentDescriptionResId(), String.valueOf(c.this.b.getHourForDisplay())));
        }
    }

    public class b extends e02 {
        public b(Context context, int i) {
            super(context, i);
        }

        @Override // defpackage.e02, defpackage.g6
        public void onInitializeAccessibilityNodeInfo(View view, i7 i7Var) {
            super.onInitializeAccessibilityNodeInfo(view, i7Var);
            i7Var.setContentDescription(view.getResources().getString(R.string.material_minute_suffix, String.valueOf(c.this.b.e)));
        }
    }

    public c(TimePickerView timePickerView, TimeModel timeModel) {
        this.a = timePickerView;
        this.b = timeModel;
        initialize();
    }

    private String[] getHourClockValues() {
        return this.b.c == 1 ? m : f;
    }

    private int getHourRotation() {
        return (this.b.getHourForDisplay() * 30) % 360;
    }

    private void performHapticFeedback(int i, int i2) {
        TimeModel timeModel = this.b;
        if (timeModel.e == i2 && timeModel.d == i) {
            return;
        }
        this.a.performHapticFeedback(4);
    }

    private void updateCurrentLevel() {
        TimeModel timeModel = this.b;
        int i = 1;
        if (timeModel.f == 10 && timeModel.c == 1 && timeModel.d >= 12) {
            i = 2;
        }
        this.a.n(i);
    }

    private void updateTime() {
        TimePickerView timePickerView = this.a;
        TimeModel timeModel = this.b;
        timePickerView.updateTime(timeModel.m, timeModel.getHourForDisplay(), this.b.e);
    }

    private void updateValues() {
        updateValues(f, TimeModel.F);
        updateValues(C, TimeModel.C);
    }

    public void b(int i, boolean z) {
        boolean z2 = i == 12;
        this.a.setAnimateOnTouchUp(z2);
        this.b.f = i;
        this.a.setValues(z2 ? C : getHourClockValues(), z2 ? R.string.material_minute_suffix : this.b.getHourContentDescriptionResId());
        updateCurrentLevel();
        this.a.setHandRotation(z2 ? this.c : this.d, z);
        this.a.setActiveSelection(i);
        this.a.setMinuteHourDelegate(new a(this.a.getContext(), R.string.material_hour_selection));
        this.a.setHourClickDelegate(new b(this.a.getContext(), R.string.material_minute_selection));
    }

    @Override // defpackage.hbg
    public void hide() {
        this.a.setVisibility(8);
    }

    @Override // defpackage.hbg
    public void initialize() {
        if (this.b.c == 0) {
            this.a.showToggle();
        }
        this.a.addOnRotateListener(this);
        this.a.o(this);
        this.a.setOnPeriodChangeListener(this);
        this.a.setOnActionUpListener(this);
        updateValues();
        invalidate();
    }

    @Override // defpackage.hbg
    public void invalidate() {
        this.d = getHourRotation();
        TimeModel timeModel = this.b;
        this.c = timeModel.e * 6;
        b(timeModel.f, false);
        updateTime();
    }

    @Override // com.google.android.material.timepicker.ClockHandView.b
    public void onActionUp(float f2, boolean z) {
        this.e = true;
        TimeModel timeModel = this.b;
        int i = timeModel.e;
        int i2 = timeModel.d;
        if (timeModel.f == 10) {
            this.a.setHandRotation(this.d, false);
            AccessibilityManager accessibilityManager = (AccessibilityManager) gx2.getSystemService(this.a.getContext(), AccessibilityManager.class);
            if (accessibilityManager == null || !accessibilityManager.isTouchExplorationEnabled()) {
                b(12, true);
            }
        } else {
            int iRound = Math.round(f2);
            if (!z) {
                this.b.setMinute(((iRound + 15) / 30) * 5);
                this.c = this.b.e * 6;
            }
            this.a.setHandRotation(this.c, z);
        }
        this.e = false;
        updateTime();
        performHapticFeedback(i2, i);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.e
    public void onPeriodChange(int i) {
        this.b.setPeriod(i);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.c
    public void onRotate(float f2, boolean z) {
        if (this.e) {
            return;
        }
        TimeModel timeModel = this.b;
        int i = timeModel.d;
        int i2 = timeModel.e;
        int iRound = Math.round(f2);
        TimeModel timeModel2 = this.b;
        if (timeModel2.f == 12) {
            timeModel2.setMinute((iRound + 3) / 6);
            this.c = (float) Math.floor(this.b.e * 6);
        } else {
            int i3 = (iRound + 15) / 30;
            if (timeModel2.c == 1) {
                i3 %= 12;
                if (this.a.m() == 2) {
                    i3 += 12;
                }
            }
            this.b.setHour(i3);
            this.d = getHourRotation();
        }
        if (z) {
            return;
        }
        updateTime();
        performHapticFeedback(i, i2);
    }

    @Override // com.google.android.material.timepicker.TimePickerView.f
    public void onSelectionChanged(int i) {
        b(i, true);
    }

    @Override // defpackage.hbg
    public void show() {
        this.a.setVisibility(0);
    }

    private void updateValues(String[] strArr, String str) {
        for (int i = 0; i < strArr.length; i++) {
            strArr[i] = TimeModel.formatText(this.a.getResources(), strArr[i], str);
        }
    }
}
