package com.eyevue.glassapp.view.translate.text;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.blankj.utilcode.util.ToastUtils;
import com.eyevue.common.R;
import com.eyevue.common.presenter.trans.GptAiTextToAudioPresenter;
import com.eyevue.common.presenter.trans.GptTransPresenter;
import com.eyevue.glassapp.utils.TransLangUtil;
import com.google.gson.Gson;
import com.watchfun.base.BaseActivity;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.bean.ai.LangLau;
import com.watchfun.transcommon.selectlau.SelectTransActivity;
import defpackage.bd9;
import defpackage.doh;
import defpackage.dpg;
import defpackage.hd;
import defpackage.kxd;
import defpackage.n8e;
import defpackage.p5f;
import defpackage.rc4;
import defpackage.rk;
import defpackage.vdg;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public class TextTranslateActivity extends BaseActivity<hd> implements rk.d, rk.b {
    public static final String F = "woke_language_from_two_ear_news";
    public static final String H = "woke_language_to_two_ear_news";
    public doh C;
    public TransLanguageData a;
    public TransLanguageData b;
    public String c;
    public String d;
    public GptTransPresenter e;
    public AudioManager f;
    public GptAiTextToAudioPresenter m;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (TextUtils.isEmpty(((hd) ((BaseActivity) TextTranslateActivity.this).binding).Y.getText().toString())) {
                vdg.showToastShort(TextTranslateActivity.this.getApplicationContext(), R.string.tip_content_is_empty);
                return;
            }
            com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
            TextTranslateActivity.this.showLoadingView();
            TextTranslateActivity.this.e.refreshData(TextTranslateActivity.this.getApplicationContext(), ((hd) ((BaseActivity) TextTranslateActivity.this).binding).Y.getText().toString().replace("\n", ""), TextTranslateActivity.this.b.getIatLanguage(), TextTranslateActivity.this.a.getIatLanguage());
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            ((ClipboardManager) TextTranslateActivity.this.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("trans", ((hd) ((BaseActivity) TextTranslateActivity.this).binding).Z.getText().toString()));
            vdg.showToastShort(TextTranslateActivity.this.getApplicationContext(), R.string.label_cpoy_text_success);
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
            File file = new File(TextTranslateActivity.this.getFilesDir().getAbsolutePath() + rc4.b + bd9.stringToMD5(((hd) ((BaseActivity) TextTranslateActivity.this).binding).Z.getText().toString() + TextTranslateActivity.this.b.getIatLanguage()) + ".mp3");
            if (file.exists() && file.length() != 0) {
                if (file.length() != 0) {
                    TextTranslateActivity.this.playFile(file);
                }
            } else {
                try {
                    TextTranslateActivity.this.showLoadingView();
                    file.createNewFile();
                    TextTranslateActivity textTranslateActivity = TextTranslateActivity.this;
                    textTranslateActivity.startTTS(((hd) ((BaseActivity) textTranslateActivity).binding).Z.getText().toString(), TextTranslateActivity.this.b.getIatLanguage(), file.getAbsolutePath());
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TextTranslateActivity textTranslateActivity = TextTranslateActivity.this;
            textTranslateActivity.startSelectTransActivity(((hd) ((BaseActivity) textTranslateActivity).binding).b.getText().toString(), ((hd) ((BaseActivity) TextTranslateActivity.this).binding).c.getText().toString(), 1, 3);
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TextTranslateActivity.this.exchangeLanguage();
            ((hd) ((BaseActivity) TextTranslateActivity.this).binding).b.setText(TransLangUtil.getValue(TextTranslateActivity.this.getApplicationContext(), TextTranslateActivity.this.a.getKeyName()));
            ((hd) ((BaseActivity) TextTranslateActivity.this).binding).c.setText(TransLangUtil.getValue(TextTranslateActivity.this.getApplicationContext(), TextTranslateActivity.this.b.getKeyName()));
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TextTranslateActivity textTranslateActivity = TextTranslateActivity.this;
            textTranslateActivity.startSelectTransActivity(((hd) ((BaseActivity) textTranslateActivity).binding).c.getText().toString(), ((hd) ((BaseActivity) TextTranslateActivity.this).binding).b.getText().toString(), 2, 3);
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            ((hd) ((BaseActivity) TextTranslateActivity.this).binding).Z.setText("");
            ((hd) ((BaseActivity) TextTranslateActivity.this).binding).M.setVisibility(8);
            com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
        }
    }

    private static TransLanguageData getTransLanguageData(String text) {
        if (TextUtils.isEmpty(text)) {
            return null;
        }
        return (TransLanguageData) new Gson().fromJson(text, TransLanguageData.class);
    }

    private void initLanguage(String spKeyFrom, String spKeyTo) {
        TransLanguageData transLanguageData = getTransLanguageData(kxd.getInstance().getString(spKeyFrom));
        this.a = transLanguageData;
        if (transLanguageData != null) {
            initFromLanguageView(transLanguageData);
        } else {
            this.a = new TransLanguageData();
            LangLau langLau = new LangLau();
            langLau.setEn("Chinese");
            langLau.setZh("中文");
            this.a.setTransId(1);
            this.a.setDefaultName("中文");
            this.a.setSelect(true);
            this.a.setVoiceName("xiaoyan");
            this.a.setIatLanguage("zh-CN");
            this.a.setLangKey("cn");
            this.a.setKeyName("zh_name");
            this.a.setUseMicTTS(true);
            kxd.getInstance().putString(spKeyFrom, TransLanguageData.toJson(this.a));
            initFromLanguageView(this.a);
        }
        TransLanguageData transLanguageData2 = getTransLanguageData(kxd.getInstance().getString(spKeyTo));
        this.b = transLanguageData2;
        if (transLanguageData2 != null) {
            initToLanguageView(transLanguageData2);
            return;
        }
        this.b = new TransLanguageData();
        LangLau langLau2 = new LangLau();
        langLau2.setEn("English");
        langLau2.setZh("英语");
        this.b.setTransId(2);
        this.b.setDefaultName("English");
        this.b.setSelect(true);
        this.b.setVoiceName("catherine");
        this.b.setIatLanguage("en-US");
        this.b.setLangKey(dpg.c);
        this.b.setKeyName("en_name");
        this.b.setUseMicTTS(true);
        kxd.getInstance().putString(spKeyTo, TransLanguageData.toJson(this.b));
        initToLanguageView(this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        finish();
    }

    public void dismissLoadingView() {
        doh dohVar = this.C;
        if (dohVar != null) {
            dohVar.dismiss();
        }
    }

    public void exchangeLanguage() {
        this.a = getTransLanguageData(kxd.getInstance().getString(this.c));
        this.b = getTransLanguageData(kxd.getInstance().getString(this.d));
        kxd.getInstance().putString(this.d, TransLanguageData.toJson(this.a));
        kxd.getInstance().putString(this.c, TransLanguageData.toJson(this.b));
        this.a = getTransLanguageData(kxd.getInstance().getString(this.c));
        this.b = getTransLanguageData(kxd.getInstance().getString(this.d));
    }

    public void initFromLanguageView(TransLanguageData fromLanguageData) {
        ((hd) this.binding).b.setText(TransLangUtil.getValue(this, fromLanguageData.getKeyName()));
    }

    public void initToLanguageView(TransLanguageData toLanguageData) {
        ((hd) this.binding).c.setText(TransLangUtil.getValue(this, toLanguageData.getKeyName()));
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        ((hd) this.binding).Z.setMaxHeight((n8e.getScreenHeight() - p5f.dp2px(250.0f)) / 2);
        ((hd) this.binding).Y.setMaxHeight((n8e.getScreenHeight() - p5f.dp2px(250.0f)) / 2);
        ((hd) this.binding).d.setOnClickListener(new View.OnClickListener() { // from class: y6g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        ((hd) this.binding).m.setOnClickListener(new a());
        ((hd) this.binding).f.setOnClickListener(new b());
        ((hd) this.binding).C.setOnClickListener(new c());
        ((hd) this.binding).b.setOnClickListener(new d());
        ((hd) this.binding).e.setOnClickListener(new e());
        ((hd) this.binding).c.setOnClickListener(new f());
        ((hd) this.binding).X.setOnClickListener(new g());
    }

    @Override // rk.b
    public void loadAudioFail() {
        dismissLoadingView();
        ToastUtils.showShort(getString(R.string.eyevue_loading_no_net_view_text_hint));
    }

    @Override // rk.b
    public void loadAudioListSuccess(File responseData) {
        dismissLoadingView();
        playFile(responseData);
    }

    @Override // com.watchfun.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.e = new GptTransPresenter(this);
        this.m = new GptAiTextToAudioPresenter(this);
        this.f = (AudioManager) getSystemService("audio");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.c = "woke_language_from_two_ear_news";
        this.d = "woke_language_to_two_ear_news";
        initLanguage("woke_language_from_two_ear_news", "woke_language_to_two_ear_news");
    }

    public void playFile(File file) {
        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().playAudioFile(this.f, file, 1);
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public hd getViewBinding() {
        return hd.inflate(getLayoutInflater());
    }

    public void showLoadingView() {
        if (this.C == null) {
            this.C = new doh(this);
        }
        this.C.show();
    }

    public void startSelectTransActivity(String strFrom, String strTo, int type, int actionType) {
        Intent intent = new Intent(this, (Class<?>) SelectTransActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString(SelectTransActivity.KEY_TITLE, strFrom);
        bundle.putString(SelectTransActivity.KEY_OTHER_TITLE, strTo);
        bundle.putInt(SelectTransActivity.KEY_TYPE, type);
        bundle.putInt(SelectTransActivity.KEY_ACTION_TYPE, actionType);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    public void startTTS(String text, String language, String voicePath) {
        GptAiTextToAudioPresenter gptAiTextToAudioPresenter = this.m;
        if (gptAiTextToAudioPresenter != null) {
            gptAiTextToAudioPresenter.refreshData(this, text, language, voicePath);
        }
    }

    @Override // rk.d
    public void transFail() {
        dismissLoadingView();
        ToastUtils.showShort(getString(R.string.eyevue_loading_no_net_view_text_hint));
    }

    @Override // rk.d
    public void transSuccess(String responseData, boolean hasMore, boolean isCache, boolean isRefresh, int postion) {
        dismissLoadingView();
        ((hd) this.binding).Z.setText(responseData);
        ((hd) this.binding).M.setVisibility(0);
    }
}
