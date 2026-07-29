package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class bd0 implements qfh {

    @kya
    public final LinearLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final ImageView c;

    @kya
    public final LinearLayout d;

    @kya
    public final TextView e;

    @kya
    public final TextView f;

    private bd0(@kya LinearLayout rootView, @kya LinearLayout imgRecoder, @kya ImageView ivVoice, @kya LinearLayout layoutTest, @kya TextView tvDialogTip, @kya TextView tvDialogTxt) {
        this.a = rootView;
        this.b = imgRecoder;
        this.c = ivVoice;
        this.d = layoutTest;
        this.e = tvDialogTip;
        this.f = tvDialogTxt;
    }

    @kya
    public static bd0 bind(@kya View rootView) {
        int i = R.id.img_recoder;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.iv_voice;
            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.layout_test;
                LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout2 != null) {
                    i = R.id.tv_dialog_tip;
                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.tv_dialog_txt;
                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            return new bd0((LinearLayout) rootView, linearLayout, imageView, linearLayout2, textView, textView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static bd0 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static bd0 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.audio_dialog, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public LinearLayout getRoot() {
        return this.a;
    }
}
