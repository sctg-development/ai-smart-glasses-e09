package com.eyevue.glassapp.view.translate.simultaneous;

import android.bluetooth.BluetoothDevice;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.blankj.utilcode.util.NetworkUtils;
import com.eyevue.common.R;
import com.eyevue.glassapp.base.BaseAsrTransActivity;
import com.eyevue.glassapp.database.realtimetranslation.RealTimeDatabase;
import com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageDao;
import com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageSelect;
import com.eyevue.glassapp.database.realtimetranslation.RealTimeMessageTb;
import com.eyevue.glassapp.view.translate.simultaneous.RealTimeTranslationActivity;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.enunmode.TransActionEnumMode;
import com.watchfun.transcommon.manager.ai.MediaHelper;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.translatewebsocket.TransMachineWebSocketManager;
import com.watchfun.translatewebsocket.strategy.TransMachineStrategy;
import defpackage.e5c;
import defpackage.gx2;
import defpackage.kxd;
import defpackage.lka;
import defpackage.lnc;
import defpackage.ou6;
import defpackage.q74;
import defpackage.rc2;
import defpackage.rc4;
import defpackage.st2;
import defpackage.v9d;
import defpackage.wdg;
import defpackage.xb;
import defpackage.y6c;
import defpackage.yi5;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.OptionalInt;
import java.util.Queue;
import java.util.function.IntPredicate;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes4.dex */
public class RealTimeTranslationActivity extends BaseAsrTransActivity<xb, RealTimeDatabase> implements MediaHelper.OnMediaKeyEvent, BaseAsrTransActivity.d {
    public static final String K1 = "RealTimeTranslationActivity";
    public static final Handler L1 = new Handler(Looper.getMainLooper());
    public boolean A1;
    public boolean C1;
    public boolean D1;
    public int E1;
    public boolean F1;
    public RealTimeMessageTb G1;
    public boolean H1;
    public boolean I1;
    public boolean p1;
    public MediaPlayer q1;
    public AudioManager r1;
    public RealTimeMessageDao s1;
    public v9d t1;
    public v9d u1;
    public lnc v1;
    public boolean x1;
    public boolean y1;
    public long z1;
    public String[] n1 = {y6c.G, "android.permission.MODIFY_AUDIO_SETTINGS", "android.permission.WAKE_LOCK"};
    public boolean o1 = true;
    public final long w1 = 30000;
    public Queue<RealTimeMessageTb> B1 = new LinkedList();
    public Runnable J1 = new j();

