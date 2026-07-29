package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.eyevue.glassapp.R;
import pl.droidsonroids.gif.GifImageView;

/* JADX INFO: loaded from: classes4.dex */
public final class dc implements qfh {

    @kya
    public final TextView C;

    @kya
    public final TextView F;

    @kya
    public final TextView H;

    @kya
    public final TextView L;

    @kya
    public final TextView M;

    @kya
    public final RelativeLayout a;

    @kya
    public final EditText b;

    @kya
    public final EditText c;

    @kya
    public final ImageView d;

    @kya
    public final RelativeLayout e;

    @kya
    public final ScrollView f;

    @kya
    public final GifImageView m;

    private dc(@kya RelativeLayout rootView, @kya EditText editCurrentIndex, @kya EditText edtTitle, @kya ImageView ivPlay, @kya RelativeLayout rlTitle, @kya ScrollView scrollView, @kya GifImageView svWave, @kya TextView tvCancel, @kya TextView tvCurrentTime, @kya TextView tvCurrentTotal, @kya TextView tvDate, @kya TextView tvSave) {
        this.a = rootView;
        this.b = editCurrentIndex;
        this.c = edtTitle;
        this.d = ivPlay;
        this.e = rlTitle;
        this.f = scrollView;
        this.m = svWave;
        this.C = tvCancel;
        this.F = tvCurrentTime;
        this.H = tvCurrentTotal;
        this.L = tvDate;
        this.M = tvSave;
    }

    @kya
    public static dc bind(@kya View rootView) {
        int i = R.id.edit_current_index;
        EditText editText = (EditText) sfh.findChildViewById(rootView, i);
        if (editText != null) {
            i = R.id.edt_title;
            EditText editText2 = (EditText) sfh.findChildViewById(rootView, i);
            if (editText2 != null) {
                i = R.id.iv_play;
                ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.rl_title;
                    RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                    if (relativeLayout != null) {
                        i = R.id.scroll_view;
                        ScrollView scrollView = (ScrollView) sfh.findChildViewById(rootView, i);
                        if (scrollView != null) {
                            i = R.id.sv_wave;
                            GifImageView gifImageView = (GifImageView) sfh.findChildViewById(rootView, i);
                            if (gifImageView != null) {
                                i = R.id.tv_cancel;
                                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                                if (textView != null) {
                                    i = R.id.tv_current_time;
                                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                    if (textView2 != null) {
                                        i = R.id.tv_current_total;
                                        TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                        if (textView3 != null) {
                                            i = R.id.tv_date;
                                            TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                            if (textView4 != null) {
                                                i = R.id.tv_save;
                                                TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                if (textView5 != null) {
                                                    return new dc((RelativeLayout) rootView, editText, editText2, imageView, relativeLayout, scrollView, gifImageView, textView, textView2, textView3, textView4, textView5);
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
    public static dc inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static dc inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_record_edit_detail, parent, false);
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
