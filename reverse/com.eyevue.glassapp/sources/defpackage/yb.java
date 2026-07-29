package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.watchfun.voicenotes.R;
import pl.droidsonroids.gif.GifImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class yb implements qfh {

    @kya
    public final ImageView C;

    @kya
    public final RelativeLayout F;

    @kya
    public final ScrollView H;

    @kya
    public final GifImageView L;

    @kya
    public final TextView M;

    @kya
    public final TextView N;

    @kya
    public final TextView Q;

    @kya
    public final TextView X;

    @kya
    public final RelativeLayout a;

    @kya
    public final TextView b;

    @kya
    public final TextView c;

    @kya
    public final ImageView d;

    @kya
    public final LinearLayout e;

    @kya
    public final TextView f;

    @kya
    public final TextView m;

    private yb(@kya RelativeLayout relativeLayout, @kya TextView textView, @kya TextView textView2, @kya ImageView imageView, @kya LinearLayout linearLayout, @kya TextView textView3, @kya TextView textView4, @kya ImageView imageView2, @kya RelativeLayout relativeLayout2, @kya ScrollView scrollView, @kya GifImageView gifImageView, @kya TextView textView5, @kya TextView textView6, @kya TextView textView7, @kya TextView textView8) {
        this.a = relativeLayout;
        this.b = textView;
        this.c = textView2;
        this.d = imageView;
        this.e = linearLayout;
        this.f = textView3;
        this.m = textView4;
        this.C = imageView2;
        this.F = relativeLayout2;
        this.H = scrollView;
        this.L = gifImageView;
        this.M = textView5;
        this.N = textView6;
        this.Q = textView7;
        this.X = textView8;
    }

    @kya
    public static yb bind(@kya View view) {
        int i = R.id.edt_lang;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R.id.edt_title;
            TextView textView2 = (TextView) view.findViewById(i);
            if (textView2 != null) {
                i = R.id.fr_back;
                ImageView imageView = (ImageView) view.findViewById(i);
                if (imageView != null) {
                    i = R.id.fr_control;
                    LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
                    if (linearLayout != null) {
                        i = R.id.iv_finish;
                        TextView textView3 = (TextView) view.findViewById(i);
                        if (textView3 != null) {
                            i = R.id.iv_record;
                            TextView textView4 = (TextView) view.findViewById(i);
                            if (textView4 != null) {
                                i = R.id.iv_record_status;
                                ImageView imageView2 = (ImageView) view.findViewById(i);
                                if (imageView2 != null) {
                                    i = R.id.rl_title;
                                    RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(i);
                                    if (relativeLayout != null) {
                                        i = R.id.scroll_view;
                                        ScrollView scrollView = (ScrollView) view.findViewById(i);
                                        if (scrollView != null) {
                                            i = R.id.sv_wave;
                                            GifImageView gifImageView = (GifImageView) view.findViewById(i);
                                            if (gifImageView != null) {
                                                i = R.id.tv_current_index;
                                                TextView textView5 = (TextView) view.findViewById(i);
                                                if (textView5 != null) {
                                                    i = R.id.tv_date;
                                                    TextView textView6 = (TextView) view.findViewById(i);
                                                    if (textView6 != null) {
                                                        i = R.id.tv_record_time;
                                                        TextView textView7 = (TextView) view.findViewById(i);
                                                        if (textView7 != null) {
                                                            i = R.id.tv_tip_network;
                                                            TextView textView8 = (TextView) view.findViewById(i);
                                                            if (textView8 != null) {
                                                                return new yb((RelativeLayout) view, textView, textView2, imageView, linearLayout, textView3, textView4, imageView2, relativeLayout, scrollView, gifImageView, textView5, textView6, textView7, textView8);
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
    public static yb inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static yb inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_record, viewGroup, false);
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
