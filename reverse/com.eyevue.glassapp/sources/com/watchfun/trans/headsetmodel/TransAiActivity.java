package com.watchfun.trans.headsetmodel;

import android.graphics.drawable.Drawable;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.watchfun.base.BaseActivity;
import com.watchfun.trans.database.transear.TransHeadSetMessageDatabase;
import com.watchfun.trans.headsetmodel.TransAiActivity;
import com.watchfun.transcommon.R;
import com.watchfun.transcommon.base.BaseAsrActivity;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.enunmode.TransActionEnumMode;
import com.watchfun.transcommon.manager.ai.MediaHelper;
import com.watchfun.transcommon.manager.trans.AudioPlayerManager;
import com.watchfun.transcommon.manager.trans.MediaNewButtonReceiver;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.transcommon.widget.BottomEditView;
import com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog;
import com.watchfun.translatemodule.TranslateWebSocketManager;
import defpackage.e0b;
import defpackage.e9;
import defpackage.eva;
import defpackage.gx2;
import defpackage.j9h;
import defpackage.kxd;
import defpackage.ljg;
import defpackage.mjg;
import defpackage.nrf;
import defpackage.ojg;
import defpackage.q74;
import defpackage.qc2;
import defpackage.r59;
import defpackage.rc4;
import defpackage.slg;
import defpackage.smd;
import defpackage.u7g;
import defpackage.vdg;
import defpackage.yi5;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.OptionalInt;
import java.util.function.IntPredicate;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes6.dex */
public class TransAiActivity extends BaseAsrActivity<e9, TransHeadSetMessageDatabase> implements AudioPlayerManager.AudioPlayerListener, MediaNewButtonReceiver.IKeyDownListener, MediaHelper.OnMediaKeyEvent {
    public static final String L = "TransAiActivity";
    public ljg F;
    public int H;
    public com.watchfun.trans.headsetmodel.a a;
    public mjg b;
    public MediaPlayer c;
    public MediaNewButtonReceiver e;
    public AudioManager f;
    public long m;
    public boolean d = false;
    public boolean C = false;

    public class a implements PhoneEarModelShowTipDialog.OnDialogClickListener {
        public final /* synthetic */ int a;

        public a(final int val$projectType) {
            this.a = val$projectType;
        }

        @Override // com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog.OnDialogClickListener
        public void onCancel(boolean isChecked) {
            StringBuilder sb = new StringBuilder();
            sb.append("projectType =");
            sb.append(this.a);
            if (this.a == 2) {
                kxd.getInstance().putBoolean("SP_KEY_PHONE_GLASSES_MODEL_TIP", isChecked);
            } else {
                kxd.getInstance().putBoolean("SP_KEY_PHONE_EAR_MODEL_TIP", isChecked);
            }
        }
    }

