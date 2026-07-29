package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.eyevue.common.widget.CircleProgressView;
import com.eyevue.glassapp.R;
import com.eyevue.glassapp.view.photo.AdvancedPhotoView;

/* JADX INFO: loaded from: classes4.dex */
public final class oi6 implements qfh {

    @kya
    public final LinearLayout C;

    @kya
    public final LinearLayout F;

    @kya
    public final AdvancedPhotoView H;

    @kya
    public final CircleProgressView L;

    @kya
    public final TextView M;

    @kya
    public final ViewStub N;

    @kya
    public final ViewStub Q;

    @kya
    public final ConstraintLayout a;

    @kya
    public final LinearLayout b;

    @kya
    public final ImageView c;

    @kya
    public final LinearLayout d;

    @kya
    public final FrameLayout e;

    @kya
    public final ImageView f;

    @kya
    public final ImageView m;

    private oi6(@kya ConstraintLayout rootView, @kya LinearLayout btnImgDelete, @kya ImageView btnImgDownload, @kya LinearLayout btnImgEdit, @kya FrameLayout flThumbnail, @kya ImageView ivBack, @kya ImageView ivThumbnailBg, @kya LinearLayout llImageControl, @kya LinearLayout llTop, @kya AdvancedPhotoView photoView, @kya CircleProgressView progress, @kya TextView tvImageTitle, @kya ViewStub vsOperation, @kya ViewStub vsPhoto) {
        this.a = rootView;
        this.b = btnImgDelete;
        this.c = btnImgDownload;
        this.d = btnImgEdit;
        this.e = flThumbnail;
        this.f = ivBack;
        this.m = ivThumbnailBg;
        this.C = llImageControl;
        this.F = llTop;
        this.H = photoView;
        this.L = progress;
        this.M = tvImageTitle;
        this.N = vsOperation;
        this.Q = vsPhoto;
    }

    @kya
    public static oi6 bind(@kya View rootView) {
        int i = R.id.btn_img_delete;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.btn_img_download;
            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
            if (imageView != null) {
                i = R.id.btn_img_edit;
                LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout2 != null) {
                    i = R.id.fl_thumbnail;
                    FrameLayout frameLayout = (FrameLayout) sfh.findChildViewById(rootView, i);
                    if (frameLayout != null) {
                        i = R.id.iv_back;
                        ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                        if (imageView2 != null) {
                            i = R.id.iv_thumbnail_bg;
                            ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                            if (imageView3 != null) {
                                i = R.id.ll_image_control;
                                LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                if (linearLayout3 != null) {
                                    i = R.id.ll_top;
                                    LinearLayout linearLayout4 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                    if (linearLayout4 != null) {
                                        i = R.id.photo_view;
                                        AdvancedPhotoView advancedPhotoView = (AdvancedPhotoView) sfh.findChildViewById(rootView, i);
                                        if (advancedPhotoView != null) {
                                            i = R.id.progress;
                                            CircleProgressView circleProgressView = (CircleProgressView) sfh.findChildViewById(rootView, i);
                                            if (circleProgressView != null) {
                                                i = R.id.tv_image_title;
                                                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                                                if (textView != null) {
                                                    i = R.id.vs_operation;
                                                    ViewStub viewStub = (ViewStub) sfh.findChildViewById(rootView, i);
                                                    if (viewStub != null) {
                                                        i = R.id.vs_photo;
                                                        ViewStub viewStub2 = (ViewStub) sfh.findChildViewById(rootView, i);
                                                        if (viewStub2 != null) {
                                                            return new oi6((ConstraintLayout) rootView, linearLayout, imageView, linearLayout2, frameLayout, imageView2, imageView3, linearLayout3, linearLayout4, advancedPhotoView, circleProgressView, textView, viewStub, viewStub2);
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
    public static oi6 inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static oi6 inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.fragment_image, parent, false);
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
