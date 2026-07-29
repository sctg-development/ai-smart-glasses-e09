package com.eyevue.glassapp.view.guidance;

import android.app.Activity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.eyevue.glassapp.R;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.b;
import com.watchfun.base.BaseActivity;
import com.watchfun.theme.a;
import defpackage.fvf;
import defpackage.gih;
import defpackage.hv6;
import defpackage.iv6;
import defpackage.kxd;
import defpackage.nh8;
import defpackage.qb;
import defpackage.zn0;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class NewStudentGuideActivity extends BaseActivity<qb> {
    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(List list, TabLayout.i iVar, int i) {
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.custom_tab, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.tab_text)).setText(getString(((fvf) list.get(i)).getDescription()));
        iVar.setCustomView(viewInflate);
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public qb getViewBinding() {
        return qb.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        boolean z = false;
        a.setStatusBarDark(this, false, true, false);
        zn0.setStatusBarLightMode((Activity) this, false);
        kxd.getInstance().putBoolean("SP_KEY_SHOW_GUIDE_DIALOG", false);
        nh8.setLanguage(this);
        ((qb) this.binding).c.hideBottomLine();
        ((qb) this.binding).c.setTitle(com.eyevue.common.R.string.new_student_guide, this);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z2 = hv6.e;
        boolean z3 = hv6.g;
        boolean z4 = hv6.f;
        boolean z5 = hv6.d;
        boolean z6 = hv6.i;
        boolean z7 = hv6.j;
        boolean z8 = hv6.k;
        boolean z9 = hv6.l;
        boolean z10 = hv6.h;
        boolean z11 = iv6.g;
        String str = hv6.r;
        StringBuilder sb = new StringBuilder();
        sb.append("isQrCode ==========");
        sb.append(str);
        if (TextUtils.isEmpty(str)) {
            z7 = false;
            z10 = false;
            z2 = true;
            z5 = true;
        } else {
            z = z4;
        }
        linkedHashMap.put(fvf.AI_DIALOG, Boolean.valueOf(z2));
        linkedHashMap.put(fvf.TRANSLATOR, Boolean.valueOf(z5));
        if (z) {
            linkedHashMap.put(fvf.PHONE_HEADSET, Boolean.FALSE);
            linkedHashMap.put(fvf.GLASSES_HEADSET, Boolean.TRUE);
        } else {
            fvf fvfVar = fvf.PHONE_HEADSET;
            Boolean bool = Boolean.FALSE;
            linkedHashMap.put(fvfVar, bool);
            linkedHashMap.put(fvf.GLASSES_HEADSET, bool);
        }
        linkedHashMap.put(fvf.SIMULTANEOUS, Boolean.valueOf(z10));
        fvf fvfVar2 = fvf.TEXT_TRANS;
        Boolean bool2 = Boolean.FALSE;
        linkedHashMap.put(fvfVar2, bool2);
        linkedHashMap.put(fvf.DUAL_EAR, bool2);
        linkedHashMap.put(fvf.VOICE_NOTE, Boolean.valueOf(z7));
        linkedHashMap.put(fvf.PHOTO_TRANSLATE, Boolean.valueOf(z8));
        linkedHashMap.put(fvf.AUDIO_VIDEO, Boolean.valueOf(z9));
        final ArrayList<fvf> arrayList = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (((Boolean) entry.getValue()).booleanValue()) {
                arrayList.add((fvf) entry.getKey());
            }
        }
        fvf.getTabNameModes(linkedHashMap);
        for (fvf fvfVar3 : arrayList) {
            TabLayout.i iVarNewTab = ((qb) this.binding).b.newTab();
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.custom_tab, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(R.id.tab_text)).setText(getString(fvfVar3.getDescription()));
            iVarNewTab.setCustomView(viewInflate);
            ((qb) this.binding).b.addTab(iVarNewTab);
        }
        ((qb) this.binding).d.setAdapter(new gih(this, arrayList));
        ((qb) this.binding).d.setOffscreenPageLimit(1);
        T t = this.binding;
        new b(((qb) t).b, ((qb) t).d, new b.InterfaceC0255b() { // from class: awa
            @Override // com.google.android.material.tabs.b.InterfaceC0255b
            public final void onConfigureTab(TabLayout.i iVar, int i) {
                this.a.lambda$initView$0(arrayList, iVar, i);
            }
        }).attach();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
