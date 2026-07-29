package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.eyevue.common.widget.CircleProgressView;
import com.eyevue.common.widget.SimplePercentageView;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class s38 implements qfh {

    @kya
    public final ImageView C;

    @kya
    public final TextView F;

    @kya
    public final TextView H;

    @kya
    public final SimplePercentageView L;

    @kya
    public final ImageView M;

    @kya
    public final RelativeLayout N;

    @kya
    public final ConstraintLayout a;

    @kya
    public final CardView b;

    @kya
    public final ConstraintLayout c;

    @kya
    public final ImageView d;

    @kya
    public final ImageView e;

    @kya
    public final ImageView f;

    @kya
    public final CircleProgressView m;

    private s38(@kya ConstraintLayout rootView, @kya CardView cardView, @kya ConstraintLayout clFilter, @kya ImageView imageView, @kya ImageView ivThumbnailBg, @kya ImageView ivThumbnailState, @kya CircleProgressView progress, @kya ImageView selectionIndicator, @kya TextView tvPercent, @kya TextView tvVideoDuration, @kya SimplePercentageView vPercent, @kya ImageView videoIndicator, @kya RelativeLayout videoLayout) {
        this.a = rootView;
        this.b = cardView;
        this.c = clFilter;
        this.d = imageView;
        this.e = ivThumbnailBg;
        this.f = ivThumbnailState;
        this.m = progress;
        this.C = selectionIndicator;
        this.F = tvPercent;
        this.H = tvVideoDuration;
        this.L = vPercent;
        this.M = videoIndicator;
        this.N = videoLayout;
    }

    @kya
    public static s38 bind(@kya View rootView) {
        int i = R.id.cardView;
        CardView cardView = (CardView) sfh.findChildViewById(rootView, i);
        if (cardView != null) {
            i = R.id.cl_filter;
            ConstraintLayout constraintLayout = (ConstraintLayout) sfh.findChildViewById(rootView, i);
            if (constraintLayout != null) {
                i = R.id.imageView;
                ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.iv_thumbnail_bg;
                    ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.iv_thumbnail_state;
                        ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                        if (imageView3 != null) {
                            i = R.id.progress;
                            CircleProgressView circleProgressView = (CircleProgressView) sfh.findChildViewById(rootView, i);
                            if (circleProgressView != null) {
                                i = R.id.selectionIndicator;
                                ImageView imageView4 = (ImageView) sfh.findChildViewById(rootView, i);
                                if (imageView4 != null) {
                                    i = R.id.tv_percent;
                                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                                    if (textView != null) {
                                        i = R.id.tv_video_duration;
                                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                        if (textView2 != null) {
                                            i = R.id.v_percent;
                                            SimplePercentageView simplePercentageView = (SimplePercentageView) sfh.findChildViewById(rootView, i);
                                            if (simplePercentageView != null) {
                                                i = R.id.videoIndicator;
                                                ImageView imageView5 = (ImageView) sfh.findChildViewById(rootView, i);
                                                if (imageView5 != null) {
                                                    i = R.id.videoLayout;
                                                    RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                    if (relativeLayout != null) {
                                                        return new s38((ConstraintLayout) rootView, cardView, constraintLayout, imageView, imageView2, imageView3, circleProgressView, imageView4, textView, textView2, simplePercentageView, imageView5, relativeLayout);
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
    public static s38 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static s38 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.item_photo, parent, false);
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
