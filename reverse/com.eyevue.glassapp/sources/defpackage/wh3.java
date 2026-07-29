package defpackage;

import android.widget.DatePicker;
import androidx.databinding.library.baseAdapters.R;

/* JADX INFO: loaded from: classes3.dex */
@w18({@v18(attribute = "android:year", type = DatePicker.class), @v18(attribute = "android:month", type = DatePicker.class), @v18(attribute = "android:day", method = "getDayOfMonth", type = DatePicker.class)})
@fpd({fpd.a.LIBRARY})
public class wh3 {

    public static class b implements DatePicker.OnDateChangedListener {
        public DatePicker.OnDateChangedListener a;
        public u18 b;
        public u18 c;
        public u18 d;

        private b() {
        }

        @Override // android.widget.DatePicker.OnDateChangedListener
        public void onDateChanged(DatePicker datePicker, int i, int i2, int i3) {
            DatePicker.OnDateChangedListener onDateChangedListener = this.a;
            if (onDateChangedListener != null) {
                onDateChangedListener.onDateChanged(datePicker, i, i2, i3);
            }
            u18 u18Var = this.b;
            if (u18Var != null) {
                u18Var.onChange();
            }
            u18 u18Var2 = this.c;
            if (u18Var2 != null) {
                u18Var2.onChange();
            }
            u18 u18Var3 = this.d;
            if (u18Var3 != null) {
                u18Var3.onChange();
            }
        }

        public void setListeners(DatePicker.OnDateChangedListener onDateChangedListener, u18 u18Var, u18 u18Var2, u18 u18Var3) {
            this.a = onDateChangedListener;
            this.b = u18Var;
            this.c = u18Var2;
            this.d = u18Var3;
        }
    }

    @l01(requireAll = false, value = {"android:year", "android:month", "android:day", "android:onDateChanged", "android:yearAttrChanged", "android:monthAttrChanged", "android:dayAttrChanged"})
    public static void setListeners(DatePicker datePicker, int i, int i2, int i3, DatePicker.OnDateChangedListener onDateChangedListener, u18 u18Var, u18 u18Var2, u18 u18Var3) {
        if (i == 0) {
            i = datePicker.getYear();
        }
        if (i3 == 0) {
            i3 = datePicker.getDayOfMonth();
        }
        if (u18Var == null && u18Var2 == null && u18Var3 == null) {
            datePicker.init(i, i2, i3, onDateChangedListener);
            return;
        }
        b bVar = (b) zx8.getListener(datePicker, R.id.onDateChanged);
        if (bVar == null) {
            bVar = new b();
            zx8.trackListener(datePicker, bVar, R.id.onDateChanged);
        }
        bVar.setListeners(onDateChangedListener, u18Var, u18Var2, u18Var3);
        datePicker.init(i, i2, i3, bVar);
    }
}
