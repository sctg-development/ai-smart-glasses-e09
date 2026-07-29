package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class r34 implements qfh {

    @kya
    public final ImageView C;

    @kya
    public final ImageView F;

    @kya
    public final ImageView H;

    @kya
    public final LinearLayout L;

    @kya
    public final LinearLayout M;

    @kya
    public final LinearLayout N;

    @kya
    public final RelativeLayout Q;

    @kya
    public final CardView X;

    @kya
    public final RelativeLayout Y;

    @kya
    public final RecyclerView Z;

    @kya
    public final ConstraintLayout a;

    @kya
    public final TextView b;

    @kya
    public final ConstraintLayout c;

    @kya
    public final ConstraintLayout d;

    @kya
    public final ImageView e;

    @kya
    public final ImageView f;

    @kya
    public final TextView g1;

    @kya
    public final TextView h1;

    @kya
    public final TextView i1;

    @kya
    public final TextView j1;

    @kya
    public final TextView k1;

    @kya
    public final TextView l1;

    @kya
    public final ImageView m;

    @kya
    public final TextView m1;

    @kya
    public final TextView n1;

    @kya
    public final ImageView o1;

    @kya
    public final VideoView p1;

    @kya
    public final RelativeLayout q1;

    private r34(@kya ConstraintLayout rootView, @kya TextView btnNext, @kya ConstraintLayout clGuide, @kya ConstraintLayout clNoFind, @kya ImageView ivClose, @kya ImageView ivConnectAnim, @kya ImageView ivGuideImg, @kya ImageView ivIgnore, @kya ImageView ivNotfind, @kya ImageView ivSearchAnim, @kya LinearLayout llConnectSuccess, @kya LinearLayout llConnecting, @kya LinearLayout llSearch, @kya RelativeLayout rlConnectFail, @kya CardView rlGuideVideo, @kya RelativeLayout rlIgnore, @kya RecyclerView rvDeviceList, @kya TextView tvCancel, @kya TextView tvFailSolution, @kya TextView tvGuideDesc, @kya TextView tvIgnore, @kya TextView tvNoFind, @kya TextView tvRetry, @kya TextView tvTitle, @kya TextView tvTosetting, @kya ImageView videoStart, @kya VideoView videoView, @kya RelativeLayout videoViewLayout) {
        this.a = rootView;
        this.b = btnNext;
        this.c = clGuide;
        this.d = clNoFind;
        this.e = ivClose;
        this.f = ivConnectAnim;
        this.m = ivGuideImg;
        this.C = ivIgnore;
        this.F = ivNotfind;
        this.H = ivSearchAnim;
        this.L = llConnectSuccess;
        this.M = llConnecting;
        this.N = llSearch;
        this.Q = rlConnectFail;
        this.X = rlGuideVideo;
        this.Y = rlIgnore;
        this.Z = rvDeviceList;
        this.g1 = tvCancel;
        this.h1 = tvFailSolution;
        this.i1 = tvGuideDesc;
        this.j1 = tvIgnore;
        this.k1 = tvNoFind;
        this.l1 = tvRetry;
        this.m1 = tvTitle;
        this.n1 = tvTosetting;
        this.o1 = videoStart;
        this.p1 = videoView;
        this.q1 = videoViewLayout;
    }

    @kya
    public static r34 bind(@kya View rootView) {
        int i = R.id.btn_next;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.cl_guide;
            ConstraintLayout constraintLayout = (ConstraintLayout) sfh.findChildViewById(rootView, i);
            if (constraintLayout != null) {
                i = R.id.cl_no_find;
                ConstraintLayout constraintLayout2 = (ConstraintLayout) sfh.findChildViewById(rootView, i);
                if (constraintLayout2 != null) {
                    i = R.id.iv_close;
                    ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView != null) {
                        i = R.id.iv_connect_anim;
                        ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                        if (imageView2 != null) {
                            i = R.id.iv_guide_img;
                            ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                            if (imageView3 != null) {
                                i = R.id.iv_ignore;
                                ImageView imageView4 = (ImageView) sfh.findChildViewById(rootView, i);
                                if (imageView4 != null) {
                                    i = R.id.iv_notfind;
                                    ImageView imageView5 = (ImageView) sfh.findChildViewById(rootView, i);
                                    if (imageView5 != null) {
                                        i = R.id.iv_search_anim;
                                        ImageView imageView6 = (ImageView) sfh.findChildViewById(rootView, i);
                                        if (imageView6 != null) {
                                            i = R.id.ll_connect_success;
                                            LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                                            if (linearLayout != null) {
                                                i = R.id.ll_connecting;
                                                LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                if (linearLayout2 != null) {
                                                    i = R.id.ll_search;
                                                    LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                    if (linearLayout3 != null) {
                                                        i = R.id.rl_connect_fail;
                                                        RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                        if (relativeLayout != null) {
                                                            i = R.id.rl_guide_video;
                                                            CardView cardView = (CardView) sfh.findChildViewById(rootView, i);
                                                            if (cardView != null) {
                                                                i = R.id.rl_ignore;
                                                                RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                if (relativeLayout2 != null) {
                                                                    i = R.id.rv_device_list;
                                                                    RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
                                                                    if (recyclerView != null) {
                                                                        i = R.id.tv_cancel;
                                                                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                                                        if (textView2 != null) {
                                                                            i = R.id.tv_fail_solution;
                                                                            TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                                            if (textView3 != null) {
                                                                                i = R.id.tv_guide_desc;
                                                                                TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                if (textView4 != null) {
                                                                                    i = R.id.tv_ignore;
                                                                                    TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                    if (textView5 != null) {
                                                                                        i = R.id.tv_no_find;
                                                                                        TextView textView6 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                        if (textView6 != null) {
                                                                                            i = R.id.tv_retry;
                                                                                            TextView textView7 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                            if (textView7 != null) {
                                                                                                i = R.id.tv_title;
                                                                                                TextView textView8 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                if (textView8 != null) {
                                                                                                    i = R.id.tv_tosetting;
                                                                                                    TextView textView9 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                    if (textView9 != null) {
                                                                                                        i = R.id.video_start;
                                                                                                        ImageView imageView7 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                                        if (imageView7 != null) {
                                                                                                            i = R.id.video_view;
                                                                                                            VideoView videoView = (VideoView) sfh.findChildViewById(rootView, i);
                                                                                                            if (videoView != null) {
                                                                                                                i = R.id.video_view_layout;
                                                                                                                RelativeLayout relativeLayout3 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                                                                if (relativeLayout3 != null) {
                                                                                                                    return new r34((ConstraintLayout) rootView, textView, constraintLayout, constraintLayout2, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, linearLayout, linearLayout2, linearLayout3, relativeLayout, cardView, relativeLayout2, recyclerView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, imageView7, videoView, relativeLayout3);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static r34 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static r34 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.dialog_connect_guide, parent, false);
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
