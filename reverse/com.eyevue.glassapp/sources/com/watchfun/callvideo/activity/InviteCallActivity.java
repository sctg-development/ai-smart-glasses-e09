package com.watchfun.callvideo.activity;

import android.content.Intent;
import android.view.View;
import com.blankj.utilcode.util.NetworkUtils;
import com.watchfun.base.BaseActivity;
import com.watchfun.callvideo.base.BaseCallActivity;
import com.watchfun.callvideo.bean.CallAnswerBean;
import com.watchfun.callvideo.bean.CallInviteBean;
import com.watchfun.transcommon.R;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.transcommon.utils.AppUtils;
import defpackage.d07;
import defpackage.dpg;
import defpackage.hb;
import defpackage.kxd;
import defpackage.qdh;
import defpackage.u33;
import defpackage.vdg;

/* JADX INFO: loaded from: classes5.dex */
public class InviteCallActivity extends BaseActivity<hb> {
    public static String e = "call_info";
    public String a;
    public TransLanguageData b;
    public TransLanguageData c;
    public CallInviteBean d;

    public class a implements qdh.g {
        public a() {
        }

        @Override // qdh.g
        public void onCancelCall() {
            InviteCallActivity.this.finish();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InviteCallActivity.this.callAccept();
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            InviteCallActivity.this.callReject();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callAccept() {
        if (!NetworkUtils.isConnected()) {
            vdg.showToastShort(getString(R.string.loading_no_net_view_text_hint));
            return;
        }
        qdh.getInstance().sendMessageToOtherUser(d07.toJson(new CallAnswerBean("1", qdh.s)));
        Intent intent = new Intent(getApplicationContext(), (Class<?>) VideoChatActivity.class);
        intent.putExtra(BaseCallActivity.s1, this.d.getLanguage());
        intent.putExtra(BaseCallActivity.w1, this.d.getType());
        intent.putExtra(BaseCallActivity.t1, this.d.getTargetLanguage());
        intent.putExtra(BaseCallActivity.u1, this.d.getStreamID());
        intent.putExtra(BaseCallActivity.v1, true);
        startActivity(intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callReject() {
        qdh.getInstance().sendMessageToOtherUser(d07.toJson(new CallAnswerBean(u33.l, qdh.s)));
        finish();
    }

    private void initLanguage() {
        TransLanguageData languageDataByCode = AiLangUtil.getLanguageDataByCode(this, this.d.getLanguage());
        this.b = languageDataByCode;
        if (languageDataByCode == null) {
            this.b = AppUtils.getTransLanguageData(kxd.getInstance().getString(kxd.b.k1));
        }
        TransLanguageData transLanguageData = this.b;
        if (transLanguageData != null) {
            ((hb) this.binding).c.setText(AiLangUtil.getValue(this, transLanguageData.getKeyName()));
        } else {
            TransLanguageData transLanguageData2 = new TransLanguageData();
            this.b = transLanguageData2;
            transLanguageData2.setTransId(1);
            this.b.setDefaultName("中文");
            this.b.setSelect(true);
            this.b.setVoiceName("xiaoyan");
            this.b.setIatLanguage("zh-CN");
            this.b.setLangKey("cn");
            this.b.setUseMicTTS(true);
            this.b.setKeyName("zh_name");
            ((hb) this.binding).c.setText(R.string.ai_trans_zh);
            kxd.getInstance().putString(kxd.b.k1, TransLanguageData.toJson(this.b));
        }
        TransLanguageData languageDataByCode2 = AiLangUtil.getLanguageDataByCode(this, this.d.getTargetLanguage());
        this.c = languageDataByCode2;
        if (languageDataByCode2 == null) {
            this.c = AppUtils.getTransLanguageData(kxd.getInstance().getString(kxd.b.l1));
        }
        TransLanguageData transLanguageData3 = this.c;
        if (transLanguageData3 != null) {
            ((hb) this.binding).e.setText(AiLangUtil.getValue(this, transLanguageData3.getKeyName()));
            return;
        }
        TransLanguageData transLanguageData4 = new TransLanguageData();
        this.c = transLanguageData4;
        transLanguageData4.setTransId(2);
        this.c.setDefaultName("English");
        this.c.setSelect(true);
        this.c.setVoiceName("catherine");
        this.c.setIatLanguage("en-US");
        this.c.setLangKey(dpg.c);
        this.c.setKeyName("en_name");
        this.c.setUseMicTTS(true);
        kxd.getInstance().putString(kxd.b.l1, TransLanguageData.toJson(this.c));
        ((hb) this.binding).e.setText(R.string.ai_trans_en);
    }

    private void setStartBarUtil() {
        com.watchfun.theme.a.setStatusBarDark(this, kxd.getInstance().getBoolean("THEME_DARK", false), true, false);
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public hb getViewBinding() {
        return hb.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initData() {
        super.initData();
        String stringExtra = getIntent().getStringExtra(e);
        this.a = stringExtra;
        CallInviteBean callInviteBean = (CallInviteBean) d07.fromJson(stringExtra, CallInviteBean.class);
        this.d = callInviteBean;
        if (callInviteBean != null && callInviteBean.getType().equals("video")) {
            ((hb) this.binding).C.setVisibility(0);
            ((hb) this.binding).H.setText(getString(R.string.string_invite_video_tip));
        }
        initLanguage();
        qdh.getInstance().setOnInviteCallCallBack(new a());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        setStartBarUtil();
        ((hb) this.binding).b.setOnClickListener(new b());
        ((hb) this.binding).d.setOnClickListener(new c());
    }
}
