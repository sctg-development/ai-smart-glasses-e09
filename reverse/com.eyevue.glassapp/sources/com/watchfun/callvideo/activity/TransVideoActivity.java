package com.watchfun.callvideo.activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.blankj.utilcode.util.NetworkUtils;
import com.watchfun.base.BaseActivity;
import com.watchfun.callvideo.base.BaseCallActivity;
import com.watchfun.transcommon.R;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.bean.callvideo.VideoTalkAppParamVO;
import com.watchfun.transcommon.bean.callvideo.VideoTalkBean;
import com.watchfun.transcommon.dialog.CustomLoadingDialog;
import com.watchfun.transcommon.enunmode.TransActionEnumMode;
import com.watchfun.transcommon.selectlau.SelectTransActivity;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.transcommon.utils.AppUtils;
import defpackage.dpg;
import defpackage.kxd;
import defpackage.ld;
import defpackage.qdh;
import defpackage.vdg;
import defpackage.wdh;
import defpackage.ydh;

/* JADX INFO: loaded from: classes5.dex */
public class TransVideoActivity extends BaseActivity<ld> implements wdh.b {
    public CustomLoadingDialog C;
    public TransLanguageData a;
    public TransLanguageData b;
    public final int c = 0;
    public final int d = 1;
    public int e = 0;
    public ydh f;
    public String m;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TransVideoActivity.this.startToSelectTransActivity(((ld) ((BaseActivity) TransVideoActivity.this).binding).e.getText().toString(), ((ld) ((BaseActivity) TransVideoActivity.this).binding).m.getText().toString(), 1);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TransVideoActivity.this.startToSelectTransActivity(((ld) ((BaseActivity) TransVideoActivity.this).binding).m.getText().toString(), ((ld) ((BaseActivity) TransVideoActivity.this).binding).e.getText().toString(), 2);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            TransVideoActivity.this.finish();
        }
    }

    private void initLanguage() {
        TransLanguageData transLanguageData = AppUtils.getTransLanguageData(kxd.getInstance().getString(kxd.b.k1));
        this.a = transLanguageData;
        if (transLanguageData != null) {
            ((ld) this.binding).e.setText(AiLangUtil.getValue(this, transLanguageData.getKeyName()));
        } else {
            TransLanguageData transLanguageData2 = new TransLanguageData();
            this.a = transLanguageData2;
            transLanguageData2.setTransId(1);
            this.a.setDefaultName("中文");
            this.a.setSelect(true);
            this.a.setVoiceName("xiaoyan");
            this.a.setIatLanguage("zh-CN");
            this.a.setLangKey("cn");
            this.a.setKeyName("zh_name");
            this.a.setUseMicTTS(true);
            ((ld) this.binding).e.setText(R.string.ai_trans_zh);
            kxd.getInstance().putString(kxd.b.k1, TransLanguageData.toJson(this.a));
        }
        TransLanguageData transLanguageData3 = AppUtils.getTransLanguageData(kxd.getInstance().getString(kxd.b.l1));
        this.b = transLanguageData3;
        if (transLanguageData3 != null) {
            ((ld) this.binding).m.setText(AiLangUtil.getValue(this, transLanguageData3.getKeyName()));
            return;
        }
        TransLanguageData transLanguageData4 = new TransLanguageData();
        this.b = transLanguageData4;
        transLanguageData4.setTransId(2);
        this.b.setDefaultName("English");
        this.b.setSelect(true);
        this.b.setVoiceName("catherine");
        this.b.setIatLanguage("en-US");
        this.b.setLangKey(dpg.c);
        this.b.setKeyName("en_name");
        this.b.setUseMicTTS(true);
        kxd.getInstance().putString(kxd.b.l1, TransLanguageData.toJson(this.b));
        ((ld) this.binding).m.setText(R.string.ai_trans_en);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        if (!NetworkUtils.isConnected()) {
            vdg.showToastShort(getString(R.string.loading_no_net_view_text_hint));
            return;
        }
        if (this.e == 0) {
            this.m = "video";
        } else {
            this.m = "audio";
        }
        this.f.loadData(new VideoTalkBean(qdh.getInstance().getUserID(), qdh.getInstance().getRoomID(), qdh.getInstance().getPublishStreamID(), this.m, "1.0.0", this.a.getIatLanguage(), this.b.getIatLanguage()));
        showLoadingDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        ((ld) this.binding).c.setBackgroundResource(R.drawable.bg_selected_purple_10_shape);
        ((ld) this.binding).b.setBackgroundColor(0);
        this.e = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$2(View view) {
        ((ld) this.binding).c.setBackgroundColor(0);
        ((ld) this.binding).b.setBackgroundResource(R.drawable.bg_selected_purple_10_shape);
        this.e = 1;
    }

    private void setStartBarUtil() {
        com.watchfun.theme.a.setStatusBarDark(this, kxd.getInstance().getBoolean("THEME_DARK", false), true, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startToSelectTransActivity(String str, String str2, int i) {
        Intent intent = new Intent(this, (Class<?>) SelectTransActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString(SelectTransActivity.KEY_TITLE, str);
        bundle.putString(SelectTransActivity.KEY_OTHER_TITLE, str2);
        bundle.putInt(SelectTransActivity.KEY_TYPE, i);
        bundle.putInt(SelectTransActivity.KEY_ACTION_TYPE, TransActionEnumMode.VIDEO_AUDIO_TYPE.getCode());
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public void dismissLoadingDialog() {
        CustomLoadingDialog customLoadingDialog = this.C;
        if (customLoadingDialog != null) {
            customLoadingDialog.dismiss();
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initData() {
        super.initData();
        qdh.getInstance().initEngine();
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        setStartBarUtil();
        this.f = new ydh(this);
        ((ld) this.binding).L.setText(getString(R.string.trans_video_or_audio_tip));
        ((ld) this.binding).f.setOnClickListener(new View.OnClickListener() { // from class: gmg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        ((ld) this.binding).C.setOnClickListener(new View.OnClickListener() { // from class: hmg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$1(view);
            }
        });
        ((ld) this.binding).d.setOnClickListener(new View.OnClickListener() { // from class: img
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$2(view);
            }
        });
        ((ld) this.binding).e.setOnClickListener(new a());
        ((ld) this.binding).m.setOnClickListener(new b());
        ((ld) this.binding).F.setOnClickListener(new c());
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public ld getViewBinding() {
        return ld.inflate(getLayoutInflater());
    }

    @Override // wdh.b
    public void loadFail(int i, String str) {
        dismissLoadingDialog();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (isFinishing()) {
            qdh.getInstance().destroyEngine();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        initLanguage();
    }

    @Override // wdh.b
    public void setDataSuccess(VideoTalkAppParamVO videoTalkAppParamVO, boolean z) {
        dismissLoadingDialog();
        if (TextUtils.isEmpty(videoTalkAppParamVO.getHostUrl())) {
            return;
        }
        Intent intent = new Intent(getApplicationContext(), (Class<?>) VideoChatActivity.class);
        if (this.e == 0) {
            intent.putExtra(BaseCallActivity.w1, "video");
        } else {
            intent.putExtra(BaseCallActivity.w1, "audio");
        }
        intent.putExtra(BaseCallActivity.x1, videoTalkAppParamVO.getHostUrl());
        vdg.showToastShort(getString(R.string.string_copy));
        startActivity(intent);
    }

    public void showLoadingDialog() {
        if (this.C == null) {
            this.C = new CustomLoadingDialog(this);
        }
        this.C.show();
    }
}
