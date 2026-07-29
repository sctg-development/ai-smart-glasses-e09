package com.watchfun.voicenotes;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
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
import com.watchfun.transcommon.selectlau.SelectTransActivity;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.transcommon.utils.AppUtils;
import com.watchfun.voicenotes.bean.SaveVoiceNoteResp;
import com.watchfun.voicenotes.database.VoiceNotesBean;
import com.watchfun.voicenotes.database.VoiceNotesDao;
import com.watchfun.voicenotes.database.VoiceNotesDatabase;
import com.watchfun.voicenotes.widget.DialogRecordEditNewFragment;
import com.watchfun.voicenotes.widget.Jl_Dialog;
import defpackage.bnh;
import defpackage.dza;
import defpackage.gx2;
import defpackage.hc2;
import defpackage.hl;
import defpackage.hmb;
import defpackage.kxd;
import defpackage.kya;
import defpackage.lmb;
import defpackage.msf;
import defpackage.nr0;
import defpackage.nsf;
import defpackage.o5f;
import defpackage.ol;
import defpackage.osf;
import defpackage.ot;
import defpackage.psf;
import defpackage.qlh;
import defpackage.ri5;
import defpackage.sbg;
import defpackage.tkh;
import defpackage.u7c;
import defpackage.vdg;
import defpackage.wd;
import defpackage.wlb;
import defpackage.y6c;
import defpackage.y9a;
import defpackage.z9a;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class VoiceNoteActivityV1 extends BaseActivity<wd> implements MediaHelper.OnMediaKeyEvent, qlh.b, ri5.f {
    public static final String l1 = "VoiceNoteActivityV2";
    public Jl_Dialog C;
    public AudioManager F;
    public hc2 H;
    public Handler L;
    public ri5 M;
    public VoiceNotesBean N;
    public lmb Q;
    public boolean X;
    public boolean Y;
    public VoiceNotesBean Z;
    public y9a b;
    public VoiceNotesDao c;
    public u7c d;
    public bnh e;
    public TransLanguageData f;
    public int g1;
    public hl h1;
    public hl j1;
    public DialogRecordEditNewFragment k1;
    public String m;
    public List<VoiceNotesBean> a = new ArrayList();
    public String[] i1 = {y6c.G};

    public class a implements Comparator<VoiceNotesBean> {
        public a() {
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

    public class b implements osf {
        public b() {
        }

        @Override // defpackage.osf
        public void onCreateMenu(msf msfVar, msf msfVar2, int i) {
            psf psfVar = new psf(VoiceNoteActivityV1.this);
            psfVar.setImage(R.drawable.ic_voice_note_list_edit);
            psfVar.setWidth(o5f.dp2px(48.0f));
            psfVar.setHeight(o5f.dp2px(120.0f));
            psf psfVar2 = new psf(VoiceNoteActivityV1.this);
            psfVar2.setWidth(o5f.dp2px(12.0f));
            psf psfVar3 = new psf(VoiceNoteActivityV1.this);
            psfVar3.setImage(R.drawable.ic_voice_note_list_del);
            psfVar3.setWidth(o5f.dp2px(48.0f));
            psfVar3.setHeight(o5f.dp2px(120.0f));
            msfVar2.addMenuItem(psfVar);
            msfVar2.addMenuItem(psfVar2);
            msfVar2.addMenuItem(psfVar3);
            psf psfVar4 = new psf(VoiceNoteActivityV1.this);
            psfVar4.setWidth(o5f.dp2px(17.0f));
            msfVar2.addMenuItem(psfVar4);
        }
    }

    public class c implements z9a.a {
        public c() {
        }

        @Override // z9a.a
        public void onDel(int i) {
            StringBuilder sb = new StringBuilder();
            sb.append("onDel: ");
            sb.append(i);
            VoiceNoteActivityV1.this.showDelDialog(i);
        }

        @Override // z9a.a
        public void onEdit(int i) {
            VoiceNotesBean voiceNotesBean = (VoiceNotesBean) VoiceNoteActivityV1.this.a.get(i);
            VoiceNoteActivityV1.this.Z = voiceNotesBean;
            VoiceNoteActivityV1.this.g1 = i;
            VoiceNoteActivityV1.this.showReNameDialog(voiceNotesBean, i);
        }
    }

    public class d implements lmb {
        public final /* synthetic */ z9a.a a;

        public d(z9a.a aVar) {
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

    public class e implements hc2.a {
        public final /* synthetic */ int a;

        public e(int i) {
            this.a = i;
        }

        @Override // hc2.a
        public void onOk() {
            VoiceNotesBean voiceNotesBean = (VoiceNotesBean) VoiceNoteActivityV1.this.a.get(this.a);
            VoiceNoteActivityV1.this.a.remove(this.a);
            VoiceNoteActivityV1.this.b.setList(VoiceNoteActivityV1.this.a);
            String recordPath = voiceNotesBean.getRecordPath();
            if (!TextUtils.isEmpty(recordPath)) {
                File file = new File(recordPath);
                if (file.exists()) {
                    file.delete();
                }
            }
            VoiceNoteActivityV1.this.c.deleteMeetInfo(voiceNotesBean);
            if (VoiceNoteActivityV1.this.a.isEmpty()) {
                ((wd) ((BaseActivity) VoiceNoteActivityV1.this).binding).b.setVisibility(0);
            } else {
                ((wd) ((BaseActivity) VoiceNoteActivityV1.this).binding).b.setVisibility(8);
            }
        }
    }

    public class f implements hmb {
        public f() {
        }

        @Override // defpackage.hmb
        public void onItemClick(@kya nr0<?, ?> nr0Var, @kya View view, int i) {
            StringBuilder sb = new StringBuilder();
            sb.append("onItemClick: ");
            sb.append(((VoiceNotesBean) VoiceNoteActivityV1.this.a.get(i)).getRecordPath());
            VoiceNoteActivityV1 voiceNoteActivityV1 = VoiceNoteActivityV1.this;
            voiceNoteActivityV1.N = (VoiceNotesBean) voiceNoteActivityV1.a.get(i);
            VoiceNoteActivityV1 voiceNoteActivityV2 = VoiceNoteActivityV1.this;
            voiceNoteActivityV2.checkToConvertBeforeOpenDetail(voiceNoteActivityV2.N);
        }
    }

    public class g implements tkh.c {
        public final /* synthetic */ Long a;

        public g(Long l) {
            this.a = l;
        }

        @Override // tkh.c
        public void onFail() {
            VoiceNoteActivityV1.this.dismissAudioFormatLoading();
        }

        @Override // tkh.c
        public void onSuccess(String str) {
            VoiceNoteActivityV1.this.dismissAudioFormatLoading();
            StringBuilder sb = new StringBuilder();
            sb.append("转换mp3成功: ");
            sb.append(str);
            if (VoiceNoteActivityV1.this.isDestroyed() || VoiceNoteActivityV1.this.isFinishing()) {
                return;
            }
            Intent intent = new Intent(VoiceNoteActivityV1.this, (Class<?>) VoiceNoteRecordDetailActivity.class);
            intent.putExtra("mid", this.a);
            VoiceNoteActivityV1.this.startActivity(intent);
        }
    }

    public class h implements AudioManager.OnAudioFocusChangeListener {
        public h() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
        }
    }

    public class i implements bnh.b {
        public i() {
        }

        @Override // bnh.b
        public void onLanguageSelect() {
            VoiceNoteActivityV1 voiceNoteActivityV1 = VoiceNoteActivityV1.this;
            voiceNoteActivityV1.startToSelectTransActivity(voiceNoteActivityV1.m);
        }

        @Override // bnh.b
        public void onSure(String str) {
            Intent intent = new Intent(VoiceNoteActivityV1.this, (Class<?>) RecordActivity.class);
            intent.putExtra("noteName", str);
            intent.putExtra(RecordActivity.p1, VoiceNoteActivityV1.this.Y);
            intent.putExtra(RecordActivity.o1, VoiceNoteActivityV1.this.X);
            VoiceNoteActivityV1.this.startActivity(intent);
            VoiceNoteActivityV1.this.e.dismiss();
        }
    }

    public class j implements PermissionExplanationDialog.OnClickListListener {
        public j() {
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onOk() {
            VoiceNoteActivityV1.this.checkPermission();
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onRefuse() {
            Toast.makeText(VoiceNoteActivityV1.this, R.string.ai_voice_note_permission_tip5, 0).show();
        }
    }

    private void audioStopMusic() {
        AudioManager audioManager = (AudioManager) getSystemService("audio");
        this.F = audioManager;
        if (audioManager != null) {
            audioManager.setMode(0);
            this.F.setSpeakerphoneOn(false);
        }
        this.F.requestAudioFocus(new h(), 3, 1);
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
    public void checkToConvertBeforeOpenDetail(VoiceNotesBean voiceNotesBean) {
        String recordPath = voiceNotesBean.getRecordPath();
        if (TextUtils.isEmpty(recordPath) || !new File(recordPath).exists() || new File(recordPath).length() == 0) {
            return;
        }
        Long l = voiceNotesBean.mid;
        if (recordPath.endsWith(".mp3")) {
            Intent intent = new Intent(this, (Class<?>) VoiceNoteRecordDetailActivity.class);
            intent.putExtra("mid", l);
            startActivity(intent);
        } else {
            if (tkh.isConverting(recordPath)) {
                return;
            }
            showAudioFormatLoading();
            File file = new File(recordPath);
            String strReplace = file.getName().replace(".pcm", "");
            tkh.convertPCMToMP3(this, l.longValue(), recordPath, new File(file.getParentFile(), strReplace + ".mp3").getAbsolutePath(), 44100, new g(l));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissAudioFormatLoading() {
        runOnUiThread(new Runnable() { // from class: flh
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$dismissAudioFormatLoading$3();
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
            ((wd) this.binding).b.setVisibility(0);
        } else {
            ((wd) this.binding).b.setVisibility(8);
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
            Collections.sort(this.a, new a());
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

    private void initLanguage() {
        TransLanguageData transLanguageData = AppUtils.getTransLanguageData(kxd.getInstance().getString("language_voice_notes"));
        this.f = transLanguageData;
        if (transLanguageData != null) {
            this.m = AiLangUtil.getValue(this, transLanguageData.getKeyName());
        } else {
            TransLanguageData transLanguageData2 = new TransLanguageData();
            this.f = transLanguageData2;
            transLanguageData2.setTransId(1);
            this.f.setDefaultName("中文");
            this.f.setSelect(true);
            this.f.setVoiceName("xiaoyan");
            this.f.setIatLanguage("zh-CN");
            this.f.setLangKey("zh-Hans");
            this.f.setUseMicTTS(true);
            this.f.setKeyName("zh_name");
            kxd.getInstance().putString("language_voice_notes", TransLanguageData.toJson(this.f));
            this.m = "中文";
        }
        bnh bnhVar = this.e;
        if (bnhVar != null) {
            bnhVar.setLanguage(this.m);
        }
    }

    private void initSwipeRecycleView() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        ((wd) this.binding).f.setSwipeMenuCreator(new b());
        d dVar = new d(new c());
        this.Q = dVar;
        ((wd) this.binding).f.setOnItemMenuClickListener(dVar);
        this.b = new y9a(R.layout.item_meeting_info_layout_v1);
        ((wd) this.binding).f.setLayoutManager(linearLayoutManager);
        ((wd) this.binding).f.setAdapter(this.b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dismissAudioFormatLoading$3() {
        hl hlVar = this.h1;
        if (hlVar == null || !hlVar.isShowing()) {
            return;
        }
        this.h1.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        toMeeting();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAudioFormatLoading$2() {
        if (this.h1 == null) {
            this.h1 = new hl(this, getResources().getString(R.string.ai_voice_note_record_audio_format_tips));
        }
        if (this.h1.isShowing()) {
            return;
        }
        this.h1.show();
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
    public /* synthetic */ void lambda$showReNameDialog$6(int i2, String str, String str2) {
        VoiceNotesBean voiceNotesBean = this.a.get(i2);
        if (!TextUtils.isEmpty(str2)) {
            str = str2;
        }
        voiceNotesBean.setTitle(str);
        this.c.updateMeetInfo(voiceNotesBean);
        this.b.setList(this.a);
        this.b.notifyItemChanged(i2);
        ToastUtils.showShort(getString(com.watchfun.transcommon.R.string.save_success));
    }

    private void showAudioFormatLoading() {
        runOnUiThread(new Runnable() { // from class: clh
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$showAudioFormatLoading$2();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDelDialog(int i2) {
        hc2 hc2Var = new hc2(this, new e(i2));
        this.H = hc2Var;
        hc2Var.setTitle(getString(R.string.ai_voice_note_del_voice_note_confirm));
        this.H.show();
    }

    private void showNotifyDialog() {
        if (isFinishing() || isFinishing()) {
            return;
        }
        if (this.C == null) {
            this.C = new Jl_Dialog.Builder().title(getString(R.string.ai_voice_note_permission)).content(getString(R.string.ai_voice_note_string_notify_permission)).cancel(true).left(getString(R.string.ai_voice_note_cancel)).right(getString(R.string.ai_voice_note_to_setting)).leftClickListener(new Jl_Dialog.c() { // from class: dlh
                @Override // com.watchfun.voicenotes.widget.Jl_Dialog.c
                public final void onClick(View view, DialogFragment dialogFragment) {
                    this.a.lambda$showNotifyDialog$4(view, dialogFragment);
                }
            }).rightClickListener(new Jl_Dialog.c() { // from class: elh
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
            this.d = new u7c(this, new j());
        }
        if (this.d.isShowing()) {
            return;
        }
        this.d.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showReNameDialog(VoiceNotesBean voiceNotesBean, final int i2) {
        DialogRecordEditNewFragment dialogRecordEditNewFragment = this.k1;
        if (dialogRecordEditNewFragment == null || !dialogRecordEditNewFragment.isShow()) {
            final String strShowDateToStr = sbg.ShowDateToStr(System.currentTimeMillis());
            DialogRecordEditNewFragment dialogRecordEditNewFragment2 = DialogRecordEditNewFragment.getInstance(TextUtils.isEmpty(voiceNotesBean.getTitle()) ? strShowDateToStr : voiceNotesBean.getTitle());
            this.k1 = dialogRecordEditNewFragment2;
            showDialogFragment(dialogRecordEditNewFragment2);
            this.k1.setOnEventEditDialog(new wlb() { // from class: glh
                @Override // defpackage.wlb
                public final void onInput(String str) {
                    this.a.lambda$showReNameDialog$6(i2, strShowDateToStr, str);
                }
            });
        }
    }

    private void showStartVoiceNotesDialog() {
        if (this.e == null) {
            this.e = new bnh(this, new i());
        }
        if (this.e.isShowing()) {
            return;
        }
        this.e.show();
        this.e.setLanguage(this.m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startToSelectTransActivity(String str) {
        Intent intent = new Intent(this, (Class<?>) SelectTransActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString(SelectTransActivity.KEY_TITLE, str);
        bundle.putString(SelectTransActivity.KEY_OTHER_TITLE, "");
        bundle.putInt(SelectTransActivity.KEY_TYPE, 1);
        bundle.putInt(SelectTransActivity.KEY_ACTION_TYPE, 6);
        intent.putExtras(bundle);
        startActivity(intent);
    }

    private void toMeeting() {
        if (checkAndRequestPermissions()) {
            if (com.blankj.utilcode.util.g.areNotificationsEnabled()) {
                showStartVoiceNotesDialog();
            } else {
                showNotifyDialog();
            }
        }
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public wd getViewBinding() {
        return wd.inflate(getLayoutInflater());
    }

    public void E(Activity activity) {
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
        this.X = getIntent().getBooleanExtra(RecordActivity.o1, false);
        this.Y = getIntent().getBooleanExtra(RecordActivity.p1, false);
        ri5 ri5Var = ri5.getInstance(this);
        this.M = ri5Var;
        ri5Var.addListener(this);
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        this.L = new Handler();
        E(this);
        initSwipeRecycleView();
        ((wd) this.binding).e.setOnClickListener(new View.OnClickListener() { // from class: alh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$0(view);
            }
        });
        ((wd) this.binding).c.setOnClickListener(new View.OnClickListener() { // from class: blh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initView$1(view);
            }
        });
        audioStopMusic();
        this.b.setOnItemClickListener(new f());
    }

    @Override // ri5.f
    public void onCancelled(@dza String str) {
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ri5 ri5Var = this.M;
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
        initLanguage();
        findMeeting();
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
    }

    @Override // qlh.b
    public void saveVoiceNoteFail() {
    }

    @Override // qlh.b
    public void saveVoiceNoteSuccess(SaveVoiceNoteResp saveVoiceNoteResp) {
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
}
