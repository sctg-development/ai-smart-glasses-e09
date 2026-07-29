package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.watchfun.trans.R;

/* JADX INFO: loaded from: classes6.dex */
public final class y44 implements qfh {

    @kya
    public final TextView C;

    @kya
    public final ConstraintLayout a;

    @kya
    public final EditText b;

    @kya
    public final ImageView c;

    @kya
    public final ImageView d;

    @kya
    public final RelativeLayout e;

    @kya
    public final TextView f;

    @kya
    public final TextView m;

    private y44(@kya ConstraintLayout rootView, @kya EditText etTitle, @kya ImageView ivBar, @kya ImageView ivDelete, @kya RelativeLayout rlTitle, @kya TextView tvCancel, @kya TextView tvLanguageTitle, @kya TextView tvSure) {
        this.a = rootView;
        this.b = etTitle;
        this.c = ivBar;
        this.d = ivDelete;
        this.e = rlTitle;
        this.f = tvCancel;
        this.m = tvLanguageTitle;
        this.C = tvSure;
    }

    @kya
    public static y44 bind(@kya View rootView) {
        int i = R.id.et_title;
        EditText editText = (EditText) sfh.findChildViewById(rootView, i);
        if (editText != null) {
            i = R.id.iv_bar;
            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.iv_delete;
                ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView2 != null) {
                    i = R.id.rl_title;
                    RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                    if (relativeLayout != null) {
                        i = R.id.tv_cancel;
                        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView != null) {
                            i = R.id.tv_language_title;
                            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.tv_sure;
                                TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                if (textView3 != null) {
                                    return new y44((ConstraintLayout) rootView, editText, imageView, imageView2, relativeLayout, textView, textView2, textView3);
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
    public static y44 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static y44 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_record_rename, parent, false);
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
