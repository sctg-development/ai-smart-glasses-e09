package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.core.widget.NestedScrollView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ki6 implements qfh {

    @kya
    public final RelativeLayout C;

    @kya
    public final TextView F;

    @kya
    public final NestedScrollView H;

    @kya
    public final LinearLayout L;

    @kya
    public final TextView M;

    @kya
    public final ImageView N;

    @kya
    public final VideoView Q;

    @kya
    public final FrameLayout X;

    @kya
    public final LinearLayout a;

    @kya
    public final ImageView b;

    @kya
    public final RelativeLayout c;

    @kya
    public final TextView d;

    @kya
    public final TextView e;

    @kya
    public final RelativeLayout f;

    @kya
    public final TextView m;

    private ki6(@kya LinearLayout rootView, @kya ImageView gif, @kya RelativeLayout gifLayout, @kya TextView guidText, @kya TextView jump, @kya RelativeLayout jumpLayout, @kya TextView jumpTip, @kya RelativeLayout methodLayout, @kya TextView methodTip, @kya NestedScrollView scrollView, @kya LinearLayout tabLayout, @kya TextView tip, @kya ImageView videoStart, @kya VideoView videoView, @kya FrameLayout videoViewLayout) {
        this.a = rootView;
        this.b = gif;
        this.c = gifLayout;
        this.d = guidText;
        this.e = jump;
        this.f = jumpLayout;
        this.m = jumpTip;
        this.C = methodLayout;
        this.F = methodTip;
        this.H = scrollView;
        this.L = tabLayout;
        this.M = tip;
        this.N = videoStart;
        this.Q = videoView;
        this.X = videoViewLayout;
    }

    @kya
    public static ki6 bind(@kya View rootView) {
        int i = R.id.gif;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.gif_layout;
            RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
            if (relativeLayout != null) {
                i = R.id.guid_text;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.jump;
                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.jump_layout;
                        RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                        if (relativeLayout2 != null) {
                            i = R.id.jump_tip;
                            TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView3 != null) {
                                i = R.id.method_layout;
                                RelativeLayout relativeLayout3 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                if (relativeLayout3 != null) {
                                    i = R.id.method_tip;
                                    TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                    if (textView4 != null) {
                                        i = R.id.scrollView;
                                        NestedScrollView nestedScrollView = (NestedScrollView) sfh.findChildViewById(rootView, i);
                                        if (nestedScrollView != null) {
                                            i = R.id.tab_layout;
                                            LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                                            if (linearLayout != null) {
                                                i = R.id.tip;
                                                TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                if (textView5 != null) {
                                                    i = R.id.video_start;
                                                    ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                                                    if (imageView2 != null) {
                                                        i = R.id.video_view;
                                                        VideoView videoView = (VideoView) sfh.findChildViewById(rootView, i);
                                                        if (videoView != null) {
                                                            i = R.id.video_view_layout;
                                                            FrameLayout frameLayout = (FrameLayout) sfh.findChildViewById(rootView, i);
                                                            if (frameLayout != null) {
                                                                return new ki6((LinearLayout) rootView, imageView, relativeLayout, textView, textView2, relativeLayout2, textView3, relativeLayout3, textView4, nestedScrollView, linearLayout, textView5, imageView2, videoView, frameLayout);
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
    public static ki6 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ki6 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_common, parent, false);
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
