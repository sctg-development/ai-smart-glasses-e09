package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.eyevue.common.widget.BvImageView;
import com.eyevue.common.widget.MyEditText;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class la implements qfh {

    @kya
    public final BvImageView C;

    @kya
    public final LinearLayoutCompat F;

    @kya
    public final LinearLayout H;

    @kya
    public final ImageView L;

    @kya
    public final TextView M;

    @kya
    public final RelativeLayout N;

    @kya
    public final TextView Q;

    @kya
    public final FrameLayout a;

    @kya
    public final TextView b;

    @kya
    public final AppCompatButton c;

    @kya
    public final CheckBox d;

    @kya
    public final MyEditText e;

    @kya
    public final EditText f;

    @kya
    public final TextView m;

    private la(@kya FrameLayout rootView, @kya TextView addName, @kya AppCompatButton btnLogin, @kya CheckBox checkbox, @kya MyEditText etEmail, @kya EditText etPassword, @kya TextView forgetPassword, @kya BvImageView image, @kya LinearLayoutCompat llUserService, @kya LinearLayout register, @kya ImageView showPassword, @kya TextView skipLogin, @kya RelativeLayout smsLayout, @kya TextView tvContent) {
        this.a = rootView;
        this.b = addName;
        this.c = btnLogin;
        this.d = checkbox;
        this.e = etEmail;
        this.f = etPassword;
        this.m = forgetPassword;
        this.C = image;
        this.F = llUserService;
        this.H = register;
        this.L = showPassword;
        this.M = skipLogin;
        this.N = smsLayout;
        this.Q = tvContent;
    }

    @kya
    public static la bind(@kya View rootView) {
        int i = R.id.add_name;
        TextView textView = (TextView) sfh.findChildViewById(rootView, i);
        if (textView != null) {
            i = R.id.btn_login;
            AppCompatButton appCompatButton = (AppCompatButton) sfh.findChildViewById(rootView, i);
            if (appCompatButton != null) {
                i = R.id.checkbox;
                CheckBox checkBox = (CheckBox) sfh.findChildViewById(rootView, i);
                if (checkBox != null) {
                    i = R.id.et_email;
                    MyEditText myEditText = (MyEditText) sfh.findChildViewById(rootView, i);
                    if (myEditText != null) {
                        i = R.id.et_password;
                        EditText editText = (EditText) sfh.findChildViewById(rootView, i);
                        if (editText != null) {
                            i = R.id.forget_password;
                            TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView2 != null) {
                                i = R.id.image;
                                BvImageView bvImageView = (BvImageView) sfh.findChildViewById(rootView, i);
                                if (bvImageView != null) {
                                    i = R.id.ll_user_service;
                                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) sfh.findChildViewById(rootView, i);
                                    if (linearLayoutCompat != null) {
                                        i = R.id.register;
                                        LinearLayout linearLayout = (LinearLayout) sfh.findChildViewById(rootView, i);
                                        if (linearLayout != null) {
                                            i = R.id.show_password;
                                            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                                            if (imageView != null) {
                                                i = R.id.skip_login;
                                                TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                if (textView3 != null) {
                                                    i = R.id.sms_layout;
                                                    RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                    if (relativeLayout != null) {
                                                        i = R.id.tv_content;
                                                        TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                        if (textView4 != null) {
                                                            return new la((FrameLayout) rootView, textView, appCompatButton, checkBox, myEditText, editText, textView2, bvImageView, linearLayoutCompat, linearLayout, imageView, textView3, relativeLayout, textView4);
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
    public static la inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static la inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_login, parent, false);
        if (attachToParent) {
            parent.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // defpackage.qfh
    @kya
    public FrameLayout getRoot() {
        return this.a;
    }
}
