package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.eyevue.common.R;

/* JADX INFO: loaded from: classes4.dex */
public final class f5h implements qfh {

    @kya
    public final ProgressBar C;

    @kya
    public final Button F;

    @kya
    public final TextView H;

    @kya
    public final RelativeLayout a;

    @kya
    public final TextView b;

    @kya
    public final LinearLayout c;

    @kya
    public final LinearLayout d;

    @kya
    public final ImageView e;

    @kya
    public final View f;

    @kya
    public final Button m;

    private f5h(@kya RelativeLayout rootView, @kya TextView appName, @kya LinearLayout buttonForceLayout, @kya LinearLayout buttonLayout, @kya ImageView cancelBtn, @kya View dividerLine, @kya Button okBtn, @kya ProgressBar progressBar, @kya Button updateBtn, @kya TextView updateVersionMsg) {
        this.a = rootView;
        this.b = appName;
        this.c = buttonForceLayout;
        this.d = buttonLayout;
        this.e = cancelBtn;
        this.f = dividerLine;
        this.m = okBtn;
        this.C = progressBar;
        this.F = updateBtn;
        this.H = updateVersionMsg;
    }

    @kya
    public static f5h bind(@kya View rootView) {
        View viewFindChildViewById;
        int i = R.id.app_name;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.button_force_layout;
            LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
            if (linearLayout != null) {
                i = R.id.button_layout;
                LinearLayout linearLayout2 = (LinearLayout) sfh.findChildViewById(rootView, i);
                if (linearLayout2 != null) {
                    i = R.id.cancel_btn;
                    ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                    if (imageView != null && (viewFindChildViewById = sfh.findChildViewById(rootView, (i = R.id.divider_line))) != null) {
                        i = R.id.ok_btn;
                        Button button = (Button) sfh.findChildViewById(rootView, i);
                        if (button != null) {
                            i = R.id.progressBar;
                            ProgressBar progressBar = (ProgressBar) sfh.findChildViewById(rootView, i);
                            if (progressBar != null) {
                                i = R.id.update_btn;
                                Button button2 = (Button) sfh.findChildViewById(rootView, i);
                                if (button2 != null) {
                                    i = R.id.update_version_msg;
                                    TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                    if (textView2 != null) {
                                        return new f5h((RelativeLayout) rootView, textView, linearLayout, linearLayout2, imageView, viewFindChildViewById, button, progressBar, button2, textView2);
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
    public static f5h inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static f5h inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.update_version_dialog, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public RelativeLayout getRoot() {
        return this.a;
    }
}
