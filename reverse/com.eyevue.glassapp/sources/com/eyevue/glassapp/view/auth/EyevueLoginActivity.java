package com.eyevue.glassapp.view.auth;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.Selection;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.LinkMovementMethod;
import android.text.method.PasswordTransformationMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.EditText;
import com.eyevue.common.R;
import com.eyevue.common.bean.SmsCounter;
import com.eyevue.common.bean.login.UserTokenBean;
import com.eyevue.glassapp.BuildConfig;
import com.eyevue.glassapp.view.MainActivity;
import com.eyevue.glassapp.view.statement.EyevueStatementActivity;
import com.watchfun.base.BaseActivity;
import defpackage.eoh;
import defpackage.fq4;
import defpackage.kxd;
import defpackage.kya;
import defpackage.la;
import defpackage.ld3;
import defpackage.st2;
import defpackage.u69;
import defpackage.v69;
import defpackage.w69;
import defpackage.wdg;
import defpackage.ye6;
import defpackage.ykf;
import defpackage.zn0;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueLoginActivity extends BaseActivity<la> implements u69.f {
    public int C;
    public int F;
    public int H;
    public v69 a;
    public fq4 b;
    public CountDownTimer c;
    public eoh d;
    public SmsCounter e;
    public int m;
    public boolean f = true;
    public TextWatcher L = new f();
    public final View.OnFocusChangeListener M = new g();

    public class a extends ld3 {
        public a() {
        }

        @Override // defpackage.ld3, android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            EyevueLoginActivity.this.F = count;
            if (EyevueLoginActivity.this.F <= 0 || EyevueLoginActivity.this.H <= 0) {
                ((la) ((BaseActivity) EyevueLoginActivity.this).binding).c.setBackgroundResource(R.drawable.bg_btn_main);
                ((la) ((BaseActivity) EyevueLoginActivity.this).binding).c.setTextColor(EyevueLoginActivity.this.getColor(R.color.color_voice_notes_text));
            } else {
                ((la) ((BaseActivity) EyevueLoginActivity.this).binding).c.setBackgroundResource(R.drawable.bg_btn_main_base_purple);
                ((la) ((BaseActivity) EyevueLoginActivity.this).binding).c.setTextColor(EyevueLoginActivity.this.getColor(R.color.black));
            }
        }
    }

    public class b extends ld3 {
        public b() {
        }

        @Override // defpackage.ld3, android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            EyevueLoginActivity.this.H = count;
            if (EyevueLoginActivity.this.F <= 0 || EyevueLoginActivity.this.H <= 0) {
                ((la) ((BaseActivity) EyevueLoginActivity.this).binding).c.setBackgroundResource(R.drawable.bg_btn_main);
                ((la) ((BaseActivity) EyevueLoginActivity.this).binding).c.setTextColor(EyevueLoginActivity.this.getColor(R.color.color_voice_notes_text));
            } else {
                ((la) ((BaseActivity) EyevueLoginActivity.this).binding).c.setBackgroundResource(R.drawable.bg_btn_main_base_purple);
                ((la) ((BaseActivity) EyevueLoginActivity.this).binding).c.setTextColor(EyevueLoginActivity.this.getColor(R.color.black));
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            kxd.getInstance().putBoolean("SP_KEY_LOGIN_SKIP", true);
            kxd.getInstance().putString("SP_KEY_REGISTER_EMAIL", "");
            if (EyevueLoginActivity.this.m == 1) {
                EyevueLoginActivity.this.toHomeActivity();
            } else if (EyevueLoginActivity.this.m != 2) {
                EyevueLoginActivity.this.finish();
            } else {
                kxd.getInstance().putBoolean("SP_KEY_TRANS_LOGIN_SKIP", true);
                EyevueLoginActivity.this.toAiTransActivity();
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueLoginActivity.this.toForgetPasswordActivity();
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueLoginActivity.this.toRegisterActivity();
        }
    }

    public class f extends ld3 {
        public f() {
        }

        @Override // defpackage.ld3, android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            super.afterTextChanged(s);
            ((la) ((BaseActivity) EyevueLoginActivity.this).binding).c.setEnabled(true);
        }
    }

    public class g implements View.OnFocusChangeListener {
        public g() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View v, boolean hasFocus) {
            if (hasFocus || v != ((la) ((BaseActivity) EyevueLoginActivity.this).binding).e || ye6.checkEmail(((la) ((BaseActivity) EyevueLoginActivity.this).binding).e.getText().toString().trim()) || ykf.isEmpty(((la) ((BaseActivity) EyevueLoginActivity.this).binding).e.getText().toString().trim())) {
                return;
            }
            EyevueLoginActivity eyevueLoginActivity = EyevueLoginActivity.this;
            eyevueLoginActivity.showEditError(((la) ((BaseActivity) eyevueLoginActivity).binding).e, EyevueLoginActivity.this.getString(R.string.eyevue_email_tips_format_err));
        }
    }

    public class h extends ClickableSpan {
        public h() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@kya View widget) {
            EyevueLoginActivity eyevueLoginActivity = EyevueLoginActivity.this;
            eyevueLoginActivity.onUserService(eyevueLoginActivity);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@kya TextPaint ds) {
            ds.setColor(EyevueLoginActivity.this.getResources().getColor(R.color.color_main_text));
            ds.setUnderlineText(false);
        }
    }

    public class i extends ClickableSpan {
        public i() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@kya View widget) {
            EyevueLoginActivity eyevueLoginActivity = EyevueLoginActivity.this;
            eyevueLoginActivity.onPrivacyPolicy(eyevueLoginActivity);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@kya TextPaint ds) {
            ds.setColor(EyevueLoginActivity.this.getResources().getColor(R.color.color_main_text));
            ds.setUnderlineText(false);
        }
    }

    private void initUserServiceView() {
        String string = getString(R.string.eyevue_privacy_tip_content);
        String string2 = getString(R.string.eyevue_user_service_name);
        int iIndexOf = string.indexOf(string2);
        int length = string2.length() + iIndexOf;
        SpannableString spannableString = new SpannableString(string);
        spannableString.setSpan(new h(), iIndexOf, length, 33);
        String string3 = getString(R.string.eyevue_privacy_policy_name);
        int iIndexOf2 = string.indexOf(string3);
        spannableString.setSpan(new i(), iIndexOf2, string3.length() + iIndexOf2, 33);
        ((la) this.binding).Q.append(spannableString);
        ((la) this.binding).Q.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        if (!((la) this.binding).d.isChecked()) {
            wdg.showToastLong(getString(R.string.eyevue_check_user_privacy));
            return;
        }
        String strTrim = ((la) this.binding).e.getText().toString().trim();
        String strTrim2 = ((la) this.binding).f.getText().toString().trim();
        if (!ye6.checkEmail(strTrim) || TextUtils.isEmpty(strTrim2)) {
            return;
        }
        this.a.requestData(strTrim, strTrim2);
        if (this.d == null) {
            this.d = new eoh(this);
        }
        this.d.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        this.f = !this.f;
        updateNewEditPwdState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onPrivacyPolicy(Context context) {
        Bundle bundle = new Bundle();
        Intent intent = new Intent(context, (Class<?>) EyevueStatementActivity.class);
        bundle.putBoolean("isUserAgreement", false);
        bundle.putString("url", BuildConfig.DEFAULT_PRIVACY_HTML);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onUserService(Context context) {
        Bundle bundle = new Bundle();
        Intent intent = new Intent(context, (Class<?>) EyevueStatementActivity.class);
        bundle.putBoolean("isUserAgreement", true);
        bundle.putString("url", BuildConfig.DEFAULT_USER_AGREEMENT_HTML);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showEditError(EditText editText, String error) {
        if (editText == null) {
            return;
        }
        editText.setError(error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toAiTransActivity() {
        startActivity(new Intent(this, w69.getActivityClassByCode(this.C)));
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toForgetPasswordActivity() {
        Bundle bundle = new Bundle();
        Intent intent = new Intent(this, (Class<?>) EyevueForgotPasswordActivity.class);
        bundle.putString("email", ((la) this.binding).e.getText().toString().trim());
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toHomeActivity() {
        kxd.getInstance().putBoolean("KEY_RETRY_CONNECT_FIRST", true);
        startActivity(new Intent(this, (Class<?>) MainActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toRegisterActivity() {
        startActivity(new Intent(this, (Class<?>) EyevueRegisterActivity.class));
    }

    private void updateNewEditPwdState() {
        StringBuilder sb = new StringBuilder();
        sb.append("updateNewEditPwdState isHidePassword=");
        sb.append(this.f);
        if (this.f) {
            ((la) this.binding).L.setImageResource(R.drawable.ic_password_eye_close);
            ((la) this.binding).f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        } else {
            ((la) this.binding).L.setImageResource(R.drawable.ic_password_eye_open);
            ((la) this.binding).f.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
        }
        Editable text = ((la) this.binding).f.getText();
        if (text != null) {
            Selection.setSelection(text, text.length());
        }
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public la getViewBinding() {
        return la.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initVariables() {
        super.initVariables();
        Intent intent = getIntent();
        if (intent == null) {
            finish();
        } else {
            this.m = intent.getIntExtra(st2.a, 0);
            this.C = intent.getIntExtra(st2.b, 0);
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
        this.a = new v69(this);
        initUserServiceView();
        ((la) this.binding).e.addTextChangedListener(this.L);
        ((la) this.binding).e.setOnFocusChangeListener(this.M);
        ((la) this.binding).f.addTextChangedListener(this.L);
        ((la) this.binding).e.addTextChangedListener(new a());
        ((la) this.binding).f.addTextChangedListener(new b());
        updateNewEditPwdState();
        ((la) this.binding).c.setOnClickListener(new View.OnClickListener() { // from class: tb5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        ((la) this.binding).M.setOnClickListener(new c());
        ((la) this.binding).L.setOnClickListener(new View.OnClickListener() { // from class: ub5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$1(view);
            }
        });
        ((la) this.binding).m.setOnClickListener(new d());
        ((la) this.binding).H.setOnClickListener(new e());
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        kxd.getInstance().putString("SP_KEY_REGISTER_EMAIL", "");
    }

    @Override // u69.f
    public void onGetDataFail(int code, String msg) {
        eoh eohVar = this.d;
        if (eohVar != null) {
            eohVar.dismiss();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("msg =");
        sb.append(msg);
        if (TextUtils.isEmpty(msg)) {
            return;
        }
        wdg.showToastLong(msg.toString());
    }

    @Override // u69.f
    public void onGetDataSuccess(UserTokenBean userInfo, boolean isCache, boolean isRefresh) {
        if (userInfo != null) {
            eoh eohVar = this.d;
            if (eohVar != null) {
                eohVar.dismiss();
            }
            wdg.showToastLong(R.string.eyevue_login_success);
            kxd.getInstance().putString("KEY_LOGIN_EMAIL", ((la) this.binding).e.getText().toString().trim());
            kxd.getInstance().putString("KEY_TOKEN", userInfo.getAccessToken());
            kxd.getInstance().putString("SP_KEY_REFRESH_TOKEN", userInfo.getRefreshToken());
            int i2 = this.m;
            if (i2 == 1) {
                toHomeActivity();
            } else if (i2 == 2) {
                toAiTransActivity();
            } else {
                finish();
            }
        }
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
        String string = kxd.getInstance().getString("SP_KEY_REGISTER_EMAIL");
        StringBuilder sb = new StringBuilder();
        sb.append("registerEmail =");
        sb.append(string);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        ((la) this.binding).e.setText(string);
    }
}
