package com.google.android.material.timepicker;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Checkable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.R;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;
import defpackage.g6;
import defpackage.gbg;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nrf;
import defpackage.tkf;
import defpackage.vfh;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
class TimePickerView extends ConstraintLayout implements gbg {
    public static final String J1 = "android.view.View";
    public final Chip A1;
    public final Chip B1;
    public final ClockHandView C1;
    public final ClockFaceView D1;
    public final MaterialButtonToggleGroup E1;
    public final View.OnClickListener F1;
    public e G1;
    public f H1;
    public d I1;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (TimePickerView.this.H1 != null) {
                TimePickerView.this.H1.onSelectionChanged(((Integer) view.getTag(R.id.selection_type)).intValue());
            }
        }
    }

    public class b extends GestureDetector.SimpleOnGestureListener {
        public b() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent motionEvent) {
            d dVar = TimePickerView.this.I1;
            if (dVar == null) {
                return false;
            }
            dVar.onDoubleTap();
            return true;
        }
    }

    public class c implements View.OnTouchListener {
        public final /* synthetic */ GestureDetector a;

        public c(GestureDetector gestureDetector) {
            this.a = gestureDetector;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (((Checkable) view).isChecked()) {
                return this.a.onTouchEvent(motionEvent);
            }
            return false;
        }
    }

    public interface d {
        void onDoubleTap();
    }

    public interface e {
        void onPeriodChange(int i);
    }

    public interface f {
        void onSelectionChanged(int i);
    }

    public TimePickerView(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(MaterialButtonToggleGroup materialButtonToggleGroup, int i, boolean z) {
        e eVar;
        if (z && (eVar = this.G1) != null) {
            eVar.onPeriodChange(i == R.id.material_clock_period_pm_button ? 1 : 0);
        }
    }

    private void setUpDisplay() {
        this.A1.setTag(R.id.selection_type, 12);
        this.B1.setTag(R.id.selection_type, 10);
        this.A1.setOnClickListener(this.F1);
        this.B1.setOnClickListener(this.F1);
        this.A1.setAccessibilityClassName("android.view.View");
        this.B1.setAccessibilityClassName("android.view.View");
    }

    @nrf({"ClickableViewAccessibility"})
    private void setupDoubleTap() {
        c cVar = new c(new GestureDetector(getContext(), new b()));
        this.A1.setOnTouchListener(cVar);
        this.B1.setOnTouchListener(cVar);
    }

    private void updateSelection(Chip chip, boolean z) {
        chip.setChecked(z);
        vfh.setAccessibilityLiveRegion(chip, z ? 2 : 0);
    }

    public void addOnRotateListener(ClockHandView.c cVar) {
        this.C1.addOnRotateListener(cVar);
    }

    public int m() {
        return this.D1.p();
    }

    public void n(int i) {
        this.D1.q(i);
    }

    public void o(f fVar) {
        this.H1 = fVar;
    }

    @Override // android.view.View
    public void onVisibilityChanged(@kya View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view == this && i == 0) {
            this.B1.sendAccessibilityEvent(8);
        }
    }

    @Override // defpackage.gbg
    public void setActiveSelection(int i) {
        updateSelection(this.A1, i == 12);
        updateSelection(this.B1, i == 10);
    }

    public void setAnimateOnTouchUp(boolean z) {
        this.C1.setAnimateOnTouchUp(z);
    }

    @Override // defpackage.gbg
    public void setHandRotation(float f2) {
        this.C1.setHandRotation(f2);
    }

    public void setHourClickDelegate(g6 g6Var) {
        vfh.setAccessibilityDelegate(this.A1, g6Var);
    }

    public void setMinuteHourDelegate(g6 g6Var) {
        vfh.setAccessibilityDelegate(this.B1, g6Var);
    }

    public void setOnActionUpListener(ClockHandView.b bVar) {
        this.C1.setOnActionUpListener(bVar);
    }

    public void setOnDoubleTapListener(@l1b d dVar) {
        this.I1 = dVar;
    }

    public void setOnPeriodChangeListener(e eVar) {
        this.G1 = eVar;
    }

    @Override // defpackage.gbg
    public void setValues(String[] strArr, @tkf int i) {
        this.D1.setValues(strArr, i);
    }

    public void showToggle() {
        this.E1.setVisibility(0);
    }

    @Override // defpackage.gbg
    @nrf({"DefaultLocale"})
    public void updateTime(int i, int i2, int i3) {
        this.E1.check(i == 1 ? R.id.material_clock_period_pm_button : R.id.material_clock_period_am_button);
        Locale locale = getResources().getConfiguration().locale;
        String str = String.format(locale, TimeModel.C, Integer.valueOf(i3));
        String str2 = String.format(locale, TimeModel.C, Integer.valueOf(i2));
        if (!TextUtils.equals(this.A1.getText(), str)) {
            this.A1.setText(str);
        }
        if (TextUtils.equals(this.B1.getText(), str2)) {
            return;
        }
        this.B1.setText(str2);
    }

    public TimePickerView(Context context, @l1b AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setHandRotation(float f2, boolean z) {
        this.C1.setHandRotation(f2, z);
    }

    public TimePickerView(Context context, @l1b AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.F1 = new a();
        LayoutInflater.from(context).inflate(R.layout.material_timepicker, this);
        this.D1 = (ClockFaceView) findViewById(R.id.material_clock_face);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R.id.material_clock_period_toggle);
        this.E1 = materialButtonToggleGroup;
        materialButtonToggleGroup.addOnButtonCheckedListener(new MaterialButtonToggleGroup.d() { // from class: com.google.android.material.timepicker.f
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.d
            public final void onButtonChecked(MaterialButtonToggleGroup materialButtonToggleGroup2, int i2, boolean z) {
                this.a.lambda$new$0(materialButtonToggleGroup2, i2, z);
            }
        });
        this.A1 = (Chip) findViewById(R.id.material_minute_tv);
        this.B1 = (Chip) findViewById(R.id.material_hour_tv);
        this.C1 = (ClockHandView) findViewById(R.id.material_clock_hand);
        setupDoubleTap();
        setUpDisplay();
    }
}
