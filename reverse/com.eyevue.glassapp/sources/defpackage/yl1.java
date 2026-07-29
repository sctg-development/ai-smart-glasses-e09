package defpackage;

import android.widget.CalendarView;

/* JADX INFO: loaded from: classes3.dex */
@w18({@v18(attribute = "android:date", type = CalendarView.class)})
@fpd({fpd.a.LIBRARY})
public class yl1 {

    public class a implements CalendarView.OnDateChangeListener {
        public final /* synthetic */ CalendarView.OnDateChangeListener a;
        public final /* synthetic */ u18 b;

        public a(CalendarView.OnDateChangeListener onDateChangeListener, u18 u18Var) {
            this.a = onDateChangeListener;
            this.b = u18Var;
        }

        @Override // android.widget.CalendarView.OnDateChangeListener
        public void onSelectedDayChange(CalendarView calendarView, int i, int i2, int i3) {
            CalendarView.OnDateChangeListener onDateChangeListener = this.a;
            if (onDateChangeListener != null) {
                onDateChangeListener.onSelectedDayChange(calendarView, i, i2, i3);
            }
            this.b.onChange();
        }
    }

    @l01({"android:date"})
    public static void setDate(CalendarView calendarView, long j) {
        if (calendarView.getDate() != j) {
            calendarView.setDate(j);
        }
    }

    @l01(requireAll = false, value = {"android:onSelectedDayChange", "android:dateAttrChanged"})
    public static void setListeners(CalendarView calendarView, CalendarView.OnDateChangeListener onDateChangeListener, u18 u18Var) {
        if (u18Var == null) {
            calendarView.setOnDateChangeListener(onDateChangeListener);
        } else {
            calendarView.setOnDateChangeListener(new a(onDateChangeListener, u18Var));
        }
    }
}
