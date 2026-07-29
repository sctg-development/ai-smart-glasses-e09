package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.watchfun.callvideo.R;

/* JADX INFO: loaded from: classes5.dex */
public final class hb implements qfh {

    @kya
    public final ImageView C;

    @kya
    public final ImageView F;

    @kya
    public final TextView H;

    @kya
    public final ConstraintLayout a;

    @kya
    public final ImageView b;

    @kya
    public final TextView c;

    @kya
    public final ImageView d;

    @kya
    public final TextView e;

    @kya
    public final ConstraintLayout f;

    @kya
    public final ImageView m;

    private hb(@kya ConstraintLayout constraintLayout, @kya ImageView imageView, @kya TextView textView, @kya ImageView imageView2, @kya TextView textView2, @kya ConstraintLayout constraintLayout2, @kya ImageView imageView3, @kya ImageView imageView4, @kya ImageView imageView5, @kya TextView textView3) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = textView;
        this.d = imageView2;
        this.e = textView2;
        this.f = constraintLayout2;
        this.m = imageView3;
        this.C = imageView4;
        this.F = imageView5;
        this.H = textView3;
    }

    @kya
    public static hb bind(@kya View view) {
        int i = R.id.btn_answer;
        ImageView imageView = (ImageView) view.findViewById(i);
        if (imageView != null) {
            i = R.id.btn_from_trans;
            TextView textView = (TextView) view.findViewById(i);
            if (textView != null) {
                i = R.id.btn_hangup;
                ImageView imageView2 = (ImageView) view.findViewById(i);
                if (imageView2 != null) {
                    i = R.id.btn_to_trans;
                    TextView textView2 = (TextView) view.findViewById(i);
                    if (textView2 != null) {
                        i = R.id.cl_top;
                        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                        if (constraintLayout != null) {
                            i = R.id.iv_back;
                            ImageView imageView3 = (ImageView) view.findViewById(i);
                            if (imageView3 != null) {
                                i = R.id.iv_camera;
                                ImageView imageView4 = (ImageView) view.findViewById(i);
                                if (imageView4 != null) {
                                    i = R.id.iv_exchange;
                                    ImageView imageView5 = (ImageView) view.findViewById(i);
                                    if (imageView5 != null) {
                                        i = R.id.tv_waiting_tip;
                                        TextView textView3 = (TextView) view.findViewById(i);
                                        if (textView3 != null) {
                                            return new hb((ConstraintLayout) view, imageView, textView, imageView2, textView2, constraintLayout, imageView3, imageView4, imageView5, textView3);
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
    public static hb inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static hb inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_invite_chat, viewGroup, false);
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
