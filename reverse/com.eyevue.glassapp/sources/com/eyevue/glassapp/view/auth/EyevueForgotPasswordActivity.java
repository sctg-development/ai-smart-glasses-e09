package com.eyevue.glassapp.view.auth;

import android.app.Activity;
import android.content.Intent;
import android.os.CountDownTimer;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import com.eyevue.common.R;
import com.eyevue.common.bean.SmsCounter;
import com.eyevue.common.bean.login.UserBean;
import com.watchfun.base.BaseActivity;
import defpackage.eoh;
import defpackage.fq4;
import defpackage.ga;
import defpackage.ld3;
import defpackage.u69;
import defpackage.w32;
import defpackage.wdg;
import defpackage.ye6;
import defpackage.ykf;
import defpackage.zk5;
import defpackage.zn0;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueForgotPasswordActivity extends BaseActivity<ga> implements u69.b, u69.d {
    public static final String j1 = "email";
    public String C;
    public int H;
    public int M;
    public int Q;
    public int Y;
    public fq4 c;
    public zk5 d;
    public SmsCounter e;
    public eoh f;
    public int g1;
    public CountDownTimer m;
    public boolean a = true;
    public boolean b = true;
    public final View.OnFocusChangeListener F = new b();
    public final TextWatcher L = new c();
    public final TextWatcher N = new d();
    public final TextWatcher X = new e();
    public final TextWatcher Z = new f();
    public final TextWatcher h1 = new g();
    public final View.OnClickListener i1 = new View.OnClickListener() { // from class: db5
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
            EyevueForgotPasswordActivity.this.m = null;
            EyevueForgotPasswordActivity.this.showSmsCounterUI(smsCounter);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long millisUntilFinished) {
            EyevueForgotPasswordActivity.this.showSmsCounterUI(new SmsCounter(1, (int) (millisUntilFinished / 1000)));
        }
    }

    public class b implements View.OnFocusChangeListener {
        public b() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View v, boolean hasFocus) {
            if (hasFocus) {
                return;
            }
            if (v == ((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).e) {
                if (ye6.checkEmail(((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).e.getText().toString().trim()) || ykf.isEmpty(((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).e.getText().toString().trim())) {
                    return;
                }
                EyevueForgotPasswordActivity eyevueForgotPasswordActivity = EyevueForgotPasswordActivity.this;
                eyevueForgotPasswordActivity.showEditError(((ga) ((BaseActivity) eyevueForgotPasswordActivity).binding).e, EyevueForgotPasswordActivity.this.getString(R.string.eyevue_phone_tips_format_err));
                return;
            }
            if (v == ((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).m) {
                if (ye6.checkSmsCode(((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).m.getText().toString().trim()) || ykf.isEmpty(((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).m.getText().toString().trim())) {
                    return;
                }
                EyevueForgotPasswordActivity eyevueForgotPasswordActivity2 = EyevueForgotPasswordActivity.this;
                eyevueForgotPasswordActivity2.showEditError(((ga) ((BaseActivity) eyevueForgotPasswordActivity2).binding).m, EyevueForgotPasswordActivity.this.getString(R.string.eyevue_sms_code_tips_format_err));
                return;
            }
            if (v == ((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).f) {
                String strTrim = ((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).f.getText().toString().trim();
                if (ye6.checkPassword(strTrim)) {
                    return;
                }
                if (strTrim.length() < 6 || strTrim.length() > 12) {
                    EyevueForgotPasswordActivity eyevueForgotPasswordActivity3 = EyevueForgotPasswordActivity.this;
                    eyevueForgotPasswordActivity3.showEditError(((ga) ((BaseActivity) eyevueForgotPasswordActivity3).binding).f, EyevueForgotPasswordActivity.this.getString(R.string.eyevue_password_tips_format_err));
                    return;
                } else {
                    EyevueForgotPasswordActivity eyevueForgotPasswordActivity4 = EyevueForgotPasswordActivity.this;
                    eyevueForgotPasswordActivity4.showEditError(((ga) ((BaseActivity) eyevueForgotPasswordActivity4).binding).f, EyevueForgotPasswordActivity.this.getString(R.string.eyevue_input_password_tips));
                    return;
                }
            }
            if (v == ((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).d) {
                String strTrim2 = ((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).d.getText().toString().trim();
                if (ye6.checkPassword(strTrim2)) {
                    return;
                }
                if (strTrim2.length() < 6 || strTrim2.length() > 12) {
                    EyevueForgotPasswordActivity eyevueForgotPasswordActivity5 = EyevueForgotPasswordActivity.this;
                    eyevueForgotPasswordActivity5.showEditError(((ga) ((BaseActivity) eyevueForgotPasswordActivity5).binding).d, EyevueForgotPasswordActivity.this.getString(R.string.eyevue_password_tips_format_err));
                } else {
                    EyevueForgotPasswordActivity eyevueForgotPasswordActivity6 = EyevueForgotPasswordActivity.this;
                    eyevueForgotPasswordActivity6.showEditError(((ga) ((BaseActivity) eyevueForgotPasswordActivity6).binding).d, EyevueForgotPasswordActivity.this.getString(R.string.eyevue_input_password_tips));
                }
            }
        }
    }

    public class c extends ld3 {
        public c() {
        }

        @Override // defpackage.ld3, android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            super.afterTextChanged(s);
            ((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).b.setEnabled(ye6.checkPassword(((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).f.getText().toString().trim()) && ye6.checkPassword(((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).d.getText().toString().trim()) && ((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).f.getText().toString().trim().equals(((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).d.getText().toString().trim()));
        }

        @Override // defpackage.ld3, android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            EyevueForgotPasswordActivity.this.H = count;
            EyevueForgotPasswordActivity.this.setHighLightButton();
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
            if (ye6.checkPhoneNumber(string) || ye6.checkEmail(string) || string.length() < 11) {
                EyevueForgotPasswordActivity eyevueForgotPasswordActivity = EyevueForgotPasswordActivity.this;
                eyevueForgotPasswordActivity.showEditError(((ga) ((BaseActivity) eyevueForgotPasswordActivity).binding).e, null);
            } else {
                EyevueForgotPasswordActivity eyevueForgotPasswordActivity2 = EyevueForgotPasswordActivity.this;
                eyevueForgotPasswordActivity2.showEditError(((ga) ((BaseActivity) eyevueForgotPasswordActivity2).binding).e, EyevueForgotPasswordActivity.this.getString(R.string.eyevue_phone_tips_format_err));
            }
        }

        @Override // defpackage.ld3, android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            EyevueForgotPasswordActivity.this.M = count;
            EyevueForgotPasswordActivity.this.setHighLightButton();
            if (EyevueForgotPasswordActivity.this.M > 0) {
                ((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).F.setVisibility(0);
            } else {
                ((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).F.setVisibility(4);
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
                EyevueForgotPasswordActivity eyevueForgotPasswordActivity = EyevueForgotPasswordActivity.this;
                eyevueForgotPasswordActivity.showEditError(((ga) ((BaseActivity) eyevueForgotPasswordActivity).binding).m, null);
            } else {
                EyevueForgotPasswordActivity eyevueForgotPasswordActivity2 = EyevueForgotPasswordActivity.this;
                eyevueForgotPasswordActivity2.showEditError(((ga) ((BaseActivity) eyevueForgotPasswordActivity2).binding).m, EyevueForgotPasswordActivity.this.getString(R.string.eyevue_sms_code_tips_format_err));
            }
        }

        @Override // defpackage.ld3, android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            super.onTextChanged(s, start, before, count);
            EyevueForgotPasswordActivity.this.Q = count;
            EyevueForgotPasswordActivity.this.setHighLightButton();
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
                EyevueForgotPasswordActivity eyevueForgotPasswordActivity = EyevueForgotPasswordActivity.this;
                eyevueForgotPasswordActivity.showEditError(((ga) ((BaseActivity) eyevueForgotPasswordActivity).binding).f, null);
                return;
            }
            if (!zCheckPassword && string.length() > 12) {
                EyevueForgotPasswordActivity eyevueForgotPasswordActivity2 = EyevueForgotPasswordActivity.this;
                eyevueForgotPasswordActivity2.showEditError(((ga) ((BaseActivity) eyevueForgotPasswordActivity2).binding).f, EyevueForgotPasswordActivity.this.getString(R.string.eyevue_password_tips_format_err));
            } else if (!zCheckPassword && string.length() > 6 && string.length() < 12) {
                EyevueForgotPasswordActivity eyevueForgotPasswordActivity3 = EyevueForgotPasswordActivity.this;
                eyevueForgotPasswordActivity3.showEditError(((ga) ((BaseActivity) eyevueForgotPasswordActivity3).binding).f, EyevueForgotPasswordActivity.this.getString(R.string.eyevue_input_password_tips));
            } else {
                if (((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).d.getText().toString().trim().equals(((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).f.getText().toString().trim())) {
                    return;
                }
                EyevueForgotPasswordActivity eyevueForgotPasswordActivity4 = EyevueForgotPasswordActivity.this;
                eyevueForgotPasswordActivity4.showEditError(((ga) ((BaseActivity) eyevueForgotPasswordActivity4).binding).f, EyevueForgotPasswordActivity.this.getString(R.string.eyevue_verify_same));
            }
        }

        @Override // defpackage.ld3, android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            EyevueForgotPasswordActivity.this.Y = count;
            EyevueForgotPasswordActivity.this.setHighLightButton();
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
                EyevueForgotPasswordActivity eyevueForgotPasswordActivity = EyevueForgotPasswordActivity.this;
                eyevueForgotPasswordActivity.showEditError(((ga) ((BaseActivity) eyevueForgotPasswordActivity).binding).d, null);
                return;
            }
            if (!zCheckPassword && string.length() > 12) {
                EyevueForgotPasswordActivity eyevueForgotPasswordActivity2 = EyevueForgotPasswordActivity.this;
                eyevueForgotPasswordActivity2.showEditError(((ga) ((BaseActivity) eyevueForgotPasswordActivity2).binding).d, EyevueForgotPasswordActivity.this.getString(R.string.eyevue_password_tips_format_err));
            } else if (!zCheckPassword && string.length() > 6 && string.length() < 12) {
                EyevueForgotPasswordActivity eyevueForgotPasswordActivity3 = EyevueForgotPasswordActivity.this;
                eyevueForgotPasswordActivity3.showEditError(((ga) ((BaseActivity) eyevueForgotPasswordActivity3).binding).d, EyevueForgotPasswordActivity.this.getString(R.string.eyevue_input_password_tips));
            } else {
                if (((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).d.getText().toString().trim().equals(((ga) ((BaseActivity) EyevueForgotPasswordActivity.this).binding).f.getText().toString().trim())) {
                    return;
                }
                EyevueForgotPasswordActivity eyevueForgotPasswordActivity4 = EyevueForgotPasswordActivity.this;
                eyevueForgotPasswordActivity4.showEditError(((ga) ((BaseActivity) eyevueForgotPasswordActivity4).binding).f, EyevueForgotPasswordActivity.this.getString(R.string.eyevue_verify_same));
            }
        }

        @Override // defpackage.ld3, android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            EyevueForgotPasswordActivity.this.g1 = count;
            EyevueForgotPasswordActivity.this.setHighLightButton();
        }
    }

    private void handleSendSmsCodeClick() {
        String strTrim = ((ga) this.binding).e.getText().toString().trim();
        if (!ye6.checkEmail(strTrim)) {
            wdg.showToastShort(getString(R.string.eyevue_phone_tips_format_err));
            return;
        }
        SmsCounter smsCounter = this.e;
        if (smsCounter == null || smsCounter.getOp() == 0) {
            this.c.requestData(strTrim);
            startCountDownActual();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        handleSendSmsCodeClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(View view) {
        T t = this.binding;
        if (view == ((ga) t).C) {
            finish();
            return;
        }
        if (view == ((ga) t).L) {
            this.a = !this.a;
            updateNewEditPwdState();
            return;
        }
        if (view == ((ga) t).H) {
            this.b = !this.b;
            updateConfirmEditPwdState();
            return;
        }
        if (view != ((ga) t).b) {
            if (view == ((ga) t).F) {
                ((ga) t).e.setText("");
                return;
            }
            return;
        }
        String strTrim = ((ga) t).e.getText().toString().trim();
        String strTrim2 = ((ga) this.binding).m.getText().toString().trim();
        String strTrim3 = ((ga) this.binding).f.getText().toString().trim();
        String strTrim4 = ((ga) this.binding).d.getText().toString().trim();
        if (!ye6.checkEmail(strTrim) || TextUtils.isEmpty(strTrim2) || TextUtils.isEmpty(strTrim3) || TextUtils.isEmpty(strTrim4)) {
            return;
        }
        UserBean userBean = new UserBean();
        userBean.setEmail(strTrim);
        userBean.setCode(strTrim2);
        userBean.setPassword(strTrim4);
        this.d.requestData(userBean);
        if (this.f == null) {
            this.f = new eoh(this);
        }
        this.f.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setHighLightButton() {
        if (this.H <= 0 || this.g1 <= 0 || this.M <= 0 || this.Y <= 0 || this.Q <= 0) {
            ((ga) this.binding).b.setBackgroundResource(R.drawable.bg_btn_main);
            ((ga) this.binding).b.setTextColor(getColor(R.color.color_voice_notes_text));
        } else {
            ((ga) this.binding).b.setBackgroundResource(R.drawable.bg_btn_main_base_purple);
            ((ga) this.binding).b.setTextColor(getColor(R.color.black));
        }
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
            ((ga) this.binding).X.setText(getString(R.string.eyevue_send_verification_code));
            ((ga) this.binding).X.setEnabled(true);
            return;
        }
        if (op == 1) {
            ((ga) this.binding).X.setTextColor(getResources().getColor(R.color.base_blue));
            ((ga) this.binding).X.setEnabled(false);
            String str = Math.round(counter.getTime()) + w32.h;
            StringBuilder sb = new StringBuilder();
            sb.append("-onCountDown- timeFormat = ");
            sb.append(str);
            ((ga) this.binding).X.setText(getString(R.string.eyevue_resend_sms_code, str));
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

    private void updateConfirmEditPwdState() {
        if (this.b) {
            ((ga) this.binding).H.setImageResource(R.drawable.ic_password_eye_close);
            ((ga) this.binding).d.setTransformationMethod(PasswordTransformationMethod.getInstance());
        } else {
            ((ga) this.binding).H.setImageResource(R.drawable.ic_password_eye_open);
            ((ga) this.binding).d.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
        }
        Editable text = ((ga) this.binding).d.getText();
        if (text != null) {
            Selection.setSelection(text, text.length());
        }
    }

    private void updateNewEditPwdState() {
        if (this.a) {
            ((ga) this.binding).L.setImageResource(R.drawable.ic_password_eye_close);
            ((ga) this.binding).f.setTransformationMethod(PasswordTransformationMethod.getInstance());
        } else {
            ((ga) this.binding).L.setImageResource(R.drawable.ic_password_eye_open);
            ((ga) this.binding).f.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
        }
        Editable text = ((ga) this.binding).f.getText();
        if (text != null) {
            Selection.setSelection(text, text.length());
        }
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public ga getViewBinding() {
        return ga.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initVariables() {
        super.initVariables();
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        String string = intent.getExtras().getString("email");
        this.C = string;
        if (TextUtils.isEmpty(string)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("email =");
        sb.append(this.C);
        ((ga) this.binding).e.setText(this.C);
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
        this.c = new fq4(this);
        this.d = new zk5(this);
        ((ga) this.binding).F.setOnClickListener(this.i1);
        ((ga) this.binding).C.setOnClickListener(this.i1);
        ((ga) this.binding).e.addTextChangedListener(this.N);
        ((ga) this.binding).e.setOnFocusChangeListener(this.F);
        ((ga) this.binding).m.addTextChangedListener(this.X);
        ((ga) this.binding).m.setOnFocusChangeListener(this.F);
        ((ga) this.binding).f.addTextChangedListener(this.Z);
        ((ga) this.binding).f.setOnFocusChangeListener(this.F);
        ((ga) this.binding).d.addTextChangedListener(this.h1);
        ((ga) this.binding).d.setOnFocusChangeListener(this.F);
        ((ga) this.binding).f.setOnClickListener(this.i1);
        ((ga) this.binding).d.setOnClickListener(this.i1);
        ((ga) this.binding).f.addTextChangedListener(this.L);
        ((ga) this.binding).d.addTextChangedListener(this.L);
        ((ga) this.binding).b.setOnClickListener(this.i1);
        ((ga) this.binding).L.setOnClickListener(this.i1);
        ((ga) this.binding).H.setOnClickListener(this.i1);
        ((ga) this.binding).X.setOnClickListener(new View.OnClickListener() { // from class: eb5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        updateNewEditPwdState();
        updateConfirmEditPwdState();
    }

    @Override // u69.d
    public void onGetDataFail(String msg) {
        eoh eohVar = this.f;
        if (eohVar != null) {
            eohVar.dismiss();
        }
        if (TextUtils.isEmpty(msg)) {
            return;
        }
        wdg.showToastShort(msg);
    }

    @Override // u69.b
    public void onGetDataSuccess(String status, boolean isCache, boolean isRefresh) {
        showSmsCounterUI(new SmsCounter(3, 0));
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
    }

    @Override // u69.d
    public void onGetDataSuccess(String s) {
        eoh eohVar = this.f;
        if (eohVar != null) {
            eohVar.dismiss();
        }
        if (s.equals("200")) {
            wdg.showToastLong(R.string.eyevue_update_password_success);
            startActivity(new Intent(this, (Class<?>) EyevueLoginActivity.class));
        }
    }

    @Override // u69.b
    public void onGetDataFail() {
        showSmsCounterUI(new SmsCounter(4, 0));
    }
}
