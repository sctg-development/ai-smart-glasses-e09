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
import com.eyevue.common.widget.toolbar.ToolBar;
import com.eyevue.glassapp.R;
import org.videolan.libvlc.util.VLCVideoLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class ka implements qfh {

    @kya
    public final TextView C;

    @kya
    public final View F;

    @kya
    public final ConstraintLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final ImageView c;

    @kya
    public final CardView d;

    @kya
    public final RelativeLayout e;

    @kya
    public final VLCVideoLayout f;

    @kya
    public final ToolBar m;

    private ka(@kya ConstraintLayout rootView, @kya LinearLayout btnReconnect, @kya ImageView btnRotate, @kya CardView cardView, @kya RelativeLayout flVideo, @kya VLCVideoLayout playerView, @kya ToolBar toolbar, @kya TextView tvConnectTip, @kya View viewOverlay) {
        this.a = rootView;
        this.b = btnReconnect;
        this.c = btnRotate;
        this.d = cardView;
        this.e = flVideo;
        this.f = playerView;
        this.m = toolbar;
        this.C = tvConnectTip;
        this.F = viewOverlay;
    }

    @kya
    public static ka bind(@kya View rootView) {
        View viewFindChildViewById;
        int i = R.id.btn_reconnect;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.btn_rotate;
            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.card_view;
                CardView cardView = (CardView) sfh.findChildViewById(rootView, i);
                if (cardView != null) {
                    i = R.id.fl_video;
                    RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                    if (relativeLayout != null) {
                        i = R.id.player_view;
                        VLCVideoLayout vLCVideoLayout = (VLCVideoLayout) sfh.findChildViewById(rootView, i);
                        if (vLCVideoLayout != null) {
                            i = R.id.toolbar;
                            ToolBar toolBar = (ToolBar) sfh.findChildViewById(rootView, i);
                            if (toolBar != null) {
                                i = R.id.tv_connect_tip;
                                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                                if (textView != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.view_overlay))) != null) {
                                    return new ka((ConstraintLayout) rootView, linearLayout, imageView, cardView, relativeLayout, vLCVideoLayout, toolBar, textView, viewFindChildViewById);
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
    public static ka inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ka inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_live, parent, false);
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
