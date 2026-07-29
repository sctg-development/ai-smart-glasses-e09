package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;
import com.haibin.calendarview.CalendarView;

/* JADX INFO: loaded from: classes4.dex */
public final class y9 implements qfh {

    @kya
    public final CalendarView C;

    @kya
    public final EditText F;

    @kya
    public final ImageView H;

    @kya
    public final TextView L;

    @kya
    public final TextView M;

    @kya
    public final TextView N;

    @kya
    public final TextView Q;

    @kya
    public final TextView X;

    @kya
    public final TextView Y;

    @kya
    public final TextView Z;

    @kya
    public final LinearLayout a;

    @kya
    public final ImageView b;

    @kya
    public final ImageView c;

    @kya
    public final ImageView d;

    @kya
    public final RelativeLayout e;

    @kya
    public final ImageView f;

    @kya
    public final RelativeLayout m;

    private y9(@kya LinearLayout rootView, @kya ImageView btnCancel, @kya ImageView btnConfirm, @kya ImageView btnLeft, @kya RelativeLayout btnRepeat, @kya ImageView btnRight, @kya RelativeLayout btnTime, @kya CalendarView calendarView, @kya EditText etRemarks, @kya ImageView swSyncCalendar, @kya TextView tvDate, @kya TextView tvRemarksTip, @kya TextView tvRepeat, @kya TextView tvRepeatTip, @kya TextView tvTime, @kya TextView tvTimeTip, @kya TextView tvTitle) {
        this.a = rootView;
        this.b = btnCancel;
        this.c = btnConfirm;
        this.d = btnLeft;
        this.e = btnRepeat;
        this.f = btnRight;
        this.m = btnTime;
        this.C = calendarView;
        this.F = etRemarks;
        this.H = swSyncCalendar;
        this.L = tvDate;
        this.M = tvRemarksTip;
        this.N = tvRepeat;
        this.Q = tvRepeatTip;
        this.X = tvTime;
        this.Y = tvTimeTip;
        this.Z = tvTitle;
    }

    @kya
    public static y9 bind(@kya View rootView) {
        int i = R.id.btn_cancel;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.btn_confirm;
            ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.btn_left;
                ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView3 != null) {
                    i = R.id.btn_repeat;
                    RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                    if (relativeLayout != null) {
                        i = R.id.btn_right;
                        ImageView imageView4 = (ImageView) sfh.findChildViewById(rootView, i);
                        if (imageView4 != null) {
                            i = R.id.btn_time;
                            RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                            if (relativeLayout2 != null) {
                                i = R.id.calendar_view;
                                CalendarView calendarView = (CalendarView) sfh.findChildViewById(rootView, i);
                                if (calendarView != null) {
                                    i = R.id.et_remarks;
                                    EditText editText = (EditText) sfh.findChildViewById(rootView, i);
                                    if (editText != null) {
                                        i = R.id.sw_sync_calendar;
                                        ImageView imageView5 = (ImageView) sfh.findChildViewById(rootView, i);
                                        if (imageView5 != null) {
                                            i = R.id.tv_date;
                                            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                                            if (textView != null) {
                                                i = R.id.tv_remarks_tip;
                                                TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                                if (textView2 != null) {
                                                    i = R.id.tv_repeat;
                                                    TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                    if (textView3 != null) {
                                                        i = R.id.tv_repeat_tip;
                                                        TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                        if (textView4 != null) {
                                                            i = R.id.tv_time;
                                                            TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                            if (textView5 != null) {
                                                                i = R.id.tv_time_tip;
                                                                TextView textView6 = (TextView) sfh.findChildViewById(rootView, i);
                                                                if (textView6 != null) {
                                                                    i = R.id.tv_title;
                                                                    TextView textView7 = (TextView) sfh.findChildViewById(rootView, i);
                                                                    if (textView7 != null) {
                                                                        return new y9((LinearLayout) rootView, imageView, imageView2, imageView3, relativeLayout, imageView4, relativeLayout2, calendarView, editText, imageView5, textView, textView2, textView3, textView4, textView5, textView6, textView7);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static y9 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static y9 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_alarm_setting, parent, false);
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
