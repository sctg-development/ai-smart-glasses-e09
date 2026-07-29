package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.media3.ui.PlayerView;
import com.eyevue.glassapp.R;
import com.github.chrisbanes.photoview.PhotoView;

/* JADX INFO: loaded from: classes4.dex */
public final class ri6 implements qfh {

    @kya
    public final ConstraintLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final LinearLayout c;

    @kya
    public final LinearLayout d;

    @kya
    public final PhotoView e;

    @kya
    public final PlayerView f;

    private ri6(@kya ConstraintLayout rootView, @kya LinearLayout btnImgDelete, @kya LinearLayout btnImgDownload, @kya LinearLayout llImageControl, @kya PhotoView photoView, @kya PlayerView playerView) {
        this.a = rootView;
        this.b = btnImgDelete;
        this.c = btnImgDownload;
        this.d = llImageControl;
        this.e = photoView;
        this.f = playerView;
    }

    @kya
    public static ri6 bind(@kya View rootView) {
        int i = R.id.btn_img_delete;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.btn_img_download;
            LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
            if (linearLayout2 != null) {
                i = R.id.ll_image_control;
                LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout3 != null) {
                    i = R.id.photo_view;
                    PhotoView photoView = (PhotoView) sfh.findChildViewById(rootView, i);
                    if (photoView != null) {
                        i = R.id.player_view;
                        PlayerView playerView = (PlayerView) sfh.findChildViewById(rootView, i);
                        if (playerView != null) {
                            return new ri6((ConstraintLayout) rootView, linearLayout, linearLayout2, linearLayout3, photoView, playerView);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }

    @kya
    public static ri6 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ri6 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_preview, parent, false);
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
