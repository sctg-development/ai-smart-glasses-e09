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
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import com.eyevue.common.R;
import com.eyevue.common.bean.SmsCounter;
import com.eyevue.common.bean.login.UserBean;
import com.eyevue.common.bean.login.UserTokenBean;
import com.eyevue.glassapp.BuildConfig;
import com.eyevue.glassapp.view.statement.EyevueStatementActivity;
import com.watchfun.base.BaseActivity;
import defpackage.eoh;
import defpackage.fq4;
import defpackage.kxd;
import defpackage.kya;
import defpackage.ld3;
import defpackage.ra;
import defpackage.u69;
import defpackage.w32;
import defpackage.wdg;
import defpackage.ye6;
import defpackage.yed;
import defpackage.ykf;
import defpackage.zn0;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueRegisterActivity extends BaseActivity<ra> implements u69.b, u69.l {
    public int F;
    public int L;
    public fq4 c;
    public yed d;
    public SmsCounter e;
    public eoh f;
    public CountDownTimer m;
    public boolean a = true;
    public boolean b = true;
    public final View.OnFocusChangeListener C = new b();
    public final TextWatcher H = new c();
    public final TextWatcher M = new d();
    public final TextWatcher N = new e();
    public final TextWatcher Q = new f();
    public final TextWatcher X = new g();
    public final View.OnClickListener Y = new View.OnClickListener() { // from class: gc5
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            this.a.lambda$new$1(view);
        }
    };

    public class a extends CountDownTimer {
        public a(long millisInFuture, long countDownInterval) {
            super(millisInFuture, countDownInterval);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            Log.i("sms", "-onFinish- ");
            SmsCounter smsCounter = new SmsCounter(0, 0);
            EyevueRegisterActivity.this.m = null;
            EyevueRegisterActivity.this.showSmsCounterUI(smsCounter);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
            EyevueRegisterActivity.this.showSmsCounterUI(new SmsCounter(1, (int) (millisUntilFinished / 1000)));
        }
    }

    public class b implements View.OnFocusChangeListener {
        public b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View v, boolean hasFocus) {
            if (hasFocus || v != ((ra) ((BaseActivity) EyevueRegisterActivity.this).binding).f || ye6.checkEmail(((ra) ((BaseActivity) EyevueRegisterActivity.this).binding).f.getText().toString().trim()) || ykf.isEmpty(((ra) ((BaseActivity) EyevueRegisterActivity.this).binding).f.getText().toString().trim())) {
                return;
            }
            EyevueRegisterActivity eyevueRegisterActivity = EyevueRegisterActivity.this;
            eyevueRegisterActivity.showEditError(((ra) ((BaseActivity) eyevueRegisterActivity).binding).f, EyevueRegisterActivity.this.getString(R.string.eyevue_phone_tips_format_err));
        }
    }

    public class c extends ld3 {
        public c() {
        }

        @Override // defpackage.ld3, android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            super.afterTextChanged(s);
            ((ra) ((BaseActivity) EyevueRegisterActivity.this).binding).b.setEnabled(true);
        }

        @Override // defpackage.ld3, android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            EyevueRegisterActivity.this.F = count;
            if (EyevueRegisterActivity.this.F <= 0 || EyevueRegisterActivity.this.L <= 0) {
                ((ra) ((BaseActivity) EyevueRegisterActivity.this).binding).b.setBackgroundResource(R.drawable.bg_btn_main);
                ((ra) ((BaseActivity) EyevueRegisterActivity.this).binding).b.setTextColor(EyevueRegisterActivity.this.getColor(R.color.color_voice_notes_text));
            } else {
                ((ra) ((BaseActivity) EyevueRegisterActivity.this).binding).b.setBackgroundResource(R.drawable.bg_btn_main_base_purple);
                ((ra) ((BaseActivity) EyevueRegisterActivity.this).binding).b.setTextColor(EyevueRegisterActivity.this.getColor(R.color.black));
            }
        }
    }

    public class d extends ld3 {
        public d() {
        }

        @Override // defpackage.ld3, android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            if (ykf.isEmpty(s)) {
                return;
            }
            String string = s.toString();
            if (ye6.checkEmail(string) || string.length() < 11) {
                EyevueRegisterActivity eyevueRegisterActivity = EyevueRegisterActivity.this;
                eyevueRegisterActivity.showEditError(((ra) ((BaseActivity) eyevueRegisterActivity).binding).f, null);
            } else {
                EyevueRegisterActivity eyevueRegisterActivity2 = EyevueRegisterActivity.this;
                eyevueRegisterActivity2.showEditError(((ra) ((BaseActivity) eyevueRegisterActivity2).binding).f, EyevueRegisterActivity.this.getString(R.string.eyevue_phone_tips_format_err));
            }
        }

        @Override // defpackage.ld3, android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            EyevueRegisterActivity.this.L = count;
            if (EyevueRegisterActivity.this.F <= 0 || EyevueRegisterActivity.this.L <= 0) {
                ((ra) ((BaseActivity) EyevueRegisterActivity.this).binding).b.setBackgroundResource(R.drawable.bg_btn_main);
                ((ra) ((BaseActivity) EyevueRegisterActivity.this).binding).b.setTextColor(EyevueRegisterActivity.this.getColor(R.color.color_voice_notes_text));
            } else {
                ((ra) ((BaseActivity) EyevueRegisterActivity.this).binding).b.setBackgroundResource(R.drawable.bg_btn_main_base_purple);
                ((ra) ((BaseActivity) EyevueRegisterActivity.this).binding).b.setTextColor(EyevueRegisterActivity.this.getColor(R.color.black));
            }
        }
    }

    public class e extends ld3 {
        public e() {
        }

        @Override // defpackage.ld3, android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            if (ykf.isEmpty(s)) {
                return;
            }
            String string = s.toString();
            if (ye6.checkSmsCode(string) || string.length() < 4) {
                EyevueRegisterActivity eyevueRegisterActivity = EyevueRegisterActivity.this;
                eyevueRegisterActivity.showEditError(((ra) ((BaseActivity) eyevueRegisterActivity).binding).C, null);
            } else {
                EyevueRegisterActivity eyevueRegisterActivity2 = EyevueRegisterActivity.this;
                eyevueRegisterActivity2.showEditError(((ra) ((BaseActivity) eyevueRegisterActivity2).binding).C, EyevueRegisterActivity.this.getString(R.string.eyevue_sms_code_tips_format_err));
            }
        }
    }

    public class f extends ld3 {
        public f() {
        }

        @Override // defpackage.ld3, android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            if (s == null) {
                return;
            }
            String string = s.toString();
            boolean zCheckPassword = ye6.checkPassword(string);
            if (zCheckPassword || string.length() < 6) {
                EyevueRegisterActivity eyevueRegisterActivity = EyevueRegisterActivity.this;
                eyevueRegisterActivity.showEditError(((ra) ((BaseActivity) eyevueRegisterActivity).binding).m, null);
                return;
            }
            if (!zCheckPassword && string.length() > 12) {
                EyevueRegisterActivity eyevueRegisterActivity2 = EyevueRegisterActivity.this;
                eyevueRegisterActivity2.showEditError(((ra) ((BaseActivity) eyevueRegisterActivity2).binding).m, EyevueRegisterActivity.this.getString(R.string.eyevue_password_tips_format_err));
            } else if (!zCheckPassword && string.length() > 6 && string.length() < 12) {
                EyevueRegisterActivity eyevueRegisterActivity3 = EyevueRegisterActivity.this;
                eyevueRegisterActivity3.showEditError(((ra) ((BaseActivity) eyevueRegisterActivity3).binding).m, EyevueRegisterActivity.this.getString(R.string.eyevue_input_password_tips));
            } else {
                if (((ra) ((BaseActivity) EyevueRegisterActivity.this).binding).e.getText().toString().trim().equals(((ra) ((BaseActivity) EyevueRegisterActivity.this).binding).m.getText().toString().trim())) {
                    return;
                }
                EyevueRegisterActivity eyevueRegisterActivity4 = EyevueRegisterActivity.this;
                eyevueRegisterActivity4.showEditError(((ra) ((BaseActivity) eyevueRegisterActivity4).binding).m, EyevueRegisterActivity.this.getString(R.string.eyevue_verify_same));
            }
        }
    }

    public class g extends ld3 {
        public g() {
        }

        @Override // defpackage.ld3, android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            if (s == null) {
                return;
            }
            String string = s.toString();
            boolean zCheckPassword = ye6.checkPassword(string);
            if (zCheckPassword || string.length() < 6) {
                EyevueRegisterActivity eyevueRegisterActivity = EyevueRegisterActivity.this;
                eyevueRegisterActivity.showEditError(((ra) ((BaseActivity) eyevueRegisterActivity).binding).e, null);
                return;
            }
            if (!zCheckPassword && string.length() > 12) {
                EyevueRegisterActivity eyevueRegisterActivity2 = EyevueRegisterActivity.this;
                eyevueRegisterActivity2.showEditError(((ra) ((BaseActivity) eyevueRegisterActivity2).binding).e, EyevueRegisterActivity.this.getString(R.string.eyevue_password_tips_format_err));
            } else if (!zCheckPassword && string.length() > 6 && string.length() < 12) {
                EyevueRegisterActivity eyevueRegisterActivity3 = EyevueRegisterActivity.this;
                eyevueRegisterActivity3.showEditError(((ra) ((BaseActivity) eyevueRegisterActivity3).binding).e, EyevueRegisterActivity.this.getString(R.string.eyevue_input_password_tips));
            } else {
                if (((ra) ((BaseActivity) EyevueRegisterActivity.this).binding).e.getText().toString().trim().equals(((ra) ((BaseActivity) EyevueRegisterActivity.this).binding).m.getText().toString().trim())) {
                    return;
                }
                EyevueRegisterActivity eyevueRegisterActivity4 = EyevueRegisterActivity.this;
                eyevueRegisterActivity4.showEditError(((ra) ((BaseActivity) eyevueRegisterActivity4).binding).e, EyevueRegisterActivity.this.getString(R.string.eyevue_verify_same));
            }
        }
    }

    public class h extends ClickableSpan {
        public h() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@kya View widget) {
            EyevueRegisterActivity eyevueRegisterActivity = EyevueRegisterActivity.this;
            eyevueRegisterActivity.onUserService(eyevueRegisterActivity);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@kya TextPaint ds) {
            ds.setColor(EyevueRegisterActivity.this.getResources().getColor(R.color.base_blue));
            ds.setUnderlineText(false);
        }
    }

    public class i extends ClickableSpan {
        public i() {
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@kya View widget) {
            EyevueRegisterActivity eyevueRegisterActivity = EyevueRegisterActivity.this;
            eyevueRegisterActivity.onPrivacyPolicy(eyevueRegisterActivity);
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@kya TextPaint ds) {
            ds.setColor(EyevueRegisterActivity.this.getResources().getColor(R.color.base_blue));
            ds.setUnderlineText(false);
        }
    }

    private void handleSendSmsCodeClick() {
        String strTrim = ((ra) this.binding).f.getText().toString().trim();
        if (!ye6.checkEmail(strTrim)) {
            wdg.showToastLong(R.string.eyevue_phone_tips_format_err);
            return;
        }
        SmsCounter smsCounter = this.e;
        if (smsCounter == null || smsCounter.getOp() == 0) {
            this.c.requestData(strTrim);
            startCountDownActual();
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
        ((ra) this.binding).h1.append(spannableString);
        ((ra) this.binding).h1.setMovementMethod(LinkMovementMethod.getInstance());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(View view) {
        T t = this.binding;
        if (view == ((ra) t).N) {
            this.a = !this.a;
            updateNewEditPwdState();
            return;
        }
        if (view == ((ra) t).M) {
            this.b = !this.b;
            updateConfirmEditPwdState();
            return;
        }
        if (view == ((ra) t).F) {
            toLogin();
            return;
        }
        if (view == ((ra) t).b) {
            String strTrim = ((ra) t).f.getText().toString().trim();
            String strTrim2 = ((ra) this.binding).m.getText().toString().trim();
            String strTrim3 = ((ra) this.binding).e.getText().toString().trim();
            if (!TextUtils.isEmpty(strTrim2) && !TextUtils.isEmpty(strTrim3) && !strTrim2.equals(strTrim3)) {
                wdg.showToastShort(getString(R.string.eyevue_verify_same));
                return;
            }
            if (!ye6.checkEmail(strTrim) || TextUtils.isEmpty("999999")) {
                return;
            }
            UserBean userBean = new UserBean();
            userBean.setEmail(strTrim);
            userBean.setCode("999999");
            userBean.setPassword(strTrim2);
            this.d.requestData(userBean);
            if (this.f == null) {
                this.f = new eoh(this);
            }
            this.f.show();
        }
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
    public void showSmsCounterUI(SmsCounter counter) {
        this.e = counter;
        int op = counter.getOp();
        if (op == 0) {
            ((ra) this.binding).i1.setText(getString(R.string.eyevue_send_verification_code));
            ((ra) this.binding).i1.setEnabled(true);
            return;
        }
        if (op == 1) {
            ((ra) this.binding).i1.setTextColor(getResources().getColor(R.color.base_blue));
            ((ra) this.binding).i1.setEnabled(false);
            String str = Math.round(counter.getTime()) + w32.h;
            StringBuilder sb = new StringBuilder();
            sb.append("-onCountDown- timeFormat = ");
            sb.append(str);
            ((ra) this.binding).i1.setText(getString(R.string.eyevue_resend_sms_code, str));
            return;
        }
        if (op == 2) {
            if (this.f == null) {
                this.f = new eoh(this);
            }
            this.f.show();
        } else if (op == 3 || op == 4) {
            eoh eohVar = this.f;
            if (eohVar != null) {
                eohVar.dismiss();
            }
            this.e = new SmsCounter(0, 0);
        }
    }

    private void startCountDownActual() {
        showSmsCounterUI(new SmsCounter(1, 60));
        a aVar = new a(60000, 1000L);
        this.m = aVar;
        aVar.start();
    }

    private void toLogin() {
        startActivity(new Intent(this, (Class<?>) EyevueLoginActivity.class));
    }

    private void updateConfirmEditPwdState() {
        if (this.b) {
            ((ra) this.binding).M.setImageResource(R.drawable.ic_password_eye_close);
            ((ra) this.binding).e.setTransformationMethod(PasswordTransformationMethod.getInstance());
        } else {
            ((ra) this.binding).M.setImageResource(R.drawable.ic_password_eye_open);
            ((ra) this.binding).e.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
        }
        Editable text = ((ra) this.binding).e.getText();
        if (text != null) {
            Selection.setSelection(text, text.length());
        }
    }

    private void updateNewEditPwdState() {
        if (this.a) {
            ((ra) this.binding).N.setImageResource(R.drawable.ic_password_eye_close);
            ((ra) this.binding).m.setTransformationMethod(PasswordTransformationMethod.getInstance());
        } else {
            ((ra) this.binding).N.setImageResource(R.drawable.ic_password_eye_open);
            ((ra) this.binding).m.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
        }
        Editable text = ((ra) this.binding).m.getText();
        if (text != null) {
            Selection.setSelection(text, text.length());
        }
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public ra getViewBinding() {
        return ra.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
        this.c = new fq4(this);
        this.d = new yed(this);
        ((ra) this.binding).f.addTextChangedListener(this.M);
        ((ra) this.binding).f.setOnFocusChangeListener(this.C);
        ((ra) this.binding).m.setOnClickListener(this.Y);
        ((ra) this.binding).e.setOnClickListener(this.Y);
        ((ra) this.binding).m.addTextChangedListener(this.H);
        ((ra) this.binding).e.addTextChangedListener(this.H);
        ((ra) this.binding).b.setOnClickListener(this.Y);
        ((ra) this.binding).N.setOnClickListener(this.Y);
        ((ra) this.binding).M.setOnClickListener(this.Y);
        ((ra) this.binding).F.setOnClickListener(this.Y);
        ((ra) this.binding).L.setOnClickListener(new View.OnClickListener() { // from class: fc5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        updateNewEditPwdState();
        updateConfirmEditPwdState();
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // u69.l
    public void onGetDataFail(int code, String msg) {
        eoh eohVar = this.f;
        if (eohVar != null) {
            eohVar.dismiss();
        }
        if (!TextUtils.isEmpty(msg)) {
            wdg.showToastLong(msg);
        }
        if (code == 10023) {
            String strTrim = ((ra) this.binding).f.getText().toString().trim();
            if (TextUtils.isEmpty(strTrim)) {
                return;
            }
            kxd.getInstance().putString("SP_KEY_REGISTER_EMAIL", strTrim);
        }
    }

    @Override // u69.b
    public void onGetDataSuccess(String status, boolean isCache, boolean isRefresh) {
        showSmsCounterUI(new SmsCounter(3, 0));
        eoh eohVar = this.f;
        if (eohVar != null) {
            eohVar.dismiss();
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
        kxd.getInstance().putString("SP_KEY_REGISTER_EMAIL", "");
    }

    @Override // u69.l
    public void onGetDataSuccess(int code, UserTokenBean userTokenVO) {
        eoh eohVar = this.f;
        if (eohVar != null) {
            eohVar.dismiss();
        }
        if (code == 200) {
            if (userTokenVO != null) {
                kxd.getInstance().putString("KEY_TOKEN", userTokenVO.getAccessToken());
                kxd.getInstance().putString("SP_KEY_REFRESH_TOKEN", userTokenVO.getRefreshToken());
            }
            wdg.showToastLong(R.string.eyevue_register_sucess);
            String strTrim = ((ra) this.binding).f.getText().toString().trim();
            if (!TextUtils.isEmpty(strTrim)) {
                kxd.getInstance().putString("SP_KEY_REGISTER_EMAIL", strTrim);
            }
            finish();
        }
    }

    @Override // u69.b
    public void onGetDataFail() {
        showSmsCounterUI(new SmsCounter(4, 0));
    }
}
