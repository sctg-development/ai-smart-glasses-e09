package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class z28 implements qfh {

    @kya
    public final ConstraintLayout a;

    @kya
    public final ImageView b;

    @kya
    public final ImageView c;

    @kya
    public final TextView d;

    @kya
    public final TextView e;

    @kya
    public final TextView f;

    private z28(@kya ConstraintLayout rootView, @kya ImageView btnMore, @kya ImageView swItemAlarm, @kya TextView tvItemAlarmDes, @kya TextView tvItemAlarmOutOfDate, @kya TextView tvItemAlarmTime) {
        this.a = rootView;
        this.b = btnMore;
        this.c = swItemAlarm;
        this.d = tvItemAlarmDes;
        this.e = tvItemAlarmOutOfDate;
        this.f = tvItemAlarmTime;
    }

    @kya
    public static z28 bind(@kya View rootView) {
        int i = R.id.btn_more;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.sw_item_alarm;
            ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.tv_item_alarm_des;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_item_alarm_out_of_date;
                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.tv_item_alarm_time;
                        TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            return new z28((ConstraintLayout) rootView, imageView, imageView2, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static z28 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static z28 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_alarm, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
