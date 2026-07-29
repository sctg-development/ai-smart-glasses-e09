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
import com.watchfun.callvideo.R;

/* JADX INFO: loaded from: classes5.dex */
public final class qd implements qfh {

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

    private qd(@kya ConstraintLayout constraintLayout, @kya TextView textView, @kya ImageView imageView, @kya ImageView imageView2, @kya ImageView imageView3, @kya TextView textView2, @kya Chronometer chronometer, @kya ConstraintLayout constraintLayout2, @kya FrameLayout frameLayout, @kya ImageView imageView4, @kya ImageView imageView5, @kya ImageView imageView6, @kya ImageView imageView7, @kya TextureView textureView, @kya RecyclerView recyclerView, @kya View view, @kya TextView textView3, @kya TextView textView4, @kya TextView textView5, @kya TextureView textureView2) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = imageView;
        this.d = imageView2;
        this.e = imageView3;
        this.f = textView2;
        this.m = chronometer;
        this.C = constraintLayout2;
        this.F = frameLayout;
        this.H = imageView4;
        this.L = imageView5;
        this.M = imageView6;
        this.N = imageView7;
        this.Q = textureView;
        this.X = recyclerView;
        this.Y = view;
        this.Z = textView3;
        this.g1 = textView4;
        this.h1 = textView5;
        this.i1 = textureView2;
    }

    @kya
    public static qd bind(@kya View view) {
        View viewFindViewById;
        int i = R.id.btn_from_trans;
        TextView textView = (TextView) view.findViewById(i);
        if (textView != null) {
            i = R.id.btn_hangup;
            ImageView imageView = (ImageView) view.findViewById(i);
            if (imageView != null) {
                i = R.id.btn_mic;
                ImageView imageView2 = (ImageView) view.findViewById(i);
                if (imageView2 != null) {
                    i = R.id.btn_sound;
                    ImageView imageView3 = (ImageView) view.findViewById(i);
                    if (imageView3 != null) {
                        i = R.id.btn_to_trans;
                        TextView textView2 = (TextView) view.findViewById(i);
                        if (textView2 != null) {
                            i = R.id.ch_time;
                            Chronometer chronometer = (Chronometer) view.findViewById(i);
                            if (chronometer != null) {
                                i = R.id.cl_top;
                                ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(i);
                                if (constraintLayout != null) {
                                    i = R.id.fl_camera_otherperview_tip;
                                    FrameLayout frameLayout = (FrameLayout) view.findViewById(i);
                                    if (frameLayout != null) {
                                        i = R.id.iv_back;
                                        ImageView imageView4 = (ImageView) view.findViewById(i);
                                        if (imageView4 != null) {
                                            i = R.id.iv_camera;
                                            ImageView imageView5 = (ImageView) view.findViewById(i);
                                            if (imageView5 != null) {
                                                i = R.id.iv_camera_perview;
                                                ImageView imageView6 = (ImageView) view.findViewById(i);
                                                if (imageView6 != null) {
                                                    i = R.id.iv_exchange;
                                                    ImageView imageView7 = (ImageView) view.findViewById(i);
                                                    if (imageView7 != null) {
                                                        i = R.id.other_previewView;
                                                        TextureView textureView = (TextureView) view.findViewById(i);
                                                        if (textureView != null) {
                                                            i = R.id.rv_messagelist;
                                                            RecyclerView recyclerView = (RecyclerView) view.findViewById(i);
                                                            if (recyclerView != null && (viewFindViewById = view.findViewById((i = R.id.touch_view))) != null) {
                                                                i = R.id.tv_camera_perview_tip;
                                                                TextView textView3 = (TextView) view.findViewById(i);
                                                                if (textView3 != null) {
                                                                    i = R.id.tv_tip_network;
                                                                    TextView textView4 = (TextView) view.findViewById(i);
                                                                    if (textView4 != null) {
                                                                        i = R.id.tv_waiting_tip;
                                                                        TextView textView5 = (TextView) view.findViewById(i);
                                                                        if (textView5 != null) {
                                                                            i = R.id.user_previewView;
                                                                            TextureView textureView2 = (TextureView) view.findViewById(i);
                                                                            if (textureView2 != null) {
                                                                                return new qd((ConstraintLayout) view, textView, imageView, imageView2, imageView3, textView2, chronometer, constraintLayout, frameLayout, imageView4, imageView5, imageView6, imageView7, textureView, recyclerView, viewFindViewById, textView3, textView4, textView5, textureView2);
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
    public static qd inflate(@kya LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @kya
    public static qd inflate(@kya LayoutInflater layoutInflater, @l1b ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(R.layout.activity_video_chat, viewGroup, false);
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
