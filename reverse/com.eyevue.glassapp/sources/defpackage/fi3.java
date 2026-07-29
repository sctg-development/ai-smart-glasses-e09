package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.google.android.material.R;
import java.util.Calendar;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class fi3 extends BaseAdapter {
    public static final int d = 4;
    public static final int e = 4;

    @kya
    public final Calendar a;
    public final int b;
    public final int c;

    public fi3() {
        Calendar calendarP = s7h.p();
        this.a = calendarP;
        this.b = calendarP.getMaximum(7);
        this.c = calendarP.getFirstDayOfWeek();
    }

    private int positionToDayOfWeek(int i) {
        int i2 = i + this.c;
        int i3 = this.b;
        return i2 > i3 ? i2 - i3 : i2;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.b;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    @l1b
    @nrf({"WrongConstant"})
    public View getView(int i, @l1b View view, @kya ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.mtrl_calendar_day_of_week, viewGroup, false);
        }
        this.a.set(7, positionToDayOfWeek(i));
        textView.setText(this.a.getDisplayName(7, e, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(R.string.mtrl_picker_day_of_week_column_header), this.a.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    @Override // android.widget.Adapter
    @l1b
    public Integer getItem(int i) {
        if (i >= this.b) {
            return null;
        }
        return Integer.valueOf(positionToDayOfWeek(i));
    }

    public fi3(int i) {
        Calendar calendarP = s7h.p();
        this.a = calendarP;
        this.b = calendarP.getMaximum(7);
        this.c = i;
    }
}
