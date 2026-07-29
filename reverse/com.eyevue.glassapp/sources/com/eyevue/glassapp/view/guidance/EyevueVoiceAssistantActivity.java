package com.eyevue.glassapp.view.guidance;

import android.app.Activity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.eyevue.common.R;
import com.eyevue.common.bean.ProjectInfoBean;
import com.eyevue.common.bean.VoiceSettingItem;
import com.watchfun.base.BaseActivity;
import defpackage.fnh;
import defpackage.iv6;
import defpackage.td;
import defpackage.zn0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueVoiceAssistantActivity extends BaseActivity<td> {
    public List<VoiceSettingItem> a = new ArrayList();

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public td getViewBinding() {
        return td.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        zn0.setStatusBarLightMode((Activity) this, false);
        ((td) this.binding).c.setTitle(getString(R.string.string_setting_ai));
        ((td) this.binding).d.setText(iv6.F);
        ((td) this.binding).b.setLayoutManager(new LinearLayoutManager(this));
        List<ProjectInfoBean.OfflineCommand> list = iv6.E;
        if (list != null) {
            for (ProjectInfoBean.OfflineCommand offlineCommand : list) {
                this.a.add(new VoiceSettingItem(offlineCommand.getItems().get(0), offlineCommand.getItems().get(1)));
            }
        }
        ((td) this.binding).b.setAdapter(new fnh(this, this.a));
    }
}
