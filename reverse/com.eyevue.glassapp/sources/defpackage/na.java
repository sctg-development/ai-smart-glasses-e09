package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class na implements qfh {

    @kya
    public final ProgressBar C;

    @kya
    public final ScrollView F;

    @kya
    public final RelativeLayout H;

    @kya
    public final TextView L;

    @kya
    public final TextView M;

    @kya
    public final TextView N;

    @kya
    public final TextView Q;

    @kya
    public final TextView X;

    @kya
    public final TextView Y;

    @kya
    public final TextView Z;

    @kya
    public final ConstraintLayout a;

    @kya
    public final TextView b;

    @kya
    public final ConstraintLayout c;

    @kya
    public final ImageView d;

    @kya
    public final ImageView e;

    @kya
    public final LinearLayout f;

    @kya
    public final TextView g1;

    @kya
    public final LinearLayout m;

    private na(@kya ConstraintLayout rootView, @kya TextView btnUpdate, @kya ConstraintLayout clUploadLayout, @kya ImageView imageGlassesOta, @kya ImageView ivBack, @kya LinearLayout llUpdateSuccess, @kya LinearLayout llVersion, @kya ProgressBar progressBar, @kya ScrollView svUpdateContent, @kya RelativeLayout toolbar, @kya TextView tvNewVersion, @kya TextView tvProgress, @kya TextView tvSize, @kya TextView tvTip, @kya TextView tvTitle, @kya TextView tvUpdateContent, @kya TextView tvUpdateTip, @kya TextView tvVersion) {
        this.a = rootView;
        this.b = btnUpdate;
        this.c = clUploadLayout;
        this.d = imageGlassesOta;
        this.e = ivBack;
        this.f = llUpdateSuccess;
        this.m = llVersion;
        this.C = progressBar;
        this.F = svUpdateContent;
        this.H = toolbar;
        this.L = tvNewVersion;
        this.M = tvProgress;
        this.N = tvSize;
        this.Q = tvTip;
        this.X = tvTitle;
        this.Y = tvUpdateContent;
        this.Z = tvUpdateTip;
        this.g1 = tvVersion;
    }

    @kya
    public static na bind(@kya View rootView) {
        int i = R.id.btn_update;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.cl_upload_layout;
            ConstraintLayout constraintLayout = (ConstraintLayout) sfh.findChildViewById(rootView, i);
            if (constraintLayout != null) {
                i = R.id.image_glasses_ota;
                ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                if (imageView != null) {
                    i = R.id.iv_back;
                    ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView2 != null) {
                        i = R.id.ll_update_success;
                        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                        if (linearLayout != null) {
                            i = R.id.ll_version;
                            LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                            if (linearLayout2 != null) {
                                i = R.id.progressBar;
                                ProgressBar progressBar = (ProgressBar) sfh.findChildViewById(rootView, i);
                                if (progressBar != null) {
                                    i = R.id.sv_update_content;
                                    ScrollView scrollView = (ScrollView) sfh.findChildViewById(rootView, i);
                                    if (scrollView != null) {
                                        i = R.id.toolbar;
                                        RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                        if (relativeLayout != null) {
                                            i = R.id.tv_new_version;
                                            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                            if (textView2 != null) {
                                                i = R.id.tv_progress;
                                                TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                if (textView3 != null) {
                                                    i = R.id.tv_size;
                                                    TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                    if (textView4 != null) {
                                                        i = R.id.tv_tip;
                                                        TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                        if (textView5 != null) {
                                                            i = R.id.tv_title;
                                                            TextView textView6 = (TextView) sfh.findChildViewById(rootView, i);
                                                            if (textView6 != null) {
                                                                i = R.id.tv_update_content;
                                                                TextView textView7 = (TextView) sfh.findChildViewById(rootView, i);
                                                                if (textView7 != null) {
                                                                    i = R.id.tv_update_tip;
                                                                    TextView textView8 = (TextView) sfh.findChildViewById(rootView, i);
                                                                    if (textView8 != null) {
                                                                        i = R.id.tv_version;
                                                                        TextView textView9 = (TextView) sfh.findChildViewById(rootView, i);
                                                                        if (textView9 != null) {
                                                                            return new na((ConstraintLayout) rootView, textView, constraintLayout, imageView, imageView2, linearLayout, linearLayout2, progressBar, scrollView, relativeLayout, textView2, textView3, textView4, textView5, textView6, textView7, textView8, textView9);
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
    public static na inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static na inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_ota, parent, false);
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
