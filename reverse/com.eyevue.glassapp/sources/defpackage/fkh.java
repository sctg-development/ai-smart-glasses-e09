package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.eyevue.glassapp.R;
import com.eyevue.glassapp.view.photo.RulerView;

/* JADX INFO: loaded from: classes4.dex */
public final class fkh implements qfh {

    @kya
    public final ImageView A1;

    @kya
    public final LinearLayout B1;

    @kya
    public final ConstraintLayout C;

    @kya
    public final LinearLayout C1;

    @kya
    public final LinearLayout D1;

    @kya
    public final LinearLayout E1;

    @kya
    public final ConstraintLayout F;

    @kya
    public final LinearLayout F1;

    @kya
    public final LinearLayout G1;

    @kya
    public final ConstraintLayout H;

    @kya
    public final LinearLayout H1;

    @kya
    public final LinearLayout I1;

    @kya
    public final LinearLayout J1;

    @kya
    public final LinearLayout K1;

    @kya
    public final ConstraintLayout L;

    @kya
    public final LinearLayout L1;

    @kya
    public final CardView M;

    @kya
    public final LinearLayout M1;

    @kya
    public final CardView N;

    @kya
    public final LinearLayout N1;

    @kya
    public final LinearLayout O1;

    @kya
    public final LinearLayout P1;

    @kya
    public final CardView Q;

    @kya
    public final RelativeLayout Q1;

    @kya
    public final RulerView R1;

    @kya
    public final TextView S1;

    @kya
    public final TextView T1;

    @kya
    public final TextView U1;

    @kya
    public final TextView V1;

    @kya
    public final TextView W1;

    @kya
    public final HorizontalScrollView X;

    @kya
    public final TextView X1;

    @kya
    public final HorizontalScrollView Y;

    @kya
    public final TextView Y1;

    @kya
    public final ImageView Z;

    @kya
    public final TextView Z1;

    @kya
    public final ConstraintLayout a;

    @kya
    public final TextView a2;

    @kya
    public final LinearLayout b;

    @kya
    public final TextView b2;

    @kya
    public final LinearLayout c;

    @kya
    public final TextView c2;

    @kya
    public final LinearLayout d;

    @kya
    public final TextView d2;

    @kya
    public final ConstraintLayout e;

    @kya
    public final TextView e2;

    @kya
    public final ConstraintLayout f;

    @kya
    public final TextView f2;

    @kya
    public final ImageView g1;

    @kya
    public final TextView g2;

    @kya
    public final ImageView h1;

    @kya
    public final TextView h2;

    @kya
    public final ImageView i1;

    @kya
    public final TextView i2;

    @kya
    public final ImageView j1;

    @kya
    public final TextView j2;

    @kya
    public final ImageView k1;

    @kya
    public final TextView k2;

    @kya
    public final ImageView l1;

    @kya
    public final View l2;

    @kya
    public final ConstraintLayout m;

    @kya
    public final ImageView m1;

    @kya
    public final View m2;

    @kya
    public final ImageView n1;

    @kya
    public final View n2;

    @kya
    public final ImageView o1;

    @kya
    public final View o2;

    @kya
    public final ImageView p1;

    @kya
    public final View p2;

    @kya
    public final ImageView q1;

    @kya
    public final View q2;

    @kya
    public final ImageView r1;

    @kya
    public final ImageView s1;

    @kya
    public final ImageView t1;

    @kya
    public final ImageView u1;

    @kya
    public final ImageView v1;

    @kya
    public final ImageView w1;

    @kya
    public final ImageView x1;

    @kya
    public final ImageView y1;

    @kya
    public final ImageView z1;

