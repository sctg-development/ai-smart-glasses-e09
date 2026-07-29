package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.eyevue.common.widget.recyclerwheelpicker.RecyclerWheelPicker;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class h34 implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final TextView c;

    @kya
    public final TextView d;

    @kya
    public final View e;

    @kya
    public final RecyclerWheelPicker f;

    @kya
    public final RecyclerWheelPicker m;

    private h34(@kya LinearLayout rootView, @kya LinearLayout dialogClearTextBottomLayout, @kya TextView dialogClearTextLeftTv, @kya TextView dialogClearTextRightTv, @kya View dialogClearTextVerticalDivide, @kya RecyclerWheelPicker list0, @kya RecyclerWheelPicker list1) {
        this.a = rootView;
        this.b = dialogClearTextBottomLayout;
        this.c = dialogClearTextLeftTv;
        this.d = dialogClearTextRightTv;
        this.e = dialogClearTextVerticalDivide;
        this.f = list0;
        this.m = list1;
    }

    @kya
    public static h34 bind(@kya View rootView) {
        View viewFindChildViewById;
        int i = R.id.dialog_clear_text_bottom_layout;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.dialog_clear_text_left_tv;
            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.dialog_clear_text_right_tv;
                TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                if (textView2 != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.dialog_clear_text_vertical_divide))) != null) {
                    i = R.id.list0;
                    RecyclerWheelPicker recyclerWheelPicker = (RecyclerWheelPicker) sfh.findChildViewById(rootView, i);
                    if (recyclerWheelPicker != null) {
                        i = R.id.list1;
                        RecyclerWheelPicker recyclerWheelPicker2 = (RecyclerWheelPicker) sfh.findChildViewById(rootView, i);
                        if (recyclerWheelPicker2 != null) {
                            return new h34((LinearLayout) rootView, linearLayout, textView, textView2, viewFindChildViewById, recyclerWheelPicker, recyclerWheelPicker2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static h34 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static h34 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_alarm_time_setting, parent, false);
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
