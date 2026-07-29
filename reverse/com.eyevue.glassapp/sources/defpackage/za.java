package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import com.eyevue.common.R;
import com.eyevue.common.widget.MyEditText;
import com.eyevue.common.widget.toolbar.ToolBar;

/* JADX INFO: loaded from: classes4.dex */
public final class za implements qfh {

    @kya
    public final ToolBar C;

    @kya
    public final LinearLayout F;

    @kya
    public final View H;

    @kya
    public final LinearLayout a;

    @kya
    public final AppCompatButton b;

    @kya
    public final MyEditText c;

    @kya
    public final LinearLayout d;

    @kya
    public final MyEditText e;

    @kya
    public final TextView f;

    @kya
    public final RelativeLayout m;

    private za(@kya LinearLayout rootView, @kya AppCompatButton btnSubmit, @kya MyEditText contactTitle, @kya LinearLayout contentLayout, @kya MyEditText etComment, @kya TextView feedbackType, @kya RelativeLayout otherSettingLayout, @kya ToolBar titleBar, @kya LinearLayout typeLayout, @kya View viewLine) {
        this.a = rootView;
        this.b = btnSubmit;
        this.c = contactTitle;
        this.d = contentLayout;
        this.e = etComment;
        this.f = feedbackType;
        this.m = otherSettingLayout;
        this.C = titleBar;
        this.F = typeLayout;
        this.H = viewLine;
    }

    @kya
    public static za bind(@kya View rootView) {
        View viewFindChildViewById;
        int i = R.id.btn_submit;
        AppCompatButton appCompatButton = (AppCompatButton) sfh.findChildViewById(rootView, i);
        if (appCompatButton != null) {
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
                        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.other_setting_layout;
                            RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                            if (relativeLayout != null) {
                                i = R.id.title_bar;
                                ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
                                if (toolBar != null) {
                                    i = R.id.type_layout;
                                    LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                    if (linearLayout2 != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.view_line))) != null) {
                                        return new za((LinearLayout) rootView, appCompatButton, myEditText, linearLayout, myEditText2, textView, relativeLayout, toolBar, linearLayout2, viewFindChildViewById);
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
    public static za inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static za inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_feedback, parent, false);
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
