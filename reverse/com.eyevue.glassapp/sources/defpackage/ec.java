package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.voicenotes.R;
import pl.droidsonroids.gif.GifImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class ec implements qfh {

    @kya
    public final ImageView C;

    @kya
    public final LinearLayout F;

    @kya
    public final LinearLayout H;

    @kya
    public final RelativeLayout L;

    @kya
    public final RecyclerView M;

    @kya
    public final GifImageView N;

    @kya
    public final TextView Q;

    @kya
    public final TextView X;

    @kya
    public final TextView Y;

    @kya
    public final TextView Z;

    @kya
    public final RelativeLayout a;

    @kya
    public final TextView b;

    @kya
    public final TextView c;

    @kya
    public final FrameLayout d;

    @kya
    public final LinearLayout e;

    @kya
    public final ImageView f;

    @kya
    public final TextView g1;

    @kya
    public final TextView h1;

    @kya
    public final TextView i1;

    @kya
    public final ImageView m;

    private ec(@kya RelativeLayout relativeLayout, @kya TextView textView, @kya TextView textView2, @kya FrameLayout frameLayout, @kya LinearLayout linearLayout, @kya ImageView imageView, @kya ImageView imageView2, @kya ImageView imageView3, @kya LinearLayout linearLayout2, @kya LinearLayout linearLayout3, @kya RelativeLayout relativeLayout2, @kya RecyclerView recyclerView, @kya GifImageView gifImageView, @kya TextView textView3, @kya TextView textView4, @kya TextView textView5, @kya TextView textView6, @kya TextView textView7, @kya TextView textView8, @kya TextView textView9) {
        this.a = relativeLayout;
        this.b = textView;
        this.c = textView2;
        this.d = frameLayout;
        this.e = linearLayout;
        this.f = imageView;
        this.m = imageView2;
        this.C = imageView3;
        this.F = linearLayout2;
        this.H = linearLayout3;
        this.L = relativeLayout2;
        this.M = recyclerView;
        this.N = gifImageView;
        this.Q = textView3;
        this.X = textView4;
        this.Y = textView5;
        this.Z = textView6;
        this.g1 = textView7;
        this.h1 = textView8;
        this.i1 = textView9;
    }

    @kya
    public static ec bind(@kya View view) {
        int i = R.id.edt_lang;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R.id.edt_title;
            TextView textView2 = (TextView) view.findViewById(i);
            if (textView2 != null) {
                i = R.id.fr_back;
                FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
                if (frameLayout != null) {
                    i = R.id.fr_control;
                    LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
                    if (linearLayout != null) {
                        i = R.id.iv_finish;
                        ImageView imageView = (ImageView) view.findViewById(i);
                        if (imageView != null) {
                            i = R.id.iv_record;
                            ImageView imageView2 = (ImageView) view.findViewById(i);
                            if (imageView2 != null) {
                                i = R.id.iv_record_status;
                                ImageView imageView3 = (ImageView) view.findViewById(i);
                                if (imageView3 != null) {
                                    i = R.id.ll_bottom;
                                    LinearLayout linearLayout2 = (LinearLayout) view.findViewById(i);
                                    if (linearLayout2 != null) {
                                        i = R.id.ll_content;
                                        LinearLayout linearLayout3 = (LinearLayout) view.findViewById(i);
                                        if (linearLayout3 != null) {
                                            i = R.id.rl_title;
                                            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(i);
                                            if (relativeLayout != null) {
                                                i = R.id.rv_record;
                                                RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                                                if (recyclerView != null) {
                                                    i = R.id.sv_wave;
                                                    GifImageView gifImageView = (GifImageView) view.findViewById(i);
                                                    if (gifImageView != null) {
                                                        i = R.id.tv_current_index;
                                                        TextView textView3 = (TextView) view.findViewById(i);
                                                        if (textView3 != null) {
                                                            i = R.id.tv_date;
                                                            TextView textView4 = (TextView) view.findViewById(i);
                                                            if (textView4 != null) {
                                                                i = R.id.tv_record_status;
                                                                TextView textView5 = (TextView) view.findViewById(i);
                                                                if (textView5 != null) {
                                                                    i = R.id.tv_record_time;
                                                                    TextView textView6 = (TextView) view.findViewById(i);
                                                                    if (textView6 != null) {
                                                                        i = R.id.tv_start_tip;
                                                                        TextView textView7 = (TextView) view.findViewById(i);
                                                                        if (textView7 != null) {
                                                                            i = R.id.tv_tip_network;
                                                                            TextView textView8 = (TextView) view.findViewById(i);
                                                                            if (textView8 != null) {
                                                                                i = R.id.tv_title;
                                                                                TextView textView9 = (TextView) view.findViewById(i);
                                                                                if (textView9 != null) {
                                                                                    return new ec((RelativeLayout) view, textView, textView2, frameLayout, linearLayout, imageView, imageView2, imageView3, linearLayout2, linearLayout3, relativeLayout, recyclerView, gifImageView, textView3, textView4, textView5, textView6, textView7, textView8, textView9);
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
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static ec inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static ec inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_record_v2, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public RelativeLayout getRoot() {
        return this.a;
    }
}
