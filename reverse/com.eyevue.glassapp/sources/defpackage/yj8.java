package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.eyevue.glassapp.R;
import com.eyevue.glassapp.view.photo.DefaultTimeBar;

/* JADX INFO: loaded from: classes4.dex */
public final class yj8 implements qfh {

    @kya
    public final FrameLayout C;

    @kya
    public final FrameLayout a;

    @kya
    public final TextView b;

    @kya
    public final TextView c;

    @kya
    public final DefaultTimeBar d;

    @kya
    public final ImageView e;

    @kya
    public final ImageView f;

    @kya
    public final ImageView m;

    private yj8(@kya FrameLayout rootView, @kya TextView exoDuration, @kya TextView exoPosition, @kya DefaultTimeBar exoProgress, @kya ImageView ivDelete, @kya ImageView ivMute, @kya ImageView ivVideoPlay, @kya FrameLayout layoutPlayerControlView) {
        this.a = rootView;
        this.b = exoDuration;
        this.c = exoPosition;
        this.d = exoProgress;
        this.e = ivDelete;
        this.f = ivMute;
        this.m = ivVideoPlay;
        this.C = layoutPlayerControlView;
    }

    @kya
    public static yj8 bind(@kya View rootView) {
        int i = R.id.exo_duration;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.exo_position;
            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = com.watchfun.callvideo.R.id.exo_progress;
                DefaultTimeBar defaultTimeBar = (DefaultTimeBar) sfh.findChildViewById(rootView, i);
                if (defaultTimeBar != null) {
                    i = R.id.iv_delete;
                    ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView != null) {
                        i = R.id.iv_mute;
                        ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                        if (imageView2 != null) {
                            i = R.id.iv_video_play;
                            ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                            if (imageView3 != null) {
                                FrameLayout frameLayout = (FrameLayout) rootView;
                                return new yj8(frameLayout, textView, textView2, defaultTimeBar, imageView, imageView2, imageView3, frameLayout);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static yj8 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static yj8 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.layout_player_control_view, parent, false);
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
