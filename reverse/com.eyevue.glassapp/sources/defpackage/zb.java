package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.eyevue.glassapp.R;
import pl.droidsonroids.gif.GifImageView;

/* JADX INFO: loaded from: classes4.dex */
public final class zb implements qfh {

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

    private zb(@kya RelativeLayout rootView, @kya TextView edtLang, @kya TextView edtTitle, @kya ImageView frBack, @kya LinearLayout frControl, @kya TextView ivFinish, @kya TextView ivRecord, @kya ImageView ivRecordStatus, @kya RelativeLayout rlTitle, @kya ScrollView scrollView, @kya GifImageView svWave, @kya TextView tvCurrentIndex, @kya TextView tvDate, @kya TextView tvRecordTime, @kya TextView tvTipNetwork) {
        this.a = rootView;
        this.b = edtLang;
        this.c = edtTitle;
        this.d = frBack;
        this.e = frControl;
        this.f = ivFinish;
        this.m = ivRecord;
        this.C = ivRecordStatus;
        this.F = rlTitle;
        this.H = scrollView;
        this.L = svWave;
        this.M = tvCurrentIndex;
        this.N = tvDate;
        this.Q = tvRecordTime;
        this.X = tvTipNetwork;
    }

    @kya
    public static zb bind(@kya View rootView) {
        int i = R.id.edt_lang;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.edt_title;
            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.fr_back;
                ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.fr_control;
                    LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                    if (linearLayout != null) {
                        i = R.id.iv_finish;
                        TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            i = R.id.iv_record;
                            TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView4 != null) {
                                i = R.id.iv_record_status;
                                ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                                if (imageView2 != null) {
                                    i = R.id.rl_title;
                                    RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                    if (relativeLayout != null) {
                                        i = R.id.scroll_view;
                                        ScrollView scrollView = (ScrollView) sfh.findChildViewById(rootView, i);
                                        if (scrollView != null) {
                                            i = R.id.sv_wave;
                                            GifImageView gifImageView = (GifImageView) sfh.findChildViewById(rootView, i);
                                            if (gifImageView != null) {
                                                i = R.id.tv_current_index;
                                                TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                if (textView5 != null) {
                                                    i = R.id.tv_date;
                                                    TextView textView6 = (TextView) sfh.findChildViewById(rootView, i);
                                                    if (textView6 != null) {
                                                        i = R.id.tv_record_time;
                                                        TextView textView7 = (TextView) sfh.findChildViewById(rootView, i);
                                                        if (textView7 != null) {
                                                            i = R.id.tv_tip_network;
                                                            TextView textView8 = (TextView) sfh.findChildViewById(rootView, i);
                                                            if (textView8 != null) {
                                                                return new zb((RelativeLayout) rootView, textView, textView2, imageView, linearLayout, textView3, textView4, imageView2, relativeLayout, scrollView, gifImageView, textView5, textView6, textView7, textView8);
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
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static zb inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static zb inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_record, parent, false);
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
