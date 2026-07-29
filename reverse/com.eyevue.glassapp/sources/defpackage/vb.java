package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.glassapp.R;
import com.watchfun.transphoto.widget.TouchImageView;

/* JADX INFO: loaded from: classes4.dex */
public final class vb implements qfh {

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
    public final TouchImageView Q;

    @kya
    public final ImageView X;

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
    public final View h1;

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

    private vb(@kya ConstraintLayout rootView, @kya ConstraintLayout clBottom, @kya ConstraintLayout clDown, @kya ConstraintLayout clHome, @kya ConstraintLayout clLine, @kya ConstraintLayout clUp, @kya FrameLayout frBack, @kya ImageView ivAlbum, @kya ImageView ivCancel, @kya ImageView ivConfirm, @kya ImageView ivDown, @kya ImageView ivExchange, @kya ImageView ivExchangeUp, @kya TouchImageView ivPhoto, @kya ImageView ivReset, @kya ImageView ivScanAnim, @kya ImageView ivTakePhoto, @kya ImageView ivUp, @kya View line, @kya View line2, @kya RecyclerView rvLanguage, @kya RecyclerView rvLeftLanguage, @kya TextView tvChooselang, @kya TextView tvFrom, @kya TextView tvTo) {
        this.a = rootView;
        this.b = clBottom;
        this.c = clDown;
        this.d = clHome;
        this.e = clLine;
        this.f = clUp;
        this.m = frBack;
        this.C = ivAlbum;
        this.F = ivCancel;
        this.H = ivConfirm;
        this.L = ivDown;
        this.M = ivExchange;
        this.N = ivExchangeUp;
        this.Q = ivPhoto;
        this.X = ivReset;
        this.Y = ivScanAnim;
        this.Z = ivTakePhoto;
        this.g1 = ivUp;
        this.h1 = line;
        this.i1 = line2;
        this.j1 = rvLanguage;
        this.k1 = rvLeftLanguage;
        this.l1 = tvChooselang;
        this.m1 = tvFrom;
        this.n1 = tvTo;
    }

    @kya
    public static vb bind(@kya View rootView) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        int i = R.id.cl_bottom;
        ConstraintLayout constraintLayout = (ConstraintLayout) sfh.findChildViewById(rootView, i);
        if (constraintLayout != null) {
            i = R.id.cl_down;
            ConstraintLayout constraintLayout2 = (ConstraintLayout) sfh.findChildViewById(rootView, i);
            if (constraintLayout2 != null) {
                ConstraintLayout constraintLayout3 = (ConstraintLayout) rootView;
                i = R.id.cl_line;
                ConstraintLayout constraintLayout4 = (ConstraintLayout) sfh.findChildViewById(rootView, i);
                if (constraintLayout4 != null) {
                    i = R.id.cl_up;
                    ConstraintLayout constraintLayout5 = (ConstraintLayout) sfh.findChildViewById(rootView, i);
                    if (constraintLayout5 != null) {
                        i = R.id.fr_back;
                        FrameLayout frameLayout = (FrameLayout) sfh.findChildViewById(rootView, i);
                        if (frameLayout != null) {
                            i = R.id.iv_album;
                            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                            if (imageView != null) {
                                i = R.id.iv_cancel;
                                ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                                if (imageView2 != null) {
                                    i = R.id.iv_confirm;
                                    ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                                    if (imageView3 != null) {
                                        i = R.id.iv_down;
                                        ImageView imageView4 = (ImageView) sfh.findChildViewById(rootView, i);
                                        if (imageView4 != null) {
                                            i = R.id.iv_exchange;
                                            ImageView imageView5 = (ImageView) sfh.findChildViewById(rootView, i);
                                            if (imageView5 != null) {
                                                i = R.id.iv_exchange_up;
                                                ImageView imageView6 = (ImageView) sfh.findChildViewById(rootView, i);
                                                if (imageView6 != null) {
                                                    i = R.id.iv_photo;
                                                    TouchImageView touchImageView = (TouchImageView) sfh.findChildViewById(rootView, i);
                                                    if (touchImageView != null) {
                                                        i = R.id.iv_reset;
                                                        ImageView imageView7 = (ImageView) sfh.findChildViewById(rootView, i);
                                                        if (imageView7 != null) {
                                                            i = R.id.iv_scan_anim;
                                                            ImageView imageView8 = (ImageView) sfh.findChildViewById(rootView, i);
                                                            if (imageView8 != null) {
                                                                i = R.id.iv_takePhoto;
                                                                ImageView imageView9 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                if (imageView9 != null) {
                                                                    i = R.id.iv_up;
                                                                    ImageView imageView10 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                    if (imageView10 != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.line))) != null && (viewFindChildViewById2 = sfh.findChildViewById(rootView, (i = R.id.line_2))) != null) {
                                                                        i = R.id.rv_language;
                                                                        RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
                                                                        if (recyclerView != null) {
                                                                            i = R.id.rv_left_language;
                                                                            RecyclerView recyclerView2 = (RecyclerView) sfh.findChildViewById(rootView, i);
                                                                            if (recyclerView2 != null) {
                                                                                i = R.id.tv_chooselang;
                                                                                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                                                                                if (textView != null) {
                                                                                    i = R.id.tv_from;
                                                                                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                    if (textView2 != null) {
                                                                                        i = R.id.tv_to;
                                                                                        TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                        if (textView3 != null) {
                                                                                            return new vb(constraintLayout3, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, constraintLayout5, frameLayout, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, touchImageView, imageView7, imageView8, imageView9, imageView10, viewFindChildViewById, viewFindChildViewById2, recyclerView, recyclerView2, textView, textView2, textView3);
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
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static vb inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static vb inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_photo_trans, parent, false);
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
