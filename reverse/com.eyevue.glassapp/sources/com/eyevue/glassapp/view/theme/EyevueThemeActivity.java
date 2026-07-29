package com.eyevue.glassapp.view.theme;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.eyevue.common.R;
import com.watchfun.base.BaseActivity;
import defpackage.x7g;
import defpackage.xa;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueThemeActivity extends BaseActivity<xa> {
    public int[] a = {R.string.eyevue_theme_light, R.string.eyevue_theme_dark};

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public xa getViewBinding() {
        return xa.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initData() {
        super.initData();
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        ((xa) this.binding).c.setTitle(R.string.eyevue_title_theme, this);
        ((xa) this.binding).c.hideBottomLine();
        x7g x7gVar = new x7g(this);
        x7gVar.setData(this.a);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        ((xa) this.binding).b.setLayoutManager(linearLayoutManager);
        ((xa) this.binding).b.setAdapter(x7gVar);
    }
}
