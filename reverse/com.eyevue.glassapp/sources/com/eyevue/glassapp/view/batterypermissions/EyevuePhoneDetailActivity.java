package com.eyevue.glassapp.view.batterypermissions;

import com.watchfun.base.BaseActivity;
import defpackage.oa;

/* JADX INFO: loaded from: classes4.dex */
public class EyevuePhoneDetailActivity extends BaseActivity<oa> {
    public static final String a = "phone_name";
    public static final String b = "phone_image";

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public oa getViewBinding() {
        return oa.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        int intExtra = getIntent().getIntExtra(a, 0);
        int intExtra2 = getIntent().getIntExtra(b, 0);
        ((oa) this.binding).c.setTitle(getString(intExtra));
        ((oa) this.binding).c.hideBottomLine();
        ((oa) this.binding).b.setBackgroundResource(intExtra2);
    }
}
