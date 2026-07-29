package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.eyevue.common.widget.MyEditText;
import com.eyevue.glassapp.R;

/* JADX INFO: loaded from: classes4.dex */
public final class ra implements qfh {

    @kya
    public final EditText C;

    @kya
    public final TextView F;

    @kya
    public final TextView H;

    @kya
    public final ImageView L;

    @kya
    public final ImageView M;

    @kya
    public final ImageView N;

    @kya
    public final LinearLayoutCompat Q;

    @kya
    public final RelativeLayout X;

    @kya
    public final RelativeLayout Y;

    @kya
    public final RelativeLayout Z;

    @kya
    public final RelativeLayout a;

    @kya
    public final AppCompatButton b;

    @kya
    public final CheckBox c;

    @kya
    public final RelativeLayout d;

    @kya
    public final EditText e;

    @kya
    public final MyEditText f;

    @kya
    public final TextView g1;

    @kya
    public final TextView h1;

    @kya
    public final TextView i1;

    @kya
    public final TextView j1;

    @kya
    public final RelativeLayout k1;

    @kya
    public final EditText m;

    private ra(@kya RelativeLayout rootView, @kya AppCompatButton btnRegisterLogin, @kya CheckBox checkbox, @kya RelativeLayout contentLayout, @kya EditText etConfirmPassword, @kya MyEditText etEmail, @kya EditText etPassword, @kya EditText etVerification, @kya TextView goLogin, @kya TextView goLoginTip, @kya ImageView ivBack, @kya ImageView ivConfirmHidePassword, @kya ImageView ivHidePassword, @kya LinearLayoutCompat llUserService, @kya RelativeLayout passwordLayout, @kya RelativeLayout passwordOneLayout, @kya RelativeLayout rlTitle, @kya TextView textVerification, @kya TextView tvContent, @kya TextView tvSendCode, @kya TextView tvTitle, @kya RelativeLayout verificationLayout) {
        this.a = rootView;
        this.b = btnRegisterLogin;
        this.c = checkbox;
        this.d = contentLayout;
        this.e = etConfirmPassword;
        this.f = etEmail;
        this.m = etPassword;
        this.C = etVerification;
        this.F = goLogin;
        this.H = goLoginTip;
        this.L = ivBack;
        this.M = ivConfirmHidePassword;
        this.N = ivHidePassword;
        this.Q = llUserService;
        this.X = passwordLayout;
        this.Y = passwordOneLayout;
        this.Z = rlTitle;
        this.g1 = textVerification;
        this.h1 = tvContent;
        this.i1 = tvSendCode;
        this.j1 = tvTitle;
        this.k1 = verificationLayout;
    }

    @kya
    public static ra bind(@kya View rootView) {
        int i = R.id.btn_register_login;
        AppCompatButton appCompatButton = (AppCompatButton) sfh.findChildViewById(rootView, i);
        if (appCompatButton != null) {
            i = R.id.checkbox;
            CheckBox checkBox = (CheckBox) sfh.findChildViewById(rootView, i);
            if (checkBox != null) {
                i = R.id.content_layout;
                RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                if (relativeLayout != null) {
                    i = R.id.et_confirm_password;
                    EditText editText = (EditText) sfh.findChildViewById(rootView, i);
                    if (editText != null) {
                        i = R.id.et_email;
                        MyEditText myEditText = (MyEditText) sfh.findChildViewById(rootView, i);
                        if (myEditText != null) {
                            i = R.id.et_password;
                            EditText editText2 = (EditText) sfh.findChildViewById(rootView, i);
                            if (editText2 != null) {
                                i = R.id.et_verification;
                                EditText editText3 = (EditText) sfh.findChildViewById(rootView, i);
                                if (editText3 != null) {
                                    i = R.id.go_login;
                                    TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                                    if (textView != null) {
                                        i = R.id.go_login_tip;
                                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                        if (textView2 != null) {
                                            i = R.id.iv_back;
                                            ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                                            if (imageView != null) {
                                                i = R.id.iv_confirm_hide_password;
                                                ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                                                if (imageView2 != null) {
                                                    i = R.id.iv_hide_password;
                                                    ImageView imageView3 = (ImageView) sfh.findChildViewById(rootView, i);
                                                    if (imageView3 != null) {
                                                        i = R.id.ll_user_service;
                                                        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) sfh.findChildViewById(rootView, i);
                                                        if (linearLayoutCompat != null) {
                                                            i = R.id.password_layout;
                                                            RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                            if (relativeLayout2 != null) {
                                                                i = R.id.password_one_layout;
                                                                RelativeLayout relativeLayout3 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                if (relativeLayout3 != null) {
                                                                    i = R.id.rl_title;
                                                                    RelativeLayout relativeLayout4 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                    if (relativeLayout4 != null) {
                                                                        i = R.id.text_verification;
                                                                        TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                                                        if (textView3 != null) {
                                                                            i = R.id.tv_content;
                                                                            TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                                            if (textView4 != null) {
                                                                                i = R.id.tv_send_code;
                                                                                TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                if (textView5 != null) {
                                                                                    i = R.id.tv_title;
                                                                                    TextView textView6 = (TextView) sfh.findChildViewById(rootView, i);
                                                                                    if (textView6 != null) {
                                                                                        i = R.id.verification_layout;
                                                                                        RelativeLayout relativeLayout5 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                                                        if (relativeLayout5 != null) {
                                                                                            return new ra((RelativeLayout) rootView, appCompatButton, checkBox, relativeLayout, editText, myEditText, editText2, editText3, textView, textView2, imageView, imageView2, imageView3, linearLayoutCompat, relativeLayout2, relativeLayout3, relativeLayout4, textView3, textView4, textView5, textView6, relativeLayout5);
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
    public static ra inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static ra inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_eyevue_register, parent, false);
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
