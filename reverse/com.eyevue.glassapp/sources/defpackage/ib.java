package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ib implements qfh {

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

    private ib(@kya ConstraintLayout rootView, @kya ImageView btnAnswer, @kya TextView btnFromTrans, @kya ImageView btnHangup, @kya TextView btnToTrans, @kya ConstraintLayout clTop, @kya ImageView ivBack, @kya ImageView ivCamera, @kya ImageView ivExchange, @kya TextView tvWaitingTip) {
        this.a = rootView;
        this.b = btnAnswer;
        this.c = btnFromTrans;
        this.d = btnHangup;
        this.e = btnToTrans;
        this.f = clTop;
        this.m = ivBack;
        this.C = ivCamera;
        this.F = ivExchange;
        this.H = tvWaitingTip;
    }

    @kya
    public static ib bind(@kya View rootView) {
        int i = R.id.btn_answer;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.btn_from_trans;
            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
            if (textView != null) {
                i = R.id.btn_hangup;
                ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView2 != null) {
                    i = R.id.btn_to_trans;
                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView2 != null) {
                        i = R.id.cl_top;
                        ConstraintLayout constraintLayout = (ConstraintLayout) sfh.findChildViewById(rootView, i);
                        if (constraintLayout != null) {
                            i = R.id.iv_back;
                            ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                            if (imageView3 != null) {
                                i = R.id.iv_camera;
                                ImageView imageView4 = (ImageView) sfh.findChildViewById(rootView, i);
                                if (imageView4 != null) {
                                    i = R.id.iv_exchange;
                                    ImageView imageView5 = (ImageView) sfh.findChildViewById(rootView, i);
                                    if (imageView5 != null) {
                                        i = R.id.tv_waiting_tip;
                                        TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                        if (textView3 != null) {
                                            return new ib((ConstraintLayout) rootView, imageView, textView, imageView2, textView2, constraintLayout, imageView3, imageView4, imageView5, textView3);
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
    public static ib inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ib inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_invite_chat, parent, false);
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
