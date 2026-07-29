package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.watchfun.voicenotes.R;
import com.watchfun.voicenotes.widget.CustomSeekBar;
import pl.droidsonroids.gif.GifImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class rb implements qfh {

    @kya
    public final ImageView C;

    @kya
    public final RelativeLayout F;

    @kya
    public final RelativeLayout H;

    @kya
    public final ScrollView L;

    @kya
    public final CustomSeekBar M;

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
    public final ImageView d;

    @kya
    public final ImageView e;

    @kya
    public final ImageView f;

    @kya
    public final ImageView m;

    private rb(@kya RelativeLayout relativeLayout, @kya TextView textView, @kya TextView textView2, @kya ImageView imageView, @kya ImageView imageView2, @kya ImageView imageView3, @kya ImageView imageView4, @kya ImageView imageView5, @kya RelativeLayout relativeLayout2, @kya RelativeLayout relativeLayout3, @kya ScrollView scrollView, @kya CustomSeekBar customSeekBar, @kya GifImageView gifImageView, @kya TextView textView3, @kya TextView textView4, @kya TextView textView5, @kya TextView textView6) {
        this.a = relativeLayout;
        this.b = textView;
        this.c = textView2;
        this.d = imageView;
        this.e = imageView2;
        this.f = imageView3;
        this.m = imageView4;
        this.C = imageView5;
        this.F = relativeLayout2;
        this.H = relativeLayout3;
        this.L = scrollView;
        this.M = customSeekBar;
        this.N = gifImageView;
        this.Q = textView3;
        this.X = textView4;
        this.Y = textView5;
        this.Z = textView6;
    }

    @kya
    public static rb bind(@kya View view) {
        int i = R.id.edt_lang;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R.id.edt_title;
            TextView textView2 = (TextView) view.findViewById(i);
            if (textView2 != null) {
                i = R.id.fr_back;
                ImageView imageView = (ImageView) view.findViewById(i);
                if (imageView != null) {
                    i = R.id.iv_after;
                    ImageView imageView2 = (ImageView) view.findViewById(i);
                    if (imageView2 != null) {
                        i = R.id.iv_before;
                        ImageView imageView3 = (ImageView) view.findViewById(i);
                        if (imageView3 != null) {
                            i = R.id.iv_play;
                            ImageView imageView4 = (ImageView) view.findViewById(i);
                            if (imageView4 != null) {
                                i = R.id.iv_share;
                                ImageView imageView5 = (ImageView) view.findViewById(i);
                                if (imageView5 != null) {
                                    i = R.id.rl_edit;
                                    RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(i);
                                    if (relativeLayout != null) {
                                        i = R.id.rl_title;
                                        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(i);
                                        if (relativeLayout2 != null) {
                                            i = R.id.scroll_view;
                                            ScrollView scrollView = (ScrollView) view.findViewById(i);
                                            if (scrollView != null) {
                                                i = R.id.seek_bar;
                                                CustomSeekBar customSeekBar = (CustomSeekBar) view.findViewById(i);
                                                if (customSeekBar != null) {
                                                    i = R.id.sv_wave;
                                                    GifImageView gifImageView = (GifImageView) view.findViewById(i);
                                                    if (gifImageView != null) {
                                                        i = R.id.tv_current_index;
                                                        TextView textView3 = (TextView) view.findViewById(i);
                                                        if (textView3 != null) {
                                                            i = R.id.tv_current_time;
                                                            TextView textView4 = (TextView) view.findViewById(i);
                                                            if (textView4 != null) {
                                                                i = R.id.tv_current_total;
                                                                TextView textView5 = (TextView) view.findViewById(i);
                                                                if (textView5 != null) {
                                                                    i = R.id.tv_date;
                                                                    TextView textView6 = (TextView) view.findViewById(i);
                                                                    if (textView6 != null) {
                                                                        return new rb((RelativeLayout) view, textView, textView2, imageView, imageView2, imageView3, imageView4, imageView5, relativeLayout, relativeLayout2, scrollView, customSeekBar, gifImageView, textView3, textView4, textView5, textView6);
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
    public static rb inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static rb inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_note_record_detail, viewGroup, false);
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
