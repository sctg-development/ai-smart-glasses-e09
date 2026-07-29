package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class mi6 implements qfh {

    @kya
    public final CardView C;

    @kya
    public final ImageView F;

    @kya
    public final ImageView H;

    @kya
    public final LinearLayout L;

    @kya
    public final LinearLayout M;

    @kya
    public final RelativeLayout N;

    @kya
    public final RecyclerView Q;

    @kya
    public final RelativeLayout X;

    @kya
    public final RelativeLayout Y;

    @kya
    public final TextView Z;

    @kya
    public final ConstraintLayout a;

    @kya
    public final ImageView b;

    @kya
    public final ImageView c;

    @kya
    public final ImageView d;

    @kya
    public final TextView e;

    @kya
    public final RelativeLayout f;

    @kya
    public final TextView g1;

    @kya
    public final TextView h1;

    @kya
    public final TextView i1;

    @kya
    public final TextView j1;

    @kya
    public final View m;

    private mi6(@kya ConstraintLayout rootView, @kya ImageView btnAiPermission, @kya ImageView btnDuplex, @kya ImageView btnEdit, @kya TextView btnFromTrans, @kya RelativeLayout btnStart, @kya View btnTestPcm, @kya CardView cardStart, @kya ImageView imgArrow, @kya ImageView ivTouchImg, @kya LinearLayout llAiModel, @kya LinearLayout llEmpty, @kya RelativeLayout rlBottom, @kya RecyclerView rlList, @kya RelativeLayout rlTitle, @kya RelativeLayout title, @kya TextView tvAiModel, @kya TextView tvAiTip, @kya TextView tvEmpty, @kya TextView tvStart, @kya TextView tvTitle) {
        this.a = rootView;
        this.b = btnAiPermission;
        this.c = btnDuplex;
        this.d = btnEdit;
        this.e = btnFromTrans;
        this.f = btnStart;
        this.m = btnTestPcm;
        this.C = cardStart;
        this.F = imgArrow;
        this.H = ivTouchImg;
        this.L = llAiModel;
        this.M = llEmpty;
        this.N = rlBottom;
        this.Q = rlList;
        this.X = rlTitle;
        this.Y = title;
        this.Z = tvAiModel;
        this.g1 = tvAiTip;
        this.h1 = tvEmpty;
        this.i1 = tvStart;
        this.j1 = tvTitle;
    }

    @kya
    public static mi6 bind(@kya View rootView) {
        View viewFindChildViewById;
        int i = R.id.btn_ai_permission;
        ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
        if (imageView != null) {
            i = R.id.btn_duplex;
            ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView2 != null) {
                i = R.id.btn_edit;
                ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView3 != null) {
                    i = R.id.btn_from_trans;
                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                    if (textView != null) {
                        i = R.id.btn_start;
                        RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                        if (relativeLayout != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.btn_test_pcm))) != null) {
                            i = R.id.card_start;
                            CardView cardView = (CardView) sfh.findChildViewById(rootView, i);
                            if (cardView != null) {
                                i = R.id.img_arrow;
                                ImageView imageView4 = (ImageView) sfh.findChildViewById(rootView, i);
                                if (imageView4 != null) {
                                    i = R.id.iv_touch_img;
                                    ImageView imageView5 = (ImageView) sfh.findChildViewById(rootView, i);
                                    if (imageView5 != null) {
                                        i = R.id.ll_ai_model;
                                        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                                        if (linearLayout != null) {
                                            i = R.id.ll_empty;
                                            LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                            if (linearLayout2 != null) {
                                                i = R.id.rl_bottom;
                                                RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                if (relativeLayout2 != null) {
                                                    i = R.id.rl_list;
                                                    RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
                                                    if (recyclerView != null) {
                                                        i = R.id.rl_title;
                                                        RelativeLayout relativeLayout3 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                        if (relativeLayout3 != null) {
                                                            i = R.id.title;
                                                            RelativeLayout relativeLayout4 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                            if (relativeLayout4 != null) {
                                                                i = R.id.tv_ai_model;
                                                                TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                                                if (textView2 != null) {
                                                                    i = R.id.tv_ai_tip;
                                                                    TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                                    if (textView3 != null) {
                                                                        i = R.id.tv_empty;
                                                                        TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                                        if (textView4 != null) {
                                                                            i = R.id.tv_start;
                                                                            TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                                            if (textView5 != null) {
                                                                                i = R.id.tv_title;
                                                                                TextView textView6 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                if (textView6 != null) {
                                                                                    return new mi6((ConstraintLayout) rootView, imageView, imageView2, imageView3, textView, relativeLayout, viewFindChildViewById, cardView, imageView4, imageView5, linearLayout, linearLayout2, relativeLayout2, recyclerView, relativeLayout3, relativeLayout4, textView2, textView3, textView4, textView5, textView6);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static mi6 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static mi6 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_eyevue_ai, parent, false);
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
