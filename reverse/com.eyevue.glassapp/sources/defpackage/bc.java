package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.eyevue.glassapp.R;
import pl.droidsonroids.gif.GifImageView;

/* JADX INFO: loaded from: classes4.dex */
public final class bc implements qfh {

    @kya
    public final RelativeLayout C;

    @kya
    public final ScrollView F;

    @kya
    public final GifImageView H;

    @kya
    public final TextView L;

    @kya
    public final TextView M;

    @kya
    public final TextView N;

    @kya
    public final TextView Q;

    @kya
    public final RelativeLayout a;

    @kya
    public final TextView b;

    @kya
    public final TextView c;

    @kya
    public final TextView d;

    @kya
    public final ImageView e;

    @kya
    public final ImageView f;

    @kya
    public final RelativeLayout m;

    private bc(@kya RelativeLayout rootView, @kya TextView btnPhoneVoice, @kya TextView edtLang, @kya TextView edtTitle, @kya ImageView frBack, @kya ImageView ivPlay, @kya RelativeLayout rlEdit, @kya RelativeLayout rlTitle, @kya ScrollView scrollView, @kya GifImageView svWave, @kya TextView tvCurrentIndex, @kya TextView tvCurrentTime, @kya TextView tvCurrentTotal, @kya TextView tvDate) {
        this.a = rootView;
        this.b = btnPhoneVoice;
        this.c = edtLang;
        this.d = edtTitle;
        this.e = frBack;
        this.f = ivPlay;
        this.m = rlEdit;
        this.C = rlTitle;
        this.F = scrollView;
        this.H = svWave;
        this.L = tvCurrentIndex;
        this.M = tvCurrentTime;
        this.N = tvCurrentTotal;
        this.Q = tvDate;
    }

    @kya
    public static bc bind(@kya View rootView) {
        int i = R.id.btn_phone_voice;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.edt_lang;
            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.edt_title;
                TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                if (textView3 != null) {
                    i = R.id.fr_back;
                    ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView != null) {
                        i = R.id.iv_play;
                        ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                        if (imageView2 != null) {
                            i = R.id.rl_edit;
                            RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                            if (relativeLayout != null) {
                                i = R.id.rl_title;
                                RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                if (relativeLayout2 != null) {
                                    i = R.id.scroll_view;
                                    ScrollView scrollView = (ScrollView) sfh.findChildViewById(rootView, i);
                                    if (scrollView != null) {
                                        i = R.id.sv_wave;
                                        GifImageView gifImageView = (GifImageView) sfh.findChildViewById(rootView, i);
                                        if (gifImageView != null) {
                                            i = R.id.tv_current_index;
                                            TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                            if (textView4 != null) {
                                                i = R.id.tv_current_time;
                                                TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                if (textView5 != null) {
                                                    i = R.id.tv_current_total;
                                                    TextView textView6 = (TextView) sfh.findChildViewById(rootView, i);
                                                    if (textView6 != null) {
                                                        i = R.id.tv_date;
                                                        TextView textView7 = (TextView) sfh.findChildViewById(rootView, i);
                                                        if (textView7 != null) {
                                                            return new bc((RelativeLayout) rootView, textView, textView2, textView3, imageView, imageView2, relativeLayout, relativeLayout2, scrollView, gifImageView, textView4, textView5, textView6, textView7);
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
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static bc inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static bc inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_record_detail, parent, false);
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
