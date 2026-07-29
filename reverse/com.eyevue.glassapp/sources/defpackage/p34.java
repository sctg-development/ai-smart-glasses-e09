package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class p34 implements qfh {

    @kya
    public final FrameLayout a;

    @kya
    public final EditText b;

    @kya
    public final ImageView c;

    @kya
    public final TextView d;

    @kya
    public final TextView e;

    @kya
    public final TextView f;

    private p34(@kya FrameLayout rootView, @kya EditText edtTitle, @kya ImageView ivDelete, @kya TextView tvCancel, @kya TextView tvSure, @kya TextView tvTitleTip) {
        this.a = rootView;
        this.b = edtTitle;
        this.c = ivDelete;
        this.d = tvCancel;
        this.e = tvSure;
        this.f = tvTitleTip;
    }

    @kya
    public static p34 bind(@kya View rootView) {
        int i = R.id.edt_title;
        EditText editText = (EditText) sfh.findChildViewById(rootView, i);
        if (editText != null) {
            i = R.id.iv_delete;
            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.tv_cancel;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    i = R.id.tv_sure;
                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.tv_title_tip;
                        TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView3 != null) {
                            return new p34((FrameLayout) rootView, editText, imageView, textView, textView2, textView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static p34 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static p34 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_center_edit_record, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public FrameLayout getRoot() {
        return this.a;
    }
}
