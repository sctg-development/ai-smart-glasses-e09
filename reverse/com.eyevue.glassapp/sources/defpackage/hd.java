package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class hd implements qfh {

    @kya
    public final ImageView C;

    @kya
    public final RelativeLayout F;

    @kya
    public final RelativeLayout H;

    @kya
    public final LinearLayout L;

    @kya
    public final ConstraintLayout M;

    @kya
    public final RelativeLayout N;

    @kya
    public final RelativeLayout Q;

    @kya
    public final TextView X;

    @kya
    public final EditText Y;

    @kya
    public final EditText Z;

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

    private hd(@kya RelativeLayout rootView, @kya TextView btnFromTrans, @kya TextView btnToTrans, @kya ImageView frBack, @kya ImageView imgExchange, @kya ImageView ivCopy, @kya ImageView ivTrans, @kya ImageView ivVoice, @kya RelativeLayout llContent, @kya RelativeLayout llSource, @kya LinearLayout llTransBottom, @kya ConstraintLayout llTranslated, @kya RelativeLayout rlTitle, @kya RelativeLayout titleLayout, @kya TextView tvDel, @kya EditText tvSource, @kya EditText tvTrans) {
        this.a = rootView;
        this.b = btnFromTrans;
        this.c = btnToTrans;
        this.d = frBack;
        this.e = imgExchange;
        this.f = ivCopy;
        this.m = ivTrans;
        this.C = ivVoice;
        this.F = llContent;
        this.H = llSource;
        this.L = llTransBottom;
        this.M = llTranslated;
        this.N = rlTitle;
        this.Q = titleLayout;
        this.X = tvDel;
        this.Y = tvSource;
        this.Z = tvTrans;
    }

    @kya
    public static hd bind(@kya View rootView) {
        int i = R.id.btn_from_trans;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.btn_to_trans;
            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
            if (textView2 != null) {
                i = R.id.fr_back;
                ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.img_exchange;
                    ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.iv_copy;
                        ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                        if (imageView3 != null) {
                            i = R.id.iv_trans;
                            ImageView imageView4 = (ImageView) sfh.findChildViewById(rootView, i);
                            if (imageView4 != null) {
                                i = R.id.iv_voice;
                                ImageView imageView5 = (ImageView) sfh.findChildViewById(rootView, i);
                                if (imageView5 != null) {
                                    i = R.id.ll_content;
                                    RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                    if (relativeLayout != null) {
                                        i = R.id.ll_source;
                                        RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                        if (relativeLayout2 != null) {
                                            i = R.id.ll_trans_bottom;
                                            LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                                            if (linearLayout != null) {
                                                i = R.id.ll_translated;
                                                ConstraintLayout constraintLayout = (ConstraintLayout) sfh.findChildViewById(rootView, i);
                                                if (constraintLayout != null) {
                                                    i = R.id.rl_title;
                                                    RelativeLayout relativeLayout3 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                    if (relativeLayout3 != null) {
                                                        i = R.id.title_layout;
                                                        RelativeLayout relativeLayout4 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                        if (relativeLayout4 != null) {
                                                            i = R.id.tv_del;
                                                            TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                            if (textView3 != null) {
                                                                i = R.id.tv_source;
                                                                EditText editText = (EditText) sfh.findChildViewById(rootView, i);
                                                                if (editText != null) {
                                                                    i = R.id.tv_trans;
                                                                    EditText editText2 = (EditText) sfh.findChildViewById(rootView, i);
                                                                    if (editText2 != null) {
                                                                        return new hd((RelativeLayout) rootView, textView, textView2, imageView, imageView2, imageView3, imageView4, imageView5, relativeLayout, relativeLayout2, linearLayout, constraintLayout, relativeLayout3, relativeLayout4, textView3, editText, editText2);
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
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static hd inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static hd inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_text_translate, parent, false);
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
