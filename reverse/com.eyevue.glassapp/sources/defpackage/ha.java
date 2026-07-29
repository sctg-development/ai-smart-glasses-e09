package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.eyevue.common.widget.toolbar.ToolBar;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ha implements qfh {

    @kya
    public final ToolBar C;

    @kya
    public final TextView F;

    @kya
    public final TextView H;

    @kya
    public final TextView L;

    @kya
    public final TextView M;

    @kya
    public final TextView N;

    @kya
    public final ConstraintLayout a;

    @kya
    public final TextView b;

    @kya
    public final RelativeLayout c;

    @kya
    public final RelativeLayout d;

    @kya
    public final RelativeLayout e;

    @kya
    public final RelativeLayout f;

    @kya
    public final RelativeLayout m;

    private ha(@kya ConstraintLayout rootView, @kya TextView btnRecover, @kya RelativeLayout rlDoubleClick, @kya RelativeLayout rlSingleClick, @kya RelativeLayout rlSwpieBack, @kya RelativeLayout rlSwpieFront, @kya RelativeLayout rlThreeClick, @kya ToolBar toolbar, @kya TextView tvDoubleClickDesc, @kya TextView tvSingleClickDesc, @kya TextView tvSwpieBackDesc, @kya TextView tvSwpieFrontDesc, @kya TextView tvThreeClickDesc) {
        this.a = rootView;
        this.b = btnRecover;
        this.c = rlDoubleClick;
        this.d = rlSingleClick;
        this.e = rlSwpieBack;
        this.f = rlSwpieFront;
        this.m = rlThreeClick;
        this.C = toolbar;
        this.F = tvDoubleClickDesc;
        this.H = tvSingleClickDesc;
        this.L = tvSwpieBackDesc;
        this.M = tvSwpieFrontDesc;
        this.N = tvThreeClickDesc;
    }

    @kya
    public static ha bind(@kya View rootView) {
        int i = R.id.btn_recover;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.rl_double_click;
            RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
            if (relativeLayout != null) {
                i = R.id.rl_single_click;
                RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                if (relativeLayout2 != null) {
                    i = R.id.rl_swpie_back;
                    RelativeLayout relativeLayout3 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                    if (relativeLayout3 != null) {
                        i = R.id.rl_swpie_front;
                        RelativeLayout relativeLayout4 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                        if (relativeLayout4 != null) {
                            i = R.id.rl_three_click;
                            RelativeLayout relativeLayout5 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                            if (relativeLayout5 != null) {
                                i = R.id.toolbar;
                                ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
                                if (toolBar != null) {
                                    i = R.id.tv_double_click_desc;
                                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                    if (textView2 != null) {
                                        i = R.id.tv_single_click_desc;
                                        TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                        if (textView3 != null) {
                                            i = R.id.tv_swpie_back_desc;
                                            TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                            if (textView4 != null) {
                                                i = R.id.tv_swpie_front_desc;
                                                TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                if (textView5 != null) {
                                                    i = R.id.tv_three_click_desc;
                                                    TextView textView6 = (TextView) sfh.findChildViewById(rootView, i);
                                                    if (textView6 != null) {
                                                        return new ha((ConstraintLayout) rootView, textView, relativeLayout, relativeLayout2, relativeLayout3, relativeLayout4, relativeLayout5, toolBar, textView2, textView3, textView4, textView5, textView6);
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
    public static ha inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ha inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_gesture, parent, false);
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
