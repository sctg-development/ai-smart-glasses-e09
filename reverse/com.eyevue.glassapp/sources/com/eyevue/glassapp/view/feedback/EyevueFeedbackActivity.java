package com.eyevue.glassapp.view.feedback;

import android.app.Activity;
import android.content.Intent;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import com.eyevue.common.R;
import com.eyevue.common.bean.feedback.FeedbackTypeBean;
import com.eyevue.common.bean.feedback.SaveFeedbackBean;
import com.watchfun.base.BaseActivity;
import defpackage.bf5;
import defpackage.fa;
import defpackage.l1b;
import defpackage.ld3;
import defpackage.wdg;
import defpackage.xe5;
import defpackage.zn0;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueFeedbackActivity extends BaseActivity<fa> implements xe5.b {
    public static final int d = 136;
    public static final String e = "problem_type";
    public FeedbackTypeBean a;
    public bf5 b;
    public TextWatcher c = new b();

    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            ((fa) ((BaseActivity) EyevueFeedbackActivity.this).binding).b.setEnabled(!TextUtils.isEmpty(((fa) ((BaseActivity) EyevueFeedbackActivity.this).binding).f.getText().toString().trim()));
            if (s.length() > 100) {
                ((fa) ((BaseActivity) EyevueFeedbackActivity.this).binding).e.setFocusable(false);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }
    }

    public class b extends ld3 {
        public b() {
        }

        @Override // defpackage.ld3, android.text.TextWatcher
        public void afterTextChanged(Editable s) {
            super.afterTextChanged(s);
            ((fa) ((BaseActivity) EyevueFeedbackActivity.this).binding).b.setEnabled(!TextUtils.isEmpty(((fa) ((BaseActivity) EyevueFeedbackActivity.this).binding).f.getText().toString().trim()));
        }
    }

    private void handleSubmitClick() {
        if (this.a == null) {
            wdg.showToastShort(getString(R.string.eyevue_select_feedback_type));
            return;
        }
        if (TextUtils.isEmpty(((fa) this.binding).e.getText().toString())) {
            wdg.showToastShort(getString(R.string.eyevue_feedback_comment));
            return;
        }
        if (TextUtils.isEmpty(((fa) this.binding).c.getText().toString())) {
            wdg.showToastShort(getString(R.string.eyevue_feedback_contact));
            return;
        }
        if (!isMobilePhoneNumber(((fa) this.binding).c.getText().toString()) && !isValidateEmail(((fa) this.binding).c.getText().toString())) {
            wdg.showToastShort(getString(R.string.string_please_correct_contact));
            return;
        }
        SaveFeedbackBean saveFeedbackBean = new SaveFeedbackBean();
        saveFeedbackBean.setContent(((fa) this.binding).e.getText().toString());
        saveFeedbackBean.setType(this.a.getType());
        saveFeedbackBean.setContactInfo(((fa) this.binding).c.getText().toString());
        this.b.requestData(saveFeedbackBean);
    }

    public static boolean isMobilePhoneNumber(String str) {
        if (str == null || str.length() != 11) {
            return false;
        }
        return Pattern.compile("^(13[0-9]|14[5-9]|15[0-35-9]|16[6-7]|17[1-8]|18[0-9]|19[135689])\\d{8}$").matcher(str).matches();
    }

    public static boolean isValidateEmail(String str) {
        if (str == null) {
            return false;
        }
        return Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,4}$").matcher(str).matches();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        toFeedBackTypeActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        handleSubmitClick();
    }

    private void toFeedBackTypeActivity() {
        startActivityForResult(new Intent(this, (Class<?>) EyevueSelectFeedbackTypeActivity.class), 136);
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
        this.b = new bf5(this);
        ((fa) this.binding).m.setTitle(R.string.me_feedback, this);
        ((fa) this.binding).m.hideBottomLine();
        ((fa) this.binding).f.addTextChangedListener(this.c);
        ((fa) this.binding).e.addTextChangedListener(new a());
        ((fa) this.binding).L.setOnClickListener(new View.OnClickListener() { // from class: bb5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        ((fa) this.binding).b.setOnClickListener(new View.OnClickListener() { // from class: cb5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$1(view);
            }
        });
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public fa getViewBinding() {
        return fa.inflate(getLayoutInflater());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, @l1b Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == -1 && data != null && requestCode == 136) {
            FeedbackTypeBean feedbackTypeBean = (FeedbackTypeBean) data.getSerializableExtra(e);
            this.a = feedbackTypeBean;
            ((fa) this.binding).f.setText(feedbackTypeBean.getLabel());
            ((fa) this.binding).f.setTextColor(getResources().getColor(R.color.base_purple, null));
        }
    }

    @Override // xe5.b
    public void onGetDataFail(int code, String msg) {
        wdg.showToastShort(this, R.string.eyevue_feedback_submit_fail);
    }

    @Override // xe5.b
    public void onGetDataSuccess(String status, boolean isCache, boolean isRefresh) {
        Log.i("aaaaaaaa", "status =");
        wdg.showToastShort(this, R.string.eyevue_feedback_submit_success);
        finish();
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
}