    public class b implements AudioManager.OnAudioFocusChangeListener {
        public b() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
        }
    }

    public class c implements MediaPlayer.OnCompletionListener {
        public c() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mp) {
            TransAiActivity.this.c.reset();
            TransAiActivity.this.setupMediaPlayer();
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransAiActivity.this.finish();
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (TransAiActivity.this.isAsring()) {
                return;
            }
            TransAiActivity.this.exchangeLanguage();
            TextView textView = ((e9) ((BaseActivity) TransAiActivity.this).binding).e;
            TransAiActivity transAiActivity = TransAiActivity.this;
            textView.setText(AiLangUtil.getValue(transAiActivity, ((BaseAsrActivity) transAiActivity).fromLanguageData.getKeyName()));
            TextView textView2 = ((e9) ((BaseActivity) TransAiActivity.this).binding).f;
            TransAiActivity transAiActivity2 = TransAiActivity.this;
            textView2.setText(AiLangUtil.getValue(transAiActivity2, ((BaseAsrActivity) transAiActivity2).fromLanguageData.getKeyName()));
            TextView textView3 = ((e9) ((BaseActivity) TransAiActivity.this).binding).d;
            TransAiActivity transAiActivity3 = TransAiActivity.this;
            textView3.setText(AiLangUtil.getValue(transAiActivity3, ((BaseAsrActivity) transAiActivity3).toLanguageData.getKeyName()));
            TextView textView4 = ((e9) ((BaseActivity) TransAiActivity.this).binding).m;
            TransAiActivity transAiActivity4 = TransAiActivity.this;
            textView4.setText(AiLangUtil.getValue(transAiActivity4, ((BaseAsrActivity) transAiActivity4).toLanguageData.getKeyName()));
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransAiActivity.this.startSelectTransActivity(((e9) ((BaseActivity) TransAiActivity.this).binding).e.getText().toString(), ((e9) ((BaseActivity) TransAiActivity.this).binding).m.getText().toString(), 1, TransActionEnumMode.PHONE_HEADSET_TYPE.getCode());
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransAiActivity.this.startSelectTransActivity(((e9) ((BaseActivity) TransAiActivity.this).binding).m.getText().toString(), ((e9) ((BaseActivity) TransAiActivity.this).binding).e.getText().toString(), 2, TransActionEnumMode.PHONE_HEADSET_TYPE.getCode());
        }
    }

    public class h implements View.OnClickListener {
        public final /* synthetic */ int a;

        public h(final int val$projectType) {
            this.a = val$projectType;
        }

        @Override // android.view.View.OnClickListener
        @smd(api = 26)
        public void onClick(View v) {
            if (TransAiActivity.this.checkAndRequestPermissions()) {
                if (!eva.isNetworkAvailable(TransAiActivity.this)) {
                    vdg.showToastShort(TransAiActivity.this.getString(R.string.loading_no_net_view_text_hint));
                    return;
                }
                if (this.a == 2) {
                    TransAiActivity transAiActivity = TransAiActivity.this;
                    ((e9) ((BaseActivity) TransAiActivity.this).binding).i1.setText(TransAiActivity.this.getString(R.string.str_recorder_dialog_glasses_tip) + j9h.c + AiLangUtil.getValue(transAiActivity, ((BaseAsrActivity) transAiActivity).toLanguageData.getKeyName()));
                } else {
                    TransAiActivity transAiActivity2 = TransAiActivity.this;
                    ((e9) ((BaseActivity) TransAiActivity.this).binding).i1.setText(TransAiActivity.this.getString(R.string.str_recorder_dialog_ear_tip) + j9h.c + AiLangUtil.getValue(transAiActivity2, ((BaseAsrActivity) transAiActivity2).toLanguageData.getKeyName()));
                }
                TransAiActivity.this.gptEarVoice();
            }
        }
    }

    public class i implements View.OnClickListener {
        public final /* synthetic */ int a;

        public i(final int val$projectType) {
            this.a = val$projectType;
        }

        @Override // android.view.View.OnClickListener
        @smd(api = 26)
        public void onClick(View v) {
            if (TransAiActivity.this.checkAndRequestPermissions()) {
                if (!eva.isNetworkAvailable(TransAiActivity.this)) {
                    vdg.showToastShort(TransAiActivity.this.getString(R.string.loading_no_net_view_text_hint));
                    return;
                }
                if (this.a == 2) {
                    TransAiActivity transAiActivity = TransAiActivity.this;
                    ((e9) ((BaseActivity) TransAiActivity.this).binding).i1.setText(TransAiActivity.this.getString(R.string.str_recorder_dialog_glasses_tip) + j9h.c + AiLangUtil.getValue(transAiActivity, ((BaseAsrActivity) transAiActivity).fromLanguageData.getKeyName()));
                } else {
                    TransAiActivity transAiActivity2 = TransAiActivity.this;
                    ((e9) ((BaseActivity) TransAiActivity.this).binding).i1.setText(TransAiActivity.this.getString(R.string.str_recorder_dialog_ear_tip) + j9h.c + AiLangUtil.getValue(transAiActivity2, ((BaseAsrActivity) transAiActivity2).fromLanguageData.getKeyName()));
                }
                TransAiActivity.this.gptPhoneVoice();
            }
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (System.currentTimeMillis() - TransAiActivity.this.m <= 500) {
                return;
            }
            TransAiActivity.this.m = System.currentTimeMillis();
            TransAiActivity.this.voiceViewGone();
        }
    }

    public class k implements com.watchfun.trans.headsetmodel.a.g {

        public class a implements Runnable {
            public final /* synthetic */ View a;

            public a(final View val$v) {
                this.a = val$v;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.setScaleX(1.0f);
                this.a.setScaleY(1.0f);
            }
        }

        public k() {
        }

        @Override // com.watchfun.trans.headsetmodel.a.g
        public void click(boolean isSelect) {
            TransAiActivity.this.C = isSelect;
            ((e9) ((BaseActivity) TransAiActivity.this).binding).c.setViewSelected(TransAiActivity.this.C);
        }

        @Override // com.watchfun.trans.headsetmodel.a.g
        public void onItemChatPlayVoice(View v, int postion, ljg xfAiMessage) {
            ((BaseAsrActivity) TransAiActivity.this).type = xfAiMessage.getType();
            v.setScaleX(1.2f);
            v.setScaleY(1.2f);
            v.postDelayed(new a(v), 3500L);
            if (!TextUtils.isEmpty(xfAiMessage.getVoicePath())) {
                if (yi5.isFileExists(xfAiMessage.getVoicePath())) {
                    TransAiActivity.this.playFile(yi5.getFileByPath(xfAiMessage.getVoicePath()));
                    return;
                } else {
                    TransAiActivity.this.startTTS(xfAiMessage.getTransResult(), xfAiMessage.getIsLangCode(), xfAiMessage.getVoicePath());
                    return;
                }
            }
            String str = TranslateWebSocketManager.getInstance().getOutputPath() + rc4.b + System.currentTimeMillis() + ".mp3";
            TransAiActivity.this.startTTS(xfAiMessage.getTransResult(), xfAiMessage.getIsLangCode(), str);
            xfAiMessage.setVoicePath(str);
            TransAiActivity.this.a.updateChangedItemBean(xfAiMessage, postion);
            TransAiActivity.this.b.updateVoicePathById(xfAiMessage.getId(), str);
        }

        @Override // com.watchfun.trans.headsetmodel.a.g
        public void onItemLongClick(View v, int postion, ljg xfAiMessage, boolean isEditMode) {
            ((e9) ((BaseActivity) TransAiActivity.this).binding).c.setEditMode(isEditMode);
            TransAiActivity.this.updateRecyclerViewBottomMargin(isEditMode);
            ((e9) ((BaseActivity) TransAiActivity.this).binding).C.setVisibility(isEditMode ? 8 : 0);
        }
    }

    public class l implements BottomEditView.OnEditClickListener {
        public l() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDelete$0() {
            Iterator<ljg> it = TransAiActivity.this.b.getAll().iterator();
            while (it.hasNext()) {
                yi5.delete(it.next().getVoicePath());
            }
            TransAiActivity.this.b.deleteAll();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onCancel() {
            TransAiActivity.this.a.setEditMode(false);
            ((e9) ((BaseActivity) TransAiActivity.this).binding).C.setVisibility(0);
            TransAiActivity.this.updateRecyclerViewBottomMargin(false);
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onDelete(boolean isAllSelect) {
            if (isAllSelect) {
                com.blankj.utilcode.util.k.getCachedPool().execute(new Runnable() { // from class: zhg
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onDelete$0();
                    }
                });
            } else {
                for (ljg ljgVar : TransAiActivity.this.a.getSelectData()) {
                    TransAiActivity.this.b.deleteSelectData(ljgVar.getMessageTime());
                    yi5.delete(ljgVar.getVoicePath());
                }
            }
            TransAiActivity.this.a.removeSelectData();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onSelect(boolean isAllSelect) {
            TransAiActivity.this.a.setAllSelectState(isAllSelect);
        }
    }

    private void audioStopMusic() {
        this.f = (AudioManager) getSystemService("audio");
        this.f.requestAudioFocus(new b(), 3, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gptEarVoice() {
        if (System.currentTimeMillis() - this.m <= 500) {
            return;
        }
        this.m = System.currentTimeMillis();
        this.type = this.earType;
        showGptVoice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gptPhoneVoice() {
        if (System.currentTimeMillis() - this.m <= 500) {
            return;
        }
        this.m = System.currentTimeMillis();
        this.type = this.phoneType;
        showGptVoice();
    }

    private void hideVoiceView() {
        runOnUiThread(new Runnable() { // from class: vhg
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$hideVoiceView$0();
            }
        });
    }

    private void initMedia() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.c = mediaPlayer;
        mediaPlayer.reset();
    }

    @nrf({"ClickableViewAccessibility"})
    private void initUI() {
        int i2 = kxd.getInstance().getInt("SP_KEY_PROJECT_TYPE", -1);
        Drawable drawable = gx2.getDrawable(this, R.drawable.ic_drop_down);
        if (i2 == 2) {
            ((e9) this.binding).g1.setText(R.string.trans_ear_glasses_tip);
            Drawable drawable2 = gx2.getDrawable(this, R.drawable.ic_tab_glasses);
            if (drawable2 != null) {
                drawable2.setBounds(10, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
            }
            ((e9) this.binding).m.setCompoundDrawablesWithIntrinsicBounds(drawable2, (Drawable) null, drawable, (Drawable) null);
        } else {
            ((e9) this.binding).g1.setText(R.string.trans_ear_tip);
            ((e9) this.binding).m.setCompoundDrawablesWithIntrinsicBounds(gx2.getDrawable(this, R.drawable.ic_tab_ear), (Drawable) null, drawable, (Drawable) null);
        }
        boolean z = kxd.getInstance().getBoolean("SP_KEY_PHONE_EAR_MODEL_TIP", false);
        boolean z2 = kxd.getInstance().getBoolean("SP_KEY_PHONE_GLASSES_MODEL_TIP", false);
        StringBuilder sb = new StringBuilder();
        sb.append("projectType =");
        sb.append(i2);
        if (i2 == 2) {
            if (!z2) {
                showModelDialog(i2);
            }
        } else if (!z) {
            showModelDialog(i2);
        }
        ((e9) this.binding).b.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.a = new com.watchfun.trans.headsetmodel.a(this, ((e9) this.binding).b, this.b);
        List<ljg> latestTen = this.b.getLatestTen();
        if (qc2.isEmpty(latestTen)) {
            ((e9) this.binding).H.setVisibility(0);
            if (i2 == 2) {
                com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_trans_glasses_dialog)).diskCacheStrategy(q74.d).into(((e9) this.binding).M);
                ((e9) this.binding).h1.setText(R.string.ai_tarns_glasses_empty);
            } else {
                com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_trans_ear_model)).diskCacheStrategy(q74.d).into(((e9) this.binding).M);
                ((e9) this.binding).h1.setText(R.string.ai_tarns_empty);
            }
        } else {
            ((e9) this.binding).H.setVisibility(8);
            Collections.reverse(latestTen);
            this.a.setData(latestTen);
            ((e9) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
        }
        ((e9) this.binding).b.setAdapter(this.a);
        ((e9) this.binding).b.setItemAnimator(null);
        ((e9) this.binding).Q.setOnClickListener(new d());
        ((e9) this.binding).j1.setVisibility(8);
        ((e9) this.binding).L.setOnClickListener(new e());
        ((e9) this.binding).e.setOnClickListener(new f());
        AudioPlayerManager.getInstance().setAudioPlayerListener(this);
        ((e9) this.binding).m.setOnClickListener(new g());
        ((e9) this.binding).d.setOnClickListener(new h(i2));
        ((e9) this.binding).C.setOnClickListener(new i(i2));
        ((e9) this.binding).j1.setOnClickListener(new j());
        this.a.setOnItemClickListener(new k());
        ((e9) this.binding).c.setOnEditClickListener(new l());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideVoiceView$0() {
        this.m = System.currentTimeMillis();
        if (((e9) this.binding).j1.getVisibility() == 0) {
            ((e9) this.binding).j1.setVisibility(8);
        }
        this.d = false;
        ((e9) this.binding).i1.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onAudioPlaybackCompleted$2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupMediaPlayer$3(MediaPlayer mediaPlayer) {
        this.c.start();
        r59.d("TransAiActivity", "setOnPreparedListener -------------" + this.type);
        if (this.e == null) {
            this.e = new MediaNewButtonReceiver(this, this);
        }
        int i2 = this.type;
        if (i2 == 1) {
            this.f.setMode(0);
            this.f.setSpeakerphoneOn(false);
            this.f.setBluetoothScoOn(false);
            this.f.stopBluetoothSco();
            return;
        }
        if (i2 == 2) {
            this.f.setMode(3);
            this.f.setSpeakerphoneOn(true);
            this.f.setBluetoothScoOn(false);
            this.f.stopBluetoothSco();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$showTextGPTResult$1(ArrayList arrayList, long j2, int i2) {
        return ((ojg) arrayList.get(i2)).getXfAiMessage().getMessageTime() == j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playFile(File file) {
        if (isAsring()) {
            return;
        }
        AudioPlayerManager.getInstance().playAudioFile(this.f, file, this.type);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupMediaPlayer() {
        try {
            r59.d("TransAiActivity", "setupMediaPlayer");
            this.c.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
            this.c.setDataSource(getApplicationContext(), Uri.parse("android.resource://" + getPackageName() + rc4.b + R.raw.aaa));
            this.c.prepareAsync();
            r59.d("TransAiActivity", "setupMediaPlayer -------------");
            sendPauseKeyEvent(this.f);
            this.c.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: rhg
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    this.a.lambda$setupMediaPlayer$3(mediaPlayer);
                }
            });
            this.c.setOnCompletionListener(new c());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    private void showGptVoice() {
        this.d = true;
        ((e9) this.binding).i1.setText("");
        ((e9) this.binding).j1.setVisibility(0);
        ((e9) this.binding).C.setVisibility(0);
        ((e9) this.binding).c.setEditMode(false);
        this.a.setEditMode(false);
        updateRecyclerViewBottomMargin(false);
        ((e9) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
        if (!isDestroyed() && !isFinishing()) {
            if (kxd.getInstance().getInt(kxd.b.o1, u7g.a) == u7g.a) {
                com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_volume_blue)).diskCacheStrategy(q74.d).into(((e9) this.binding).N);
            } else {
                com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_volume_green)).diskCacheStrategy(q74.d).into(((e9) this.binding).N);
            }
        }
        ((e9) this.binding).H.setVisibility(8);
        this.f.setMode(0);
        startAsr(false);
    }

    private void showModelDialog(int projectType) {
        new PhoneEarModelShowTipDialog(this, projectType, 1, new a(projectType)).show();
    }

    private void showTextGPTResult(String text, String translateString, String mp3Filepath, String startTimeId, boolean isFinalResult) {
        if (TextUtils.isEmpty(text) || text.equals("null")) {
            return;
        }
        if (isFinalResult) {
            slg slgVar = new slg();
            slgVar.b = 1;
            slgVar.a = translateString;
            e0b.defaultCenter().publish(slgVar);
        }
        final long j2 = Long.parseLong(startTimeId);
        final ArrayList<ojg> data = this.a.getData();
        OptionalInt optionalIntFindFirst = IntStream.range(0, data.size()).filter(new IntPredicate() { // from class: xhg
            @Override // java.util.function.IntPredicate
            public final boolean test(int i2) {
                return TransAiActivity.lambda$showTextGPTResult$1(data, j2, i2);
            }
        }).findFirst();
        if (optionalIntFindFirst.isPresent()) {
            int asInt = optionalIntFindFirst.getAsInt();
            ljg xfAiMessage = data.get(asInt).getXfAiMessage();
            xfAiMessage.setResult(text);
            xfAiMessage.setTransResult(translateString);
            this.a.updateMessage(xfAiMessage, asInt);
            this.b.updateTransResultByMessageTime(j2, text, translateString);
            ((e9) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
            return;
        }
        ljg ljgVar = new ljg();
        ljgVar.setMessageTime(j2);
        ljgVar.setPause(false);
        if (this.type == this.phoneType && this.toLanguageData.isUseMicTTS()) {
            ljgVar.setIsGptOrXF(3);
        } else if (this.type == this.earType && this.fromLanguageData.isUseMicTTS()) {
            ljgVar.setIsGptOrXF(3);
        } else {
            ljgVar.setIsGptOrXF(1);
        }
        ljgVar.setType(this.type);
        ljgVar.setIsLangCode((this.type == this.phoneType ? this.toLanguageData : this.fromLanguageData).getIatLanguage());
        ljgVar.setResult(text);
        ljgVar.setTransResult(translateString);
        if (!TextUtils.isEmpty(mp3Filepath)) {
            ljgVar.setVoicePath(mp3Filepath);
        }
        this.a.addData(ljgVar);
        ((e9) this.binding).b.scrollToPosition(this.a.getItemCount() - 1);
        this.b.insert(ljgVar);
    }

    private void stopMediaAndRecoveryKey() {
        AudioManager audioManager = this.f;
        if (audioManager != null && audioManager.isSpeakerphoneOn()) {
            this.f.setMode(0);
            this.f.setSpeakerphoneOn(false);
        }
        MediaNewButtonReceiver mediaNewButtonReceiver = this.e;
        if (mediaNewButtonReceiver != null) {
            mediaNewButtonReceiver.release();
            this.e = null;
        }
        stopPlayback();
        AudioPlayerManager.getInstance().stopAudio();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRecyclerViewBottomMargin(boolean isEditMode) {
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) ((e9) this.binding).b.getLayoutParams();
        layoutParams.bottomMargin = isEditMode ? (int) TypedValue.applyDimension(1, 90.0f, getResources().getDisplayMetrics()) : 0;
        ((e9) this.binding).b.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void voiceViewGone() {
        this.d = false;
        hideVoiceView();
        stopAsr();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public String getSpKeyFrom() {
        return kxd.b.P;
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public String getSpKeyTo() {
        return kxd.b.O;
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void initFromLanguageView(TransLanguageData fromLanguageData) {
        super.initFromLanguageView(fromLanguageData);
        ((e9) this.binding).e.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
        ((e9) this.binding).f.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void initToLanguageView(TransLanguageData toLanguageData) {
        super.initToLanguageView(toLanguageData);
        ((e9) this.binding).m.setText(AiLangUtil.getValue(this, toLanguageData.getKeyName()));
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        initMedia();
        audioStopMusic();
        setupMediaPlayer();
        this.b = ((TransHeadSetMessageDatabase) this.database).messageDao();
        initUI();
        startAsrSocket();
    }

    @Override // com.watchfun.transcommon.gpt.GPTContract.AiGPTTextToAudioView
    public void loadAudioListSuccess(File responseData) {
        r59.d("TransAiActivity", "type =" + this.type);
        playFile(responseData);
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void onAsrResultContinuous(String result, String transContent, String mp3Filepath, String startTimeId, boolean isFinal) {
        super.onAsrResultContinuous(result, transContent, mp3Filepath, startTimeId, isFinal);
        showTextGPTResult(result, transContent, mp3Filepath, startTimeId, isFinal);
    }

    @Override // com.watchfun.transcommon.manager.trans.AudioPlayerManager.AudioPlayerListener
    public void onAudioPlaybackCompleted() {
        runOnUiThread(new Runnable() { // from class: thg
            @Override // java.lang.Runnable
            public final void run() {
                TransAiActivity.lambda$onAudioPlaybackCompleted$2();
            }
        });
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        stopMediaAndRecoveryKey();
        kxd.getInstance().putBoolean("SP_KEY_SUPPORT_TRANS_STATUS", false);
    }

    @Override // com.watchfun.transcommon.manager.trans.MediaNewButtonReceiver.IKeyDownListener
    public void onKeyDown(int keyAction) {
        r59.d("TransAiActivity", "keyAction...");
        if (keyAction == 87 || keyAction == 88 || keyAction == 126 || keyAction == 127) {
            r59.d("TransAiActivity", "下一首..." + this.d);
            if (this.d) {
                return;
            }
            ((e9) this.binding).d.performClick();
        }
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        voiceViewGone();
        if (isFinishing()) {
            stopAsrSocket();
        }
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, android.app.Activity
    public void onRestart() {
        super.onRestart();
        initMedia();
        audioStopMusic();
        setupMediaPlayer();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        stopMediaAndRecoveryKey();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void onStopAsrView() {
        super.onStopAsrView();
        hideVoiceView();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void onTtsFile(File file) {
        super.onTtsFile(file);
        playFile(file);
    }

    public void stopPlayback() {
        r59.d("TransAiActivity", "stopPlayback--------------------- =");
        MediaPlayer mediaPlayer = this.c;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.c = null;
        }
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public TransHeadSetMessageDatabase getDatabase() {
        return TransHeadSetMessageDatabase.getDatabase(this);
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, com.watchfun.base.BaseActivity
    public e9 getViewBinding() {
        return e9.inflate(getLayoutInflater());
    }
}
