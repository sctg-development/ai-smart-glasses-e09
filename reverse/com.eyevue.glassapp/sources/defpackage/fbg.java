package defpackage;

import android.widget.TimePicker;

/* JADX INFO: loaded from: classes3.dex */
@fpd({fpd.a.LIBRARY})
public class fbg {

    public class a implements TimePicker.OnTimeChangedListener {
        public final /* synthetic */ TimePicker.OnTimeChangedListener a;
        public final /* synthetic */ u18 b;
        public final /* synthetic */ u18 c;

        public a(TimePicker.OnTimeChangedListener onTimeChangedListener, u18 u18Var, u18 u18Var2) {
            this.a = onTimeChangedListener;
            this.b = u18Var;
            this.c = u18Var2;
        }

        @Override // android.widget.TimePicker.OnTimeChangedListener
        public void onTimeChanged(TimePicker timePicker, int i, int i2) {
            TimePicker.OnTimeChangedListener onTimeChangedListener = this.a;
            if (onTimeChangedListener != null) {
                onTimeChangedListener.onTimeChanged(timePicker, i, i2);
            }
            u18 u18Var = this.b;
            if (u18Var != null) {
                u18Var.onChange();
            }
            u18 u18Var2 = this.c;
            if (u18Var2 != null) {
                u18Var2.onChange();
            }
        }
    }

    @t18(attribute = "android:hour")
    public static int getHour(TimePicker timePicker) {
        return timePicker.getHour();
    }

    @t18(attribute = "android:minute")
    public static int getMinute(TimePicker timePicker) {
        return timePicker.getMinute();
    }

    @l01({"android:hour"})
    public static void setHour(TimePicker timePicker, int i) {
        if (timePicker.getHour() != i) {
            timePicker.setHour(i);
        }
    }

    @l01(requireAll = false, value = {"android:onTimeChanged", "android:hourAttrChanged", "android:minuteAttrChanged"})
    public static void setListeners(TimePicker timePicker, TimePicker.OnTimeChangedListener onTimeChangedListener, u18 u18Var, u18 u18Var2) {
        if (u18Var == null && u18Var2 == null) {
            timePicker.setOnTimeChangedListener(onTimeChangedListener);
        } else {
            timePicker.setOnTimeChangedListener(new a(onTimeChangedListener, u18Var, u18Var2));
        }
    }

    @l01({"android:minute"})
    public static void setMinute(TimePicker timePicker, int i) {
        if (timePicker.getMinute() != i) {
            timePicker.setMinute(i);
        }
    }
}
