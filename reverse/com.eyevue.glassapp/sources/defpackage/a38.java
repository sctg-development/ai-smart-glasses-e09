package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class a38 implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final TextView b;

    private a38(@kya LinearLayout rootView, @kya TextView tvAlarmDate) {
        this.a = rootView;
        this.b = tvAlarmDate;
    }

    @kya
    public static a38 bind(@kya View rootView) {
        int i = R.id.tv_alarm_date;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            return new a38((LinearLayout) rootView, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static a38 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static a38 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_alarm_date_hear, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public LinearLayout getRoot() {
        return this.a;
    }
}
