package com.eyevue.glassapp.view.translate.transfreely;

import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.eyevue.glassapp.base.BaseAsrTransActivity;
import com.eyevue.glassapp.view.translate.transfreely.TransChatFreelyActivity;
import com.watchfun.trans.database.transfreely.TransFreelyDatabase;
import com.watchfun.transcommon.R;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.enunmode.TransActionEnumMode;
import com.watchfun.transcommon.manager.ai.MediaHelper;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.transcommon.utils.AppUtils;
import com.watchfun.transcommon.widget.BottomEditView;
import com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog;
import com.watchfun.translatemodule.TranslateWebSocketManager;
import com.watchfun.translatewebsocket.strategy.TransChatFreeStrategy;
import defpackage.djg;
import defpackage.e5c;
import defpackage.eva;
import defpackage.jjg;
import defpackage.kjg;
import defpackage.kxd;
import defpackage.lka;
import defpackage.nrf;
import defpackage.p9;
import defpackage.q74;
import defpackage.r59;
import defpackage.rc4;
import defpackage.u7g;
import defpackage.vdg;
import defpackage.yi5;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.OptionalInt;
import java.util.function.IntPredicate;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes4.dex */
public class TransChatFreelyActivity extends BaseAsrTransActivity<p9, TransFreelyDatabase> implements MediaHelper.OnMediaKeyEvent {
    public static final String v1 = "TransChatFreelyActivity";
    public com.eyevue.glassapp.view.translate.transfreely.a n1;
    public djg o1;
    public MediaPlayer p1;
    public AudioManager q1;
    public long r1;
    public boolean t1;
    public boolean s1 = false;
    public final Map<String, Boolean> u1 = new HashMap();

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (TransChatFreelyActivity.this.isAsring()) {
                return;
            }
            TransChatFreelyActivity transChatFreelyActivity = TransChatFreelyActivity.this;
            transChatFreelyActivity.t1 = !transChatFreelyActivity.t1;
            if (TransChatFreelyActivity.this.n1 != null) {
                TransChatFreelyActivity.this.n1.setEditMode(TransChatFreelyActivity.this.t1);
            }
            ((p9) TransChatFreelyActivity.this.b).c.setEditMode(TransChatFreelyActivity.this.t1);
            if (TransChatFreelyActivity.this.t1) {
                ((p9) TransChatFreelyActivity.this.b).L.setVisibility(8);
            } else {
                ((p9) TransChatFreelyActivity.this.b).L.setVisibility(0);
            }
        }
    }

    public class b implements PhoneEarModelShowTipDialog.OnDialogClickListener {
        public b() {
        }

        @Override // com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog.OnDialogClickListener
        public void onCancel(boolean isChecked) {
            kxd.getInstance().putBoolean("SP_KEY_PHONE_MODEL_TIP", isChecked);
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
            TransChatFreelyActivity.this.p1.reset();
            TransChatFreelyActivity.this.setupMediaPlayer();
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransChatFreelyActivity.this.finish();
        }
    }

    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransChatFreelyActivity transChatFreelyActivity = TransChatFreelyActivity.this;
            transChatFreelyActivity.startSelectTransActivity(((p9) transChatFreelyActivity.b).f.getText().toString(), ((p9) TransChatFreelyActivity.this.b).H.getText().toString(), 1, TransActionEnumMode.TRANSLATOR_TYPE.getCode());
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (TransChatFreelyActivity.this.isAsring()) {
                return;
            }
            TransChatFreelyActivity.this.exchangeLanguage();
            TextView textView = ((p9) TransChatFreelyActivity.this.b).f;
            TransChatFreelyActivity transChatFreelyActivity = TransChatFreelyActivity.this;
            textView.setText(AiLangUtil.getValue(transChatFreelyActivity, transChatFreelyActivity.j1.getKeyName()));
            TextView textView2 = ((p9) TransChatFreelyActivity.this.b).C;
            TransChatFreelyActivity transChatFreelyActivity2 = TransChatFreelyActivity.this;
            textView2.setText(AiLangUtil.getValue(transChatFreelyActivity2, transChatFreelyActivity2.j1.getKeyName()));
            TextView textView3 = ((p9) TransChatFreelyActivity.this.b).d;
            TransChatFreelyActivity transChatFreelyActivity3 = TransChatFreelyActivity.this;
            textView3.setText(AiLangUtil.getValue(transChatFreelyActivity3, transChatFreelyActivity3.k1.getKeyName()));
            TextView textView4 = ((p9) TransChatFreelyActivity.this.b).H;
            TransChatFreelyActivity transChatFreelyActivity4 = TransChatFreelyActivity.this;
            textView4.setText(AiLangUtil.getValue(transChatFreelyActivity4, transChatFreelyActivity4.k1.getKeyName()));
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TransChatFreelyActivity transChatFreelyActivity = TransChatFreelyActivity.this;
            transChatFreelyActivity.startSelectTransActivity(((p9) transChatFreelyActivity.b).H.getText().toString(), ((p9) TransChatFreelyActivity.this.b).f.getText().toString(), 2, TransActionEnumMode.TRANSLATOR_TYPE.getCode());
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (TransChatFreelyActivity.this.checkAndRequestPermissions()) {
                if (!eva.isNetworkAvailable(TransChatFreelyActivity.this)) {
                    vdg.showToastShort(TransChatFreelyActivity.this.getString(R.string.loading_no_net_view_text_hint));
                    return;
                }
                if (e5c.getInstance().isPlaying()) {
                    e5c.getInstance().pauseMp3Playback();
                    e5c.getInstance().pausePlayback();
                }
                TransChatFreelyActivity.this.gptRightVoice();
            }
        }
    }

    public class j implements View.OnClickListener {
        public j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (TransChatFreelyActivity.this.checkAndRequestPermissions()) {
                if (!eva.isNetworkAvailable(TransChatFreelyActivity.this)) {
                    vdg.showToastShort(TransChatFreelyActivity.this.getString(R.string.loading_no_net_view_text_hint));
                    return;
                }
                if (e5c.getInstance().isPlaying()) {
                    e5c.getInstance().pauseMp3Playback();
                    e5c.getInstance().pausePlayback();
                }
                TransChatFreelyActivity.this.gptPhoneVoice();
            }
        }
    }

    public class k implements View.OnClickListener {
        public k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (System.currentTimeMillis() - TransChatFreelyActivity.this.r1 <= 500) {
                return;
            }
            TransChatFreelyActivity.this.r1 = System.currentTimeMillis();
            TransChatFreelyActivity.this.voiceViewGone();
        }
    }

    public class l implements com.eyevue.glassapp.view.translate.transfreely.a.g {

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

        @Override // com.eyevue.glassapp.view.translate.transfreely.a.g
        public void click(boolean isSelect) {
            TransChatFreelyActivity.this.s1 = isSelect;
            ((p9) TransChatFreelyActivity.this.b).c.setViewSelected(TransChatFreelyActivity.this.s1);
        }

        @Override // com.eyevue.glassapp.view.translate.transfreely.a.g
        public void onItemChatPlayVoice(View v, int postion, jjg xfAiMessage) {
            if (TransChatFreelyActivity.this.isAsring()) {
                return;
            }
            TransChatFreelyActivity.this.M = xfAiMessage.getType();
            v.setScaleX(1.2f);
            v.setScaleY(1.2f);
            v.postDelayed(new a(v), 3500L);
            if (e5c.getInstance().isPlaying()) {
                e5c.getInstance().pauseMp3Playback();
                e5c.getInstance().pausePlayback();
            }
            if (!TextUtils.isEmpty(xfAiMessage.getVoicePath())) {
                if (yi5.isFileExists(xfAiMessage.getVoicePath())) {
                    TransChatFreelyActivity.this.playFile(yi5.getFileByPath(xfAiMessage.getVoicePath()));
                    return;
                } else {
                    TransChatFreelyActivity.this.startTTS(xfAiMessage.getTransResult(), xfAiMessage.getIsLangCode(), xfAiMessage.getVoicePath());
                    return;
                }
            }
            String str = TranslateWebSocketManager.getInstance().getOutputPath() + rc4.b + System.currentTimeMillis() + ".mp3";
            TransChatFreelyActivity.this.startTTS(xfAiMessage.getTransResult(), xfAiMessage.getIsLangCode(), str);
            xfAiMessage.setVoicePath(str);
            TransChatFreelyActivity.this.n1.updateChangedItemBean(xfAiMessage, postion);
            TransChatFreelyActivity.this.o1.updateVoicePathById(xfAiMessage.getId(), str);
        }

        @Override // com.eyevue.glassapp.view.translate.transfreely.a.g
        public void onItemLongClick(View v, int postion, jjg xfAiMessage, boolean isEditMode) {
            TransChatFreelyActivity.this.t1 = isEditMode;
            ((p9) TransChatFreelyActivity.this.b).c.setEditMode(isEditMode);
            ((p9) TransChatFreelyActivity.this.b).L.setVisibility(isEditMode ? 8 : 0);
        }
    }

    public class m implements BottomEditView.OnEditClickListener {
        public m() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDelete$0() {
            Iterator<jjg> it = TransChatFreelyActivity.this.o1.getAll().iterator();
            while (it.hasNext()) {
                yi5.delete(it.next().getVoicePath());
            }
            TransChatFreelyActivity.this.o1.deleteAll();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onCancel() {
            TransChatFreelyActivity.this.t1 = false;
            TransChatFreelyActivity.this.n1.setEditMode(TransChatFreelyActivity.this.t1);
            ((p9) TransChatFreelyActivity.this.b).L.setVisibility(TransChatFreelyActivity.this.t1 ? 8 : 0);
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onDelete(boolean isAllSelect) {
            if (isAllSelect) {
                com.blankj.utilcode.util.k.getCachedPool().execute(new Runnable() { // from class: tig
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onDelete$0();
                    }
                });
            } else {
                for (jjg jjgVar : TransChatFreelyActivity.this.n1.getSelectData()) {
                    TransChatFreelyActivity.this.o1.deleteSelectData(jjgVar.getMessageTime());
                    yi5.delete(jjgVar.getVoicePath());
                }
            }
            TransChatFreelyActivity.this.n1.removeSelectData();
            TransChatFreelyActivity.this.u1.clear();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onSelect(boolean isAllSelect) {
            TransChatFreelyActivity.this.n1.setAllSelectState(isAllSelect);
        }
    }

    private void audioStopMusic() {
        AudioManager audioManager = (AudioManager) getSystemService("audio");
        this.q1 = audioManager;
        audioManager.setMode(3);
        this.q1.setSpeakerphoneOn(true);
        this.q1.setBluetoothScoOn(false);
        this.q1.stopBluetoothSco();
        this.q1.requestAudioFocus(new c(), 3, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gptPhoneVoice() {
        if (System.currentTimeMillis() - this.r1 <= 500) {
            return;
        }
        this.r1 = System.currentTimeMillis();
        this.M = this.N;
        showGptVoice();
        this.u1.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gptRightVoice() {
        if (System.currentTimeMillis() - this.r1 <= 500) {
            return;
        }
        this.r1 = System.currentTimeMillis();
        this.M = this.Q;
        showGptVoice();
        r59.d("TransChatFreelyActivity", "data.getIatLanguage() =" + this.k1.getIatLanguage());
        this.u1.clear();
    }

    private void hideVoiceView() {
        runOnUiThread(new Runnable() { // from class: pig
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$hideVoiceView$2();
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
        if (!kxd.getInstance().getBoolean("SP_KEY_PHONE_MODEL_TIP", false)) {
            showDialog();
        }
        ((p9) this.b).b.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.n1 = new com.eyevue.glassapp.view.translate.transfreely.a(this, ((p9) this.b).b, this.o1);
        List<jjg> latestTen = this.o1.getLatestTen();
        if (AppUtils.isEmpty(latestTen)) {
            ((p9) this.b).N.setVisibility(0);
            com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_trans_phone_model)).diskCacheStrategy(q74.d).into(((p9) this.b).Z);
        } else {
            ((p9) this.b).N.setVisibility(8);
            Collections.reverse(latestTen);
            this.n1.setData(latestTen);
            ((p9) this.b).b.scrollToPosition(this.n1.getItemCount() - 1);
        }
        ((p9) this.b).b.setAdapter(this.n1);
        ((p9) this.b).b.setItemAnimator(null);
        ((p9) this.b).h1.setOnClickListener(new e());
        ((p9) this.b).f.setOnClickListener(new f());
        ((p9) this.b).Y.setOnClickListener(new g());
        ((p9) this.b).H.setOnClickListener(new h());
        ((p9) this.b).F.setOnClickListener(new i());
        ((p9) this.b).m.setOnClickListener(new j());
        ((p9) this.b).o1.setOnClickListener(new k());
        this.n1.setItemClickListener(new l());
        ((p9) this.b).c.setOnEditClickListener(new m());
        ((p9) this.b).e.setOnClickListener(new a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideVoiceView$2() {
        this.r1 = System.currentTimeMillis();
        if (((p9) this.b).o1.getVisibility() == 0) {
            ((p9) this.b).o1.setVisibility(8);
        }
        ((p9) this.b).n1.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0() {
        initPcmAudio();
        setPcmAudioSpeakerMode();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupMediaPlayer$4(MediaPlayer mediaPlayer) {
        this.p1.start();
        r59.d("TransChatFreelyActivity", "setupMediaPlayer -------222------");
        if (this.q1.isSpeakerphoneOn()) {
            r59.d("TransChatFreelyActivity", "当前处于扬声器模式");
            this.q1.setMode(3);
            this.q1.setSpeakerphoneOn(true);
        } else {
            this.q1.setMode(3);
            this.q1.setSpeakerphoneOn(true);
            this.q1.setBluetoothScoOn(false);
            this.q1.stopBluetoothSco();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showGptVoice$1() {
        startAsr(8000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$showTextGPTResult$3(ArrayList arrayList, long j2, int i2) {
        return ((kjg) arrayList.get(i2)).getXfTransFreelyMessage().getMessageTime() == j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void playFile(File file) {
        MediaPlayer mediaPlayer = this.p1;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
        if (com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().isPlaying()) {
            com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
        }
        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().playAudioFile(this.q1, file, this.Q);
    }

    private void setPcmAudioSpeakerMode() {
        try {
            e5c e5cVar = e5c.getInstance();
            if (e5cVar.isInitialized()) {
                e5c.d dVar = e5c.d.TRANSLATE;
                e5cVar.setCurrentActiveModule(dVar);
                e5cVar.setModuleChannelSwitchEnable(dVar, true);
                e5cVar.switchAudioChannel(lka.d.SPEAKER);
            }
        } catch (Exception e2) {
            Log.e("TransChatFreelyActivity", "Failed to set PcmAudioManager speaker mode: " + e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupMediaPlayer() {
        try {
            r59.d("TransChatFreelyActivity", "setupMediaPlayer");
            this.p1.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
            this.p1.setDataSource(getApplicationContext(), Uri.parse("android.resource://" + getPackageName() + rc4.b + R.raw.aaa));
            this.p1.prepare();
            r59.d("TransChatFreelyActivity", "setupMediaPlayer -------------");
            sendPauseKeyEvent(this.q1);
            this.p1.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: rig
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    this.a.lambda$setupMediaPlayer$4(mediaPlayer);
                }
            });
            this.p1.setOnCompletionListener(new d());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    private void showDialog() {
        new PhoneEarModelShowTipDialog(this, 2, 2, new b()).show();
    }

    private void showGptVoice() {
        ((p9) this.b).n1.setText("");
        ((p9) this.b).o1.setVisibility(0);
        ((p9) this.b).b.scrollToPosition(this.n1.getItemCount() - 1);
        if (!isDestroyed() && !isFinishing()) {
            if (kxd.getInstance().getInt(kxd.b.o1, u7g.a) == u7g.a) {
                com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_volume_blue)).diskCacheStrategy(q74.d).into(((p9) this.b).g1);
            } else {
                com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_volume_green)).diskCacheStrategy(q74.d).into(((p9) this.b).g1);
            }
        }
        ((p9) this.b).N.setVisibility(8);
        r59.d("TransChatFreelyActivity", "showGptVoice-------------------- ");
        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
        new Thread(new Runnable() { // from class: qig
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$showGptVoice$1();
            }
        }).start();
    }

    private void showTextGPTResult(String text, String translateString, String mp3Filepath, String startTimeId, boolean isFinalResult) {
        if (TextUtils.isEmpty(text) || text.equals("null")) {
            return;
        }
        final long j2 = Long.parseLong(startTimeId);
        final ArrayList<kjg> data = this.n1.getData();
        OptionalInt optionalIntFindFirst = IntStream.range(0, data.size()).filter(new IntPredicate() { // from class: nig
            @Override // java.util.function.IntPredicate
            public final boolean test(int i2) {
                return TransChatFreelyActivity.lambda$showTextGPTResult$3(data, j2, i2);
            }
        }).findFirst();
        if (optionalIntFindFirst.isPresent()) {
            int asInt = optionalIntFindFirst.getAsInt();
            jjg xfTransFreelyMessage = data.get(asInt).getXfTransFreelyMessage();
            xfTransFreelyMessage.setResult(text);
            xfTransFreelyMessage.setTransResult(translateString);
            this.n1.updateMessage(xfTransFreelyMessage, asInt);
            this.o1.updateTransResultByMessageTime(j2, text, translateString);
            ((p9) this.b).b.scrollToPosition(this.n1.getItemCount() - 1);
            return;
        }
        jjg jjgVar = new jjg();
        jjgVar.setMessageTime(j2);
        jjgVar.setPause(false);
        if (this.M == this.N && this.k1.isUseMicTTS()) {
            jjgVar.setIsGptOrXF(3);
        } else if (this.M == this.Q && this.j1.isUseMicTTS()) {
            jjgVar.setIsGptOrXF(3);
        } else {
            jjgVar.setIsGptOrXF(1);
        }
        jjgVar.setType(this.M);
        jjgVar.setIsLangCode((this.M == this.N ? this.k1 : this.j1).getIatLanguage());
        jjgVar.setResult(text);
        jjgVar.setTransResult(translateString);
        if (!TextUtils.isEmpty(mp3Filepath)) {
            jjgVar.setVoicePath(mp3Filepath);
        }
        this.n1.addData(jjgVar);
        ((p9) this.b).b.scrollToPosition(this.n1.getItemCount() - 1);
        this.o1.insert(jjgVar);
    }

    private void stopRecognizerAndRecord() {
        AudioManager audioManager = this.q1;
        if (audioManager != null) {
            audioManager.setMode(0);
            this.q1.setSpeakerphoneOn(false);
        }
        stopPlayback();
        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void voiceViewGone() {
        hideVoiceView();
        stopAsr();
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public String getSpKeyFrom() {
        return kxd.b.T;
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public String getSpKeyTo() {
        return kxd.b.S;
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void initFromLanguageView(TransLanguageData fromLanguageData) {
        super.initFromLanguageView(fromLanguageData);
        ((p9) this.b).f.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
        ((p9) this.b).C.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void initToLanguageView(TransLanguageData toLanguageData) {
        super.initToLanguageView(toLanguageData);
        ((p9) this.b).H.setText(AiLangUtil.getValue(this, toLanguageData.getKeyName()));
        ((p9) this.b).d.setText(AiLangUtil.getValue(this, toLanguageData.getKeyName()));
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void initView() {
        super.initView();
        initMedia();
        audioStopMusic();
        setupMediaPlayer();
        setTransMode(2);
        this.o1 = ((TransFreelyDatabase) this.c).messageDao();
        initUI();
        setCurrentStrategy(new TransChatFreeStrategy());
        startAsrSocket();
        com.blankj.utilcode.util.k.runOnUiThreadDelayed(new Runnable() { // from class: lig
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$initView$0();
            }
        }, 100L);
    }

    @Override // rk.b
    public void loadAudioFail() {
    }

    @Override // rk.b
    public void loadAudioListSuccess(File responseData) {
        r59.d("TransChatFreelyActivity", "responseData =" + responseData.getPath());
        MediaPlayer mediaPlayer = this.p1;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
        playFile(responseData);
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void onAsrResultContinuous(String result, String transContent, String mp3Filepath, String startTimeId, boolean isFinal) {
        super.onAsrResultContinuous(result, transContent, mp3Filepath, startTimeId, isFinal);
        showTextGPTResult(result, transContent, mp3Filepath, startTimeId, isFinal);
        if (!isFinal || TextUtils.isEmpty(startTimeId)) {
            return;
        }
        this.u1.remove(startTimeId);
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        stopRecognizerAndRecord();
        this.u1.clear();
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
        if (e5c.getInstance().isPlaying()) {
            e5c.getInstance().resumeMp3Playback();
            e5c.getInstance().resumePlayback();
        }
        AudioManager audioManager = this.q1;
        if (audioManager != null) {
            audioManager.setMode(3);
            this.q1.setSpeakerphoneOn(true);
        }
        initMedia();
        audioStopMusic();
        setupMediaPlayer();
        setPcmAudioSpeakerMode();
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        setPcmAudioSpeakerMode();
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        stopRecognizerAndRecord();
        this.u1.clear();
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
        setPcmAudioSpeakerMode();
        e5c.getInstance().resumeMp3Playback();
        e5c.getInstance().addMp3AudioData(bytes);
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void onTtsPcmByte(byte[] bytes) {
        super.onTtsPcmByte(bytes);
        if (com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().isPlaying()) {
            com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
        }
        setPcmAudioSpeakerMode();
        e5c.getInstance().resumePlayback();
        e5c.getInstance().addAudioData(bytes);
    }

    public void stopPlayback() {
        r59.d("TransChatFreelyActivity", "stopPlayback--------------------- =");
        MediaPlayer mediaPlayer = this.p1;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.p1 = null;
        }
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    @nrf({"RestrictedApi"})
    public TransFreelyDatabase getDatabase() {
        return TransFreelyDatabase.getDatabase(this);
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public p9 getViewBinding() {
        return p9.inflate(getLayoutInflater());
    }
}
