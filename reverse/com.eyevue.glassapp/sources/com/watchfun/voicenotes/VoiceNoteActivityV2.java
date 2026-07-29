package com.watchfun.voicenotes;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.blankj.utilcode.util.ToastUtils;
import com.watchfun.base.BaseActivity;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.dialog.PermissionExplanationDialog;
import com.watchfun.transcommon.manager.ai.MediaHelper;
import com.watchfun.voicenotes.api.AiVoiceNoteApi;
import com.watchfun.voicenotes.bean.BleConnectStatusEvent;
import com.watchfun.voicenotes.bean.SaveVoiceNoteReq;
import com.watchfun.voicenotes.bean.SaveVoiceNoteResp;
import com.watchfun.voicenotes.bean.UpdateNoteTitleReq;
import com.watchfun.voicenotes.database.VoiceNotesBean;
import com.watchfun.voicenotes.database.VoiceNotesDao;
import com.watchfun.voicenotes.database.VoiceNotesDatabase;
import com.watchfun.voicenotes.widget.DialogRecordEditNewFragment;
import com.watchfun.voicenotes.widget.Jl_Dialog;
import defpackage.bnh;
import defpackage.dpg;
import defpackage.dza;
import defpackage.gx2;
import defpackage.hc2;
import defpackage.hl;
import defpackage.hmb;
import defpackage.kxd;
import defpackage.kya;
import defpackage.lmb;
import defpackage.mh8;
import defpackage.msf;
import defpackage.nr0;
import defpackage.nsf;
import defpackage.o5f;
import defpackage.ol;
import defpackage.osf;
import defpackage.ot;
import defpackage.oy8;
import defpackage.psf;
import defpackage.qlh;
import defpackage.ri5;
import defpackage.rlh;
import defpackage.sbg;
import defpackage.tkh;
import defpackage.tlh;
import defpackage.u7c;
import defpackage.vdg;
import defpackage.wlb;
import defpackage.xgb;
import defpackage.y6c;
import defpackage.yd;
import defpackage.z9a;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class VoiceNoteActivityV2 extends BaseActivity<yd> implements MediaHelper.OnMediaKeyEvent, qlh.b, ri5.f, xgb<Boolean> {
    public static final String l1 = "VoiceNoteActivityV2";
    public Jl_Dialog C;
    public AudioManager F;
    public hc2 H;
    public Handler L;
    public tlh M;
    public ri5 N;
    public VoiceNotesBean Q;
    public lmb X;
    public VoiceNotesBean Z;
    public z9a b;
    public VoiceNotesDao c;
    public u7c d;
    public bnh e;
    public TransLanguageData f;
    public int g1;
    public DialogRecordEditNewFragment h1;
    public hl j1;
    public hl k1;
    public String m;
    public List<VoiceNotesBean> a = new ArrayList();
    public boolean Y = false;
    public String[] i1 = {y6c.G};

    public class a implements osf {
        public a() {
        }

        @Override // defpackage.osf
        public void onCreateMenu(msf msfVar, msf msfVar2, int i) {
            psf psfVar = new psf(VoiceNoteActivityV2.this);
            psfVar.setImage(R.drawable.ic_voice_note_list_edit);
            psfVar.setWidth(o5f.dp2px(48.0f));
            psfVar.setHeight(o5f.dp2px(88.0f));
            psf psfVar2 = new psf(VoiceNoteActivityV2.this);
            psfVar2.setWidth(o5f.dp2px(12.0f));
            psf psfVar3 = new psf(VoiceNoteActivityV2.this);
            psfVar3.setImage(R.drawable.ic_voice_note_list_del);
            psfVar3.setWidth(o5f.dp2px(48.0f));
            psfVar3.setHeight(o5f.dp2px(88.0f));
            msfVar2.addMenuItem(psfVar);
            msfVar2.addMenuItem(psfVar2);
            msfVar2.addMenuItem(psfVar3);
            psf psfVar4 = new psf(VoiceNoteActivityV2.this);
            psfVar4.setWidth(o5f.dp2px(17.0f));
            msfVar2.addMenuItem(psfVar4);
        }
    }

    public class b implements z9a.a {
        public b() {
        }

        @Override // z9a.a
        public void onDel(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append("onDel: ");
            sb.append(i);
            VoiceNoteActivityV2.this.showDelDialog(i);
        }

        @Override // z9a.a
        public void onEdit(int i) {
            VoiceNoteActivityV2.this.Z = (VoiceNotesBean) VoiceNoteActivityV2.this.a.get(i);
            VoiceNoteActivityV2.this.g1 = i;
            VoiceNoteActivityV2.this.showReNameDialog();
        }
    }

    public class c implements lmb {
        public final /* synthetic */ z9a.a a;

        public c(z9a.a aVar) {
            this.a = aVar;
        }

        @Override // defpackage.lmb
        public void onItemClick(nsf nsfVar, int i) {
            nsfVar.closeMenu();
            if (nsfVar.getDirection() == -1) {
                int position = nsfVar.getPosition();
                if (position == 2) {
                    this.a.onDel(i);
                } else if (position == 0) {
                    this.a.onEdit(i);
                }
            }
        }
    }

    public class d implements hc2.a {
        public final /* synthetic */ int a;

        public d(int i) {
            this.a = i;
        }

        @Override // hc2.a
        public void onOk() {
            VoiceNotesBean voiceNotesBean = (VoiceNotesBean) VoiceNoteActivityV2.this.a.get(this.a);
            VoiceNoteActivityV2.this.a.remove(this.a);
            VoiceNoteActivityV2.this.b.setList(VoiceNoteActivityV2.this.a);
            String recordPath = voiceNotesBean.getRecordPath();
            if (!TextUtils.isEmpty(recordPath)) {
                File file = new File(recordPath);
                if (file.exists()) {
                    file.delete();
                }
            }
            VoiceNoteActivityV2.this.c.deleteMeetInfo(voiceNotesBean);
            if (VoiceNoteActivityV2.this.a.isEmpty()) {
                ((yd) ((BaseActivity) VoiceNoteActivityV2.this).binding).b.setVisibility(0);
            } else {
                ((yd) ((BaseActivity) VoiceNoteActivityV2.this).binding).b.setVisibility(8);
            }
        }
    }

    public class e implements hmb {
        public e() {
        }

        @Override // defpackage.hmb
        public void onItemClick(@kya nr0<?, ?> nr0Var, @kya View view, int i) {
            StringBuilder sb = new StringBuilder();
            sb.append("onItemClick: ");
            sb.append(((VoiceNotesBean) VoiceNoteActivityV2.this.a.get(i)).getRecordPath());
            VoiceNoteActivityV2 voiceNoteActivityV2 = VoiceNoteActivityV2.this;
            voiceNoteActivityV2.Q = (VoiceNotesBean) voiceNoteActivityV2.a.get(i);
            if (TextUtils.isEmpty(VoiceNoteActivityV2.this.Q.id)) {
                VoiceNoteActivityV2.this.httpSaveVoice();
            } else {
                VoiceNoteActivityV2.this.checkToConvertBeforeOpenDetail();
            }
        }
    }

    public class f implements tkh.c {
        public f() {
        }

        @Override // tkh.c
        public void onFail() {
            VoiceNoteActivityV2.this.dismissAudioFormatLoading();
        }

        @Override // tkh.c
        public void onSuccess(String str) {
            StringBuilder sb = new StringBuilder();
            sb.append("转换mp3成功: ");
            sb.append(str);
            VoiceNoteActivityV2.this.dismissAudioFormatLoading();
            if (VoiceNoteActivityV2.this.isDestroyed() || VoiceNoteActivityV2.this.isFinishing()) {
                return;
            }
            VoiceNoteActivityV2 voiceNoteActivityV2 = VoiceNoteActivityV2.this;
            rlh.toVoiceNoteDetailPage(voiceNoteActivityV2, str, voiceNoteActivityV2.Q.id, null);
        }
    }

    public class g implements AudioManager.OnAudioFocusChangeListener {
        public g() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
        }
    }

    public class h implements PermissionExplanationDialog.OnClickListListener {
        public h() {
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onOk() {
            VoiceNoteActivityV2.this.checkPermission();
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onRefuse() {
            Toast.makeText(VoiceNoteActivityV2.this, R.string.ai_voice_note_permission_tip5, 0).show();
        }
    }

    public class i implements Comparator<VoiceNotesBean> {
        public i() {
        }

        @Override // java.util.Comparator
        public int compare(VoiceNotesBean voiceNotesBean, VoiceNotesBean voiceNotesBean2) {
            try {
                Long lValueOf = null;
                Long lValueOf2 = voiceNotesBean.getCreateTime() == null ? null : Long.valueOf(Long.parseLong(voiceNotesBean.getCreateTime()));
                if (voiceNotesBean2.getCreateTime() != null) {
                    lValueOf = Long.valueOf(Long.parseLong(voiceNotesBean2.getCreateTime()));
                }
                if (lValueOf2 != null && lValueOf != null) {
                    return lValueOf.compareTo(lValueOf2);
                }
                if (lValueOf2 == null && lValueOf == null) {
                    return 0;
                }
                return lValueOf2 == null ? 1 : -1;
            } catch (NumberFormatException e) {
                e.printStackTrace();
                return 0;
            }
        }
    }

    private void audioStopMusic() {
        AudioManager audioManager = (AudioManager) getSystemService("audio");
        this.F = audioManager;
        if (audioManager != null) {
            audioManager.setMode(0);
            this.F.setSpeakerphoneOn(false);
        }
        this.F.requestAudioFocus(new g(), 3, 1);
        sendPauseKeyEvent(this.F);
    }

    private boolean checkAndRequestPermissions() {
        if (findUnaskedPermissions(this.i1).length <= 0) {
            return true;
        }
        showPermissionExplanationDialog();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkPermission() {
        for (String str : this.i1) {
            if (gx2.checkSelfPermission(this, str) != 0) {
                ActivityCompat.requestPermissions(this, this.i1, 200);
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkToConvertBeforeOpenDetail() {
        String recordPath = this.Q.getRecordPath();
        if (TextUtils.isEmpty(recordPath) || !new File(recordPath).exists() || new File(recordPath).length() == 0) {
            return;
        }
        Long l = this.Q.mid;
        if (recordPath.endsWith(".mp3")) {
            rlh.toVoiceNoteDetailPage(this, recordPath, this.Q.id, null);
            return;
        }
        if (tkh.isConverting(recordPath)) {
            return;
        }
        showAudioFormatLoading();
        File file = new File(recordPath);
        String strReplace = file.getName().replace(".pcm", "");
        tkh.convertPCMToMP3(this, l.longValue(), recordPath, new File(file.getParentFile(), strReplace + ".mp3").getAbsolutePath(), 44100, new f());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissAudioFormatLoading() {
        runOnUiThread(new Runnable() { // from class: ilh
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$dismissAudioFormatLoading$7();
            }
        });
    }

    private void dismissNotifyDialog() {
        Jl_Dialog jl_Dialog = this.C;
        if (jl_Dialog != null) {
            if (jl_Dialog.isShow() && !isDestroyed()) {
                this.C.dismiss();
            }
            this.C = null;
        }
    }

    private void dismissPermissionExplanationDialog() {
        u7c u7cVar = this.d;
        if (u7cVar != null) {
            if (u7cVar.isShowing()) {
                this.d.dismiss();
            }
            this.d = null;
        }
    }

    private void findMeeting() {
        List<VoiceNotesBean> all = this.c.getAll();
        if (all.isEmpty()) {
            this.a.clear();
            ((yd) this.binding).b.setVisibility(0);
        } else {
            ((yd) this.binding).b.setVisibility(8);
            this.a.clear();
            this.a.addAll(all);
        }
        List<VoiceNotesBean> list = this.a;
        if (list != null && !list.isEmpty()) {
            for (VoiceNotesBean voiceNotesBean : this.a) {
                StringBuilder sb = new StringBuilder();
                sb.append("MeetingBean createTime: ");
                sb.append(voiceNotesBean.getCreateTime());
            }
            Collections.sort(this.a, new i());
        }
        this.b.setList(this.a);
    }

    private String[] findUnaskedPermissions(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (gx2.checkSelfPermission(this, str) != 0) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    private String getVoiceNoteQaHtml() {
        return AiVoiceNoteApi.defaultVoiceNoteQaHtml + getVoiceNoteQaLanguageCode();
    }

    private String getVoiceNoteQaLanguageCode() {
        String language = ol.getInstance().getLanguage();
        return (TextUtils.isEmpty(language) || language.contains("zh")) ? "zh" : dpg.c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void httpSaveVoice() {
        showLoadingView();
        SaveVoiceNoteReq saveVoiceNoteReq = new SaveVoiceNoteReq();
        saveVoiceNoteReq.setTitle(this.Q.getTitle());
        saveVoiceNoteReq.setLanguage(this.Q.getLanguage());
        saveVoiceNoteReq.setVoiceDuration((int) this.Q.getRecordTime());
        this.M.saveVoiceNote(saveVoiceNoteReq);
    }

    private void initSwipeRecycleView() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        ((yd) this.binding).f.setSwipeMenuCreator(new a());
        c cVar = new c(new b());
        this.X = cVar;
        ((yd) this.binding).f.setOnItemMenuClickListener(cVar);
        this.b = new z9a(R.layout.item_meeting_info_layout_v2);
        ((yd) this.binding).f.setLayoutManager(linearLayoutManager);
        ((yd) this.binding).f.setAdapter(this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dismissAudioFormatLoading$7() {
        hl hlVar = this.k1;
        if (hlVar == null || !hlVar.isShowing()) {
            return;
        }
        this.k1.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        toMeeting();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$2(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$3(View view) {
        openAiTransQa();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAudioFormatLoading$6() {
        if (this.k1 == null) {
            this.k1 = new hl(this, getResources().getString(R.string.ai_voice_note_record_audio_format_tips));
        }
        if (this.k1.isShowing()) {
            return;
        }
        this.k1.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showNotifyDialog$4(View view, DialogFragment dialogFragment) {
        dismissNotifyDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showNotifyDialog$5(View view, DialogFragment dialogFragment) {
        dismissNotifyDialog();
        startNotificationSetting();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showReNameDialog$0(String str) {
        if (TextUtils.isEmpty(str)) {
            vdg.showToastShort(getResources().getString(R.string.ai_voice_note_please_input_record_title));
            return;
        }
        this.Z.setTitle(str);
        if (TextUtils.isEmpty(this.Z.getId())) {
            updateNoteTitleSuccess();
            return;
        }
        showLoadingView();
        this.M.updateNoteTitle(new UpdateNoteTitleReq(this.Z.id, str));
    }

    private void openAiTransQa() {
        Bundle bundle = new Bundle();
        Intent intent = new Intent(this, (Class<?>) CommonWebViewActivity.class);
        bundle.putString("url", getVoiceNoteQaHtml());
        bundle.putBoolean(CommonWebViewActivity.h1, false);
        bundle.putString(CommonWebViewActivity.k1, CommonWebViewActivity.j1);
        intent.putExtras(bundle);
        startActivity(intent);
        this.Y = true;
    }

    private void queryVoiceNodeLimitTime() {
        this.M.queryVoiceNodeLimitTime();
    }

    private void setDefTransTime() {
        ((yd) this.binding).C.m.setText(ol.getInstance().getDeviceName());
        ((yd) this.binding).C.f.setText(String.format(getResources().getString(R.string.voice_note_limit_time), "-", "-"));
    }

    private void showAudioFormatLoading() {
        runOnUiThread(new Runnable() { // from class: hlh
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$showAudioFormatLoading$6();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDelDialog(int i2) {
        hc2 hc2Var = new hc2(this, new d(i2));
        this.H = hc2Var;
        hc2Var.setTitle(getString(R.string.ai_voice_note_del_voice_note_confirm));
        this.H.show();
    }

    private void showNotifyDialog() {
        if (isFinishing() || isFinishing()) {
            return;
        }
        if (this.C == null) {
            this.C = new Jl_Dialog.Builder().title(getString(R.string.ai_voice_note_permission)).content(getString(R.string.ai_voice_note_string_notify_permission)).cancel(true).left(getString(R.string.ai_voice_note_cancel)).right(getString(R.string.ai_voice_note_to_setting)).leftClickListener(new Jl_Dialog.c() { // from class: klh
                @Override // com.watchfun.voicenotes.widget.Jl_Dialog.c
                public final void onClick(View view, DialogFragment dialogFragment) {
                    this.a.lambda$showNotifyDialog$4(view, dialogFragment);
                }
            }).rightClickListener(new Jl_Dialog.c() { // from class: llh
                @Override // com.watchfun.voicenotes.widget.Jl_Dialog.c
                public final void onClick(View view, DialogFragment dialogFragment) {
                    this.a.lambda$showNotifyDialog$5(view, dialogFragment);
                }
            }).build();
        }
        if (this.C.isShow()) {
            return;
        }
        this.C.show(getSupportFragmentManager(), "notify_dialogs");
    }

    private void showPermissionExplanationDialog() {
        dismissPermissionExplanationDialog();
        if (this.d == null) {
            this.d = new u7c(this, new h());
        }
        if (this.d.isShowing()) {
            return;
        }
        this.d.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showReNameDialog() {
        DialogRecordEditNewFragment dialogRecordEditNewFragment = this.h1;
        if (dialogRecordEditNewFragment == null || !dialogRecordEditNewFragment.isShow()) {
            String strShowDateToStr = sbg.ShowDateToStr(System.currentTimeMillis());
            if (!TextUtils.isEmpty(this.Z.getTitle())) {
                strShowDateToStr = this.Z.getTitle();
            }
            DialogRecordEditNewFragment dialogRecordEditNewFragment2 = DialogRecordEditNewFragment.getInstance(strShowDateToStr);
            this.h1 = dialogRecordEditNewFragment2;
            showDialogFragment(dialogRecordEditNewFragment2);
            this.h1.setOnEventEditDialog(new wlb() { // from class: jlh
                @Override // defpackage.wlb
                public final void onInput(String str) {
                    this.a.lambda$showReNameDialog$0(str);
                }
            });
        }
    }

    private void toMeeting() {
        if (checkAndRequestPermissions()) {
            if (com.blankj.utilcode.util.g.areNotificationsEnabled()) {
                startActivity(new Intent(this, (Class<?>) RecordActivityV2.class));
            } else {
                showNotifyDialog();
            }
        }
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public yd getViewBinding() {
        return yd.inflate(getLayoutInflater());
    }

    public void B(Activity activity) {
        if (ol.getInstance().isForceDarkModel()) {
            com.watchfun.theme.a.setStatusBarDark(this, true, false, false);
        } else {
            com.watchfun.theme.a.setStatusBarDark(this, ol.getInstance().getDefaultNightMode() == 2, false, false);
        }
    }

    public void dismissLoadingView() {
        hl hlVar = this.j1;
        if (hlVar != null) {
            hlVar.dismiss();
        }
    }

    @Override // com.watchfun.base.BaseActivity
    public void initData() {
        super.initData();
        this.c = VoiceNotesDatabase.getDatabase(this).messageDao();
        ri5 ri5Var = ri5.getInstance(this);
        this.N = ri5Var;
        ri5Var.addListener(this);
        oy8.get(BleConnectStatusEvent.EVENT_KEY_DISCONNECT_BT_CONNECT, Boolean.class).observe(this, this);
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        B(this);
        this.M = new tlh(this);
        this.L = new Handler();
        initSwipeRecycleView();
        ((yd) this.binding).e.setOnClickListener(new View.OnClickListener() { // from class: mlh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$1(view);
            }
        });
        ((yd) this.binding).c.setOnClickListener(new View.OnClickListener() { // from class: nlh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$2(view);
            }
        });
        audioStopMusic();
        this.b.setOnItemClickListener(new e());
        setDefTransTime();
        ((yd) this.binding).C.b.setOnClickListener(new View.OnClickListener() { // from class: olh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$3(view);
            }
        });
    }

    @Override // ri5.f
    public void onCancelled(@dza String str) {
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ri5 ri5Var = this.N;
        if (ri5Var != null) {
            ri5Var.removeListener(this);
        }
        Handler handler = this.L;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        hc2 hc2Var = this.H;
        if (hc2Var != null) {
            hc2Var.dismiss();
        }
        oy8.get(BleConnectStatusEvent.EVENT_KEY_DISCONNECT_BT_CONNECT, Boolean.class).removeObserver(this);
    }

    @Override // ri5.f
    public void onError(@dza String str, @dza String str2, ri5.g gVar) {
    }

    @Override // ri5.f
    public void onPaused(@dza String str) {
    }

    @Override // ri5.f
    public void onProgress(@dza String str, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append("onProgress: ");
        sb.append(i2);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i2, @kya String[] strArr, @kya int[] iArr) {
        super.onRequestPermissionsResult(i2, strArr, iArr);
        if (i2 == 200) {
            for (int i3 : iArr) {
                if (i3 != 0) {
                    vdg.showToastShort(getResources().getString(R.string.permission_system_set));
                    return;
                }
            }
            kxd.getInstance().putBoolean("SP_KEY_PERMISSIONSGRANTED", true);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.Y) {
            mh8.setLanguage(this);
            this.Y = false;
        }
        findMeeting();
        queryVoiceNodeLimitTime();
    }

    @Override // ri5.f
    public void onResumed(@dza String str) {
    }

    @Override // ri5.f
    public void onSuccess(@dza String str, @dza String str2, ri5.g gVar) {
    }

    @Override // qlh.b
    public void queryVoiceNodeLimitFail() {
    }

    @Override // qlh.b
    public void queryVoiceNodeLimitTimeSuccess(boolean z, int i2, int i3) {
        if (!z) {
            ((yd) this.binding).C.getRoot().setVisibility(8);
            return;
        }
        ((yd) this.binding).C.d.setMax(i2);
        ((yd) this.binding).C.d.setProgress(i3);
        ((yd) this.binding).C.getRoot().setVisibility(0);
        ((yd) this.binding).C.f.setText(String.format(getResources().getString(R.string.voice_note_limit_time), i3 + "", i2 + ""));
    }

    @Override // qlh.b
    public void saveVoiceNoteFail() {
        ToastUtils.showShort(getString(R.string.loading_no_net_view_text_hint));
        dismissLoadingView();
    }

    @Override // qlh.b
    public void saveVoiceNoteSuccess(SaveVoiceNoteResp saveVoiceNoteResp) {
        dismissLoadingView();
        try {
            this.Q.setId(saveVoiceNoteResp.getId());
            this.c.updateMeetInfo(this.Q);
        } catch (Exception e2) {
            Log.e("VoiceNoteActivityV2", "saveVoiceNoteSuccess: " + e2);
        }
        checkToConvertBeforeOpenDetail();
    }

    public void showLoadingView() {
        if (this.j1 == null) {
            this.j1 = new hl(this);
        }
        this.j1.show();
    }

    public void startNotificationSetting() {
        ApplicationInfo applicationInfo = getApplicationInfo();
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

    @Override // qlh.b
    public void updateNoteTitleFail() {
        dismissLoadingView();
        ToastUtils.showShort(getString(R.string.loading_no_net_view_text_hint));
    }

    @Override // qlh.b
    public void updateNoteTitleSuccess() {
        dismissLoadingView();
        this.c.updateMeetInfo(this.Z);
        this.b.setList(this.a);
        this.b.notifyItemChanged(this.g1);
        ToastUtils.showShort(getString(R.string.save_success));
    }

    @Override // defpackage.xgb
    public void onChanged(Boolean bool) {
        if (bool.booleanValue()) {
            oy8.get(BleConnectStatusEvent.EVENT_KEY_SHOW_DISCONNECT_BT_CONNECT_DIALOG, Boolean.class).post(Boolean.TRUE);
            finish();
        }
    }
}
