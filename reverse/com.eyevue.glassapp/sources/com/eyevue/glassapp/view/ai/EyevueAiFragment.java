package com.eyevue.glassapp.view.ai;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.blankj.utilcode.util.ToastUtils;
import com.eyevue.common.R;
import com.eyevue.glassapp.bluetooth.manager.ModBleResponse;
import com.eyevue.glassapp.bluetooth.manager.ModUtils;
import com.eyevue.glassapp.database.aichat.AiChatMessage;
import com.eyevue.glassapp.database.aichat.AiChatMessageDao;
import com.eyevue.glassapp.database.aichat.AiChatMessageDatabase;
import com.eyevue.glassapp.floatwindow.service.DaemonService;
import com.eyevue.glassapp.helper.AiWebSocketManager;
import com.eyevue.glassapp.location.LocationManager;
import com.eyevue.glassapp.utils.BatteryOptimization.BatteryOptimizationUtils;
import com.eyevue.glassapp.utils.PermissionUtil;
import com.eyevue.glassapp.view.ai.EyevueAiFragment;
import com.eyevue.glassapp.view.batterypermissions.EyevueBatteryPermissionsActivity;
import com.watchfun.base.BaseFragment;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.dialog.PermissionExplanationDialog;
import com.watchfun.transcommon.selectlau.SelectTransActivity;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.voicenotes.widget.WatchDialog;
import defpackage.e07;
import defpackage.e0b;
import defpackage.ej;
import defpackage.eu5;
import defpackage.eva;
import defpackage.fj;
import defpackage.gx2;
import defpackage.iv6;
import defpackage.kk;
import defpackage.kxd;
import defpackage.kya;
import defpackage.m09;
import defpackage.mi6;
import defpackage.nof;
import defpackage.nrf;
import defpackage.ot;
import defpackage.q74;
import defpackage.qc2;
import defpackage.r59;
import defpackage.rc4;
import defpackage.uk;
import defpackage.vdg;
import defpackage.w9d;
import defpackage.wle;
import defpackage.xj;
import defpackage.y6c;
import defpackage.yi5;
import defpackage.yj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class EyevueAiFragment extends BaseFragment<mi6> {
    public AiChatMessage C;
    public int F;
    public WatchDialog H;
    public boolean L;
    public boolean M;
    public m09 N;
    public AudioManager Q;
    public boolean X;
    public long Y;
    public xj Z;
    public AiChatMessageDao c;
    public ej d;
    public boolean e;
    public boolean f;
    public long g1;
    public boolean h1;
    public PermissionExplanationDialog m;
    public final String a = "EyevueAiActivity";
    public String[] b = {y6c.G, "android.permission.MODIFY_AUDIO_SETTINGS", "android.permission.WAKE_LOCK"};
    public final nof<yj> i1 = new a();
    public final nof<w9d> j1 = new nof() { // from class: w85
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$2((w9d) obj);
        }
    };
    public final nof<uk> k1 = new nof() { // from class: x85
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$4((uk) obj);
        }
    };

    public class a implements nof<yj> {
        public a() {
        }

        @Override // defpackage.nof
        public void onEvent(yj aiClickEditMessageEvent) {
            if (((BaseFragment) EyevueAiFragment.this).binding == null || !EyevueAiFragment.this.isAdded()) {
                return;
            }
            if (aiClickEditMessageEvent.a) {
                EyevueAiFragment.this.f = false;
                EyevueAiFragment.this.e = false;
                EyevueAiFragment.this.sendSelectAllState();
                EyevueAiFragment.this.d.setEditMode(false);
                ((mi6) ((BaseFragment) EyevueAiFragment.this).binding).C.setVisibility(0);
                if (qc2.isEmpty(EyevueAiFragment.this.c.getLatestTen())) {
                    ((mi6) ((BaseFragment) EyevueAiFragment.this).binding).M.setVisibility(0);
                } else {
                    ((mi6) ((BaseFragment) EyevueAiFragment.this).binding).M.setVisibility(8);
                }
                ((mi6) ((BaseFragment) EyevueAiFragment.this).binding).d.setImageResource(R.drawable.icon_album_edit);
                return;
            }
            if (!aiClickEditMessageEvent.b) {
                if (aiClickEditMessageEvent.c) {
                    EyevueAiFragment eyevueAiFragment = EyevueAiFragment.this;
                    eyevueAiFragment.e = !eyevueAiFragment.e;
                    EyevueAiFragment.this.d.setAllSelectState(EyevueAiFragment.this.e);
                    EyevueAiFragment.this.sendSelectAllState();
                    return;
                }
                return;
            }
            if (EyevueAiFragment.this.e) {
                Iterator<AiChatMessage> it = EyevueAiFragment.this.c.getAll().iterator();
                while (it.hasNext()) {
                    yi5.delete(it.next().getVoicePath());
                }
                EyevueAiFragment.this.c.deleteAll();
                if (qc2.isEmpty(EyevueAiFragment.this.c.getAll())) {
                    ((mi6) ((BaseFragment) EyevueAiFragment.this).binding).M.setVisibility(0);
                }
            } else {
                for (AiChatMessage aiChatMessage : EyevueAiFragment.this.d.getSelectData()) {
                    EyevueAiFragment.this.c.deleteSelectData(aiChatMessage.getMessageTime());
                    yi5.delete(aiChatMessage.getVoicePath());
                }
            }
            EyevueAiFragment.this.d.removeSelectData();
        }
    }

    public class b implements PermissionExplanationDialog.OnClickListListener {
        public b() {
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onOk() {
            EyevueAiFragment.this.checkPermission();
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onRefuse() {
            Toast.makeText(EyevueAiFragment.this.getContext(), com.watchfun.transcommon.R.string.permission_tip5, 0).show();
        }
    }

    public class c implements m09.a {
        public c() {
        }

        @Override // m09.a
        public void onOk() {
        }
    }

    public class d implements com.blankj.utilcode.util.h.f {
        public d() {
        }

        @Override // com.blankj.utilcode.util.h.f
        public void onDenied() {
            EyevueAiFragment.this.dismissLocationDialog();
        }

        @Override // com.blankj.utilcode.util.h.f
        public void onGranted() {
            com.blankj.utilcode.util.f.e("EyevueAiActivity", "权限请求成功");
            LocationManager.getInstance().startLocation();
            if (!wle.isServiceRunning((Class<?>) DaemonService.class)) {
                eu5.getInstance(EyevueAiFragment.this.getActivity()).create(EyevueAiFragment.this.getActivity());
            }
            EyevueAiFragment.this.dismissLocationDialog();
        }
    }

    public class e implements xj.c {
        public e() {
        }

        @Override // xj.c
        public void onAgree() {
            EyevueAiFragment.this.dismissAiPermissionDialog();
            EyevueAiFragment.this.startActivity(new Intent(EyevueAiFragment.this.requireContext(), (Class<?>) EyevueBatteryPermissionsActivity.class));
        }

        @Override // xj.c
        public void onDisagree() {
            EyevueAiFragment.this.dismissAiPermissionDialog();
        }
    }

    public class f implements ModBleResponse.OnAiStartListener {
        public f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAiStart$0() {
            EyevueAiFragment.this.showGPSLocationDialog();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAiStart$1() {
            if (EyevueAiFragment.this.isAdded()) {
                EyevueAiFragment.this.f = false;
                if (EyevueAiFragment.this.d != null) {
                    EyevueAiFragment.this.d.setEditMode(EyevueAiFragment.this.f);
                }
                ((mi6) ((BaseFragment) EyevueAiFragment.this).binding).C.setVisibility(EyevueAiFragment.this.f ? 8 : 0);
                ((mi6) ((BaseFragment) EyevueAiFragment.this).binding).d.setImageResource(EyevueAiFragment.this.f ? R.drawable.icon_album_cancel : R.drawable.icon_album_edit);
                kk kkVar = new kk();
                kkVar.a = EyevueAiFragment.this.f;
                e0b.defaultCenter().publish(kkVar);
                EyevueAiFragment.this.e = false;
                EyevueAiFragment.this.sendSelectAllState();
            }
        }

        @Override // com.eyevue.glassapp.bluetooth.manager.ModBleResponse.OnAiStartListener
        public void onAiStart() {
            if (!com.blankj.utilcode.util.g.areNotificationsEnabled()) {
                EyevueAiFragment.this.showNotifyDialog();
                ModUtils.sendViaBle().stopVoiceRecognition();
                AiWebSocketManager.getInstance().stopAi();
            } else if (!PermissionUtil.isHasLocationPermission(EyevueAiFragment.this.getContext()) || !PermissionUtil.checkGpsProviderEnable(EyevueAiFragment.this.getContext())) {
                com.blankj.utilcode.util.k.runOnUiThread(new Runnable() { // from class: d95
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onAiStart$0();
                    }
                });
                ModUtils.sendViaBle().stopVoiceRecognition();
                AiWebSocketManager.getInstance().stopAi();
            } else {
                if (!wle.isServiceRunning((Class<?>) DaemonService.class)) {
                    ModUtils.sendViaBle().stopVoiceRecognition();
                    AiWebSocketManager.getInstance().stopAi();
                    eu5.getInstance(EyevueAiFragment.this.getContext()).create(EyevueAiFragment.this.getActivity());
                }
                EyevueAiFragment.this.requireActivity().runOnUiThread(new Runnable() { // from class: e95
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onAiStart$1();
                    }
                });
            }
        }
    }

    public class g implements com.eyevue.glassapp.view.translate.simultaneous.a.d {
        public g() {
        }

        @Override // com.eyevue.glassapp.view.translate.simultaneous.a.d
        public void onAudioPlaybackCompleted() {
            EyevueAiFragment.this.d.setCurrentPlayingMsgId("");
        }
    }

    public class h implements ej.m {
        public h() {
        }

        @Override // ej.m
        public void click(boolean isSelect) {
            EyevueAiFragment.this.e = isSelect;
            EyevueAiFragment.this.sendSelectAllState();
        }

        @Override // ej.m
        public void onImageClick(String url) {
        }

        @Override // ej.m
        public void onItemChatPlayVoice(View view, int position, AiChatMessage userAiInfo) {
            if (AiWebSocketManager.getInstance().isDialogueEnd()) {
                if (EyevueAiFragment.this.d.getCurrentPlayingMsgId().equals(userAiInfo.getMsgId())) {
                    EyevueAiFragment.this.d.setCurrentPlayingMsgId("");
                    com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().pause();
                } else {
                    EyevueAiFragment.this.d.setCurrentPlayingMsgId(userAiInfo.getMsgId());
                    com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().playAudioFile(EyevueAiFragment.this.Q, yi5.getFileByPath(userAiInfo.getVoicePath()), 0);
                }
            }
        }

        @Override // ej.m
        public void onItemChatVoice(View view, int position, String path) {
        }

        @Override // ej.m
        public void onItemLongClick(boolean iseditMode, boolean isSelect) {
            EyevueAiFragment.this.e = isSelect;
            EyevueAiFragment.this.sendSelectAllState();
            EyevueAiFragment.this.f = iseditMode;
            ((mi6) ((BaseFragment) EyevueAiFragment.this).binding).C.setVisibility(EyevueAiFragment.this.f ? 8 : 0);
            EyevueAiFragment.this.initHistoryData(false);
            kk kkVar = new kk();
            kkVar.a = iseditMode;
            e0b.defaultCenter().publish(kkVar);
        }

        @Override // ej.m
        public void onItemTranslate(int position, AiChatMessage userAiInfo) {
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (AiWebSocketManager.getInstance().isDialogueEnd()) {
                EyevueAiFragment.this.initHistoryData(false);
                EyevueAiFragment eyevueAiFragment = EyevueAiFragment.this;
                eyevueAiFragment.f = !eyevueAiFragment.f;
                if (EyevueAiFragment.this.d != null) {
                    EyevueAiFragment.this.d.setEditMode(EyevueAiFragment.this.f);
                }
                ((mi6) ((BaseFragment) EyevueAiFragment.this).binding).C.setVisibility(EyevueAiFragment.this.f ? 8 : 0);
                ((mi6) ((BaseFragment) EyevueAiFragment.this).binding).d.setImageResource(EyevueAiFragment.this.f ? R.drawable.icon_album_cancel : R.drawable.icon_album_edit);
                kk kkVar = new kk();
                kkVar.a = EyevueAiFragment.this.f;
                e0b.defaultCenter().publish(kkVar);
                EyevueAiFragment.this.e = false;
                EyevueAiFragment.this.sendSelectAllState();
            }
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (EyevueAiFragment.this.d.isWorking()) {
                vdg.showToastShort(EyevueAiFragment.this.getString(R.string.str_no_spack_tip));
            } else {
                EyevueAiFragment.this.startAiView();
            }
        }
    }

    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            boolean z = kxd.getInstance().getBoolean(AiWebSocketManager.IS_SUPPORT_DUPLEX, false);
            boolean z2 = !z;
            if (z) {
                ((mi6) ((BaseFragment) EyevueAiFragment.this).binding).c.setImageResource(R.drawable.icon_ai_duplex_un);
                ToastUtils.showShort(EyevueAiFragment.this.getString(R.string.string_duplex_close));
            } else {
                ((mi6) ((BaseFragment) EyevueAiFragment.this).binding).c.setImageResource(R.drawable.icon_ai_duplex);
                ToastUtils.showShort(EyevueAiFragment.this.getString(R.string.string_duplex_open));
            }
            kxd.getInstance().putBoolean(AiWebSocketManager.IS_SUPPORT_DUPLEX, z2);
        }
    }

    public class l implements View.OnClickListener {
        public l() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (iv6.l != -1) {
                return;
            }
            EyevueAiFragment.s(EyevueAiFragment.this);
            if (EyevueAiFragment.this.Y % 5 == 0) {
                iv6.n = true;
                if (iv6.m == 0) {
                    iv6.m = 1;
                    ToastUtils.showShort("AI切换Microsoft model,请重新开始对话");
                } else {
                    iv6.m = 0;
                    ToastUtils.showShort("AI切换Ali model,请重新开始对话");
                }
            }
        }
    }

    public class m implements View.OnClickListener {
        public m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueAiFragment.this.showAiPermissionDialog();
        }
    }

    public class n implements View.OnClickListener {
        public n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            EyevueAiFragment.v(EyevueAiFragment.this);
            if (EyevueAiFragment.this.g1 >= 10) {
                AiWebSocketManager.getInstance().isSaveTestPcm = true;
                ToastUtils.showShort("save test pcm");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkPermission() {
        for (String str : this.b) {
            if (gx2.checkSelfPermission(getContext(), str) != 0) {
                ActivityCompat.requestPermissions(getActivity(), this.b, 200);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissAiPermissionDialog() {
        xj xjVar = this.Z;
        if (xjVar != null) {
            if (xjVar.isShowing()) {
                this.Z.dismiss();
            }
            this.Z = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissLocationDialog() {
        m09 m09Var = this.N;
        if (m09Var != null) {
            if (m09Var.isShowing()) {
                this.N.dismiss();
            }
            this.N = null;
        }
    }

    private void dismissNotifyDialog() {
        WatchDialog watchDialog = this.H;
        if (watchDialog != null) {
            if (watchDialog.isShow() && isAdded()) {
                this.H.dismiss();
            }
            this.H = null;
        }
    }

    private void dismissPermissionExplanationDialog() {
        PermissionExplanationDialog permissionExplanationDialog = this.m;
        if (permissionExplanationDialog != null) {
            if (permissionExplanationDialog.isShowing()) {
                this.m.dismiss();
            }
            this.m = null;
        }
    }

    private String[] findUnaskedPermissions(String[] wanted) {
        ArrayList arrayList = new ArrayList();
        for (String str : wanted) {
            if (gx2.checkSelfPermission(getContext(), str) != 0) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initHistoryData(boolean isScrollToBottom) {
        AiChatMessageDao aiChatMessageDao = this.c;
        if (aiChatMessageDao == null || this.binding == 0 || this.d == null || this.C != null) {
            return;
        }
        List<AiChatMessage> latestTen = aiChatMessageDao.getLatestTen();
        if (qc2.isEmpty(latestTen)) {
            ((mi6) this.binding).M.setVisibility(0);
            return;
        }
        Collections.reverse(latestTen);
        this.d.clearData();
        this.d.setData(latestTen, false, false);
        if (isScrollToBottom) {
            ((mi6) this.binding).Q.scrollToPosition(this.d.getItemCount() - 1);
        }
    }

    private void initLanguage() {
        TransLanguageData transLanguageData = e07.getTransLanguageData(kxd.getInstance().getString(kxd.b.a0));
        if (transLanguageData != null) {
            ((mi6) this.binding).e.setText(AiLangUtil.getValue(getContext(), transLanguageData.getKeyName()));
            return;
        }
        TransLanguageData transLanguageData2 = new TransLanguageData();
        transLanguageData2.setTransId(1);
        transLanguageData2.setVoiceName("xiaoyan");
        transLanguageData2.setIatLanguage("zh-CN");
        transLanguageData2.setLangKey("zh-Hans");
        transLanguageData2.setDefaultName("中文");
        transLanguageData2.setKeyName("zh_name");
        transLanguageData2.setSelect(true);
        transLanguageData2.setUseMicTTS(true);
        ((mi6) this.binding).e.setText(com.watchfun.transcommon.R.string.ai_trans_zh);
        kxd.getInstance().putString(kxd.b.a0, TransLanguageData.toJson(transLanguageData2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2(w9d w9dVar) {
        ej ejVar = this.d;
        if (ejVar != null) {
            ejVar.setCurrentPlayingMsgId("");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:32:0x00e8  */
    public /* synthetic */ void lambda$new$3(uk ukVar) {
        String strTrim;
        String strTrim2;
        if (this.binding == 0 || this.d == null) {
            return;
        }
        AiChatMessage aiChatMessage = new AiChatMessage();
        aiChatMessage.setMessageTime(System.currentTimeMillis());
        aiChatMessage.setMsgType(ukVar.b);
        if (((mi6) this.binding).M.getVisibility() == 0) {
            ((mi6) this.binding).M.setVisibility(8);
        }
        int i2 = ukVar.b;
        if (i2 == 1002) {
            aiChatMessage.setImagePath(ukVar.e);
            aiChatMessage.setMsgId(System.currentTimeMillis() + "");
            this.d.addData(aiChatMessage);
            this.d.setmIsPointAnimation(true);
            ((mi6) this.binding).Q.scrollToPosition(this.d.getItemCount() - 1);
            return;
        }
        if (i2 == 1001 || i2 == 2001) {
            if (this.C == null) {
                this.C = aiChatMessage;
                aiChatMessage.setContent(ukVar.c);
                this.C.setMsgId(System.currentTimeMillis() + "");
                this.d.addData(this.C);
                this.F = this.d.getItemCount() - 1;
                if (ukVar.b == 2001) {
                    this.d.setWorking(true);
                    this.d.setCurrentPlayingMsgId(this.C.getMsgId());
                }
            }
            this.C.setContent(ukVar.c);
            this.C.setVoicePath(ukVar.d);
            this.d.notifyItemChanged(this.F);
            ((mi6) this.binding).Q.scrollToPosition(this.d.getItemCount() - 1);
            if (ukVar.a) {
                if (ukVar.b == 1001 && !AiWebSocketManager.getInstance().isDialogueEnd()) {
                    this.d.setmIsPointAnimation(true);
                }
                if (ukVar.b == 2001) {
                    this.d.setWorking(false);
                    this.d.setmIsPointAnimation(false);
                }
                ((mi6) this.binding).Q.scrollBy(0, 200);
                this.C = null;
                this.F = -1;
                return;
            }
            return;
        }
        if (i2 == 2009) {
            this.d.setmIsPointAnimation(false);
            this.d.setCurrentPlayingMsgId("");
            return;
        }
        if (i2 == 2010) {
            if (this.C == null) {
                aiChatMessage.setMsgType(1001);
                this.C = aiChatMessage;
                aiChatMessage.setMsgId(System.currentTimeMillis() + "");
                this.d.addData(this.C);
                this.F = this.d.getItemCount() - 1;
            }
            if (this.C.getMsgType() == 1001) {
                String str = iv6.F;
                if (str != null) {
                    String[] strArrSplit = str.split(rc4.b);
                    if (strArrSplit.length > 0) {
                        strTrim2 = strArrSplit[0].trim();
                        strTrim = strArrSplit[strArrSplit.length - 1].trim();
                    } else {
                        strTrim = "";
                        strTrim2 = strTrim;
                    }
                } else {
                    strTrim = "";
                    strTrim2 = strTrim;
                }
                AiChatMessage aiChatMessage2 = this.C;
                if (!this.h1) {
                    strTrim = strTrim2;
                }
                aiChatMessage2.setContent(strTrim);
                this.c.insert(this.C);
                this.d.notifyItemChanged(this.F);
                ((mi6) this.binding).Q.scrollToPosition(this.d.getItemCount() - 1);
                ((mi6) this.binding).Q.scrollBy(0, 200);
                AiChatMessage aiChatMessage3 = new AiChatMessage();
                aiChatMessage3.setMessageTime(System.currentTimeMillis());
                aiChatMessage3.setMsgType(2001);
                aiChatMessage3.setContent(this.h1 ? "在的" : "I am here");
                aiChatMessage3.setMsgId(System.currentTimeMillis() + "");
                this.d.addData(aiChatMessage3);
                this.d.setWorking(false);
                this.d.setmIsPointAnimation(false);
                ((mi6) this.binding).Q.scrollToPosition(this.d.getItemCount() - 1);
                this.c.insert(aiChatMessage3);
                this.C = null;
                this.F = -1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$4(final uk ukVar) {
        if (getActivity() != null) {
            getActivity().runOnUiThread(new Runnable() { // from class: a95
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$new$3(ukVar);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setListener$0(View view) {
        Intent intent = new Intent(getContext(), (Class<?>) SelectTransActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString(SelectTransActivity.KEY_TITLE, ((mi6) this.binding).e.getText().toString());
        bundle.putString(SelectTransActivity.KEY_OTHER_TITLE, "");
        bundle.putInt(SelectTransActivity.KEY_TYPE, 1);
        bundle.putInt(SelectTransActivity.KEY_ACTION_TYPE, 5);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showNotifyDialog$5(View view, DialogFragment dialogFragment) {
        dismissNotifyDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showNotifyDialog$6(View view, DialogFragment dialogFragment) {
        dismissNotifyDialog();
        startNotificationSetting();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startAiView$1() {
        AiWebSocketManager.getInstance().startAiAsr(false);
    }

    public static EyevueAiFragment newInstance() {
        return new EyevueAiFragment();
    }

    private void requestLocationPermission() {
        com.blankj.utilcode.util.h.permission(y6c.H, y6c.I).callback(new d()).request();
    }

    public static /* synthetic */ long s(EyevueAiFragment eyevueAiFragment) {
        long j2 = eyevueAiFragment.Y;
        eyevueAiFragment.Y = 1 + j2;
        return j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendSelectAllState() {
        fj fjVar = new fj();
        fjVar.a = this.e;
        e0b.defaultCenter().publish(fjVar);
    }

    @nrf({"ClickableViewAccessibility"})
    private void setListener() {
        e0b.defaultCenter().subscribeStrongly(uk.class, this.k1);
        e0b.defaultCenter().subscribeStrongly(w9d.class, this.j1);
        e0b.defaultCenter().subscriber(yj.class, this.i1);
        ModUtils.modBleResponse().setOnAiStartListener(new f());
        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().setAudioPlayerListener(new g());
        this.d.setItemClickListener(new h());
        ((mi6) this.binding).d.setOnClickListener(new i());
        ((mi6) this.binding).e.setOnClickListener(new View.OnClickListener() { // from class: c95
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setListener$0(view);
            }
        });
        ((mi6) this.binding).f.setOnClickListener(new j());
        if (kxd.getInstance().getBoolean(AiWebSocketManager.IS_SUPPORT_DUPLEX, false)) {
            ((mi6) this.binding).c.setImageResource(R.drawable.icon_ai_duplex);
        } else {
            ((mi6) this.binding).c.setImageResource(R.drawable.icon_ai_duplex_un);
        }
        ((mi6) this.binding).c.setOnClickListener(new k());
        ((mi6) this.binding).j1.setOnClickListener(new l());
        ((mi6) this.binding).b.setOnClickListener(new m());
        ((mi6) this.binding).m.setOnClickListener(new n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAiPermissionDialog() {
        if (isAdded()) {
            if (this.Z == null) {
                this.Z = new xj(requireContext(), new e());
            }
            xj xjVar = this.Z;
            if (xjVar == null || xjVar.isShowing()) {
                return;
            }
            this.Z.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showGPSLocationDialog() {
        if (isAdded()) {
            requestLocationPermission();
            r59.e("EyevueAiActivity", "showGPSLocationDialog");
            m09 m09Var = new m09(getActivity(), new c());
            this.N = m09Var;
            m09Var.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showNotifyDialog() {
        if (isAdded()) {
            if (this.H == null) {
                this.H = new WatchDialog.Builder().title(getString(R.string.permission)).content(getString(R.string.string_notify_permission)).cancel(true).left(getString(R.string.cancel)).leftColor(getResources().getColor(R.color.gray_d4d4d4)).right(getString(R.string.to_setting)).rightColor(getResources().getColor(com.watchfun.transcommon.R.color.base_blue)).leftClickListener(new WatchDialog.c() { // from class: y85
                    @Override // com.watchfun.voicenotes.widget.WatchDialog.c
                    public final void onClick(View view, DialogFragment dialogFragment) {
                        this.a.lambda$showNotifyDialog$5(view, dialogFragment);
                    }
                }).rightClickListener(new WatchDialog.c() { // from class: z85
                    @Override // com.watchfun.voicenotes.widget.WatchDialog.c
                    public final void onClick(View view, DialogFragment dialogFragment) {
                        this.a.lambda$showNotifyDialog$6(view, dialogFragment);
                    }
                }).build();
            }
            if (this.H.isShow()) {
                return;
            }
            this.H.show(getChildFragmentManager(), "notify_dialog");
        }
    }

    private void showPermissionExplanationDialog() {
        dismissPermissionExplanationDialog();
        if (this.m == null) {
            this.m = new PermissionExplanationDialog(getContext(), new b());
        }
        if (this.m.isShowing()) {
            return;
        }
        this.m.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean startAiView() {
        if (!checkAndRequestPermissions()) {
            return false;
        }
        if (!com.blankj.utilcode.util.g.areNotificationsEnabled()) {
            showNotifyDialog();
            return false;
        }
        if (!wle.isServiceRunning((Class<?>) DaemonService.class)) {
            eu5.getInstance(getContext()).create(getActivity());
            return false;
        }
        if (!PermissionUtil.isHasLocationPermission(getContext()) || !PermissionUtil.checkGpsProviderEnable(getContext())) {
            showGPSLocationDialog();
            return false;
        }
        if (!eva.isNetworkAvailable(getContext())) {
            vdg.showToastShort(getString(com.watchfun.transcommon.R.string.loading_no_net_view_text_hint));
            return false;
        }
        ((mi6) this.binding).f.setBackgroundResource(R.drawable.bg_card_base_blue_12_shape);
        ((mi6) this.binding).i1.setText("");
        com.bumptech.glide.a.with(this).asGif().load(Integer.valueOf(R.drawable.ai_anim)).diskCacheStrategy(q74.d).into(((mi6) this.binding).H);
        ((mi6) this.binding).H.setVisibility(0);
        ((mi6) this.binding).g1.setVisibility(0);
        if (this.M) {
            com.blankj.utilcode.util.k.runOnUiThreadDelayed(new Runnable() { // from class: b95
                @Override // java.lang.Runnable
                public final void run() {
                    EyevueAiFragment.lambda$startAiView$1();
                }
            }, 500L);
        } else {
            AiWebSocketManager.getInstance().startAiAsr(false);
        }
        this.M = false;
        return true;
    }

    private void stopAiView() {
        ((mi6) this.binding).f.setBackgroundResource(R.drawable.bg_card_white_shape);
        ((mi6) this.binding).i1.setText(getString(R.string.string_touch_speak));
        ((mi6) this.binding).H.setVisibility(8);
        ((mi6) this.binding).g1.setVisibility(8);
        AiWebSocketManager.getInstance().stopAiAsr();
    }

    public static /* synthetic */ long v(EyevueAiFragment eyevueAiFragment) {
        long j2 = eyevueAiFragment.g1;
        eyevueAiFragment.g1 = 1 + j2;
        return j2;
    }

    @Override // com.watchfun.base.BaseFragment
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public mi6 provideViewBinding(ViewGroup viewGroup) {
        return mi6.inflate(getLayoutInflater(), viewGroup, false);
    }

    public boolean checkAndRequestPermissions() {
        if (findUnaskedPermissions(this.b).length <= 0) {
            return true;
        }
        showPermissionExplanationDialog();
        return false;
    }

    @Override // com.watchfun.base.BaseFragment
    public void initView() {
        super.initView();
        this.c = AiChatMessageDatabase.getDatabase(getContext()).messageDao();
        this.d = new ej(getContext());
        ((mi6) this.binding).Q.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        ((mi6) this.binding).Q.setAdapter(this.d);
        ((mi6) this.binding).Q.setItemAnimator(null);
        this.Q = (AudioManager) getContext().getSystemService("audio");
        initHistoryData(true);
        setListener();
        Resources resources = getResources();
        if (resources != null) {
            String string = resources.getConfiguration().locale.toString();
            if (TextUtils.isEmpty(string)) {
                return;
            }
            if (string.contains("zh")) {
                this.h1 = true;
            } else {
                this.h1 = false;
            }
        }
    }

    @Override // com.watchfun.base.BaseFragment
    public void loadData() {
    }

    @Override // com.watchfun.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        e0b.defaultCenter().unsubscribe(uk.class, this.k1);
        e0b.defaultCenter().unsubscribe(w9d.class, this.j1);
        e0b.defaultCenter().unsubscribe(yj.class, this.i1);
    }

    @Override // com.watchfun.base.LazyLoadFragment
    public void onFragmentPause() {
        super.onFragmentPause();
        if (com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().isPlaying()) {
            com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
            ej ejVar = this.d;
            if (ejVar != null) {
                ejVar.setCurrentPlayingMsgId("");
            }
        }
    }

    @Override // com.watchfun.base.BaseFragment, com.watchfun.base.LazyLoadFragment
    public void onFragmentResume() {
        super.onFragmentResume();
        if (com.blankj.utilcode.util.g.areNotificationsEnabled()) {
            if (PermissionUtil.isHasLocationPermission(getContext()) && PermissionUtil.checkGpsProviderEnable(getContext())) {
                if (!wle.isServiceRunning((Class<?>) DaemonService.class)) {
                    eu5.getInstance(getActivity()).create(getActivity());
                }
            } else if (!this.X) {
                showGPSLocationDialog();
                this.X = true;
            }
        }
        initLanguage();
        initHistoryData(true);
        if (PermissionUtil.isHasLocationPermission(getContext()) && PermissionUtil.checkGpsProviderEnable(getContext())) {
            LocationManager.getInstance().startLocation();
        }
        if (BatteryOptimizationUtils.isIgnoringBatteryOptimizations(requireContext())) {
            ((mi6) this.binding).b.setVisibility(8);
        } else {
            ((mi6) this.binding).b.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, @kya String[] permissions2, @kya int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions2, grantResults);
        if (requestCode == 200) {
            for (int i2 : grantResults) {
                if (i2 != 0) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("allGranted =");
                    sb.append(requestCode);
                    vdg.showToastShort(getString(R.string.eyevue_permission_system_set));
                    return;
                }
            }
            kxd.getInstance().putBoolean("SP_KEY_PERMISSIONSGRANTED", true);
        }
    }

    public void startNotificationSetting() {
        ApplicationInfo applicationInfo = getContext().getApplicationInfo();
        try {
            Intent intent = new Intent();
            intent.setFlags(268435456);
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("app_package", applicationInfo.packageName);
            intent.putExtra("android.provider.extra.APP_PACKAGE", applicationInfo.packageName);
            intent.putExtra("app_uid", applicationInfo.uid);
            startActivity(intent);
        } catch (Exception unused) {
            Intent intent2 = new Intent();
            intent2.setFlags(268435456);
            intent2.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent2.setData(Uri.fromParts(ot.l, applicationInfo.packageName, null));
            startActivity(intent2);
        }
    }
}
