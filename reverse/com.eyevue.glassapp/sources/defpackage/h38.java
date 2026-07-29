package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class h38 implements qfh {

    @kya
    public final VideoView C;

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
    public final TextView m;

    private h38(@kya ConstraintLayout rootView, @kya ImageView ivPlaceholder, @kya TextView tvGuideTip, @kya TextView tvGuideTips, @kya TextView tvGuideTitle, @kya FrameLayout videoContainer, @kya TextView videoStart, @kya VideoView videoView) {
        this.a = rootView;
        this.b = ivPlaceholder;
        this.c = tvGuideTip;
        this.d = tvGuideTips;
        this.e = tvGuideTitle;
        this.f = videoContainer;
        this.m = videoStart;
        this.C = videoView;
    }

    @kya
    public static h38 bind(@kya View rootView) {
        int i = R.id.iv_placeholder;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.tv_guide_tip;
            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tv_guide_tips;
                TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                if (textView2 != null) {
                    i = R.id.tv_guide_title;
                    TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView3 != null) {
                        i = R.id.video_container;
                        FrameLayout frameLayout = (FrameLayout) sfh.findChildViewById(rootView, i);
                        if (frameLayout != null) {
                            i = R.id.video_start;
                            TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                i = R.id.video_view;
                                VideoView videoView = (VideoView) sfh.findChildViewById(rootView, i);
                                if (videoView != null) {
                                    return new h38((ConstraintLayout) rootView, imageView, textView, textView2, textView3, frameLayout, textView4, videoView);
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
    public static h38 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static h38 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_eyevue_guide_page, parent, false);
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
