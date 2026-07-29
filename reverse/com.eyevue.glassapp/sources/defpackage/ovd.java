package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.watchfun.aichat.R;

/* JADX INFO: loaded from: classes5.dex */
public final class ovd implements qfh {

    @kya
    public final ConstraintLayout a;

    @kya
    public final View b;

    @kya
    public final ImageView c;

    @kya
    public final LinearLayout d;

    @kya
    public final TextView e;

    private ovd(@kya ConstraintLayout constraintLayout, @kya View view, @kya ImageView imageView, @kya LinearLayout linearLayout, @kya TextView textView) {
        this.a = constraintLayout;
        this.b = view;
        this.c = imageView;
        this.d = linearLayout;
        this.e = textView;
    }

    @kya
    public static ovd bind(@kya View view) {
        int i = R.id.divider;
        View viewFindViewById = view.findViewById(i);
        if (viewFindViewById != null) {
            i = R.id.iv_ai_model_status;
            ImageView imageView = (ImageView) view.findViewById(i);
            if (imageView != null) {
                i = R.id.ll_ai_model;
                LinearLayout linearLayout = (LinearLayout) view.findViewById(i);
                if (linearLayout != null) {
                    i = R.id.tv_ai_model;
                    TextView textView = (TextView) view.findViewById(i);
                    if (textView != null) {
                        return new ovd((ConstraintLayout) view, viewFindViewById, imageView, linearLayout, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static ovd inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static ovd inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.rv_item_ai_model, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
