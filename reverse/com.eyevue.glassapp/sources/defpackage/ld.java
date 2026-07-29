package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.watchfun.callvideo.R;

/* JADX INFO: loaded from: classes5.dex */
public final class ld implements qfh {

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

    private ld(@kya LinearLayout linearLayout, @kya LinearLayout linearLayout2, @kya LinearLayout linearLayout3, @kya FrameLayout frameLayout, @kya TextView textView, @kya TextView textView2, @kya TextView textView3, @kya FrameLayout frameLayout2, @kya ImageView imageView, @kya RelativeLayout relativeLayout, @kya TextView textView4) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = linearLayout3;
        this.d = frameLayout;
        this.e = textView;
        this.f = textView2;
        this.m = textView3;
        this.C = frameLayout2;
        this.F = imageView;
        this.H = relativeLayout;
        this.L = textView4;
    }

    @kya
    public static ld bind(@kya View view) {
        int i = R.id.bg_audio;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
        if (linearLayout != null) {
            i = R.id.bg_video;
            LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i);
            if (linearLayout2 != null) {
                i = R.id.btn_audio;
                FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
                if (frameLayout != null) {
                    i = R.id.btn_from_trans;
                    TextView textView = (TextView) view.findViewById(i);
                    if (textView != null) {
                        i = R.id.btn_start;
                        TextView textView2 = (TextView) view.findViewById(i);
                        if (textView2 != null) {
                            i = R.id.btn_to_trans;
                            TextView textView3 = (TextView) view.findViewById(i);
                            if (textView3 != null) {
                                i = R.id.btn_video;
                                FrameLayout frameLayout2 = (FrameLayout) view.findViewById(i);
                                if (frameLayout2 != null) {
                                    i = R.id.iv_back;
                                    ImageView imageView = (ImageView) view.findViewById(i);
                                    if (imageView != null) {
                                        i = R.id.ll_content;
                                        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(i);
                                        if (relativeLayout != null) {
                                            i = R.id.tv_title;
                                            TextView textView4 = (TextView) view.findViewById(i);
                                            if (textView4 != null) {
                                                return new ld((LinearLayout) view, linearLayout, linearLayout2, frameLayout, textView, textView2, textView3, frameLayout2, imageView, relativeLayout, textView4);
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
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static ld inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static ld inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_trans_video_audio, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public LinearLayout getRoot() {
        return this.a;
    }
}
