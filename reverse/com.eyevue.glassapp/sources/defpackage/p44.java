package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class p44 implements qfh {

    @kya
    public final ConstraintLayout a;

    @kya
    public final ImageView b;

    @kya
    public final ImageView c;

    @kya
    public final TextView d;

    private p44(@kya ConstraintLayout rootView, @kya ImageView imgCancle, @kya ImageView imgPromotion, @kya TextView textExit) {
        this.a = rootView;
        this.b = imgCancle;
        this.c = imgPromotion;
        this.d = textExit;
    }

    @kya
    public static p44 bind(@kya View rootView) {
        int i = R.id.img_cancle;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.img_promotion;
            ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.text_exit;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    return new p44((ConstraintLayout) rootView, imageView, imageView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static p44 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static p44 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_promotion, parent, false);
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
