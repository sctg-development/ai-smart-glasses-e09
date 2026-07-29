package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class g9 implements qfh {

    @kya
    public final ImageView C;

    @kya
    public final ImageView F;

    @kya
    public final LinearLayout H;

    @kya
    public final EditText L;

    @kya
    public final RelativeLayout M;

    @kya
    public final RelativeLayout N;

    @kya
    public final TextView Q;

    @kya
    public final TextView X;

    @kya
    public final RelativeLayout a;

    @kya
    public final ImageView b;

    @kya
    public final ImageView c;

    @kya
    public final TextView d;

    @kya
    public final ImageView e;

    @kya
    public final ImageView f;

    @kya
    public final TextView m;

    private g9(@kya RelativeLayout rootView, @kya ImageView btnCopy, @kya ImageView btnDelete, @kya TextView btnFromTrans, @kya ImageView btnSound, @kya ImageView btnTextTrans, @kya TextView btnToTrans, @kya ImageView imgExchange, @kya ImageView ivBackBtn, @kya LinearLayout llOriginText, @kya EditText text, @kya RelativeLayout title, @kya RelativeLayout titleLayout, @kya TextView tvTitle, @kya TextView tvTranslate) {
        this.a = rootView;
        this.b = btnCopy;
        this.c = btnDelete;
        this.d = btnFromTrans;
        this.e = btnSound;
        this.f = btnTextTrans;
        this.m = btnToTrans;
        this.C = imgExchange;
        this.F = ivBackBtn;
        this.H = llOriginText;
        this.L = text;
        this.M = title;
        this.N = titleLayout;
        this.Q = tvTitle;
        this.X = tvTranslate;
    }

    @kya
    public static g9 bind(@kya View rootView) {
        int i = R.id.btn_copy;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.btn_delete;
            ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.btn_from_trans;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.btn_sound;
                    ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView3 != null) {
                        i = R.id.btn_text_trans;
                        ImageView imageView4 = (ImageView) sfh.findChildViewById(rootView, i);
                        if (imageView4 != null) {
                            i = R.id.btn_to_trans;
                            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.img_exchange;
                                ImageView imageView5 = (ImageView) sfh.findChildViewById(rootView, i);
                                if (imageView5 != null) {
                                    i = R.id.iv_back_btn;
                                    ImageView imageView6 = (ImageView) sfh.findChildViewById(rootView, i);
                                    if (imageView6 != null) {
                                        i = R.id.ll_origin_text;
                                        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                                        if (linearLayout != null) {
                                            i = R.id.text;
                                            EditText editText = (EditText) sfh.findChildViewById(rootView, i);
                                            if (editText != null) {
                                                i = R.id.title;
                                                RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                if (relativeLayout != null) {
                                                    i = R.id.title_layout;
                                                    RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                    if (relativeLayout2 != null) {
                                                        i = R.id.tv_title;
                                                        TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                        if (textView3 != null) {
                                                            i = R.id.tv_translate;
                                                            TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                            if (textView4 != null) {
                                                                return new g9((RelativeLayout) rootView, imageView, imageView2, textView, imageView3, imageView4, textView2, imageView5, imageView6, linearLayout, editText, relativeLayout, relativeLayout2, textView3, textView4);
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
    public static g9 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static g9 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_ai_text_trans, parent, false);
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
