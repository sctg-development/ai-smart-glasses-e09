package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.eyevue.common.widget.toolbar.ToolBar;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class aa implements qfh {

    @kya
    public final FrameLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final LinearLayout c;

    @kya
    public final ToolBar d;

    @kya
    public final TextView e;

    @kya
    public final TextView f;

    private aa(@kya FrameLayout rootView, @kya LinearLayout llAllowBackendOperation, @kya LinearLayout llBatteryOptimization, @kya ToolBar titleBar, @kya TextView tvAllowBackendOperation, @kya TextView tvBatteryOptimization) {
        this.a = rootView;
        this.b = llAllowBackendOperation;
        this.c = llBatteryOptimization;
        this.d = titleBar;
        this.e = tvAllowBackendOperation;
        this.f = tvBatteryOptimization;
    }

    @kya
    public static aa bind(@kya View rootView) {
        int i = R.id.ll_allow_backend_operation;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.ll_battery_optimization;
            LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
            if (linearLayout2 != null) {
                i = R.id.title_bar;
                ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
                if (toolBar != null) {
                    i = R.id.tv_allow_backend_operation;
                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.tv_battery_optimization;
                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            return new aa((FrameLayout) rootView, linearLayout, linearLayout2, toolBar, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static aa inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static aa inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_battery_permissions, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public FrameLayout getRoot() {
        return this.a;
    }
}
