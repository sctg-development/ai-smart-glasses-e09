package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public final class pi6 implements qfh {

    @kya
    public final TextView C;

    @kya
    public final TextView F;

    @kya
    public final TextView H;

    @kya
    public final TextView L;

    @kya
    public final RelativeLayout M;

    @kya
    public final TextView N;

    @kya
    public final TextView Q;

    @kya
    public final TextView X;

    @kya
    public final TextView Y;

    @kya
    public final RelativeLayout Z;

    @kya
    public final LinearLayout a;

    @kya
    public final TextView b;

    @kya
    public final RelativeLayout c;

    @kya
    public final TextView d;

    @kya
    public final TextView e;

    @kya
    public final ConstraintLayout f;

    @kya
    public final TextView g1;

    @kya
    public final RelativeLayout h1;

    @kya
    public final TextView i1;

    @kya
    public final ImageView j1;

    @kya
    public final FrameLayout k1;

    @kya
    public final TextView m;

    private pi6(@kya LinearLayout rootView, @kya TextView bindDevice, @kya RelativeLayout bindDeviceLayout, @kya TextView bindDeviceTip, @kya TextView languageText, @kya ConstraintLayout loginLayout, @kya TextView loginUserName, @kya TextView mineAbout, @kya TextView mineBeginnerGuide, @kya TextView minePermission, @kya TextView selectLanguage, @kya RelativeLayout titleLayout, @kya TextView tvPrivacyPolicy, @kya TextView tvTitle, @kya TextView tvUserAgreement, @kya TextView tvUserInfo, @kya RelativeLayout updateApp, @kya TextView updateAppMore, @kya RelativeLayout updateLanguage, @kya TextView userFeedback, @kya ImageView userIcon, @kya FrameLayout userIconView) {
        this.a = rootView;
        this.b = bindDevice;
        this.c = bindDeviceLayout;
        this.d = bindDeviceTip;
        this.e = languageText;
        this.f = loginLayout;
        this.m = loginUserName;
        this.C = mineAbout;
        this.F = mineBeginnerGuide;
        this.H = minePermission;
        this.L = selectLanguage;
        this.M = titleLayout;
        this.N = tvPrivacyPolicy;
        this.Q = tvTitle;
        this.X = tvUserAgreement;
        this.Y = tvUserInfo;
        this.Z = updateApp;
        this.g1 = updateAppMore;
        this.h1 = updateLanguage;
        this.i1 = userFeedback;
        this.j1 = userIcon;
        this.k1 = userIconView;
    }

    @kya
    public static pi6 bind(@kya View rootView) {
        int i = R.id.bind_device;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.bind_device_layout;
            RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
            if (relativeLayout != null) {
                i = R.id.bind_device_tip;
                TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.language_text;
                    TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.login_layout;
                        ConstraintLayout constraintLayout = (ConstraintLayout) sfh.findChildViewById(rootView, i);
                        if (constraintLayout != null) {
                            i = R.id.login_user_name;
                            TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                i = R.id.mine_about;
                                TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                if (textView5 != null) {
                                    i = R.id.mine_beginner_guide;
                                    TextView textView6 = (TextView) sfh.findChildViewById(rootView, i);
                                    if (textView6 != null) {
                                        i = R.id.mine_permission;
                                        TextView textView7 = (TextView) sfh.findChildViewById(rootView, i);
                                        if (textView7 != null) {
                                            i = R.id.select_language;
                                            TextView textView8 = (TextView) sfh.findChildViewById(rootView, i);
                                            if (textView8 != null) {
                                                i = R.id.title_layout;
                                                RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                if (relativeLayout2 != null) {
                                                    i = R.id.tv_privacy_policy;
                                                    TextView textView9 = (TextView) sfh.findChildViewById(rootView, i);
                                                    if (textView9 != null) {
                                                        i = R.id.tv_title;
                                                        TextView textView10 = (TextView) sfh.findChildViewById(rootView, i);
                                                        if (textView10 != null) {
                                                            i = R.id.tv_user_agreement;
                                                            TextView textView11 = (TextView) sfh.findChildViewById(rootView, i);
                                                            if (textView11 != null) {
                                                                i = R.id.tv_user_info;
                                                                TextView textView12 = (TextView) sfh.findChildViewById(rootView, i);
                                                                if (textView12 != null) {
                                                                    i = R.id.update_app;
                                                                    RelativeLayout relativeLayout3 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                    if (relativeLayout3 != null) {
                                                                        i = R.id.update_app_more;
                                                                        TextView textView13 = (TextView) sfh.findChildViewById(rootView, i);
                                                                        if (textView13 != null) {
                                                                            i = R.id.update_language;
                                                                            RelativeLayout relativeLayout4 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                            if (relativeLayout4 != null) {
                                                                                i = R.id.user_feedback;
                                                                                TextView textView14 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                if (textView14 != null) {
                                                                                    i = R.id.user_icon;
                                                                                    ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                    if (imageView != null) {
                                                                                        i = R.id.user_icon_view;
                                                                                        FrameLayout frameLayout = (FrameLayout) sfh.findChildViewById(rootView, i);
                                                                                        if (frameLayout != null) {
                                                                                            return new pi6((LinearLayout) rootView, textView, relativeLayout, textView2, textView3, constraintLayout, textView4, textView5, textView6, textView7, textView8, relativeLayout2, textView9, textView10, textView11, textView12, relativeLayout3, textView13, relativeLayout4, textView14, imageView, frameLayout);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static pi6 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static pi6 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_mine, parent, false);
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
