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
import pl.droidsonroids.gif.GifImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class cc implements qfh {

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

    private cc(@kya RelativeLayout relativeLayout, @kya EditText editText, @kya EditText editText2, @kya ImageView imageView, @kya RelativeLayout relativeLayout2, @kya ScrollView scrollView, @kya GifImageView gifImageView, @kya TextView textView, @kya TextView textView2, @kya TextView textView3, @kya TextView textView4, @kya TextView textView5) {
        this.a = relativeLayout;
        this.b = editText;
        this.c = editText2;
        this.d = imageView;
        this.e = relativeLayout2;
        this.f = scrollView;
        this.m = gifImageView;
        this.C = textView;
        this.F = textView2;
        this.H = textView3;
        this.L = textView4;
        this.M = textView5;
    }

    @kya
    public static cc bind(@kya View view) {
        int i = R.id.edit_current_index;
        EditText editText = (EditText) view.findViewById(i);
        if (editText != null) {
            i = R.id.edt_title;
            EditText editText2 = (EditText) view.findViewById(i);
            if (editText2 != null) {
                i = R.id.iv_play;
                ImageView imageView = (ImageView) view.findViewById(i);
                if (imageView != null) {
                    i = R.id.rl_title;
                    RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(i);
                    if (relativeLayout != null) {
                        i = R.id.scroll_view;
                        ScrollView scrollView = (ScrollView) view.findViewById(i);
                        if (scrollView != null) {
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
                                                    return new cc((RelativeLayout) view, editText, editText2, imageView, relativeLayout, scrollView, gifImageView, textView, textView2, textView3, textView4, textView5);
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
    public static cc inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static cc inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_record_edit_detail, viewGroup, false);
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