    private fkh(@kya ConstraintLayout rootView, @kya LinearLayout btnImgAdjust, @kya LinearLayout btnImgFilter, @kya LinearLayout btnImgTailor, @kya ConstraintLayout clBottomOpera, @kya ConstraintLayout clImageAdjust, @kya ConstraintLayout clImageAdjustBottomOpera, @kya ConstraintLayout clImageCrop, @kya ConstraintLayout clImageFilter, @kya ConstraintLayout clImageFilterBottomOpera, @kya ConstraintLayout clTopOpera, @kya CardView cvRecover, @kya CardView cvSave, @kya CardView cvScaleDetail, @kya HorizontalScrollView hsvFilter, @kya HorizontalScrollView hsvRatio, @kya ImageView ivAdjustAuto, @kya ImageView ivAdjustBrightness, @kya ImageView ivAdjustContrast, @kya ImageView ivAdjustExposure, @kya ImageView ivAdjustSaturation, @kya ImageView ivAdjustSharpness, @kya ImageView ivBack, @kya ImageView ivImageAdjustCancel, @kya ImageView ivImageAdjustComparison, @kya ImageView ivImageAdjustSubmit, @kya ImageView ivImageCropCancel, @kya ImageView ivImageCropComparison, @kya ImageView ivImageCropSubmit, @kya ImageView ivImageFilterCancel, @kya ImageView ivImageFilterComparison, @kya ImageView ivImageFilterSubmit, @kya ImageView ivMirrorCheck, @kya ImageView ivRatioCheck, @kya ImageView ivRetry, @kya ImageView ivRotateCheck, @kya ImageView ivScaleLandscape, @kya ImageView ivScaleVertical, @kya LinearLayout llAdjustAuto, @kya LinearLayout llAdjustBrightness, @kya LinearLayout llAdjustContrast, @kya LinearLayout llAdjustExposure, @kya LinearLayout llAdjustSaturation, @kya LinearLayout llAdjustSharpness, @kya LinearLayout llFun1, @kya LinearLayout llFun3, @kya LinearLayout llFunStylefilter, @kya LinearLayout llImageCropBottomOpera, @kya LinearLayout llImageEdit, @kya LinearLayout llMirror, @kya LinearLayout llRatio, @kya LinearLayout llRotation, @kya LinearLayout llScaleOrientation, @kya RelativeLayout rlEndOpera, @kya RulerView rulerView, @kya TextView tvAdjustAuto, @kya TextView tvAdjustBrightness, @kya TextView tvAdjustContrast, @kya TextView tvAdjustExposure, @kya TextView tvAdjustSaturation, @kya TextView tvAdjustSharpness, @kya TextView tvFreeRatio, @kya TextView tvMirrorCheck, @kya TextView tvOriginalRatio, @kya TextView tvRatio11, @kya TextView tvRatio169, @kya TextView tvRatio23, @kya TextView tvRatio32, @kya TextView tvRatio34, @kya TextView tvRatio43, @kya TextView tvRatio916, @kya TextView tvRatioCheck, @kya TextView tvRotateCheck, @kya TextView tvRuler, @kya View vAdjustAuto, @kya View vAdjustBrightness, @kya View vAdjustContrast, @kya View vAdjustExposure, @kya View vAdjustSaturation, @kya View vAdjustSharpness) {
        this.a = rootView;
        this.b = btnImgAdjust;
        this.c = btnImgFilter;
        this.d = btnImgTailor;
        this.e = clBottomOpera;
        this.f = clImageAdjust;
        this.m = clImageAdjustBottomOpera;
        this.C = clImageCrop;
        this.F = clImageFilter;
        this.H = clImageFilterBottomOpera;
        this.L = clTopOpera;
        this.M = cvRecover;
        this.N = cvSave;
        this.Q = cvScaleDetail;
        this.X = hsvFilter;
        this.Y = hsvRatio;
        this.Z = ivAdjustAuto;
        this.g1 = ivAdjustBrightness;
        this.h1 = ivAdjustContrast;
        this.i1 = ivAdjustExposure;
        this.j1 = ivAdjustSaturation;
        this.k1 = ivAdjustSharpness;
        this.l1 = ivBack;
        this.m1 = ivImageAdjustCancel;
        this.n1 = ivImageAdjustComparison;
        this.o1 = ivImageAdjustSubmit;
        this.p1 = ivImageCropCancel;
        this.q1 = ivImageCropComparison;
        this.r1 = ivImageCropSubmit;
        this.s1 = ivImageFilterCancel;
        this.t1 = ivImageFilterComparison;
        this.u1 = ivImageFilterSubmit;
        this.v1 = ivMirrorCheck;
        this.w1 = ivRatioCheck;
        this.x1 = ivRetry;
        this.y1 = ivRotateCheck;
        this.z1 = ivScaleLandscape;
        this.A1 = ivScaleVertical;
        this.B1 = llAdjustAuto;
        this.C1 = llAdjustBrightness;
        this.D1 = llAdjustContrast;
        this.E1 = llAdjustExposure;
        this.F1 = llAdjustSaturation;
        this.G1 = llAdjustSharpness;
        this.H1 = llFun1;
        this.I1 = llFun3;
        this.J1 = llFunStylefilter;
        this.K1 = llImageCropBottomOpera;
        this.L1 = llImageEdit;
        this.M1 = llMirror;
        this.N1 = llRatio;
        this.O1 = llRotation;
        this.P1 = llScaleOrientation;
        this.Q1 = rlEndOpera;
        this.R1 = rulerView;
        this.S1 = tvAdjustAuto;
        this.T1 = tvAdjustBrightness;
        this.U1 = tvAdjustContrast;
        this.V1 = tvAdjustExposure;
        this.W1 = tvAdjustSaturation;
        this.X1 = tvAdjustSharpness;
        this.Y1 = tvFreeRatio;
        this.Z1 = tvMirrorCheck;
        this.a2 = tvOriginalRatio;
        this.b2 = tvRatio11;
        this.c2 = tvRatio169;
        this.d2 = tvRatio23;
        this.e2 = tvRatio32;
        this.f2 = tvRatio34;
        this.g2 = tvRatio43;
        this.h2 = tvRatio916;
        this.i2 = tvRatioCheck;
        this.j2 = tvRotateCheck;
        this.k2 = tvRuler;
        this.l2 = vAdjustAuto;
        this.m2 = vAdjustBrightness;
        this.n2 = vAdjustContrast;
        this.o2 = vAdjustExposure;
        this.p2 = vAdjustSaturation;
        this.q2 = vAdjustSharpness;
    }

