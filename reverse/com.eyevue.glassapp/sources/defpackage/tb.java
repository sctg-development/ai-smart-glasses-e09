package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.watchfun.transphoto.R;
import com.watchfun.transphoto.widget.TouchImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class tb implements qfh {

    @kya
    public final ImageView C;

    @kya
    public final ImageView F;

    @kya
    public final ImageView H;

    @kya
    public final ImageView L;

    @kya
    public final ImageView M;

    @kya
    public final ImageView N;

    @kya
    public final ImageView Q;

    @kya
    public final TouchImageView X;

    @kya
    public final ImageView Y;

    @kya
    public final ImageView Z;

    @kya
    public final ConstraintLayout a;

    @kya
    public final ConstraintLayout b;

    @kya
    public final ConstraintLayout c;

    @kya
    public final ConstraintLayout d;

    @kya
    public final ConstraintLayout e;

    @kya
    public final ConstraintLayout f;

    @kya
    public final ImageView g1;

    @kya
    public final ImageView h1;

    @kya
    public final View i1;

    @kya
    public final RecyclerView j1;

    @kya
    public final RecyclerView k1;

    @kya
    public final TextView l1;

    @kya
    public final FrameLayout m;

    @kya
    public final TextView m1;

    @kya
    public final TextView n1;

    private tb(@kya ConstraintLayout constraintLayout, @kya ConstraintLayout constraintLayout2, @kya ConstraintLayout constraintLayout3, @kya ConstraintLayout constraintLayout4, @kya ConstraintLayout constraintLayout5, @kya ConstraintLayout constraintLayout6, @kya FrameLayout frameLayout, @kya ImageView imageView, @kya ImageView imageView2, @kya ImageView imageView3, @kya ImageView imageView4, @kya ImageView imageView5, @kya ImageView imageView6, @kya ImageView imageView7, @kya TouchImageView touchImageView, @kya ImageView imageView8, @kya ImageView imageView9, @kya ImageView imageView10, @kya ImageView imageView11, @kya View view, @kya RecyclerView recyclerView, @kya RecyclerView recyclerView2, @kya TextView textView, @kya TextView textView2, @kya TextView textView3) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = constraintLayout3;
        this.d = constraintLayout4;
        this.e = constraintLayout5;
        this.f = constraintLayout6;
        this.m = frameLayout;
        this.C = imageView;
        this.F = imageView2;
        this.H = imageView3;
        this.L = imageView4;
        this.M = imageView5;
        this.N = imageView6;
        this.Q = imageView7;
        this.X = touchImageView;
        this.Y = imageView8;
        this.Z = imageView9;
        this.g1 = imageView10;
        this.h1 = imageView11;
        this.i1 = view;
        this.j1 = recyclerView;
        this.k1 = recyclerView2;
        this.l1 = textView;
        this.m1 = textView2;
        this.n1 = textView3;
    }

    @kya
    public static tb bind(@kya View view) {
        View viewFindChildViewById;
        int i = R.id.cl_bottom;
        ConstraintLayout constraintLayout = (ConstraintLayout) sfh.findChildViewById(view, i);
        if (constraintLayout != null) {
            i = R.id.cl_down;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) sfh.findChildViewById(view, i);
            if (constraintLayout2 != null) {
                ConstraintLayout constraintLayout3 = (ConstraintLayout) view;
                i = R.id.cl_line;
                ConstraintLayout constraintLayout4 = (ConstraintLayout) sfh.findChildViewById(view, i);
                if (constraintLayout4 != null) {
                    i = R.id.cl_up;
                    ConstraintLayout constraintLayout5 = (ConstraintLayout) sfh.findChildViewById(view, i);
                    if (constraintLayout5 != null) {
                        i = R.id.fr_back;
                        FrameLayout frameLayout = (FrameLayout) sfh.findChildViewById(view, i);
                        if (frameLayout != null) {
                            i = R.id.iv_album;
                            ImageView imageView = (ImageView) sfh.findChildViewById(view, i);
                            if (imageView != null) {
                                i = R.id.iv_bilingual_trans;
                                ImageView imageView2 = (ImageView) sfh.findChildViewById(view, i);
                                if (imageView2 != null) {
                                    i = R.id.iv_cancel;
                                    ImageView imageView3 = (ImageView) sfh.findChildViewById(view, i);
                                    if (imageView3 != null) {
                                        i = R.id.iv_confirm;
                                        ImageView imageView4 = (ImageView) sfh.findChildViewById(view, i);
                                        if (imageView4 != null) {
                                            i = R.id.iv_down;
                                            ImageView imageView5 = (ImageView) sfh.findChildViewById(view, i);
                                            if (imageView5 != null) {
                                                i = R.id.iv_exchange;
                                                ImageView imageView6 = (ImageView) sfh.findChildViewById(view, i);
                                                if (imageView6 != null) {
                                                    i = R.id.iv_exchange_up;
                                                    ImageView imageView7 = (ImageView) sfh.findChildViewById(view, i);
                                                    if (imageView7 != null) {
                                                        i = R.id.iv_photo;
                                                        TouchImageView touchImageView = (TouchImageView) sfh.findChildViewById(view, i);
                                                        if (touchImageView != null) {
                                                            i = R.id.iv_reset;
                                                            ImageView imageView8 = (ImageView) sfh.findChildViewById(view, i);
                                                            if (imageView8 != null) {
                                                                i = R.id.iv_scan_anim;
                                                                ImageView imageView9 = (ImageView) sfh.findChildViewById(view, i);
                                                                if (imageView9 != null) {
                                                                    i = R.id.iv_takePhoto;
                                                                    ImageView imageView10 = (ImageView) sfh.findChildViewById(view, i);
                                                                    if (imageView10 != null) {
                                                                        i = R.id.iv_up;
                                                                        ImageView imageView11 = (ImageView) sfh.findChildViewById(view, i);
                                                                        if (imageView11 != null && (viewFindChildViewById = sfh.findChildViewById(view, (i = R.id.line))) != null) {
                                                                            i = R.id.rv_language;
                                                                            RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(view, i);
                                                                            if (recyclerView != null) {
                                                                                i = R.id.rv_left_language;
                                                                                RecyclerView recyclerView2 = (RecyclerView) sfh.findChildViewById(view, i);
                                                                                if (recyclerView2 != null) {
                                                                                    i = R.id.tv_chooselang;
                                                                                    TextView textView = (TextView) sfh.findChildViewById(view, i);
                                                                                    if (textView != null) {
                                                                                        i = R.id.tv_from;
                                                                                        TextView textView2 = (TextView) sfh.findChildViewById(view, i);
                                                                                        if (textView2 != null) {
                                                                                            i = R.id.tv_to;
                                                                                            TextView textView3 = (TextView) sfh.findChildViewById(view, i);
                                                                                            if (textView3 != null) {
                                                                                                return new tb(constraintLayout3, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, constraintLayout5, frameLayout, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, touchImageView, imageView8, imageView9, imageView10, imageView11, viewFindChildViewById, recyclerView, recyclerView2, textView, textView2, textView3);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    @kya
    public static tb inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static tb inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_photo_bilingual_trans, viewGroup, false);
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
