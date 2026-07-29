package com.eyevue.glassapp.view.translate.textmodel;

import android.view.View;
import com.watchfun.base.BaseActivity;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.transcommon.utils.AppUtils;
import defpackage.dpg;
import defpackage.g9;
import defpackage.kxd;
import defpackage.st2;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueTextTransActivity extends BaseActivity<g9> {
    public TransLanguageData a;
    public TransLanguageData b;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueTextTransActivity.this.finish();
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    private void initLanguage() {
        TransLanguageData transLanguageData = AppUtils.getTransLanguageData(kxd.getInstance().getString(st2.d));
        this.a = transLanguageData;
        if (transLanguageData != null) {
            ((g9) this.binding).d.setText(AiLangUtil.getValue(this, transLanguageData.getKeyName()));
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
            kxd.getInstance().putString(st2.d, TransLanguageData.toJson(this.a));
            ((g9) this.binding).d.setText(AiLangUtil.getValue(this, this.a.getKeyName()));
        }
        TransLanguageData transLanguageData3 = AppUtils.getTransLanguageData(kxd.getInstance().getString(st2.e));
        this.b = transLanguageData3;
        if (transLanguageData3 != null) {
            ((g9) this.binding).m.setText(AiLangUtil.getValue(this, transLanguageData3.getKeyName()));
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
        kxd.getInstance().putString(st2.e, TransLanguageData.toJson(this.b));
        ((g9) this.binding).m.setText(AiLangUtil.getValue(this, this.b.getKeyName()));
    }

    private void setListener() {
        ((g9) this.binding).F.setOnClickListener(new a());
        ((g9) this.binding).d.setOnClickListener(new b());
        ((g9) this.binding).m.setOnClickListener(new c());
        ((g9) this.binding).f.setOnClickListener(new d());
        ((g9) this.binding).b.setOnClickListener(new e());
        ((g9) this.binding).c.setOnClickListener(new f());
        ((g9) this.binding).e.setOnClickListener(new g());
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public g9 getViewBinding() {
        return g9.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        setListener();
        initLanguage();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        initLanguage();
    }
}
