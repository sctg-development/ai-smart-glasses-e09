package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.VideoView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class db implements qfh {

    @kya
    public final RelativeLayout a;

    @kya
    public final ImageView b;

    @kya
    public final TextView c;

    @kya
    public final RelativeLayout d;

    @kya
    public final VideoView e;

    private db(@kya RelativeLayout rootView, @kya ImageView backButton, @kya TextView titleTextView, @kya RelativeLayout tvTitle, @kya VideoView videoView) {
        this.a = rootView;
        this.b = backButton;
        this.c = titleTextView;
        this.d = tvTitle;
        this.e = videoView;
    }

    @kya
    public static db bind(@kya View rootView) {
        int i = R.id.backButton;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.titleTextView;
            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.tv_title;
                RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                if (relativeLayout != null) {
                    i = R.id.videoView;
                    VideoView videoView = (VideoView) sfh.findChildViewById(rootView, i);
                    if (videoView != null) {
                        return new db((RelativeLayout) rootView, imageView, textView, relativeLayout, videoView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static db inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static db inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_full_screen_video, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public RelativeLayout getRoot() {
        return this.a;
    }
}