    @kya
    public static fkh bind(@kya View rootView) {
        View viewFindChildViewById;
        View viewFindChildViewById2;
        View viewFindChildViewById3;
        View viewFindChildViewById4;
        View viewFindChildViewById5;
        View viewFindChildViewById6;
        int i = R.id.btn_img_adjust;
        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
        if (linearLayout != null) {
            i = R.id.btn_img_filter;
            LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
            if (linearLayout2 != null) {
                i = R.id.btn_img_tailor;
                LinearLayout linearLayout3 = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout3 != null) {
                    i = R.id.cl_bottom_opera;
                    ConstraintLayout constraintLayout = (ConstraintLayout) sfh.findChildViewById(rootView, i);
                    if (constraintLayout != null) {
                        i = R.id.cl_image_adjust;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) sfh.findChildViewById(rootView, i);
                        if (constraintLayout2 != null) {
                            i = R.id.cl_image_adjust_bottom_opera;
                            ConstraintLayout constraintLayout3 = (ConstraintLayout) sfh.findChildViewById(rootView, i);
                            if (constraintLayout3 != null) {
                                i = R.id.cl_image_crop;
                                ConstraintLayout constraintLayout4 = (ConstraintLayout) sfh.findChildViewById(rootView, i);
                                if (constraintLayout4 != null) {
                                    i = R.id.cl_image_filter;
                                    ConstraintLayout constraintLayout5 = (ConstraintLayout) sfh.findChildViewById(rootView, i);
                                    if (constraintLayout5 != null) {
                                        i = R.id.cl_image_filter_bottom_opera;
                                        ConstraintLayout constraintLayout6 = (ConstraintLayout) sfh.findChildViewById(rootView, i);
                                        if (constraintLayout6 != null) {
                                            i = R.id.cl_top_opera;
                                            ConstraintLayout constraintLayout7 = (ConstraintLayout) sfh.findChildViewById(rootView, i);
                                            if (constraintLayout7 != null) {
                                                i = R.id.cv_recover;
                                                CardView cardView = (CardView) sfh.findChildViewById(rootView, i);
                                                if (cardView != null) {
                                                    i = R.id.cv_save;
                                                    CardView cardView2 = (CardView) sfh.findChildViewById(rootView, i);
                                                    if (cardView2 != null) {
                                                        i = R.id.cv_scale_detail;
                                                        CardView cardView3 = (CardView) sfh.findChildViewById(rootView, i);
                                                        if (cardView3 != null) {
                                                            i = R.id.hsv_filter;
                                                            HorizontalScrollView horizontalScrollView = (HorizontalScrollView) sfh.findChildViewById(rootView, i);
                                                            if (horizontalScrollView != null) {
                                                                i = R.id.hsv_ratio;
                                                                HorizontalScrollView horizontalScrollView2 = (HorizontalScrollView) sfh.findChildViewById(rootView, i);
                                                                if (horizontalScrollView2 != null) {
                                                                    i = R.id.iv_adjust_auto;
                                                                    ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                                                                    if (imageView != null) {
                                                                        i = R.id.iv_adjust_brightness;
                                                                        ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                        if (imageView2 != null) {
                                                                            i = R.id.iv_adjust_contrast;
                                                                            ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                            if (imageView3 != null) {
                                                                                i = R.id.iv_adjust_exposure;
                                                                                ImageView imageView4 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                if (imageView4 != null) {
                                                                                    i = R.id.iv_adjust_saturation;
                                                                                    ImageView imageView5 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                    if (imageView5 != null) {
                                                                                        i = R.id.iv_adjust_sharpness;
                                                                                        ImageView imageView6 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                        if (imageView6 != null) {
                                                                                            i = R.id.iv_back;
                                                                                            ImageView imageView7 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                            if (imageView7 != null) {
                                                                                                i = R.id.iv_image_adjust_cancel;
                                                                                                ImageView imageView8 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                                if (imageView8 != null) {
                                                                                                    i = R.id.iv_image_adjust_comparison;
                                                                                                    ImageView imageView9 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                                    if (imageView9 != null) {
                                                                                                        i = R.id.iv_image_adjust_submit;
                                                                                                        ImageView imageView10 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                                        if (imageView10 != null) {
                                                                                                            i = R.id.iv_image_crop_cancel;
                                                                                                            ImageView imageView11 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                                            if (imageView11 != null) {
                                                                                                                i = R.id.iv_image_crop_comparison;
                                                                                                                ImageView imageView12 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                                                if (imageView12 != null) {
                                                                                                                    i = R.id.iv_image_crop_submit;
                                                                                                                    ImageView imageView13 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                                                    if (imageView13 != null) {
                                                                                                                        i = R.id.iv_image_filter_cancel;
                                                                                                                        ImageView imageView14 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                                                        if (imageView14 != null) {
                                                                                                                            i = R.id.iv_image_filter_comparison;
                                                                                                                            ImageView imageView15 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                                                            if (imageView15 != null) {
                                                                                                                                i = R.id.iv_image_filter_submit;
                                                                                                                                ImageView imageView16 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                                                                if (imageView16 != null) {
                                                                                                                                    i = R.id.iv_mirror_check;
                                                                                                                                    ImageView imageView17 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                                                                    if (imageView17 != null) {
                                                                                                                                        i = R.id.iv_ratio_check;
                                                                                                                                        ImageView imageView18 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                                                                        if (imageView18 != null) {
                                                                                                                                            i = R.id.iv_retry;
                                                                                                                                            ImageView imageView19 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                                                                            if (imageView19 != null) {
                                                                                                                                                i = R.id.iv_rotate_check;
                                                                                                                                                ImageView imageView20 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                                                                                if (imageView20 != null) {
                                                                                                                                                    i = R.id.iv_scale_landscape;
                                                                                                                                                    ImageView imageView21 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                                                                                    if (imageView21 != null) {
                                                                                                                                                        i = R.id.iv_scale_vertical;
                                                                                                                                                        ImageView imageView22 = (ImageView) sfh.findChildViewById(rootView, i);
                                                                                                                                                        if (imageView22 != null) {
                                                                                                                                                            i = R.id.ll_adjust_auto;
                                                                                                                                                            LinearLayout linearLayout4 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                                                                                            if (linearLayout4 != null) {
                                                                                                                                                                i = R.id.ll_adjust_brightness;
                                                                                                                                                                LinearLayout linearLayout5 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                                                                                                if (linearLayout5 != null) {
                                                                                                                                                                    i = R.id.ll_adjust_contrast;
                                                                                                                                                                    LinearLayout linearLayout6 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                                                                                                    if (linearLayout6 != null) {
                                                                                                                                                                        i = R.id.ll_adjust_exposure;
                                                                                                                                                                        LinearLayout linearLayout7 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                                                                                                        if (linearLayout7 != null) {
                                                                                                                                                                            i = R.id.ll_adjust_saturation;
                                                                                                                                                                            LinearLayout linearLayout8 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                                                                                                            if (linearLayout8 != null) {
                                                                                                                                                                                i = R.id.ll_adjust_sharpness;
                                                                                                                                                                                LinearLayout linearLayout9 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                if (linearLayout9 != null) {
                                                                                                                                                                                    i = R.id.ll_fun1;
                                                                                                                                                                                    LinearLayout linearLayout10 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                    if (linearLayout10 != null) {
                                                                                                                                                                                        i = R.id.ll_fun3;
                                                                                                                                                                                        LinearLayout linearLayout11 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                        if (linearLayout11 != null) {
                                                                                                                                                                                            i = R.id.ll_fun_stylefilter;
                                                                                                                                                                                            LinearLayout linearLayout12 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                            if (linearLayout12 != null) {
                                                                                                                                                                                                i = R.id.ll_image_crop_bottom_opera;
                                                                                                                                                                                                LinearLayout linearLayout13 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                if (linearLayout13 != null) {
                                                                                                                                                                                                    i = R.id.ll_image_edit;
                                                                                                                                                                                                    LinearLayout linearLayout14 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                    if (linearLayout14 != null) {
                                                                                                                                                                                                        i = R.id.ll_mirror;
                                                                                                                                                                                                        LinearLayout linearLayout15 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                        if (linearLayout15 != null) {
                                                                                                                                                                                                            i = R.id.ll_ratio;
                                                                                                                                                                                                            LinearLayout linearLayout16 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                            if (linearLayout16 != null) {
                                                                                                                                                                                                                i = R.id.ll_rotation;
                                                                                                                                                                                                                LinearLayout linearLayout17 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                if (linearLayout17 != null) {
                                                                                                                                                                                                                    i = R.id.ll_scale_orientation;
                                                                                                                                                                                                                    LinearLayout linearLayout18 = (LinearLayout) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                    if (linearLayout18 != null) {
                                                                                                                                                                                                                        i = R.id.rl_end_opera;
                                                                                                                                                                                                                        RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                        if (relativeLayout != null) {
                                                                                                                                                                                                                            i = R.id.ruler_view;
                                                                                                                                                                                                                            RulerView rulerView = (RulerView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                            if (rulerView != null) {
                                                                                                                                                                                                                                i = R.id.tv_adjust_auto;
                                                                                                                                                                                                                                TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                                if (textView != null) {
                                                                                                                                                                                                                                    i = R.id.tv_adjust_brightness;
                                                                                                                                                                                                                                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                                    if (textView2 != null) {
                                                                                                                                                                                                                                        i = R.id.tv_adjust_contrast;
                                                                                                                                                                                                                                        TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                                        if (textView3 != null) {
                                                                                                                                                                                                                                            i = R.id.tv_adjust_exposure;
                                                                                                                                                                                                                                            TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                                            if (textView4 != null) {
                                                                                                                                                                                                                                                i = R.id.tv_adjust_saturation;
                                                                                                                                                                                                                                                TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                if (textView5 != null) {
                                                                                                                                                                                                                                                    i = R.id.tv_adjust_sharpness;
                                                                                                                                                                                                                                                    TextView textView6 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                    if (textView6 != null) {
                                                                                                                                                                                                                                                        i = R.id.tv_free_ratio;
                                                                                                                                                                                                                                                        TextView textView7 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                        if (textView7 != null) {
                                                                                                                                                                                                                                                            i = R.id.tv_mirror_check;
                                                                                                                                                                                                                                                            TextView textView8 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                            if (textView8 != null) {
                                                                                                                                                                                                                                                                i = R.id.tv_original_ratio;
                                                                                                                                                                                                                                                                TextView textView9 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                                if (textView9 != null) {
                                                                                                                                                                                                                                                                    i = R.id.tv_ratio_1_1;
                                                                                                                                                                                                                                                                    TextView textView10 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                                    if (textView10 != null) {
                                                                                                                                                                                                                                                                        i = R.id.tv_ratio_16_9;
                                                                                                                                                                                                                                                                        TextView textView11 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                                        if (textView11 != null) {
                                                                                                                                                                                                                                                                            i = R.id.tv_ratio_2_3;
                                                                                                                                                                                                                                                                            TextView textView12 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                                            if (textView12 != null) {
                                                                                                                                                                                                                                                                                i = R.id.tv_ratio_3_2;
                                                                                                                                                                                                                                                                                TextView textView13 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                                                if (textView13 != null) {
                                                                                                                                                                                                                                                                                    i = R.id.tv_ratio_3_4;
                                                                                                                                                                                                                                                                                    TextView textView14 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                                                    if (textView14 != null) {
                                                                                                                                                                                                                                                                                        i = R.id.tv_ratio_4_3;
                                                                                                                                                                                                                                                                                        TextView textView15 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                                                        if (textView15 != null) {
                                                                                                                                                                                                                                                                                            i = R.id.tv_ratio_9_16;
                                                                                                                                                                                                                                                                                            TextView textView16 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                                                            if (textView16 != null) {
                                                                                                                                                                                                                                                                                                i = R.id.tv_ratio_check;
                                                                                                                                                                                                                                                                                                TextView textView17 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                                                                if (textView17 != null) {
                                                                                                                                                                                                                                                                                                    i = R.id.tv_rotate_check;
                                                                                                                                                                                                                                                                                                    TextView textView18 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                                                                    if (textView18 != null) {
                                                                                                                                                                                                                                                                                                        i = R.id.tv_ruler;
                                                                                                                                                                                                                                                                                                        TextView textView19 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                                                                                                                                                                                                                                        if (textView19 != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.v_adjust_auto))) != null && (viewFindChildViewById2 = sfh.findChildViewById(rootView, (i = R.id.v_adjust_brightness))) != null && (viewFindChildViewById3 = sfh.findChildViewById(rootView, (i = R.id.v_adjust_contrast))) != null && (viewFindChildViewById4 = sfh.findChildViewById(rootView, (i = R.id.v_adjust_exposure))) != null && (viewFindChildViewById5 = sfh.findChildViewById(rootView, (i = R.id.v_adjust_saturation))) != null && (viewFindChildViewById6 = sfh.findChildViewById(rootView, (i = R.id.v_adjust_sharpness))) != null) {
                                                                                                                                                                                                                                                                                                            return new fkh((ConstraintLayout) rootView, linearLayout, linearLayout2, linearLayout3, constraintLayout, constraintLayout2, constraintLayout3, constraintLayout4, constraintLayout5, constraintLayout6, constraintLayout7, cardView, cardView2, cardView3, horizontalScrollView, horizontalScrollView2, imageView, imageView2, imageView3, imageView4, imageView5, imageView6, imageView7, imageView8, imageView9, imageView10, imageView11, imageView12, imageView13, imageView14, imageView15, imageView16, imageView17, imageView18, imageView19, imageView20, imageView21, imageView22, linearLayout4, linearLayout5, linearLayout6, linearLayout7, linearLayout8, linearLayout9, linearLayout10, linearLayout11, linearLayout12, linearLayout13, linearLayout14, linearLayout15, linearLayout16, linearLayout17, linearLayout18, relativeLayout, rulerView, textView, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9, textView10, textView11, textView12, textView13, textView14, textView15, textView16, textView17, textView18, textView19, viewFindChildViewById, viewFindChildViewById2, viewFindChildViewById3, viewFindChildViewById4, viewFindChildViewById5, viewFindChildViewById6);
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
    public static fkh inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static fkh inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.viewstub_fm_image_item2, parent, false);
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
