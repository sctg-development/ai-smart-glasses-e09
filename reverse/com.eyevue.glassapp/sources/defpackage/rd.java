package defpackage;

import android.view.LayoutInflater;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Chronometer;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class rd implements qfh {

    @kya
    public final ConstraintLayout C;

    @kya
    public final FrameLayout F;

    @kya
    public final ImageView H;

    @kya
    public final ImageView L;

    @kya
    public final ImageView M;

    @kya
    public final ImageView N;

    @kya
    public final TextureView Q;

    @kya
    public final RecyclerView X;

    @kya
    public final View Y;

    @kya
    public final TextView Z;

    @kya
    public final ConstraintLayout a;

    @kya
    public final TextView b;

    @kya
    public final ImageView c;

    @kya
    public final ImageView d;

    @kya
    public final ImageView e;

    @kya
    public final TextView f;

    @kya
    public final TextView g1;

    @kya
    public final TextView h1;

    @kya
    public final TextureView i1;

    @kya
    public final Chronometer m;

    private rd(@kya ConstraintLayout rootView, @kya TextView btnFromTrans, @kya ImageView btnHangup, @kya ImageView btnMic, @kya ImageView btnSound, @kya TextView btnToTrans, @kya Chronometer chTime, @kya ConstraintLayout clTop, @kya FrameLayout flCameraOtherperviewTip, @kya ImageView ivBack, @kya ImageView ivCamera, @kya ImageView ivCameraPerview, @kya ImageView ivExchange, @kya TextureView otherPreviewView, @kya RecyclerView rvMessagelist, @kya View touchView, @kya TextView tvCameraPerviewTip, @kya TextView tvTipNetwork, @kya TextView tvWaitingTip, @kya TextureView userPreviewView) {
        this.a = rootView;
        this.b = btnFromTrans;
        this.c = btnHangup;
        this.d = btnMic;
        this.e = btnSound;
        this.f = btnToTrans;
        this.m = chTime;
        this.C = clTop;
        this.F = flCameraOtherperviewTip;
        this.H = ivBack;
        this.L = ivCamera;
        this.M = ivCameraPerview;
        this.N = ivExchange;
        this.Q = otherPreviewView;
        this.X = rvMessagelist;
        this.Y = touchView;
        this.Z = tvCameraPerviewTip;
        this.g1 = tvTipNetwork;
        this.h1 = tvWaitingTip;
        this.i1 = userPreviewView;
    }

    @kya
    public static rd bind(@kya View rootView) {
        View viewFindChildViewById;
        int i = R.id.btn_from_trans;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.btn_hangup;
            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.btn_mic;
                ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView2 != null) {
                    i = R.id.btn_sound;
                    ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView3 != null) {
                        i = R.id.btn_to_trans;
                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                        if (textView2 != null) {
                            i = R.id.ch_time;
                            Chronometer chronometer = (Chronometer) sfh.findChildViewById(rootView, i);
                            if (chronometer != null) {
                                i = R.id.cl_top;
                                ConstraintLayout constraintLayout = (ConstraintLayout) sfh.findChildViewById(rootView, i);
                                if (constraintLayout != null) {
                                    i = R.id.fl_camera_otherperview_tip;
                                    FrameLayout frameLayout = (FrameLayout) sfh.findChildViewById(rootView, i);
                                    if (frameLayout != null) {
                                        i = R.id.iv_back;
                                        ImageView imageView4 = (ImageView) sfh.findChildViewById(rootView, i);
                                        if (imageView4 != null) {
                                            i = R.id.iv_camera;
                                            ImageView imageView5 = (ImageView) sfh.findChildViewById(rootView, i);
                                            if (imageView5 != null) {
                                                i = R.id.iv_camera_perview;
                                                ImageView imageView6 = (ImageView) sfh.findChildViewById(rootView, i);
                                                if (imageView6 != null) {
                                                    i = R.id.iv_exchange;
                                                    ImageView imageView7 = (ImageView) sfh.findChildViewById(rootView, i);
                                                    if (imageView7 != null) {
                                                        i = R.id.other_previewView;
                                                        TextureView textureView = (TextureView) sfh.findChildViewById(rootView, i);
                                                        if (textureView != null) {
                                                            i = R.id.rv_messagelist;
                                                            RecyclerView recyclerView = (RecyclerView) sfh.findChildViewById(rootView, i);
                                                            if (recyclerView != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.touch_view))) != null) {
                                                                i = R.id.tv_camera_perview_tip;
                                                                TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                                if (textView3 != null) {
                                                                    i = R.id.tv_tip_network;
                                                                    TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                                    if (textView4 != null) {
                                                                        i = R.id.tv_waiting_tip;
                                                                        TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                                        if (textView5 != null) {
                                                                            i = R.id.user_previewView;
                                                                            TextureView textureView2 = (TextureView) sfh.findChildViewById(rootView, i);
                                                                            if (textureView2 != null) {
                                                                                return new rd((ConstraintLayout) rootView, textView, imageView, imageView2, imageView3, textView2, chronometer, constraintLayout, frameLayout, imageView4, imageView5, imageView6, imageView7, textureView, recyclerView, viewFindChildViewById, textView3, textView4, textView5, textureView2);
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
    public static rd inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static rd inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_video_chat, parent, false);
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
