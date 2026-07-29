package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.eyevue.glassapp.R;
import com.eyevue.glassapp.view.photo.DefaultTimeBar;

/* JADX INFO: loaded from: classes4.dex */
public final class mi8 implements qfh {

    @kya
    public final ImageView C;

    @kya
    public final ConstraintLayout F;

    @kya
    public final LinearLayout H;

    @kya
    public final LinearLayout L;

    @kya
    public final ConstraintLayout a;

    @kya
    public final ImageView b;

    @kya
    public final ImageView c;

    @kya
    public final TextView d;

    @kya
    public final ImageView e;

    @kya
    public final TextView f;

    @kya
    public final DefaultTimeBar m;

    private mi8(@kya ConstraintLayout rootView, @kya ImageView btnDelete, @kya ImageView btnPlayOrPause, @kya TextView exoDuration, @kya ImageView exoFfwd, @kya TextView exoPosition, @kya DefaultTimeBar exoProgress, @kya ImageView exoRew, @kya ConstraintLayout layoutAudioControlView, @kya LinearLayout llControl, @kya LinearLayout llTime) {
        this.a = rootView;
        this.b = btnDelete;
        this.c = btnPlayOrPause;
        this.d = exoDuration;
        this.e = exoFfwd;
        this.f = exoPosition;
        this.m = exoProgress;
        this.C = exoRew;
        this.F = layoutAudioControlView;
        this.H = llControl;
        this.L = llTime;
    }

    @kya
    public static mi8 bind(@kya View rootView) {
        int i = R.id.btn_delete;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.btn_play_or_pause;
            ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.exo_duration;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.exo_ffwd;
                    ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView3 != null) {
                        i = R.id.exo_position;
                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            i = com.watchfun.callvideo.R.id.exo_progress;
                            DefaultTimeBar defaultTimeBar = (DefaultTimeBar) sfh.findChildViewById(rootView, i);
                            if (defaultTimeBar != null) {
                                i = R.id.exo_rew;
                                ImageView imageView4 = (ImageView) sfh.findChildViewById(rootView, i);
                                if (imageView4 != null) {
                                    ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                                    i = R.id.ll_control;
                                    LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                                    if (linearLayout != null) {
                                        i = R.id.ll_time;
                                        LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                        if (linearLayout2 != null) {
                                            return new mi8(constraintLayout, imageView, imageView2, textView, imageView3, textView2, defaultTimeBar, imageView4, constraintLayout, linearLayout, linearLayout2);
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
    public static mi8 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static mi8 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.layout_audio_control_view, parent, false);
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