    public class a implements View.OnTouchListener {
        public a() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            RealTimeTranslationActivity.this.v1.setTopView(true);
            if (motionEvent.getAction() == 0) {
                if (RealTimeTranslationActivity.this.isAsring()) {
                    RealTimeTranslationActivity realTimeTranslationActivity = RealTimeTranslationActivity.this;
                    realTimeTranslationActivity.setClearScreen(true ^ realTimeTranslationActivity.A1);
                } else {
                    RealTimeTranslationActivity.this.setClearScreen(false);
                }
            }
            return false;
        }
    }

    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            RealTimeTranslationActivity.this.v1.setTopView(false);
            if (motionEvent.getAction() == 0) {
                if (RealTimeTranslationActivity.this.isAsring()) {
                    RealTimeTranslationActivity realTimeTranslationActivity = RealTimeTranslationActivity.this;
                    realTimeTranslationActivity.setClearScreen(!realTimeTranslationActivity.A1);
                } else {
                    RealTimeTranslationActivity.this.setClearScreen(false);
                }
            }
            return false;
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (System.currentTimeMillis() - RealTimeTranslationActivity.this.z1 <= 500) {
                return;
            }
            RealTimeTranslationActivity.this.z1 = System.currentTimeMillis();
            RealTimeTranslationActivity.this.B1.clear();
            if (com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().isPlaying()) {
                RealTimeTranslationActivity.this.C1 = false;
                ((xb) RealTimeTranslationActivity.this.b).N.setImageResource(R.drawable.ic_trans_ban_playing);
                ((xb) RealTimeTranslationActivity.this.b).N.setScaleX(1.0f);
                ((xb) RealTimeTranslationActivity.this.b).N.setScaleY(1.0f);
                RealTimeTranslationActivity.this.stopRecognizerAndRecord();
                RealTimeTranslationActivity.this.clearAudio();
                RealTimeTranslationActivity.this.B1.clear();
                return;
            }
            if (!RealTimeTranslationActivity.this.C1) {
                RealTimeTranslationActivity.this.C1 = true;
                e5c.getInstance().resumePlayback();
                e5c.getInstance().resumeMp3Playback();
                ((xb) RealTimeTranslationActivity.this.b).N.setImageResource(R.drawable.ic_trans_playing);
                Log.i(RealTimeTranslationActivity.K1, "msg =startPlaying=========================.");
                RealTimeTranslationActivity.this.startPlaying();
                return;
            }
            RealTimeTranslationActivity.this.C1 = false;
            ((xb) RealTimeTranslationActivity.this.b).N.setImageResource(R.drawable.ic_trans_ban_playing);
            ((xb) RealTimeTranslationActivity.this.b).N.setScaleX(1.0f);
            ((xb) RealTimeTranslationActivity.this.b).N.setScaleY(1.0f);
            RealTimeTranslationActivity.this.stopRecognizerAndRecord();
            RealTimeTranslationActivity.this.clearAudio();
            RealTimeTranslationActivity.this.B1.clear();
        }
    }

    public class d implements com.eyevue.glassapp.view.translate.simultaneous.a.d {
        public d() {
        }

        @Override // com.eyevue.glassapp.view.translate.simultaneous.a.d
        public void onAudioPlaybackCompleted() {
            ((xb) RealTimeTranslationActivity.this.b).N.setScaleX(1.0f);
            ((xb) RealTimeTranslationActivity.this.b).N.setScaleY(1.0f);
            if (RealTimeTranslationActivity.this.C1) {
                RealTimeTranslationActivity.this.loopStartPlaying();
            }
        }
    }

    public class e implements Runnable {
        public e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RealTimeTranslationActivity.this.startPlaying();
        }
    }

    public class f implements Runnable {
        public f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RealTimeTranslationActivity.this.loopStartPlaying();
        }
    }

    public class g implements AudioManager.OnAudioFocusChangeListener {
        public g() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
        }
    }

    public class h implements MediaPlayer.OnCompletionListener {
        public h() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mp) {
            if (RealTimeTranslationActivity.this.q1 != null) {
                RealTimeTranslationActivity.this.q1.reset();
            }
            RealTimeTranslationActivity.this.setupMediaPlayer();
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RealTimeTranslationActivity.this.initUI();
            RealTimeTranslationActivity.this.initPcmAudio();
            RealTimeTranslationActivity.this.setPcmAudioEarpieceMode();
            RealTimeTranslationActivity.this.setCurrentStrategy(new TransMachineStrategy());
            RealTimeTranslationActivity.this.startAsrSocket();
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RealTimeTranslationActivity.this.A1 = true;
            RealTimeTranslationActivity realTimeTranslationActivity = RealTimeTranslationActivity.this;
            realTimeTranslationActivity.setClearScreen(realTimeTranslationActivity.A1);
        }
    }

    public class k implements Runnable {
        public k() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RealTimeTranslationActivity.this.A1 = false;
            RealTimeTranslationActivity realTimeTranslationActivity = RealTimeTranslationActivity.this;
            realTimeTranslationActivity.setClearScreen(realTimeTranslationActivity.A1);
            ((xb) RealTimeTranslationActivity.this.b).l1.setVisibility(8);
        }
    }

    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RealTimeTranslationActivity.this.s1.deleteAll();
            ArrayList<RealTimeMessageSelect> data = RealTimeTranslationActivity.this.u1.getData();
            for (int i = 0; i < data.size(); i++) {
                yi5.delete(data.get(i).getXfTransFreelyMessage().getVoicePath());
            }
        }
    }

    public class m implements View.OnClickListener {
        public m() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            RealTimeTranslationActivity realTimeTranslationActivity = RealTimeTranslationActivity.this;
            realTimeTranslationActivity.x1 = realTimeTranslationActivity.isAsring();
            RealTimeTranslationActivity.this.y1 = true;
            RealTimeTranslationActivity.this.D1 = false;
            RealTimeTranslationActivity realTimeTranslationActivity2 = RealTimeTranslationActivity.this;
            realTimeTranslationActivity2.startSelectTransActivity(((xb) realTimeTranslationActivity2.b).b.getText().toString(), ((xb) RealTimeTranslationActivity.this.b).e.getText().toString(), 1, TransActionEnumMode.DUAL_SINGLE_TYPE.getCode());
        }
    }

    public class n implements View.OnClickListener {

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                RealTimeTranslationActivity.this.init();
                RealTimeTranslationActivity.this.startAsr(90000L);
            }
        }

        public n() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (System.currentTimeMillis() - RealTimeTranslationActivity.this.z1 <= 500) {
                return;
            }
            RealTimeTranslationActivity.this.z1 = System.currentTimeMillis();
            RealTimeTranslationActivity.this.I1 = true;
            RealTimeTranslationActivity.this.exchangeLanguage();
            TextView textView = ((xb) RealTimeTranslationActivity.this.b).b;
            RealTimeTranslationActivity realTimeTranslationActivity = RealTimeTranslationActivity.this;
            textView.setText(AiLangUtil.getValue(realTimeTranslationActivity, realTimeTranslationActivity.j1.getKeyName()));
            TextView textView2 = ((xb) RealTimeTranslationActivity.this.b).e;
            RealTimeTranslationActivity realTimeTranslationActivity2 = RealTimeTranslationActivity.this;
            textView2.setText(AiLangUtil.getValue(realTimeTranslationActivity2, realTimeTranslationActivity2.k1.getKeyName()));
            if (RealTimeTranslationActivity.this.isAsring()) {
                RealTimeTranslationActivity.this.stopAsr();
                com.blankj.utilcode.util.k.runOnUiThreadDelayed(new a(), 200L);
            }
        }
    }

    public class o implements View.OnClickListener {
        public o() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            RealTimeTranslationActivity realTimeTranslationActivity = RealTimeTranslationActivity.this;
            realTimeTranslationActivity.x1 = realTimeTranslationActivity.isAsring();
            RealTimeTranslationActivity.this.y1 = true;
            RealTimeTranslationActivity.this.D1 = false;
            RealTimeTranslationActivity realTimeTranslationActivity2 = RealTimeTranslationActivity.this;
            realTimeTranslationActivity2.startSelectTransActivity(((xb) realTimeTranslationActivity2.b).e.getText().toString(), ((xb) RealTimeTranslationActivity.this.b).b.getText().toString(), 2, TransActionEnumMode.DUAL_SINGLE_TYPE.getCode());
        }
    }

    public class p implements View.OnClickListener {
        public p() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (System.currentTimeMillis() - RealTimeTranslationActivity.this.z1 <= 500) {
                return;
            }
            RealTimeTranslationActivity.this.z1 = System.currentTimeMillis();
            if (!RealTimeTranslationActivity.this.isAsring()) {
                RealTimeTranslationActivity.L1.removeCallbacks(RealTimeTranslationActivity.this.J1);
                RealTimeTranslationActivity.L1.postDelayed(RealTimeTranslationActivity.this.J1, 30000L);
                RealTimeTranslationActivity.this.startGptVoice();
            } else {
                RealTimeTranslationActivity.L1.removeCallbacks(RealTimeTranslationActivity.this.J1);
                ((xb) RealTimeTranslationActivity.this.b).l1.setVisibility(8);
                RealTimeTranslationActivity.this.A1 = false;
                RealTimeTranslationActivity realTimeTranslationActivity = RealTimeTranslationActivity.this;
                realTimeTranslationActivity.setClearScreen(realTimeTranslationActivity.A1);
                RealTimeTranslationActivity.this.voiceViewGone();
            }
        }
    }

    public class q implements View.OnClickListener {
        public q() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!RealTimeTranslationActivity.this.isAsring()) {
                RealTimeTranslationActivity.this.setClearScreen(false);
            } else {
                RealTimeTranslationActivity realTimeTranslationActivity = RealTimeTranslationActivity.this;
                realTimeTranslationActivity.setClearScreen(!realTimeTranslationActivity.A1);
            }
        }
    }

    private void audioStopMusic() {
        AudioManager audioManager = (AudioManager) getSystemService("audio");
        this.r1 = audioManager;
        sendPauseKeyEvent(audioManager);
        this.r1.requestAudioFocus(new g(), 3, 1);
    }

    private void autoStartAsr() {
        if (findUnPermissions(this.n1).length <= 0 && this.o1) {
            this.o1 = false;
            Log.e(K1, "msg = 自动启动语音识别.");
            com.blankj.utilcode.util.k.runOnUiThreadDelayed(new Runnable() { // from class: p9d
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$autoStartAsr$0();
                }
            }, 1000L);
        }
    }

    private RealTimeMessageTb copyMessage(RealTimeMessageTb source) {
        RealTimeMessageTb realTimeMessageTb = new RealTimeMessageTb();
        realTimeMessageTb.setMessageTime(source.getMessageTime());
        realTimeMessageTb.setPause(source.isPause());
        realTimeMessageTb.setIsGptOrXF(source.getIsGptOrXF());
        realTimeMessageTb.setType(source.getType());
        realTimeMessageTb.setIsLangCode(source.getIsLangCode());
        realTimeMessageTb.setResult(source.getResult());
        realTimeMessageTb.setTransResult(source.getTransResult());
        realTimeMessageTb.setVoicePath(source.getVoicePath());
        return realTimeMessageTb;
    }

    private String[] findUnPermissions(String[] wanted) {
        ArrayList arrayList = new ArrayList();
        for (String str : wanted) {
            if (gx2.checkSelfPermission(this, str) != 0) {
                arrayList.add(str);
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    private void gptVoice() {
        showGptVoice();
    }

    private void hideVoiceView() {
        runOnUiThread(new Runnable() { // from class: n9d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$hideVoiceView$4();
            }
        });
    }

    private void initMedia() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.q1 = mediaPlayer;
        mediaPlayer.reset();
    }

    private void initRv() {
        ((xb) this.b).j1.setLayoutManager(new LinearLayoutManager(this, 1, false));
        ((xb) this.b).k1.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.t1 = new v9d(this, ((xb) this.b).j1, this.s1, true);
        this.u1 = new v9d(this, ((xb) this.b).k1, this.s1, false);
        List<RealTimeMessageTb> latestData = this.p1 ? this.s1.getLatestData() : new ArrayList<>();
        if (rc2.isEmpty(latestData)) {
            ((xb) this.b).Z.setVisibility(8);
            RealTimeMessageTb realTimeMessageTb = new RealTimeMessageTb();
            realTimeMessageTb.setResult(ou6.a.d);
            realTimeMessageTb.setTransResult(ou6.a.d);
            this.t1.addData(realTimeMessageTb);
            this.u1.addData(realTimeMessageTb);
        } else {
            ((xb) this.b).m.setVisibility(8);
            ((xb) this.b).f.setVisibility(0);
            Collections.reverse(latestData);
            RealTimeMessageTb realTimeMessageTb2 = new RealTimeMessageTb();
            realTimeMessageTb2.setResult(ou6.a.d);
            realTimeMessageTb2.setTransResult(ou6.a.d);
            latestData.add(realTimeMessageTb2);
            this.t1.setData(latestData);
            this.u1.setData(latestData);
            ((xb) this.b).l1.setVisibility(8);
        }
        ((xb) this.b).j1.scrollToPosition(this.t1.getItemCount() - 1);
        ((xb) this.b).j1.setAdapter(this.t1);
        ((xb) this.b).j1.setItemAnimator(null);
        ((xb) this.b).k1.scrollToPosition(this.u1.getItemCount() - 1);
        ((xb) this.b).k1.setAdapter(this.u1);
        ((xb) this.b).k1.setItemAnimator(null);
        lnc lncVar = new lnc();
        this.v1 = lncVar;
        T t = this.b;
        lncVar.syncPositions(((xb) t).j1, ((xb) t).k1);
        markAllAsPlayed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initUI() {
        initRv();
        ((xb) this.b).M.setOnClickListener(new View.OnClickListener() { // from class: r9d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initUI$1(view);
            }
        });
        ((xb) this.b).Q.setOnClickListener(new View.OnClickListener() { // from class: s9d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initUI$2(view);
            }
        });
        ((xb) this.b).b.setOnClickListener(new m());
        ((xb) this.b).F.setOnClickListener(new n());
        ((xb) this.b).e.setOnClickListener(new o());
        ((xb) this.b).X.setOnClickListener(new p());
        ((xb) this.b).i1.setOnClickListener(new q());
        ((xb) this.b).g1.setOnClickListener(new View.OnClickListener() { // from class: t9d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initUI$3(view);
            }
        });
        ((xb) this.b).j1.setOnTouchListener(new a());
        ((xb) this.b).k1.setOnTouchListener(new b());
        ((xb) this.b).N.setOnClickListener(new c());
        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().setAudioPlayerListener(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$autoStartAsr$0() {
        ((xb) this.b).X.performClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideVoiceView$4() {
        if (((xb) this.b).L.getVisibility() == 0) {
            ((xb) this.b).L.setVisibility(8);
        }
        this.z1 = System.currentTimeMillis();
        v9d v9dVar = this.t1;
        if (v9dVar != null && v9dVar.getItemCount() > 0) {
            ((xb) this.b).f.setVisibility(0);
        } else {
            ((xb) this.b).f.setVisibility(8);
            ((xb) this.b).Z.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initUI$1(View view) {
        onBackPressed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initUI$2(View view) {
        kxd.getInstance().putBoolean(st2.c, false);
        com.blankj.utilcode.util.k.getSinglePool().execute(new l());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initUI$3(View view) {
        if (isAsring()) {
            setClearScreen(!this.A1);
        } else {
            setClearScreen(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAsrResultOnce$5(boolean z, String str, String str2, String str3, String str4) {
        if (z) {
            Log.i(K1, "msg ==========================================");
            Log.e(K1, "msg =" + str + " isFinal=" + z + " mp3Filepath =" + str2);
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("msg =");
            sb.append(str);
            sb.append(" isFinal=");
            sb.append(z);
            sb.append(" mp3Filepath =");
            sb.append(str2);
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (z) {
            RealTimeMessageTb realTimeMessageTbQueryByVoicePath = this.s1.queryByVoicePath(str2);
            this.G1 = realTimeMessageTbQueryByVoicePath;
            if (realTimeMessageTbQueryByVoicePath == null) {
                RealTimeMessageTb realTimeMessageTb = new RealTimeMessageTb();
                realTimeMessageTb.setMessageTime(Long.parseLong(str3));
                realTimeMessageTb.setPause(false);
                if (this.M == this.N && this.k1.isUseMicTTS()) {
                    realTimeMessageTb.setIsGptOrXF(3);
                } else if (this.M == this.Q && this.j1.isUseMicTTS()) {
                    realTimeMessageTb.setIsGptOrXF(3);
                } else {
                    realTimeMessageTb.setIsGptOrXF(1);
                }
                realTimeMessageTb.setType(this.M);
                realTimeMessageTb.setIsLangCode((this.M == this.N ? this.k1 : this.j1).getIatLanguage());
                realTimeMessageTb.setResult(str);
                realTimeMessageTb.setTransResult(str4);
                if (!TextUtils.isEmpty(str2)) {
                    realTimeMessageTb.setVoicePath(str2);
                }
                this.B1.offer(realTimeMessageTb);
                Log.i(K1, "msg =插入内容：" + str + " id=" + this.s1.insert(realTimeMessageTb) + " 音频文件:" + realTimeMessageTb.getVoicePath());
            } else {
                Log.i(K1, "msg = 需要更新内容");
            }
        }
        showTextGPTResult(str, str4, str2, str3, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupMediaPlayer$7(MediaPlayer mediaPlayer) {
        this.q1.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$showTextGPTResult$6(ArrayList arrayList, String str, int i2) {
        if (TextUtils.isEmpty(((RealTimeMessageSelect) arrayList.get(i2)).getXfTransFreelyMessage().getVoicePath())) {
            return false;
        }
        return ((RealTimeMessageSelect) arrayList.get(i2)).getXfTransFreelyMessage().getVoicePath().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loopStartPlaying() {
        if (this.F1) {
            return;
        }
        com.blankj.utilcode.util.k.runOnUiThreadDelayed(new e(), 200L);
    }

    private void markAllAsPlayed() {
        ArrayList<RealTimeMessageSelect> data;
        v9d v9dVar = this.u1;
        if (v9dVar == null || (data = v9dVar.getData()) == null) {
            return;
        }
        for (RealTimeMessageSelect realTimeMessageSelect : data) {
            if (realTimeMessageSelect != null && realTimeMessageSelect.getXfTransFreelyMessage() != null) {
                realTimeMessageSelect.setAlreadyPlayed(true);
                realTimeMessageSelect.getXfTransFreelyMessage().setVoicePath(null);
            }
        }
        this.B1.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClearScreen(boolean isClear) {
        this.A1 = isClear;
        ((xb) this.b).h1.setVisibility(isClear ? 4 : 0);
        Handler handler = L1;
        handler.removeCallbacks(this.J1);
        if (isClear || !isAsring()) {
            return;
        }
        handler.postDelayed(this.J1, 30000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPcmAudioEarpieceMode() {
        try {
            e5c e5cVar = e5c.getInstance();
            if (e5cVar.isInitialized()) {
                e5c.d dVar = e5c.d.TRANSLATE;
                e5cVar.setCurrentActiveModule(dVar);
                e5cVar.setModuleChannelSwitchEnable(dVar, true);
                e5cVar.switchAudioChannel(lka.d.EARPIECE);
                com.blankj.utilcode.util.f.d(K1, "TranslationMachineActivity: PcmNewAudioManager earpiece mode set");
            }
        } catch (Exception e2) {
            com.blankj.utilcode.util.f.e(K1, "TranslationMachineActivity: Failed to set earpiece mode: " + e2.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupMediaPlayer() {
        try {
            this.q1.reset();
            this.q1.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
            this.q1.setDataSource(this, Uri.parse("android.resource://" + getPackageName() + rc4.b + R.raw.aaa));
            this.q1.prepareAsync();
            sendPauseKeyEvent(this.r1);
            this.q1.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: u9d
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    this.a.lambda$setupMediaPlayer$7(mediaPlayer);
                }
            });
            this.q1.setOnCompletionListener(new h());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    private void showGptVoice() {
        this.t1.setBeginning(true);
        this.u1.setBeginning(true);
        ((xb) this.b).Z.setVisibility(8);
        if (this.t1.getData() != null && (this.t1.getData().isEmpty() || this.t1.getData().size() == 1)) {
            ((xb) this.b).l1.setVisibility(0);
        }
        ((xb) this.b).L.setVisibility(0);
        ((xb) this.b).f.setVisibility(0);
        if (!isDestroyed() && !isFinishing()) {
            com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.realtime_wave)).diskCacheStrategy(q74.d).into(((xb) this.b).L);
        }
        ((xb) this.b).m.setVisibility(8);
        if (isAsring()) {
            stopAsr();
        }
        startAsr(90000L);
    }

    private void showTextGPTResult(String text, String translateString, final String mp3Filepath, String startTimeId, boolean isFinalResult) {
        if (TextUtils.isEmpty(text) || text.equals("null")) {
            return;
        }
        long j2 = Long.parseLong(startTimeId);
        final ArrayList<RealTimeMessageSelect> data = this.t1.getData();
        OptionalInt optionalIntFindFirst = IntStream.range(0, data.size()).filter(new IntPredicate() { // from class: q9d
            @Override // java.util.function.IntPredicate
            public final boolean test(int i2) {
                return RealTimeTranslationActivity.lambda$showTextGPTResult$6(data, mp3Filepath, i2);
            }
        }).findFirst();
        if (optionalIntFindFirst.isPresent() && !this.H1) {
            if (isFinalResult) {
                this.H1 = true;
            }
            RealTimeMessageTb xfTransFreelyMessage = data.get(optionalIntFindFirst.getAsInt()).getXfTransFreelyMessage();
            xfTransFreelyMessage.setResult(text);
            xfTransFreelyMessage.setTransResult(translateString);
            RealTimeMessageTb realTimeMessageTbCopyMessage = copyMessage(xfTransFreelyMessage);
            RealTimeMessageTb realTimeMessageTbCopyMessage2 = copyMessage(xfTransFreelyMessage);
            v9d v9dVar = this.t1;
            v9dVar.updateMessage(realTimeMessageTbCopyMessage, v9dVar.getItemCount() - 2);
            v9d v9dVar2 = this.u1;
            v9dVar2.updateMessage(realTimeMessageTbCopyMessage2, v9dVar2.getItemCount() - 2);
            ((xb) this.b).j1.scrollToPosition(this.t1.getItemCount() - 1);
            ((xb) this.b).k1.scrollToPosition(this.u1.getItemCount() - 1);
            return;
        }
        this.H1 = false;
        RealTimeMessageTb realTimeMessageTb = new RealTimeMessageTb();
        realTimeMessageTb.setMessageTime(j2);
        realTimeMessageTb.setPause(false);
        if (this.M == this.N && this.k1.isUseMicTTS()) {
            realTimeMessageTb.setIsGptOrXF(3);
        } else if (this.M == this.Q && this.j1.isUseMicTTS()) {
            realTimeMessageTb.setIsGptOrXF(3);
        } else {
            realTimeMessageTb.setIsGptOrXF(1);
        }
        realTimeMessageTb.setType(this.M);
        realTimeMessageTb.setIsLangCode((this.M == this.N ? this.k1 : this.j1).getIatLanguage());
        realTimeMessageTb.setResult(text);
        realTimeMessageTb.setTransResult(translateString);
        if (!TextUtils.isEmpty(mp3Filepath)) {
            realTimeMessageTb.setVoicePath(mp3Filepath);
        }
        RealTimeMessageTb realTimeMessageTbCopyMessage3 = copyMessage(realTimeMessageTb);
        RealTimeMessageTb realTimeMessageTbCopyMessage4 = copyMessage(realTimeMessageTb);
        ((xb) this.b).l1.setVisibility(8);
        v9d v9dVar3 = this.t1;
        v9dVar3.addData(v9dVar3.getItemCount() - 1, realTimeMessageTbCopyMessage3);
        v9d v9dVar4 = this.u1;
        v9dVar4.addData(v9dVar4.getItemCount() - 1, realTimeMessageTbCopyMessage4);
        ((xb) this.b).j1.scrollToPosition(this.t1.getItemCount() - 1);
        ((xb) this.b).k1.scrollToPosition(this.u1.getItemCount() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startGptVoice() {
        if (checkAndRequestPermissions()) {
            if (!NetworkUtils.isConnected()) {
                wdg.showToastShort(getString(R.string.eyevue_loading_no_net_view_text_hint));
                return;
            }
            ((xb) this.b).k1.setVisibility(0);
            ((xb) this.b).h1.setVisibility(0);
            ((xb) this.b).n1.setVisibility(0);
            v9d v9dVar = this.t1;
            if (v9dVar != null && v9dVar.getItemCount() > 0) {
                ((xb) this.b).j1.scrollToPosition(this.t1.getItemCount() - 1);
            }
            v9d v9dVar2 = this.u1;
            if (v9dVar2 != null && v9dVar2.getItemCount() > 0) {
                ((xb) this.b).k1.scrollToPosition(this.u1.getItemCount() - 1);
            }
            this.M = this.N;
            ((xb) this.b).X.setImageResource(R.drawable.ic_broadcast_pause);
            gptVoice();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void startPlaying() {
        RealTimeMessageSelect realTimeMessageSelect;
        if (this.y1) {
            Log.i(K1, "msg =选择语言中，停止...======================================");
            return;
        }
        this.D1 = true;
        if (com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().isPlaying()) {
            Log.i(K1, "msg =播报中，请等待======================================");
            loopStartPlaying();
            return;
        }
        if (!this.C1) {
            ((xb) this.b).N.setImageResource(R.drawable.ic_trans_ban_playing);
            ((xb) this.b).N.setScaleX(1.0f);
            ((xb) this.b).N.setScaleY(1.0f);
            Log.i(K1, "msg =停止播报中======================================");
            return;
        }
        RealTimeMessageTb realTimeMessageTbPoll = this.B1.poll();
        ((xb) this.b).N.setImageResource(R.drawable.ic_trans_playing);
        RealTimeMessageSelect realTimeMessageSelect2 = this.u1.getItemCount() + (-2) >= 0 ? this.u1.getData().get(this.u1.getItemCount() - 2) : null;
        if (realTimeMessageTbPoll == null || TextUtils.isEmpty(realTimeMessageTbPoll.getVoicePath())) {
            if (isAsring()) {
                if (this.u1.getItemCount() - 2 >= 0) {
                    realTimeMessageSelect2 = this.u1.getData().get(this.u1.getItemCount() - 2);
                }
                if ((realTimeMessageSelect2 == null || realTimeMessageSelect2.isAlreadyPlayed() || !yi5.isFileExists(realTimeMessageSelect2.getXfTransFreelyMessage().getVoicePath())) && this.u1.getItemCount() - 3 >= 0 && (realTimeMessageSelect = this.u1.getData().get(this.u1.getItemCount() - 2)) != null && !realTimeMessageSelect.isAlreadyPlayed()) {
                    realTimeMessageSelect2 = this.u1.getData().get(this.u1.getItemCount() - 3);
                }
            }
            if (realTimeMessageSelect2 == null || realTimeMessageSelect2.isAlreadyPlayed()) {
                Log.i(K1, "msg =音频全部播报完毕======================================");
                this.D1 = false;
                ((xb) this.b).N.setScaleX(1.0f);
                ((xb) this.b).N.setScaleY(1.0f);
            }
        } else {
            ((xb) this.b).N.setScaleX(1.0f);
            ((xb) this.b).N.setScaleY(1.0f);
            if (yi5.isFileExists(realTimeMessageTbPoll.getVoicePath())) {
                Log.e(K1, "msg =队列，播报======================================:" + realTimeMessageTbPoll.getTransResult() + " 音频文件:" + realTimeMessageTbPoll.getVoicePath());
                if (realTimeMessageSelect2 != null && !realTimeMessageSelect2.isAlreadyPlayed()) {
                    realTimeMessageSelect2.setAlreadyPlayed(true);
                    if (this.u1.getItemCount() - 3 >= 0) {
                        this.u1.getData().get(this.u1.getItemCount() - 3).setAlreadyPlayed(true);
                    }
                }
                this.E1 = 0;
                playFile(yi5.getFileByPath(realTimeMessageTbPoll.getVoicePath()));
            } else {
                Log.i(K1, "msg =队列，音频文件未生成,重试:" + (this.E1 + 1) + " path:" + realTimeMessageTbPoll.getVoicePath());
                int i2 = this.E1;
                if (i2 <= 5) {
                    this.E1 = i2 + 1;
                    this.B1.offer(realTimeMessageTbPoll);
                    this.C1 = true;
                } else {
                    this.E1 = 0;
                }
                com.blankj.utilcode.util.k.runOnUiThreadDelayed(new f(), 1000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopRecognizerAndRecord() {
        Log.e(K1, "msg = 停止播报.");
        stopPlayback();
        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().stopAudio();
        ((xb) this.b).N.setScaleX(1.0f);
        ((xb) this.b).N.setScaleY(1.0f);
        e5c.getInstance().pauseMp3Playback();
        if (this.y1) {
            return;
        }
        ((xb) this.b).N.setImageResource(R.drawable.ic_trans_ban_playing);
        this.C1 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void voiceViewGone() {
        this.I1 = false;
        ((xb) this.b).X.setImageResource(R.drawable.ic_start_recording);
        hideVoiceView();
        stopAsr();
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public String getSpKeyFrom() {
        return kxd.b.V;
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public String getSpKeyTo() {
        return kxd.b.U;
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void initFromLanguageView(TransLanguageData fromLanguageData) {
        super.initFromLanguageView(fromLanguageData);
        ((xb) this.b).b.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void initToLanguageView(TransLanguageData toLanguageData) {
        super.initToLanguageView(toLanguageData);
        ((xb) this.b).e.setText(AiLangUtil.getValue(this, toLanguageData.getKeyName()));
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void initView() {
        super.initView();
        this.o1 = true;
        setOnBluetoothSettingsListener(this);
        this.p1 = kxd.getInstance().getBoolean(st2.c, false);
        startReceiver();
        initMedia();
        audioStopMusic();
        setupMediaPlayer();
        this.s1 = ((RealTimeDatabase) this.c).getRealTimeMessageDao();
        com.blankj.utilcode.util.k.runOnUiThreadDelayed(new i(), 500L);
    }

    @Override // rk.b
    public void loadAudioFail() {
    }

    @Override // rk.b
    public void loadAudioListSuccess(File file) {
        playFile(file);
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public RealTimeDatabase getDatabase() {
        return RealTimeDatabase.getDatabase(this);
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public xb getViewBinding() {
        return xb.inflate(getLayoutInflater());
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void onAsrResultOnce(String sourLangeuage, final String result, final String transText, final String mp3Filepath, final String startTimeId, final boolean isFinal) {
        super.onAsrResultOnce(sourLangeuage, result, transText, mp3Filepath, startTimeId, isFinal);
        runOnUiThread(new Runnable() { // from class: o9d
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onAsrResultOnce$5(isFinal, result, mp3Filepath, startTimeId, transText);
            }
        });
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        kxd.getInstance().putBoolean(st2.c, true);
        finish();
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void onCloseWeb(int close) {
        super.onCloseWeb(close);
        this.I1 = false;
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        unregisterReceiver();
        stopRecognizerAndRecord();
        Handler handler = L1;
        if (handler != null) {
            handler.removeCallbacks(this.J1);
        }
        this.F1 = true;
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity.d
    public void onGetDeviceFail() {
        wdg.showToastShort(getString(R.string.eyevue_bluetooth_is_close));
        finish();
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity.d
    public void onGetDeviceSuccess(BluetoothDevice device) {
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
        if (e5c.getInstance().isPlaying() && this.C1) {
            e5c.getInstance().resumeMp3Playback();
        }
        initMedia();
        audioStopMusic();
        setupMediaPlayer();
        setPcmAudioEarpieceMode();
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        stopRecognizerAndRecord();
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void onStopAsrView() {
        super.onStopAsrView();
        Log.i(K1, "msg = 收到停止语音识别回调.");
        if (!this.I1) {
            voiceViewGone();
        }
        L1.removeCallbacks(this.J1);
        runOnUiThread(new k());
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void onTtsMp3Byte(byte[] bytes) {
        super.onTtsMp3Byte(bytes);
        Log.i(K1, "msg ==========================================");
        if (!this.C1) {
            e5c.getInstance().clearMp3AudioQueue();
            e5c.getInstance().pauseMp3Playback();
            com.blankj.utilcode.util.f.d("aaaaaaaa", "onTtsMp3Byte 不播放流");
        } else {
            com.blankj.utilcode.util.f.d("aaaaaaaa", "onTtsMp3Byte--111-" + bytes.length);
            setPcmAudioEarpieceMode();
            e5c.getInstance().addMp3AudioData(bytes);
        }
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void onTtsPcmByte(byte[] bytes) {
        super.onTtsPcmByte(bytes);
        com.blankj.utilcode.util.f.d("aaaaaaaa", "onTtsPcmByte isBroadcast" + this.C1);
        if (!this.C1) {
            e5c.getInstance().clearAudioQueue();
            e5c.getInstance().pausePlayback();
            com.blankj.utilcode.util.f.d("aaaaaaaa", " onTtsPcmByte 不播放流");
        } else {
            com.blankj.utilcode.util.f.d("aaaaaaaa", "onTtsPcmByte--111-" + bytes.length);
            setPcmAudioEarpieceMode();
            e5c.getInstance().addAudioData(bytes);
        }
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void onWebSocketOpen() {
        super.onWebSocketOpen();
        Log.e(K1, "msg = WebSocket连接成功.");
        autoStartAsr();
    }

    public void playFile(File file) {
        MediaPlayer mediaPlayer = this.q1;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
        com.eyevue.glassapp.view.translate.simultaneous.a.getInstance().playAudioFile(this.r1, file, 3);
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity.d
    public void searBoundDeviceSuccess(BluetoothDevice device) {
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity.d
    public void searBoundDeviceView() {
    }

    @Override // com.eyevue.glassapp.base.BaseAsrTransActivity
    public void setTransLanguageData(TransLanguageData fromLanguageData, TransLanguageData toLanguageData) {
        super.setTransLanguageData(fromLanguageData, toLanguageData);
        ((xb) this.b).b.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
        ((xb) this.b).e.setText(AiLangUtil.getValue(this, toLanguageData.getKeyName()));
        this.y1 = false;
        markAllAsPlayed();
        if (this.x1 && TransMachineWebSocketManager.getInstance().isOpen() && !isAsring()) {
            com.blankj.utilcode.util.f.i(K1, "msg = 重新开始语音识别.");
            this.z1 = 0L;
            ((xb) this.b).X.performClick();
            this.z1 = 0L;
            if (this.C1) {
                this.C1 = false;
                ((xb) this.b).N.performClick();
            }
        }
        this.x1 = false;
    }

    public void stopPlayback() {
        MediaPlayer mediaPlayer = this.q1;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.q1 = null;
        }
    }
}
