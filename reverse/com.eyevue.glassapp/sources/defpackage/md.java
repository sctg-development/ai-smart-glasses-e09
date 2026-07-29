package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class md implements qfh {

    @kya
    public final FrameLayout C;

    @kya
    public final ImageView F;

    @kya
    public final RelativeLayout H;

    @kya
    public final TextView L;

    @kya
    public final LinearLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final LinearLayout c;

    @kya
    public final FrameLayout d;

    @kya
    public final TextView e;

    @kya
    public final TextView f;

    @kya
    public final TextView m;

    private md(@kya LinearLayout rootView, @kya LinearLayout bgAudio, @kya LinearLayout bgVideo, @kya FrameLayout btnAudio, @kya TextView btnFromTrans, @kya TextView btnStart, @kya TextView btnToTrans, @kya FrameLayout btnVideo, @kya ImageView ivBack, @kya RelativeLayout llContent, @kya TextView tvTitle) {
        this.a = rootView;
        this.b = bgAudio;
        this.c = bgVideo;
        this.d = btnAudio;
        this.e = btnFromTrans;
        this.f = btnStart;
        this.m = btnToTrans;
        this.C = btnVideo;
        this.F = ivBack;
        this.H = llContent;
        this.L = tvTitle;
    }

    @kya
    public static md bind(@kya View rootView) {
        int i = R.id.bg_audio;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.bg_video;
            LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
            if (linearLayout2 != null) {
                i = R.id.btn_audio;
                FrameLayout frameLayout = (FrameLayout) sfh.findChildViewById(rootView, i);
                if (frameLayout != null) {
                    i = R.id.btn_from_trans;
                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.btn_start;
                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            i = R.id.btn_to_trans;
                            TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView3 != null) {
                                i = R.id.btn_video;
                                FrameLayout frameLayout2 = (FrameLayout) sfh.findChildViewById(rootView, i);
                                if (frameLayout2 != null) {
                                    i = R.id.iv_back;
                                    ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                                    if (imageView != null) {
                                        i = R.id.ll_content;
                                        RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                        if (relativeLayout != null) {
                                            i = R.id.tv_title;
                                            TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                            if (textView4 != null) {
                                                return new md((LinearLayout) rootView, linearLayout, linearLayout2, frameLayout, textView, textView2, textView3, frameLayout2, imageView, relativeLayout, textView4);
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
    public static md inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static md inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_trans_video_audio, parent, false);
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
