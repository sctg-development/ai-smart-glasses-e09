package com.watchfun.voicenotes;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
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
import com.watchfun.voicenotes.database.VoiceNotesBean;
import com.watchfun.voicenotes.database.VoiceNotesDao;
import com.watchfun.voicenotes.database.VoiceNotesDatabase;
import com.watchfun.voicenotes.widget.DialogRecordEditNewFragment;
import com.watchfun.voicenotes.widget.DialogRecordMenuFragment;
import com.watchfun.voicenotes.widget.WatchDialog;
import defpackage.bnh;
import defpackage.gx2;
import defpackage.hl;
import defpackage.kxd;
import defpackage.kya;
import defpackage.ol;
import defpackage.ot;
import defpackage.tkh;
import defpackage.ud;
import defpackage.ulb;
import defpackage.umh;
import defpackage.vdg;
import defpackage.wlb;
import defpackage.y6c;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class VoiceNoteActivity extends BaseActivity<ud> implements MediaHelper.OnMediaKeyEvent {
    public bnh C;
    public TransLanguageData F;
    public String H;
    public WatchDialog L;
    public AudioManager M;
    public hl N;
    public boolean a;
    public boolean b;
    public umh d;
    public VoiceNotesDao f;
    public PermissionExplanationDialog m;
    public List<VoiceNotesBean> c = new ArrayList();
    public int e = 10086;
    public String[] Q = {y6c.G};

    public class a implements umh.a {
        public a() {
        }

        @Override // umh.a
        public void onItemClick(int i) {
            VoiceNoteActivity.this.checkToConvertBeforeOpenDetail((VoiceNotesBean) VoiceNoteActivity.this.c.get(i));
        }
    }

    public class b implements umh.b {

        public class a implements ulb {
            public final /* synthetic */ int a;

            /* JADX INFO: renamed from: com.watchfun.voicenotes.VoiceNoteActivity$b$a$a, reason: collision with other inner class name */
            public class C0289a implements wlb {
                public C0289a() {
                }

                @Override // defpackage.wlb
                public void onInput(String str) {
                    VoiceNotesBean voiceNotesBean = (VoiceNotesBean) VoiceNoteActivity.this.c.get(a.this.a);
                    if (TextUtils.isEmpty(str)) {
                        str = AppUtils.getCollectTime(Long.parseLong(voiceNotesBean.getCreateTime())) + VoiceNoteActivity.this.getString(com.watchfun.transcommon.R.string.recording);
                    }
                    voiceNotesBean.setTitle(str);
                    VoiceNoteActivity.this.f.updateMeetInfo(voiceNotesBean);
                    VoiceNoteActivity.this.d.setData(VoiceNoteActivity.this.c);
                    VoiceNoteActivity.this.d.notifyItemChanged(a.this.a);
                    ToastUtils.showShort(VoiceNoteActivity.this.getString(com.watchfun.transcommon.R.string.save_success));
                }
            }

            public a(int i) {
                this.a = i;
            }

            @Override // defpackage.ulb
            public void onKeyEvent(int i) {
                if (i != 1) {
                    if (i == 2) {
                        DialogRecordEditNewFragment dialogRecordEditNewFragment = DialogRecordEditNewFragment.getInstance(((VoiceNotesBean) VoiceNoteActivity.this.c.get(this.a)).getTitle());
                        VoiceNoteActivity.this.showDialogFragment(dialogRecordEditNewFragment);
                        dialogRecordEditNewFragment.setOnEventEditDialog(new C0289a());
                        return;
                    }
                    return;
                }
                VoiceNotesBean voiceNotesBean = (VoiceNotesBean) VoiceNoteActivity.this.c.get(this.a);
                String recordPath = voiceNotesBean.getRecordPath();
                if (!TextUtils.isEmpty(recordPath)) {
                    File file = new File(recordPath);
                    if (file.exists()) {
                        file.delete();
                    }
                }
                VoiceNoteActivity.this.f.deleteMeetInfo(voiceNotesBean);
                VoiceNoteActivity.this.c.remove(this.a);
                VoiceNoteActivity.this.d.setData(VoiceNoteActivity.this.c);
            }
        }

        public b() {
        }

        @Override // umh.b
        public void onItemLongClick(int i) {
            DialogRecordMenuFragment dialogRecordMenuFragment = new DialogRecordMenuFragment();
            VoiceNoteActivity.this.showDialogFragment(dialogRecordMenuFragment);
            dialogRecordMenuFragment.setOnEventDialog(new a(i));
        }
    }

    public class c implements tkh.c {
        public final /* synthetic */ Long a;

        public c(Long l) {
            this.a = l;
        }

        @Override // tkh.c
        public void onFail() {
            VoiceNoteActivity.this.dismissAudioFormatLoading();
        }

        @Override // tkh.c
        public void onSuccess(String str) {
            VoiceNoteActivity.this.dismissAudioFormatLoading();
            if (VoiceNoteActivity.this.isDestroyed() || VoiceNoteActivity.this.isFinishing()) {
                return;
            }
            Intent intent = new Intent(VoiceNoteActivity.this, (Class<?>) VoiceNoteRecordDetailActivity.class);
            intent.putExtra("mid", this.a);
            VoiceNoteActivity.this.startActivity(intent);
        }
    }

    public class d implements AudioManager.OnAudioFocusChangeListener {
        public d() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
        }
    }

    public class e implements bnh.b {
        public e() {
        }

        @Override // bnh.b
        public void onLanguageSelect() {
            VoiceNoteActivity voiceNoteActivity = VoiceNoteActivity.this;
            voiceNoteActivity.startToSelectTransActivity(voiceNoteActivity.H);
        }

        @Override // bnh.b
        public void onSure(String str) {
            Intent intent = new Intent(VoiceNoteActivity.this, (Class<?>) RecordActivity.class);
            intent.putExtra("noteName", str);
            intent.putExtra(RecordActivity.p1, VoiceNoteActivity.this.b);
            intent.putExtra(RecordActivity.o1, VoiceNoteActivity.this.a);
            VoiceNoteActivity.this.startActivity(intent);
            VoiceNoteActivity.this.C.dismiss();
        }
    }

    public class f implements PermissionExplanationDialog.OnClickListListener {
        public f() {
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onOk() {
            VoiceNoteActivity.this.checkPermission();
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onRefuse() {
            Toast.makeText(VoiceNoteActivity.this, R.string.ai_voice_note_permission_tip5, 0).show();
        }
    }

    public class g implements Comparator<VoiceNotesBean> {
        public g() {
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
        this.M = audioManager;
        if (audioManager != null) {
            audioManager.setMode(0);
            this.M.setSpeakerphoneOn(false);
        }
        this.M.requestAudioFocus(new d(), 3, 1);
        sendPauseKeyEvent(this.M);
    }

    private boolean checkAndRequestPermissions() {
        if (findUnaskedPermissions(this.Q).length <= 0) {
            return true;
        }
        showPermissionExplanationDialog();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkPermission() {
        for (String str : this.Q) {
            if (gx2.checkSelfPermission(this, str) != 0) {
                ActivityCompat.requestPermissions(this, this.Q, 200);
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
            tkh.convertPCMToMP3(this, l.longValue(), recordPath, new File(file.getParentFile(), strReplace + ".mp3").getAbsolutePath(), 44100, new c(l));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissAudioFormatLoading() {
        runOnUiThread(new Runnable() { // from class: zkh
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$dismissAudioFormatLoading$3();
            }
        });
    }

    private void dismissNotifyDialog() {
        WatchDialog watchDialog = this.L;
        if (watchDialog != null) {
            if (watchDialog.isShow() && !isDestroyed()) {
                this.L.dismiss();
            }
            this.L = null;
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

    private void findMeeting() {
        List<VoiceNotesBean> all = this.f.getAll();
        if (all.isEmpty()) {
            ((ud) this.binding).b.setVisibility(0);
        } else {
            ((ud) this.binding).b.setVisibility(8);
            this.c.clear();
            this.c.addAll(all);
        }
        List<VoiceNotesBean> list = this.c;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (VoiceNotesBean voiceNotesBean : this.c) {
            StringBuilder sb = new StringBuilder();
            sb.append("VoiceNotesBean createTime: ");
            sb.append(voiceNotesBean.getCreateTime());
        }
        Collections.sort(this.c, new g());
        this.d.setData(this.c);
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
        this.F = transLanguageData;
        if (transLanguageData != null) {
            this.H = AiLangUtil.getValue(this, transLanguageData.getKeyName());
        } else {
            TransLanguageData transLanguageData2 = new TransLanguageData();
            this.F = transLanguageData2;
            transLanguageData2.setTransId(1);
            this.F.setDefaultName("中文");
            this.F.setSelect(true);
            this.F.setVoiceName("xiaoyan");
            this.F.setIatLanguage("zh-CN");
            this.F.setLangKey("zh-Hans");
            this.F.setUseMicTTS(true);
            this.F.setKeyName("zh_name");
            kxd.getInstance().putString("language_voice_notes", TransLanguageData.toJson(this.F));
            this.H = "中文";
        }
        bnh bnhVar = this.C;
        if (bnhVar != null) {
            bnhVar.setLanguage(this.H);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$dismissAudioFormatLoading$3() {
        hl hlVar = this.N;
        if (hlVar == null || !hlVar.isShowing()) {
            return;
        }
        this.N.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setLister$0(View view) {
        toMeeting();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setLister$1(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showAudioFormatLoading$2() {
        if (this.N == null) {
            this.N = new hl(this, getResources().getString(R.string.ai_voice_note_record_audio_format_tips));
        }
        if (this.N.isShowing()) {
            return;
        }
        this.N.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showNotifyDialog$4(View view, DialogFragment dialogFragment) {
        dismissNotifyDialog();
        showStartVoiceNotesDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showNotifyDialog$5(View view, DialogFragment dialogFragment) {
        dismissNotifyDialog();
        startNotificationSetting();
    }

    private void setLister() {
        ((ud) this.binding).e.setOnClickListener(new View.OnClickListener() { // from class: xkh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setLister$0(view);
            }
        });
        ((ud) this.binding).c.setOnClickListener(new View.OnClickListener() { // from class: ykh
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$setLister$1(view);
            }
        });
        this.d.setOnItemClickListener(new a());
        this.d.setOnItemLongClickListener(new b());
    }

    private void showAudioFormatLoading() {
        runOnUiThread(new Runnable() { // from class: ukh
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$showAudioFormatLoading$2();
            }
        });
    }

    private void showNotifyDialog() {
        if (isFinishing()) {
            return;
        }
        if (this.L == null) {
            this.L = new WatchDialog.Builder().title(getString(R.string.ai_voice_note_permission)).content(getString(R.string.ai_voice_note_string_notify_permission)).cancel(true).left(getString(R.string.ai_voice_note_cancel)).leftColor(getResources().getColor(com.watchfun.transcommon.R.color.gray_d4d4d4)).right(getString(R.string.ai_voice_note_to_setting)).rightColor(getResources().getColor(com.watchfun.transcommon.R.color.text_important_color)).leftClickListener(new WatchDialog.c() { // from class: vkh
                @Override // com.watchfun.voicenotes.widget.WatchDialog.c
                public final void onClick(View view, DialogFragment dialogFragment) {
                    this.a.lambda$showNotifyDialog$4(view, dialogFragment);
                }
            }).rightClickListener(new WatchDialog.c() { // from class: wkh
                @Override // com.watchfun.voicenotes.widget.WatchDialog.c
                public final void onClick(View view, DialogFragment dialogFragment) {
                    this.a.lambda$showNotifyDialog$5(view, dialogFragment);
                }
            }).build();
        }
        if (this.L.isShow()) {
            return;
        }
        this.L.show(getSupportFragmentManager(), "notify_dialog");
    }

    private void showPermissionExplanationDialog() {
        dismissPermissionExplanationDialog();
        if (this.m == null) {
            this.m = new PermissionExplanationDialog(this, new f());
        }
        if (this.m.isShowing()) {
            return;
        }
        this.m.show();
    }

    private void showStartVoiceNotesDialog() {
        if (this.C == null) {
            this.C = new bnh(this, new e());
        }
        if (this.C.isShowing()) {
            return;
        }
        this.C.show();
        this.C.setLanguage(this.H);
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
    public void initData() {
        super.initData();
        this.f = VoiceNotesDatabase.getDatabase(this).messageDao();
        this.a = getIntent().getBooleanExtra(RecordActivity.o1, false);
        this.b = getIntent().getBooleanExtra(RecordActivity.p1, false);
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        x(this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        umh umhVar = new umh(this);
        this.d = umhVar;
        umhVar.setData(this.c);
        ((ud) this.binding).f.setLayoutManager(linearLayoutManager);
        ((ud) this.binding).f.setAdapter(this.d);
        audioStopMusic();
        setLister();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, @kya String[] strArr, @kya int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == 200) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    vdg.showToastShort(getString(com.watchfun.transcommon.R.string.permission_system_set));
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

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public ud getViewBinding() {
        return ud.inflate(getLayoutInflater());
    }

    public void x(Activity activity) {
        if (ol.getInstance().isForceDarkModel()) {
            com.watchfun.theme.a.setStatusBarDark(this, true, false, false);
        } else {
            com.watchfun.theme.a.setStatusBarDark(this, ol.getInstance().getDefaultNightMode() == 2, false, false);
        }
    }
}
