package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.d;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class wcf implements qfh {

    @kya
    public final View a;

    @kya
    public final ImageView b;

    @kya
    public final ImageView c;

    @kya
    public final TextView d;

    private wcf(@kya View rootView, @kya ImageView srlClassicsArrow, @kya ImageView srlClassicsProgress, @kya TextView srlClassicsTitle) {
        this.a = rootView;
        this.b = srlClassicsArrow;
        this.c = srlClassicsProgress;
        this.d = srlClassicsTitle;
    }

    @kya
    public static wcf bind(@kya View rootView) {
        int i = R.id.srl_classics_arrow;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.srl_classics_progress;
            ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.srl_classics_title;
                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                if (textView != null) {
                    return new wcf(rootView, imageView, imageView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static wcf inflate(@kya LayoutInflater inflater, @kya ViewGroup parent) {
        if (parent == null) {
            throw new NullPointerException(d.V1);
        }
        inflater.inflate(R.layout.srl_classics_footer, parent);
        return bind(parent);
    }

    @Override // defpackage.qfh
    @kya
    public View getRoot() {
        return this.a;
    }
}
