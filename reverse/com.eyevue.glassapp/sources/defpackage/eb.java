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
import androidx.viewpager2.widget.ViewPager2;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class eb implements qfh {

    @kya
    public final ImageView C;

    @kya
    public final LinearLayout F;

    @kya
    public final LinearLayout H;

    @kya
    public final RelativeLayout L;

    @kya
    public final TextView M;

    @kya
    public final TextView N;

    @kya
    public final TextView Q;

    @kya
    public final TextView X;

    @kya
    public final RelativeLayout Y;

    @kya
    public final ConstraintLayout a;

    @kya
    public final ImageView b;

    @kya
    public final TextView c;

    @kya
    public final TextView d;

    @kya
    public final TextView e;

    @kya
    public final FrameLayout f;

    @kya
    public final ViewPager2 m;

    private eb(@kya ConstraintLayout rootView, @kya ImageView btnClose, @kya TextView btnFinish, @kya TextView btnSeeAgain, @kya TextView btnStart, @kya FrameLayout flImg, @kya ViewPager2 guideViewPager, @kya ImageView ivImg, @kya LinearLayout llIndicator, @kya LinearLayout llLayoutFinish, @kya RelativeLayout rlTop, @kya TextView tvGuideTip, @kya TextView tvGuideTip2, @kya TextView tvGuideTitle, @kya TextView videoStart, @kya RelativeLayout videoViewLayout) {
        this.a = rootView;
        this.b = btnClose;
        this.c = btnFinish;
        this.d = btnSeeAgain;
        this.e = btnStart;
        this.f = flImg;
        this.m = guideViewPager;
        this.C = ivImg;
        this.F = llIndicator;
        this.H = llLayoutFinish;
        this.L = rlTop;
        this.M = tvGuideTip;
        this.N = tvGuideTip2;
        this.Q = tvGuideTitle;
        this.X = videoStart;
        this.Y = videoViewLayout;
    }

    @kya
    public static eb bind(@kya View rootView) {
        int i = R.id.btn_close;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.btn_finish;
            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.btn_see_again;
                TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.btn_start;
                    TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.fl_img;
                        FrameLayout frameLayout = (FrameLayout) sfh.findChildViewById(rootView, i);
                        if (frameLayout != null) {
                            i = R.id.guide_view_pager;
                            ViewPager2 viewPager2 = (ViewPager2) sfh.findChildViewById(rootView, i);
                            if (viewPager2 != null) {
                                i = R.id.iv_img;
                                ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                                if (imageView2 != null) {
                                    i = R.id.ll_indicator;
                                    LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                                    if (linearLayout != null) {
                                        i = R.id.ll_layout_finish;
                                        LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                        if (linearLayout2 != null) {
                                            i = R.id.rl_top;
                                            RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                            if (relativeLayout != null) {
                                                i = R.id.tv_guide_tip;
                                                TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                if (textView4 != null) {
                                                    i = R.id.tv_guide_tip2;
                                                    TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                    if (textView5 != null) {
                                                        i = R.id.tv_guide_title;
                                                        TextView textView6 = (TextView) sfh.findChildViewById(rootView, i);
                                                        if (textView6 != null) {
                                                            i = R.id.video_start;
                                                            TextView textView7 = (TextView) sfh.findChildViewById(rootView, i);
                                                            if (textView7 != null) {
                                                                i = R.id.video_view_layout;
                                                                RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                if (relativeLayout2 != null) {
                                                                    return new eb((ConstraintLayout) rootView, imageView, textView, textView2, textView3, frameLayout, viewPager2, imageView2, linearLayout, linearLayout2, relativeLayout, textView4, textView5, textView6, textView7, relativeLayout2);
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
    public static eb inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static eb inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_glasses_guide, parent, false);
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
