package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.eyevue.common.widget.toolbar.ToolBar;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class v9 implements qfh {

    @kya
    public final FrameLayout a;

    @kya
    public final TextView b;

    @kya
    public final TextView c;

    @kya
    public final ToolBar d;

    @kya
    public final TextView e;

    @kya
    public final TextView f;

    @kya
    public final TextView m;

    private v9(@kya FrameLayout rootView, @kya TextView aboutDevice, @kya TextView privacyAgreement, @kya ToolBar titleBar, @kya TextView tvAppName, @kya TextView tvCompanyName, @kya TextView tvUserAgreement) {
        this.a = rootView;
        this.b = aboutDevice;
        this.c = privacyAgreement;
        this.d = titleBar;
        this.e = tvAppName;
        this.f = tvCompanyName;
        this.m = tvUserAgreement;
    }

    @kya
    public static v9 bind(@kya View rootView) {
        int i = R.id.about_device;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.privacy_agreement;
            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.title_bar;
                ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
                if (toolBar != null) {
                    i = R.id.tv_app_name;
                    TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.tv_company_name;
                        TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView4 != null) {
                            i = R.id.tv_user_agreement;
                            TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView5 != null) {
                                return new v9((FrameLayout) rootView, textView, textView2, toolBar, textView3, textView4, textView5);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static v9 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static v9 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_about, parent, false);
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
