package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class cnh implements qfh {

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
    public final ConstraintLayout a;

    @kya
    public final RelativeLayout b;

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

    private cnh(@kya ConstraintLayout rootView, @kya RelativeLayout btnLanguage, @kya EditText etTitle, @kya ImageView ivBar, @kya ImageView ivDelete, @kya ImageView ivLanguageNext, @kya RelativeLayout rlTitle, @kya TextView tvCancel, @kya TextView tvLanguage, @kya TextView tvLanguageTitle, @kya TextView tvSure, @kya TextView tvTitle) {
        this.a = rootView;
        this.b = btnLanguage;
        this.c = etTitle;
        this.d = ivBar;
        this.e = ivDelete;
        this.f = ivLanguageNext;
        this.m = rlTitle;
        this.C = tvCancel;
        this.F = tvLanguage;
        this.H = tvLanguageTitle;
        this.L = tvSure;
        this.M = tvTitle;
    }

    @kya
    public static cnh bind(@kya View rootView) {
        int i = R.id.btn_language;
        RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
        if (relativeLayout != null) {
            i = R.id.et_title;
            EditText editText = (EditText) sfh.findChildViewById(rootView, i);
            if (editText != null) {
                i = R.id.iv_bar;
                ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.iv_delete;
                    ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.iv_language_next;
                        ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                        if (imageView3 != null) {
                            i = R.id.rl_title;
                            RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                            if (relativeLayout2 != null) {
                                i = R.id.tv_cancel;
                                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                                if (textView != null) {
                                    i = R.id.tv_language;
                                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                    if (textView2 != null) {
                                        i = R.id.tv_language_title;
                                        TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                        if (textView3 != null) {
                                            i = R.id.tv_sure;
                                            TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                            if (textView4 != null) {
                                                i = R.id.tv_title;
                                                TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                if (textView5 != null) {
                                                    return new cnh((ConstraintLayout) rootView, relativeLayout, editText, imageView, imageView2, imageView3, relativeLayout2, textView, textView2, textView3, textView4, textView5);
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
    public static cnh inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static cnh inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.voice_notes_start_dialog, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
