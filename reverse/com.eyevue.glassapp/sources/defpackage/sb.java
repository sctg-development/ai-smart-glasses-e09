package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.watchfun.voicenotes.R;
import com.watchfun.voicenotes.widget.CustomSeekBar;
import pl.droidsonroids.gif.GifImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class sb implements qfh {

    @kya
    public final ScrollView C;

    @kya
    public final CustomSeekBar F;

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
    public final TextView X;

    @kya
    public final RelativeLayout a;

    @kya
    public final EditText b;

    @kya
    public final EditText c;

    @kya
    public final ImageView d;

    @kya
    public final ImageView e;

    @kya
    public final ImageView f;

    @kya
    public final RelativeLayout m;

    private sb(@kya RelativeLayout relativeLayout, @kya EditText editText, @kya EditText editText2, @kya ImageView imageView, @kya ImageView imageView2, @kya ImageView imageView3, @kya RelativeLayout relativeLayout2, @kya ScrollView scrollView, @kya CustomSeekBar customSeekBar, @kya GifImageView gifImageView, @kya TextView textView, @kya TextView textView2, @kya TextView textView3, @kya TextView textView4, @kya TextView textView5) {
        this.a = relativeLayout;
        this.b = editText;
        this.c = editText2;
        this.d = imageView;
        this.e = imageView2;
        this.f = imageView3;
        this.m = relativeLayout2;
        this.C = scrollView;
        this.F = customSeekBar;
        this.H = gifImageView;
        this.L = textView;
        this.M = textView2;
        this.N = textView3;
        this.Q = textView4;
        this.X = textView5;
    }

    @kya
    public static sb bind(@kya View view) {
        int i = R.id.edit_current_index;
        EditText editText = (EditText) view.findViewById(i);
        if (editText != null) {
            i = R.id.edt_title;
            EditText editText2 = (EditText) view.findViewById(i);
            if (editText2 != null) {
                i = R.id.iv_after;
                ImageView imageView = (ImageView) view.findViewById(i);
                if (imageView != null) {
                    i = R.id.iv_before;
                    ImageView imageView2 = (ImageView) view.findViewById(i);
                    if (imageView2 != null) {
                        i = R.id.iv_play;
                        ImageView imageView3 = (ImageView) view.findViewById(i);
                        if (imageView3 != null) {
                            i = R.id.rl_title;
                            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(i);
                            if (relativeLayout != null) {
                                i = R.id.scroll_view;
                                ScrollView scrollView = (ScrollView) view.findViewById(i);
                                if (scrollView != null) {
                                    i = R.id.seek_bar;
                                    CustomSeekBar customSeekBar = (CustomSeekBar) view.findViewById(i);
                                    if (customSeekBar != null) {
                                        i = R.id.sv_wave;
                                        GifImageView gifImageView = (GifImageView) view.findViewById(i);
                                        if (gifImageView != null) {
                                            i = R.id.tv_cancel;
                                            TextView textView = (TextView) view.findViewById(i);
                                            if (textView != null) {
                                                i = R.id.tv_current_time;
                                                TextView textView2 = (TextView) view.findViewById(i);
                                                if (textView2 != null) {
                                                    i = R.id.tv_current_total;
                                                    TextView textView3 = (TextView) view.findViewById(i);
                                                    if (textView3 != null) {
                                                        i = R.id.tv_date;
                                                        TextView textView4 = (TextView) view.findViewById(i);
                                                        if (textView4 != null) {
                                                            i = R.id.tv_save;
                                                            TextView textView5 = (TextView) view.findViewById(i);
                                                            if (textView5 != null) {
                                                                return new sb((RelativeLayout) view, editText, editText2, imageView, imageView2, imageView3, relativeLayout, scrollView, customSeekBar, gifImageView, textView, textView2, textView3, textView4, textView5);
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
    public static sb inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static sb inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_note_record_edit_detail, viewGroup, false);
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
