package com.eyevue.glassapp.view.translate.headsetmodel;

import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.eyevue.glassapp.base.BaseAsrTransActivity;
import com.eyevue.glassapp.utils.AudioManagerUtil;
import com.eyevue.glassapp.view.translate.headsetmodel.TransAiActivity;
import com.watchfun.trans.database.transear.TransHeadSetMessageDatabase;
import com.watchfun.transcommon.R;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.enunmode.TransActionEnumMode;
import com.watchfun.transcommon.manager.ai.MediaHelper;
import com.watchfun.transcommon.manager.trans.MediaNewButtonReceiver;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.transcommon.widget.BottomEditView;
import com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog;
import com.watchfun.translatemodule.TranslateWebSocketManager;
import com.watchfun.translatewebsocket.strategy.TransAiStrategy;
import defpackage.e5c;
import defpackage.eva;
import defpackage.f9;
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

/* JADX INFO: loaded from: classes4.dex */
public class TransAiActivity extends BaseAsrTransActivity<f9, TransHeadSetMessageDatabase> implements com.eyevue.glassapp.view.translate.simultaneous.a.d, MediaNewButtonReceiver.IKeyDownListener, MediaHelper.OnMediaKeyEvent {
    public static final String v1 = "TransAiActivity";
    public com.eyevue.glassapp.view.translate.headsetmodel.a n1;
    public mjg o1;
    public MediaPlayer p1;
    public MediaNewButtonReceiver r1;
    public long s1;
    public boolean u1;
    public boolean q1 = false;
    public boolean t1 = false;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (TransAiActivity.this.isAsring()) {
                return;
            }
            TransAiActivity transAiActivity = TransAiActivity.this;
            transAiActivity.u1 = !transAiActivity.u1;
            if (TransAiActivity.this.n1 != null) {
                TransAiActivity.this.n1.setEditMode(TransAiActivity.this.u1);
            }
            ((f9) TransAiActivity.this.b).c.setEditMode(TransAiActivity.this.u1);
            if (TransAiActivity.this.u1) {
                ((f9) TransAiActivity.this.b).F.setVisibility(8);
            } else {
                ((f9) TransAiActivity.this.b).F.setVisibility(0);
            }
        }
    }

    public class b implements PhoneEarModelShowTipDialog.OnDialogClickListener {
        public final /* synthetic */ int a;

        public b(final int val$projectType) {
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

    public class c implements AudioManager.OnAudioFocusChangeListener {
        public c() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
        }
    }

    public class d implements MediaPlayer.OnCompletionListener {
        public d() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mp) {
            TransAiActivity.this.p1.reset();
            TransAiActivity.this.setupMediaPlayer();
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransAiActivity.this.finish();
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (TransAiActivity.this.isAsring()) {
                return;
            }
            TransAiActivity.this.exchangeLanguage();
            TextView textView = ((f9) TransAiActivity.this.b).f;
            TransAiActivity transAiActivity = TransAiActivity.this;
            textView.setText(AiLangUtil.getValue(transAiActivity, transAiActivity.j1.getKeyName()));
            TextView textView2 = ((f9) TransAiActivity.this.b).m;
            TransAiActivity transAiActivity2 = TransAiActivity.this;
            textView2.setText(AiLangUtil.getValue(transAiActivity2, transAiActivity2.j1.getKeyName()));
            TextView textView3 = ((f9) TransAiActivity.this.b).d;
            TransAiActivity transAiActivity3 = TransAiActivity.this;
            textView3.setText(AiLangUtil.getValue(transAiActivity3, transAiActivity3.k1.getKeyName()));
            TextView textView4 = ((f9) TransAiActivity.this.b).C;
            TransAiActivity transAiActivity4 = TransAiActivity.this;
            textView4.setText(AiLangUtil.getValue(transAiActivity4, transAiActivity4.k1.getKeyName()));
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransAiActivity.this.startSelectTransActivity(((f9) TransAiActivity.this.b).f.getText().toString(), ((f9) TransAiActivity.this.b).C.getText().toString(), 1, TransActionEnumMode.PHONE_HEADSET_TYPE.getCode());
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransAiActivity.this.startSelectTransActivity(((f9) TransAiActivity.this.b).C.getText().toString(), ((f9) TransAiActivity.this.b).f.getText().toString(), 2, TransActionEnumMode.PHONE_HEADSET_TYPE.getCode());
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        @smd(api = 26)
        public void onClick(View v) {
            if (TransAiActivity.this.checkAndRequestPermissions()) {
                if (!eva.isNetworkAvailable(TransAiActivity.this)) {
                    vdg.showToastShort(TransAiActivity.this.getString(R.string.loading_no_net_view_text_hint));
                    return;
                }
                TransAiActivity transAiActivity = TransAiActivity.this;
                ((f9) TransAiActivity.this.b).j1.setText(TransAiActivity.this.getString(R.string.str_recorder_dialog_glasses_tip) + j9h.c + AiLangUtil.getValue(transAiActivity, transAiActivity.k1.getKeyName()));
                if (e5c.getInstance().isPlaying()) {
                    e5c.getInstance().pauseMp3Playback();
                    e5c.getInstance().pausePlayback();
                }
                TransAiActivity.this.gptEarVoice();
            }
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        @smd(api = 26)
        public void onClick(View v) {
            if (TransAiActivity.this.checkAndRequestPermissions()) {
                if (!eva.isNetworkAvailable(TransAiActivity.this)) {
                    vdg.showToastShort(TransAiActivity.this.getString(R.string.loading_no_net_view_text_hint));
                    return;
                }
                TransAiActivity transAiActivity = TransAiActivity.this;
                ((f9) TransAiActivity.this.b).j1.setText(TransAiActivity.this.getString(R.string.str_recorder_dialog_glasses_tip) + j9h.c + AiLangUtil.getValue(transAiActivity, transAiActivity.j1.getKeyName()));
                if (e5c.getInstance().isPlaying()) {
                    e5c.getInstance().pauseMp3Playback();
                    e5c.getInstance().pausePlayback();
                }
                TransAiActivity.this.gptPhoneVoice();
            }
        }
    }

    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (System.currentTimeMillis() - TransAiActivity.this.s1 <= 500) {
                return;
            }
            TransAiActivity.this.s1 = System.currentTimeMillis();
            TransAiActivity.this.voiceViewGone();
        }
    }

    public class l implements com.eyevue.glassapp.view.translate.headsetmodel.a.g {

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

        public l() {
        }

        @Override // com.eyevue.glassapp.view.translate.headsetmodel.a.g
        public void click(boolean isSelect) {
            TransAiActivity.this.t1 = isSelect;
            ((f9) TransAiActivity.this.b).c.setViewSelected(TransAiActivity.this.t1);
        }

        @Override // com.eyevue.glassapp.view.translate.headsetmodel.a.g
        public void onItemChatPlayVoice(View v, int postion, ljg xfAiMessage) {
            TransAiActivity.this.M = xfAiMessage.getType();
            v.setScaleX(1.2f);
            v.setScaleY(1.2f);
            v.postDelayed(new a(v), 3500L);
            if (e5c.getInstance().isPlaying()) {
                e5c.getInstance().pauseMp3Playback();
                e5c.getInstance().pausePlayback();
            }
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
            TransAiActivity.this.n1.updateChangedItemBean(xfAiMessage, postion);
            TransAiActivity.this.o1.updateVoicePathById(xfAiMessage.getId(), str);
        }

        @Override // com.eyevue.glassapp.view.translate.headsetmodel.a.g
        public void onItemLongClick(View v, int postion, ljg xfAiMessage, boolean isEditMode) {
            TransAiActivity.this.u1 = isEditMode;
            ((f9) TransAiActivity.this.b).c.setEditMode(isEditMode);
            ((f9) TransAiActivity.this.b).F.setVisibility(isEditMode ? 8 : 0);
        }
    }

    public class m implements BottomEditView.OnEditClickListener {
        public m() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDelete$0() {
            Iterator<ljg> it = TransAiActivity.this.o1.getAll().iterator();
            while (it.hasNext()) {
                yi5.delete(it.next().getVoicePath());
            }
            TransAiActivity.this.o1.deleteAll();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onCancel() {
            TransAiActivity.this.u1 = false;
            TransAiActivity.this.n1.setEditMode(false);
            ((f9) TransAiActivity.this.b).F.setVisibility(0);
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onDelete(boolean isAllSelect) {
            if (isAllSelect) {
                com.blankj.utilcode.util.k.getCachedPool().execute(new Runnable() { // from class: aig
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onDelete$0();
                    }
                });
            } else {
                for (ljg ljgVar : TransAiActivity.this.n1.getSelectData()) {
                    TransAiActivity.this.o1.deleteSelectData(ljgVar.getMessageTime());
                    yi5.delete(ljgVar.getVoicePath());
                }
            }
            TransAiActivity.this.n1.removeSelectData();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onSelect(boolean isAllSelect) {
            TransAiActivity.this.n1.setAllSelectState(isAllSelect);
        }
    }

    private void audioStopMusic() {
        AudioManagerUtil.getInstance().getAudioManager().requestAudioFocus(new c(), 3, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gptEarVoice() {
        if (System.currentTimeMillis() - this.s1 <= 500) {
            return;
        }
        this.s1 = System.currentTimeMillis();
        this.M = this.Q;
        showGptVoice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gptPhoneVoice() {
        if (System.currentTimeMillis() - this.s1 <= 500) {
            return;
        }
        this.s1 = System.currentTimeMillis();
        this.M = this.N;
        showGptVoice();
    }

    private void hideVoiceView() {
        runOnUiThread(new Runnable() { // from class: shg
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$hideVoiceView$0();
            }
        });
    }

    private void initMedia() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.p1 = mediaPlayer;
        mediaPlayer.reset();
    }

    @nrf({"ClickableViewAccessibility"})
    private void initUI() {
        if (!kxd.getInstance().getBoolean("SP_KEY_PHONE_GLASSES_MODEL_TIP", false)) {
            showModelDialog(2);
        }
        ((f9) this.b).b.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.n1 = new com.eyevue.glassapp.view.translate.headsetmodel.a(this, ((f9) this.b).b, this.o1);
        List<ljg> latestTen = this.o1.getLatestTen();
        if (qc2.isEmpty(latestTen)) {
            ((f9) this.b).L.setVisibility(0);
            com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_trans_glasses_dialog)).diskCacheStrategy(q74.d).into(((f9) this.b).N);
            ((f9) this.b).i1.setText(R.string.ai_tarns_glasses_empty);
        } else {
            ((f9) this.b).L.setVisibility(8);
            Collections.reverse(latestTen);
            this.n1.setData(latestTen);
            ((f9) this.b).b.scrollToPosition(this.n1.getItemCount() - 1);
        }
        ((f9) this.b).b.setAdapter(this.n1);
        ((f9) this.b).b.setItemAnimator(null);
        ((f9) this.b).X.setOnClickListener(new e());
        ((f9) this.b).k1.setVisibility(8);
        ((f9) this.b).M.setOnClickListener(new f());
        ((f9) this.b).f.setOnClickListener(new g());
        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().setAudioPlayerListener(this);
        ((f9) this.b).C.setOnClickListener(new h());
        ((f9) this.b).d.setOnClickListener(new i());
        ((f9) this.b).F.setOnClickListener(new j());
        ((f9) this.b).k1.setOnClickListener(new k());
        this.n1.setOnItemClickListener(new l());
        ((f9) this.b).c.setOnEditClickListener(new m());
        ((f9) this.b).e.setOnClickListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideVoiceView$0() {
        this.s1 = System.currentTimeMillis();
        if (((f9) this.b).k1.getVisibility() == 0) {
            ((f9) this.b).k1.setVisibility(8);
        }
        this.q1 = false;
        ((f9) this.b).j1.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onAudioPlaybackCompleted$2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupMediaPlayer$3(MediaPlayer mediaPlayer) {
        this.p1.start();
        r59.d("TransAiActivity", "setOnPreparedListener -------------" + this.M);
        if (this.r1 == null) {
            this.r1 = new MediaNewButtonReceiver(this, this);
        }
        int i2 = this.M;
        if (i2 == 1) {
            AudioManagerUtil.getInstance().getAudioManager().setMode(0);
            AudioManagerUtil.getInstance().getAudioManager().setSpeakerphoneOn(false);
            AudioManagerUtil.getInstance().getAudioManager().setBluetoothScoOn(false);
            AudioManagerUtil.getInstance().getAudioManager().stopBluetoothSco();
            return;
        }
        if (i2 == 2) {
            AudioManagerUtil.getInstance().getAudioManager().setMode(3);
            AudioManagerUtil.getInstance().getAudioManager().setSpeakerphoneOn(true);
            AudioManagerUtil.getInstance().getAudioManager().setBluetoothScoOn(false);
            AudioManagerUtil.getInstance().getAudioManager().stopBluetoothSco();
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
        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().playAudioFile(AudioManagerUtil.getInstance().getAudioManager(), file, this.M);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupMediaPlayer() {
        try {
            r59.d("TransAiActivity", "setupMediaPlayer");
            this.p1.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
            this.p1.setDataSource(getApplicationContext(), Uri.parse("android.resource://" + getPackageName() + rc4.b + R.raw.aaa));
            this.p1.prepareAsync();
            r59.d("TransAiActivity", "setupMediaPlayer -------------");
            sendPauseKeyEvent(AudioManagerUtil.getInstance().getAudioManager());
            this.p1.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: uhg
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    this.a.lambda$setupMediaPlayer$3(mediaPlayer);
                }
            });
            this.p1.setOnCompletionListener(new d());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    private void showGptVoice() {
        this.q1 = true;
        ((f9) this.b).j1.setText("");
        ((f9) this.b).k1.setVisibility(0);
        ((f9) this.b).F.setVisibility(0);
        this.u1 = false;
        ((f9) this.b).c.setEditMode(false);
        this.n1.setEditMode(false);
        ((f9) this.b).b.scrollToPosition(this.n1.getItemCount() - 1);
        if (!isDestroyed() && !isFinishing()) {
            if (kxd.getInstance().getInt(kxd.b.o1, u7g.a) == u7g.a) {
                com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_volume_blue)).diskCacheStrategy(q74.d).into(((f9) this.b).Q);
            } else {
                com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_volume_green)).diskCacheStrategy(q74.d).into(((f9) this.b).Q);
            }
        }
        ((f9) this.b).L.setVisibility(8);
        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
        startAsr(8000L);
    }

    private void showModelDialog(int projectType) {
        new PhoneEarModelShowTipDialog(this, projectType, 1, new b(projectType)).show();
    }

    private void showTextGPTResult(String text, String translateString, String mp3Filepath, String startTimeId, boolean isFinalResult) {
        if (TextUtils.isEmpty(text) || text.equals("null")) {
            return;
        }
        final long j2 = Long.parseLong(startTimeId);
        final ArrayList<ojg> data = this.n1.getData();
        OptionalInt optionalIntFindFirst = IntStream.range(0, data.size()).filter(new IntPredicate() { // from class: whg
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
            this.n1.updateMessage(xfAiMessage, asInt);
            this.o1.updateTransResultByMessageTime(j2, text, translateString);
            ((f9) this.b).b.scrollToPosition(this.n1.getItemCount() - 1);
            return;
        }
        ljg ljgVar = new ljg();
        ljgVar.setMessageTime(j2);
        ljgVar.setPause(false);
        if (this.M == this.N && this.k1.isUseMicTTS()) {
            ljgVar.setIsGptOrXF(3);
        } else if (this.M == this.Q && this.j1.isUseMicTTS()) {
            ljgVar.setIsGptOrXF(3);
        } else {
            ljgVar.setIsGptOrXF(1);
        }
        ljgVar.setType(this.M);
        ljgVar.setIsLangCode((this.M == this.N ? this.k1 : this.j1).getIatLanguage());
        ljgVar.setResult(text);
        ljgVar.setTransResult(translateString);
        if (!TextUtils.isEmpty(mp3Filepath)) {
            ljgVar.setVoicePath(mp3Filepath);
        }
        this.n1.addData(ljgVar);
        ((f9) this.b).b.scrollToPosition(this.n1.getItemCount() - 1);
        this.o1.insert(ljgVar);
    }

    private void stopMediaAndRecoveryKey() {
        MediaNewButtonReceiver mediaNewButtonReceiver = this.r1;
        if (mediaNewButtonReceiver != null) {
            mediaNewButtonReceiver.release();
            this.r1 = null;
        }
        stopPlayback();
        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void voiceViewGone() {
        this.q1 = false;
        hideVoiceView();
        stopAsr();
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public String getSpKeyFrom() {
        return kxd.b.P;
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public String getSpKeyTo() {
        return kxd.b.O;
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void initFromLanguageView(TransLanguageData fromLanguageData) {
        super.initFromLanguageView(fromLanguageData);
        ((f9) this.b).f.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
        ((f9) this.b).m.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void initToLanguageView(TransLanguageData toLanguageData) {
        super.initToLanguageView(toLanguageData);
        ((f9) this.b).C.setText(AiLangUtil.getValue(this, toLanguageData.getKeyName()));
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void initView() {
        super.initView();
        initPcmAudio();
        initMedia();
        audioStopMusic();
        setupMediaPlayer();
        this.o1 = ((TransHeadSetMessageDatabase) this.c).messageDao();
        initUI();
        setTransMode(4);
        setCurrentStrategy(new TransAiStrategy());
        startAsrSocket();
    }

    @Override // rk.b
    public void loadAudioFail() {
    }

    @Override // rk.b
    public void loadAudioListSuccess(File responseData) {
        r59.d("TransAiActivity", "type =" + this.M);
        playFile(responseData);
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void onAsrResultContinuous(String result, String transContent, String mp3Filepath, String startTimeId, boolean isFinal) {
        super.onAsrResultContinuous(result, transContent, mp3Filepath, startTimeId, isFinal);
        showTextGPTResult(result, transContent, mp3Filepath, startTimeId, isFinal);
    }

    @Override // com.eyevue.glassapp.view.translate.simultaneous.a.d
    public void onAudioPlaybackCompleted() {
        runOnUiThread(new Runnable() { // from class: yhg
            @Override // java.lang.Runnable
            public final void run() {
                TransAiActivity.lambda$onAudioPlaybackCompleted$2();
            }
        });
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        stopMediaAndRecoveryKey();
        kxd.getInstance().putBoolean("SP_KEY_SUPPORT_TRANS_STATUS", false);
    }

    @Override // com.watchfun.transcommon.manager.trans.MediaNewButtonReceiver.IKeyDownListener
    public void onKeyDown(int keyAction) {
        r59.d("TransAiActivity", "keyAction...");
        if (keyAction == 87 || keyAction == 88 || keyAction == 126 || keyAction == 127) {
            r59.d("TransAiActivity", "下一首..." + this.q1);
            if (this.q1) {
                return;
            }
            ((f9) this.b).d.performClick();
        }
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        voiceViewGone();
        if (isFinishing()) {
            stopAsr();
        }
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity, android.app.Activity
    public void onRestart() {
        super.onRestart();
        initMedia();
        audioStopMusic();
        setupMediaPlayer();
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        stopMediaAndRecoveryKey();
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void onStopAsrView() {
        super.onStopAsrView();
        hideVoiceView();
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void onTtsFile(File file) {
        super.onTtsFile(file);
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void onTtsMp3Byte(byte[] bytes) {
        super.onTtsMp3Byte(bytes);
        if (com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().isPlaying()) {
            com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
        }
        e5c.getInstance().resumeMp3Playback();
        e5c.getInstance().addMp3AudioData(bytes);
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void onTtsPcmByte(byte[] bytes) {
        super.onTtsPcmByte(bytes);
        if (com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().isPlaying()) {
            com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
        }
        e5c.getInstance().resumePlayback();
        e5c.getInstance().addAudioData(bytes);
    }

    public void stopPlayback() {
        r59.d("TransAiActivity", "stopPlayback--------------------- =");
        MediaPlayer mediaPlayer = this.p1;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.p1 = null;
        }
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    @nrf({"RestrictedApi"})
    public TransHeadSetMessageDatabase getDatabase() {
        return TransHeadSetMessageDatabase.getDatabase(this);
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public f9 getViewBinding() {
        return f9.inflate(getLayoutInflater());
    }
}
