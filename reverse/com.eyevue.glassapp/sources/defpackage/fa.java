package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eyevue.common.widget.MyEditText;
import com.eyevue.common.widget.toolbar.ToolBar;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class fa implements qfh {

    @kya
    public final TextView C;

    @kya
    public final TextView F;

    @kya
    public final TextView H;

    @kya
    public final RelativeLayout L;

    @kya
    public final View M;

    @kya
    public final LinearLayout a;

    @kya
    public final TextView b;

    @kya
    public final MyEditText c;

    @kya
    public final LinearLayout d;

    @kya
    public final MyEditText e;

    @kya
    public final TextView f;

    @kya
    public final ToolBar m;

    private fa(@kya LinearLayout rootView, @kya TextView btnSubmit, @kya MyEditText contactTitle, @kya LinearLayout contentLayout, @kya MyEditText etComment, @kya TextView feedbackType, @kya ToolBar titleBar, @kya TextView tvAsterisk, @kya TextView tvMustBeTransmitted, @kya TextView tvTypeTip, @kya RelativeLayout typeLayout, @kya View viewLine) {
        this.a = rootView;
        this.b = btnSubmit;
        this.c = contactTitle;
        this.d = contentLayout;
        this.e = etComment;
        this.f = feedbackType;
        this.m = titleBar;
        this.C = tvAsterisk;
        this.F = tvMustBeTransmitted;
        this.H = tvTypeTip;
        this.L = typeLayout;
        this.M = viewLine;
    }

    @kya
    public static fa bind(@kya View rootView) {
        View viewFindChildViewById;
        int i = R.id.btn_submit;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.contact_title;
            MyEditText myEditText = (MyEditText) sfh.findChildViewById(rootView, i);
            if (myEditText != null) {
                i = R.id.content_layout;
                LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout != null) {
                    i = R.id.et_comment;
                    MyEditText myEditText2 = (MyEditText) sfh.findChildViewById(rootView, i);
                    if (myEditText2 != null) {
                        i = R.id.feedback_type;
                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            i = R.id.title_bar;
                            ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
                            if (toolBar != null) {
                                i = R.id.tv_asterisk;
                                TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    i = R.id.tv_must_be_transmitted;
                                    TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                    if (textView4 != null) {
                                        i = R.id.tv_type_tip;
                                        TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                        if (textView5 != null) {
                                            i = R.id.type_layout;
                                            RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                            if (relativeLayout != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.view_line))) != null) {
                                                return new fa((LinearLayout) rootView, textView, myEditText, linearLayout, myEditText2, textView2, toolBar, textView3, textView4, textView5, relativeLayout, viewFindChildViewById);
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
    public static fa inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static fa inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_feedback, parent, false);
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
