package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import com.eyevue.common.widget.CircleProgressView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ui6 implements qfh {

    @kya
    public final TextView C;

    @kya
    public final ConstraintLayout a;

    @kya
    public final FrameLayout b;

    @kya
    public final ImageView c;

    @kya
    public final ImageView d;

    @kya
    public final ImageView e;

    @kya
    public final PlayerView f;

    @kya
    public final CircleProgressView m;

    private ui6(@kya ConstraintLayout rootView, @kya FrameLayout flThumbnail, @kya ImageView ivBack, @kya ImageView ivDownload, @kya ImageView ivThumbnailBg, @kya PlayerView playerView, @kya CircleProgressView progress, @kya TextView tvVideoTitle) {
        this.a = rootView;
        this.b = flThumbnail;
        this.c = ivBack;
        this.d = ivDownload;
        this.e = ivThumbnailBg;
        this.f = playerView;
        this.m = progress;
        this.C = tvVideoTitle;
    }

    @kya
    public static ui6 bind(@kya View rootView) {
        int i = R.id.fl_thumbnail;
        FrameLayout frameLayout = (FrameLayout) sfh.findChildViewById(rootView, i);
        if (frameLayout != null) {
            i = R.id.iv_back;
            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.iv_download;
                ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView2 != null) {
                    i = R.id.iv_thumbnail_bg;
                    ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView3 != null) {
                        i = R.id.player_view;
                        PlayerView playerView = (PlayerView) sfh.findChildViewById(rootView, i);
                        if (playerView != null) {
                            i = R.id.progress;
                            CircleProgressView circleProgressView = (CircleProgressView) sfh.findChildViewById(rootView, i);
                            if (circleProgressView != null) {
                                i = R.id.tv_video_title;
                                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                                if (textView != null) {
                                    return new ui6((ConstraintLayout) rootView, frameLayout, imageView, imageView2, imageView3, playerView, circleProgressView, textView);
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
    public static ui6 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ui6 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_video, parent, false);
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
