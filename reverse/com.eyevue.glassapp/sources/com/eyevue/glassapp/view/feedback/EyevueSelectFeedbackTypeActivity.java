package com.eyevue.glassapp.view.feedback;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.eyevue.common.R;
import com.eyevue.common.bean.feedback.FeedbackTypeBean;
import com.watchfun.base.BaseActivity;
import defpackage.ef5;
import defpackage.eva;
import defpackage.hmb;
import defpackage.nr0;
import defpackage.rc2;
import defpackage.sa;
import defpackage.wdg;
import defpackage.xe5;
import defpackage.zn0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueSelectFeedbackTypeActivity extends BaseActivity<sa> implements xe5.d {
    public ef5 a;
    public List<FeedbackTypeBean> b;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (eva.isNetworkAvailable(EyevueSelectFeedbackTypeActivity.this)) {
                ((sa) ((BaseActivity) EyevueSelectFeedbackTypeActivity.this).binding).b.setVisibility(8);
            } else {
                wdg.showToastShort(EyevueSelectFeedbackTypeActivity.this.getString(R.string.eyevue_loading_no_net_view_text_hint));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(nr0 nr0Var, View view, int i) {
        FeedbackTypeBean item = this.a.getItem(i);
        Intent intent = new Intent();
        intent.putExtra(EyevueFeedbackActivity.e, item);
        setResult(-1, intent);
        finish();
    }

    private void setLocalData() {
        this.b = new ArrayList();
        FeedbackTypeBean feedbackTypeBean = new FeedbackTypeBean();
        feedbackTypeBean.setLabel(getString(R.string.string_feedback_qr));
        feedbackTypeBean.setType("9");
        this.b.add(feedbackTypeBean);
        FeedbackTypeBean feedbackTypeBean2 = new FeedbackTypeBean();
        feedbackTypeBean2.setLabel(getString(R.string.eyevue_feedback_type_one));
        feedbackTypeBean2.setType("7");
        this.b.add(feedbackTypeBean2);
        FeedbackTypeBean feedbackTypeBean3 = new FeedbackTypeBean();
        feedbackTypeBean3.setLabel(getString(R.string.eyevue_feedback_type_two));
        feedbackTypeBean3.setType("8");
        this.b.add(feedbackTypeBean3);
        FeedbackTypeBean feedbackTypeBean4 = new FeedbackTypeBean();
        feedbackTypeBean4.setLabel(getString(R.string.eyevue_feedback_type_three));
        feedbackTypeBean4.setType("1");
        this.b.add(feedbackTypeBean4);
        ((sa) this.binding).b.setVisibility(8);
        ((sa) this.binding).c.setVisibility(0);
        this.a.setList(this.b);
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public sa getViewBinding() {
        return sa.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initData() {
        super.initData();
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        com.watchfun.theme.a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
        if (!eva.isNetworkAvailable(this)) {
            wdg.showToastShort(getString(R.string.eyevue_loading_no_net_view_text_hint));
            ((sa) this.binding).b.setVisibility(0);
        }
        ((sa) this.binding).e.setOnClickListener(new a());
        ((sa) this.binding).d.setTitle(R.string.eyevue_feedback_type, this);
        ((sa) this.binding).d.hideBottomLine();
        this.a = new ef5();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        ((sa) this.binding).c.setLayoutManager(linearLayoutManager);
        ((sa) this.binding).c.setAdapter(this.a);
        this.a.setOnItemClickListener(new hmb() { // from class: hc5
            @Override // defpackage.hmb
            public final void onItemClick(nr0 nr0Var, View view, int i) {
                this.a.lambda$initView$0(nr0Var, view, i);
            }
        });
        setLocalData();
    }

    @Override // xe5.d
    public void onGetDataFail(int code, String msg) {
        setLocalData();
    }

    @Override // xe5.d
    public void onGetDataSuccess(List<FeedbackTypeBean> typeBean, boolean isCache, boolean isRefresh) {
        if (rc2.isEmpty(typeBean)) {
            setLocalData();
            return;
        }
        ((sa) this.binding).b.setVisibility(8);
        ((sa) this.binding).c.setVisibility(0);
        this.a.setList(typeBean);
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
