package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.common.R;
import com.eyevue.common.widget.toolbar.ToolBar;

/* JADX INFO: loaded from: classes4.dex */
public final class x9 implements qfh {

    @kya
    public final TextView C;

    @kya
    public final TextView F;

    @kya
    public final ConstraintLayout a;

    @kya
    public final ImageView b;

    @kya
    public final LinearLayout c;

    @kya
    public final LinearLayout d;

    @kya
    public final RecyclerView e;

    @kya
    public final ToolBar f;

    @kya
    public final TextView m;

    private x9(@kya ConstraintLayout rootView, @kya ImageView btnAddAlarm, @kya LinearLayout emptyView, @kya LinearLayout llStateBar, @kya RecyclerView rvAlarmList, @kya ToolBar toolbar, @kya TextView tvEmptyAlarmTip, @kya TextView tvStateInprogress, @kya TextView tvStateOutofdate) {
        this.a = rootView;
        this.b = btnAddAlarm;
        this.c = emptyView;
        this.d = llStateBar;
        this.e = rvAlarmList;
        this.f = toolbar;
        this.m = tvEmptyAlarmTip;
        this.C = tvStateInprogress;
        this.F = tvStateOutofdate;
    }

    @kya
    public static x9 bind(@kya View rootView) {
        int i = R.id.btn_add_alarm;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.empty_view;
            LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.ll_state_bar;
                LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout2 != null) {
                    i = R.id.rv_alarm_list;
                    RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
                    if (recyclerView != null) {
                        i = R.id.toolbar;
                        ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
                        if (toolBar != null) {
                            i = R.id.tv_empty_alarm_tip;
                            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView != null) {
                                i = R.id.tv_state_inprogress;
                                TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                if (textView2 != null) {
                                    i = R.id.tv_state_outofdate;
                                    TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                    if (textView3 != null) {
                                        return new x9((ConstraintLayout) rootView, imageView, linearLayout, linearLayout2, recyclerView, toolBar, textView, textView2, textView3);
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
    public static x9 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static x9 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_alarm, parent, false);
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
