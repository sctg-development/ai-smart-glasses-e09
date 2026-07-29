package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.eyevue.common.R;
import com.eyevue.common.widget.MyEditText;

/* JADX INFO: loaded from: classes4.dex */
public final class lb implements qfh {

    @kya
    public final ImageView C;

    @kya
    public final LinearLayoutCompat F;

    @kya
    public final TextView H;

    @kya
    public final TextView L;

    @kya
    public final ImageView M;

    @kya
    public final TextView N;

    @kya
    public final RelativeLayout Q;

    @kya
    public final TextView X;

    @kya
    public final TextView Y;

    @kya
    public final TextView Z;

    @kya
    public final FrameLayout a;

    @kya
    public final AppCompatButton b;

    @kya
    public final CheckBox c;

    @kya
    public final RelativeLayout d;

    @kya
    public final MyEditText e;

    @kya
    public final EditText f;

    @kya
    public final TextView m;

    private lb(@kya FrameLayout rootView, @kya AppCompatButton btnLogin, @kya CheckBox checkbox, @kya RelativeLayout contentLayout, @kya MyEditText etEmail, @kya EditText etPassword, @kya TextView forgetPassword, @kya ImageView imgLogin, @kya LinearLayoutCompat llUserService, @kya TextView register, @kya TextView sendSmsTitle, @kya ImageView showPassword, @kya TextView skipLogin, @kya RelativeLayout smsLayout, @kya TextView textEmail, @kya TextView textPassword, @kya TextView tvContent) {
        this.a = rootView;
        this.b = btnLogin;
        this.c = checkbox;
        this.d = contentLayout;
        this.e = etEmail;
        this.f = etPassword;
        this.m = forgetPassword;
        this.C = imgLogin;
        this.F = llUserService;
        this.H = register;
        this.L = sendSmsTitle;
        this.M = showPassword;
        this.N = skipLogin;
        this.Q = smsLayout;
        this.X = textEmail;
        this.Y = textPassword;
        this.Z = tvContent;
    }

    @kya
    public static lb bind(@kya View rootView) {
        int i = R.id.btn_login;
        AppCompatButton appCompatButton = (AppCompatButton) sfh.findChildViewById(rootView, i);
        if (appCompatButton != null) {
            i = R.id.checkbox;
            CheckBox checkBox = (CheckBox) sfh.findChildViewById(rootView, i);
            if (checkBox != null) {
                i = R.id.content_layout;
                RelativeLayout relativeLayout = (RelativeLayout) sfh.findChildViewById(rootView, i);
                if (relativeLayout != null) {
                    i = R.id.et_email;
                    MyEditText myEditText = (MyEditText) sfh.findChildViewById(rootView, i);
                    if (myEditText != null) {
                        i = R.id.et_password;
                        EditText editText = (EditText) sfh.findChildViewById(rootView, i);
                        if (editText != null) {
                            i = R.id.forget_password;
                            TextView textView = (TextView) sfh.findChildViewById(rootView, i);
                            if (textView != null) {
                                i = R.id.img_login;
                                ImageView imageView = (ImageView) sfh.findChildViewById(rootView, i);
                                if (imageView != null) {
                                    i = R.id.ll_user_service;
                                    LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) sfh.findChildViewById(rootView, i);
                                    if (linearLayoutCompat != null) {
                                        i = R.id.register;
                                        TextView textView2 = (TextView) sfh.findChildViewById(rootView, i);
                                        if (textView2 != null) {
                                            i = R.id.send_sms_title;
                                            TextView textView3 = (TextView) sfh.findChildViewById(rootView, i);
                                            if (textView3 != null) {
                                                i = R.id.show_password;
                                                ImageView imageView2 = (ImageView) sfh.findChildViewById(rootView, i);
                                                if (imageView2 != null) {
                                                    i = R.id.skip_login;
                                                    TextView textView4 = (TextView) sfh.findChildViewById(rootView, i);
                                                    if (textView4 != null) {
                                                        i = R.id.sms_layout;
                                                        RelativeLayout relativeLayout2 = (RelativeLayout) sfh.findChildViewById(rootView, i);
                                                        if (relativeLayout2 != null) {
                                                            i = R.id.text_email;
                                                            TextView textView5 = (TextView) sfh.findChildViewById(rootView, i);
                                                            if (textView5 != null) {
                                                                i = R.id.text_password;
                                                                TextView textView6 = (TextView) sfh.findChildViewById(rootView, i);
                                                                if (textView6 != null) {
                                                                    i = R.id.tv_content;
                                                                    TextView textView7 = (TextView) sfh.findChildViewById(rootView, i);
                                                                    if (textView7 != null) {
                                                                        return new lb((FrameLayout) rootView, appCompatButton, checkBox, relativeLayout, myEditText, editText, textView, imageView, linearLayoutCompat, textView2, textView3, imageView2, textView4, relativeLayout2, textView5, textView6, textView7);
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
    public static lb inflate(@kya LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    @kya
    public static lb inflate(@kya LayoutInflater inflater, @l1b ViewGroup parent, boolean attachToParent) {
        View viewInflate = inflater.inflate(R.layout.activity_login, parent, false);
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
