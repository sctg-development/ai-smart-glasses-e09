package com.watchfun.trans.tramslationpublic;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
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
import com.watchfun.base.BaseActivity;
import com.watchfun.trans.R;
import com.watchfun.trans.database.transmachinepublic.TransMachinePublicDatabase;
import com.watchfun.trans.tramslationpublic.TranslationMachinePublicActivity;
import com.watchfun.transcommon.base.BaseAsrActivity;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.enunmode.TransActionEnumMode;
import com.watchfun.transcommon.manager.ai.MediaHelper;
import com.watchfun.transcommon.manager.trans.AudioPlayerManager;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.transcommon.widget.BottomEditView;
import com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog;
import com.watchfun.translatemodule.TranslateWebSocketManager;
import defpackage.eqg;
import defpackage.knc;
import defpackage.kxd;
import defpackage.nrf;
import defpackage.od;
import defpackage.ou6;
import defpackage.pkg;
import defpackage.q74;
import defpackage.qc2;
import defpackage.rc4;
import defpackage.rkg;
import defpackage.skg;
import defpackage.udg;
import defpackage.vdg;
import defpackage.yi5;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.OptionalInt;
import java.util.Queue;
import java.util.function.IntPredicate;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes6.dex */
public class TranslationMachinePublicActivity extends BaseAsrActivity<od, TransMachinePublicDatabase> implements MediaHelper.OnMediaKeyEvent {
    public static final String p1 = "TranslationMachineActivity";
    public static final Handler q1 = new Handler(Looper.getMainLooper());
    public boolean F;
    public boolean H;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean Q;
    public rkg X;
    public boolean Y;
    public int Z;
    public eqg a;
    public eqg b;
    public pkg c;
    public MediaPlayer d;
    public AudioManager e;
    public long f;
    public boolean g1;
    public knc h1;
    public boolean j1;
    public String k1;
    public String l1;
    public boolean m = true;
    public Queue<rkg> C = new LinkedList();
    public final long i1 = 30000;
    public final BroadcastReceiver m1 = new k();
    public Runnable n1 = new p();
    public boolean o1 = true;

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!TranslationMachinePublicActivity.this.isAsring()) {
                TranslationMachinePublicActivity.this.setClearScreen(false);
            } else {
                TranslationMachinePublicActivity translationMachinePublicActivity = TranslationMachinePublicActivity.this;
                translationMachinePublicActivity.setClearScreen(!translationMachinePublicActivity.g1);
            }
        }
    }

    public class b implements View.OnTouchListener {
        public b() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            TranslationMachinePublicActivity.this.h1.setTopView(true);
            if (motionEvent.getAction() == 0) {
                if (TranslationMachinePublicActivity.this.isAsring()) {
                    TranslationMachinePublicActivity translationMachinePublicActivity = TranslationMachinePublicActivity.this;
                    translationMachinePublicActivity.setClearScreen(true ^ translationMachinePublicActivity.g1);
                } else {
                    TranslationMachinePublicActivity.this.setClearScreen(false);
                }
            }
            return false;
        }
    }

    public class c implements View.OnTouchListener {
        public c() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            TranslationMachinePublicActivity.this.h1.setTopView(false);
            if (motionEvent.getAction() == 0) {
                if (TranslationMachinePublicActivity.this.isAsring()) {
                    TranslationMachinePublicActivity translationMachinePublicActivity = TranslationMachinePublicActivity.this;
                    translationMachinePublicActivity.setClearScreen(!translationMachinePublicActivity.g1);
                } else {
                    TranslationMachinePublicActivity.this.setClearScreen(false);
                }
            }
            return false;
        }
    }

    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (System.currentTimeMillis() - TranslationMachinePublicActivity.this.f <= 500) {
                return;
            }
            TranslationMachinePublicActivity.this.f = System.currentTimeMillis();
            TranslationMachinePublicActivity.this.voiceViewGone();
        }
    }

    public class e implements View.OnClickListener {
        public e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (System.currentTimeMillis() - TranslationMachinePublicActivity.this.f <= 500) {
                return;
            }
            TranslationMachinePublicActivity.this.f = System.currentTimeMillis();
            TranslationMachinePublicActivity.this.C.clear();
            if (AudioPlayerManager.getInstance().isPlaying()) {
                TranslationMachinePublicActivity.this.H = false;
                ((od) ((BaseActivity) TranslationMachinePublicActivity.this).binding).Q.setImageResource(R.drawable.ic_trans_ban_playing);
                ((od) ((BaseActivity) TranslationMachinePublicActivity.this).binding).Q.setScaleX(1.0f);
                ((od) ((BaseActivity) TranslationMachinePublicActivity.this).binding).Q.setScaleY(1.0f);
                TranslationMachinePublicActivity.this.stopRecognizerAndRecord();
                TranslationMachinePublicActivity.this.C.clear();
                return;
            }
            if (!TranslationMachinePublicActivity.this.H) {
                TranslationMachinePublicActivity.this.H = true;
                ((od) ((BaseActivity) TranslationMachinePublicActivity.this).binding).Q.setImageResource(R.drawable.ic_trans_playing);
                TranslationMachinePublicActivity.this.startPlaying();
            } else {
                TranslationMachinePublicActivity.this.H = false;
                ((od) ((BaseActivity) TranslationMachinePublicActivity.this).binding).Q.setImageResource(R.drawable.ic_trans_ban_playing);
                ((od) ((BaseActivity) TranslationMachinePublicActivity.this).binding).Q.setScaleX(1.0f);
                ((od) ((BaseActivity) TranslationMachinePublicActivity.this).binding).Q.setScaleY(1.0f);
                TranslationMachinePublicActivity.this.stopRecognizerAndRecord();
                TranslationMachinePublicActivity.this.C.clear();
            }
        }
    }

    public class f implements AudioPlayerManager.AudioPlayerListener {
        public f() {
        }

        @Override // com.watchfun.transcommon.manager.trans.AudioPlayerManager.AudioPlayerListener
        public void onAudioPlaybackCompleted() {
            ((od) ((BaseActivity) TranslationMachinePublicActivity.this).binding).Q.setScaleX(1.0f);
            ((od) ((BaseActivity) TranslationMachinePublicActivity.this).binding).Q.setScaleY(1.0f);
            if (TranslationMachinePublicActivity.this.H) {
                TranslationMachinePublicActivity.this.loopStartPlaying();
            }
        }
    }

    public class g implements View.OnClickListener {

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

        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (TranslationMachinePublicActivity.this.isAsring() || TranslationMachinePublicActivity.this.b == null || TranslationMachinePublicActivity.this.b.getItemCount() <= 0) {
                return;
            }
            rkg xfTransFreelyMessage = TranslationMachinePublicActivity.this.b.getData().get(TranslationMachinePublicActivity.this.b.getItemCount() - 1).getXfTransFreelyMessage();
            v.setScaleX(1.2f);
            v.setScaleY(1.2f);
            v.postDelayed(new a(v), 3500L);
            if (!TextUtils.isEmpty(xfTransFreelyMessage.getVoicePath())) {
                if (yi5.isFileExists(xfTransFreelyMessage.getVoicePath())) {
                    TranslationMachinePublicActivity.this.playFile(yi5.getFileByPath(xfTransFreelyMessage.getVoicePath()));
                    return;
                } else {
                    TranslationMachinePublicActivity.this.startTTS(xfTransFreelyMessage.getTransResult(), xfTransFreelyMessage.getIsLangCode(), xfTransFreelyMessage.getVoicePath());
                    return;
                }
            }
            String str = TranslateWebSocketManager.getInstance().getOutputPath() + rc4.b + System.currentTimeMillis() + ".mp3";
            TranslationMachinePublicActivity.this.startTTS(xfTransFreelyMessage.getTransResult(), xfTransFreelyMessage.getIsLangCode(), str);
            xfTransFreelyMessage.setVoicePath(str);
            TranslationMachinePublicActivity.this.c.updateVoicePathByMessageTime(xfTransFreelyMessage.getMessageTime(), str);
        }
    }

    public class h implements BottomEditView.OnEditClickListener {
        public h() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onDelete$0() {
            Iterator<rkg> it = TranslationMachinePublicActivity.this.c.getAll().iterator();
            while (it.hasNext()) {
                yi5.delete(it.next().getVoicePath());
            }
            TranslationMachinePublicActivity.this.c.deleteAll();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onCancel() {
            TranslationMachinePublicActivity.this.a.setEditMode(false);
            TranslationMachinePublicActivity.this.b.setEditMode(false);
            ((od) ((BaseActivity) TranslationMachinePublicActivity.this).binding).h1.setVisibility(0);
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onDelete(boolean isAllSelect) {
            if (isAllSelect) {
                com.blankj.utilcode.util.k.getCachedPool().execute(new Runnable() { // from class: dqg
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onDelete$0();
                    }
                });
            } else {
                for (rkg rkgVar : TranslationMachinePublicActivity.this.a.getSelectData()) {
                    TranslationMachinePublicActivity.this.c.deleteSelectData(rkgVar.getMessageTime());
                    yi5.delete(rkgVar.getVoicePath());
                }
                for (rkg rkgVar2 : TranslationMachinePublicActivity.this.b.getSelectData()) {
                    TranslationMachinePublicActivity.this.c.deleteSelectData(rkgVar2.getMessageTime());
                    yi5.delete(rkgVar2.getVoicePath());
                }
            }
            TranslationMachinePublicActivity.this.a.removeSelectData();
            TranslationMachinePublicActivity.this.b.removeSelectData();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onSelect(boolean isAllSelect) {
            TranslationMachinePublicActivity.this.a.setAllSelectState(isAllSelect);
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TranslationMachinePublicActivity.this.loopStartPlaying();
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TranslationMachinePublicActivity.this.loopStartPlaying();
        }
    }

    public class k extends BroadcastReceiver {
        public k() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ("android.bluetooth.device.action.ACL_DISCONNECTED".equals(intent.getAction())) {
                vdg.showToastLong(TranslationMachinePublicActivity.this.getString(com.watchfun.transcommon.R.string.device_status_tip));
                TranslationMachinePublicActivity.this.finish();
            }
        }
    }

    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TranslationMachinePublicActivity.this.startPlaying();
        }
    }

    public class m implements PhoneEarModelShowTipDialog.OnDialogClickListener {
        public m() {
        }

        @Override // com.watchfun.transcommon.widget.PhoneEarModelShowTipDialog.OnDialogClickListener
        public void onCancel(boolean isChecked) {
            kxd.getInstance().putBoolean("SP_KEY_PHONE_MODEL_TIP", isChecked);
        }
    }

    public class n implements AudioManager.OnAudioFocusChangeListener {
        public n() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int focusChange) {
        }
    }

    public class o implements MediaPlayer.OnCompletionListener {
        public o() {
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mp) {
            if (TranslationMachinePublicActivity.this.d != null) {
                TranslationMachinePublicActivity.this.d.reset();
            }
            TranslationMachinePublicActivity.this.setupMediaPlayer();
        }
    }

    public class p implements Runnable {
        public p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TranslationMachinePublicActivity.this.g1 = true;
            TranslationMachinePublicActivity translationMachinePublicActivity = TranslationMachinePublicActivity.this;
            translationMachinePublicActivity.setClearScreen(translationMachinePublicActivity.g1);
        }
    }

    public class q implements Runnable {
        public q() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TranslationMachinePublicActivity.this.g1 = false;
            TranslationMachinePublicActivity translationMachinePublicActivity = TranslationMachinePublicActivity.this;
            translationMachinePublicActivity.setClearScreen(translationMachinePublicActivity.g1);
            ((od) ((BaseActivity) TranslationMachinePublicActivity.this).binding).m1.setVisibility(8);
        }
    }

    public class r implements Runnable {
        public r() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TranslationMachinePublicActivity.this.c.deleteAll();
            ArrayList<skg> data = TranslationMachinePublicActivity.this.b.getData();
            for (int i = 0; i < data.size(); i++) {
                yi5.delete(data.get(i).getXfTransFreelyMessage().getVoicePath());
            }
        }
    }

    public class s implements View.OnClickListener {
        public s() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TranslationMachinePublicActivity translationMachinePublicActivity = TranslationMachinePublicActivity.this;
            translationMachinePublicActivity.M = translationMachinePublicActivity.isAsring();
            TranslationMachinePublicActivity.this.N = true;
            TranslationMachinePublicActivity.this.Y = false;
            TranslationMachinePublicActivity translationMachinePublicActivity2 = TranslationMachinePublicActivity.this;
            translationMachinePublicActivity2.startSelectTransActivity(((od) ((BaseActivity) translationMachinePublicActivity2).binding).c.getText().toString(), ((od) ((BaseActivity) TranslationMachinePublicActivity.this).binding).f.getText().toString(), 1, TransActionEnumMode.DUAL_SINGLE_TYPE.getCode());
        }
    }

    public class t implements View.OnClickListener {
        public t() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            if (System.currentTimeMillis() - TranslationMachinePublicActivity.this.f <= 500) {
                return;
            }
            TranslationMachinePublicActivity.this.f = System.currentTimeMillis();
            TranslationMachinePublicActivity.this.exchangeLanguage();
            TextView textView = ((od) ((BaseActivity) TranslationMachinePublicActivity.this).binding).c;
            TranslationMachinePublicActivity translationMachinePublicActivity = TranslationMachinePublicActivity.this;
            textView.setText(AiLangUtil.getValue(translationMachinePublicActivity, ((BaseAsrActivity) translationMachinePublicActivity).fromLanguageData.getKeyName()));
            TextView textView2 = ((od) ((BaseActivity) TranslationMachinePublicActivity.this).binding).f;
            TranslationMachinePublicActivity translationMachinePublicActivity2 = TranslationMachinePublicActivity.this;
            textView2.setText(AiLangUtil.getValue(translationMachinePublicActivity2, ((BaseAsrActivity) translationMachinePublicActivity2).toLanguageData.getKeyName()));
            if (TranslationMachinePublicActivity.this.isAsring()) {
                TranslationMachinePublicActivity.this.stopAsr();
                TranslationMachinePublicActivity.this.startAsrNoVad();
            }
        }
    }

    public class u implements View.OnClickListener {
        public u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
            TranslationMachinePublicActivity translationMachinePublicActivity = TranslationMachinePublicActivity.this;
            translationMachinePublicActivity.M = translationMachinePublicActivity.isAsring();
            TranslationMachinePublicActivity.this.N = true;
            TranslationMachinePublicActivity.this.Y = false;
            TranslationMachinePublicActivity translationMachinePublicActivity2 = TranslationMachinePublicActivity.this;
            translationMachinePublicActivity2.startSelectTransActivity(((od) ((BaseActivity) translationMachinePublicActivity2).binding).f.getText().toString(), ((od) ((BaseActivity) TranslationMachinePublicActivity.this).binding).c.getText().toString(), 2, TransActionEnumMode.DUAL_SINGLE_TYPE.getCode());
        }
    }

    public class v implements View.OnClickListener {
        public v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v) {
        }
    }

    public class w implements View.OnClickListener {
        public w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (System.currentTimeMillis() - TranslationMachinePublicActivity.this.f <= 500) {
                return;
            }
            TranslationMachinePublicActivity.this.f = System.currentTimeMillis();
            if (!TranslateWebSocketManager.getInstance().isAsring()) {
                TranslationMachinePublicActivity.q1.removeCallbacks(TranslationMachinePublicActivity.this.n1);
                TranslationMachinePublicActivity.q1.postDelayed(TranslationMachinePublicActivity.this.n1, 30000L);
                TranslationMachinePublicActivity.this.startGptVoice();
            } else {
                TranslationMachinePublicActivity.q1.removeCallbacks(TranslationMachinePublicActivity.this.n1);
                ((od) ((BaseActivity) TranslationMachinePublicActivity.this).binding).m1.setVisibility(8);
                TranslationMachinePublicActivity.this.g1 = false;
                TranslationMachinePublicActivity translationMachinePublicActivity = TranslationMachinePublicActivity.this;
                translationMachinePublicActivity.setClearScreen(translationMachinePublicActivity.g1);
                TranslationMachinePublicActivity.this.voiceViewGone();
            }
        }
    }

    private void audioStopMusic() {
        AudioManager audioManager = (AudioManager) getSystemService("audio");
        this.e = audioManager;
        sendPauseKeyEvent(audioManager);
        this.e.requestAudioFocus(new n(), 3, 1);
    }

    private void autoStartAsr() {
        if (this.m) {
            this.m = false;
            Log.e("TranslationMachineActivity", "msg = 自动启动语音识别.");
            com.blankj.utilcode.util.k.runOnUiThreadDelayed(new Runnable() { // from class: bqg
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$autoStartAsr$0();
                }
            }, 1000L);
        }
    }

    private rkg copyMessage(rkg source) {
        rkg rkgVar = new rkg();
        rkgVar.setMessageTime(source.getMessageTime());
        rkgVar.setPause(source.isPause());
        rkgVar.setIsGptOrXF(source.getIsGptOrXF());
        rkgVar.setType(source.getType());
        rkgVar.setIsLangCode(source.getIsLangCode());
        rkgVar.setResult(source.getResult());
        rkgVar.setTransResult(source.getTransResult());
        rkgVar.setVoicePath(source.getVoicePath());
        return rkgVar;
    }

    private void gptVoice() {
        showGptVoice();
    }

    private void hideVoiceView() {
        runOnUiThread(new Runnable() { // from class: wpg
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$hideVoiceView$4();
            }
        });
    }

    private void initMedia() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        this.d = mediaPlayer;
        mediaPlayer.reset();
    }

    private void initRv() {
        ((od) this.binding).k1.setLayoutManager(new LinearLayoutManager(this, 1, false));
        ((od) this.binding).l1.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.a = new eqg(this, ((od) this.binding).k1, this.c, true);
        this.b = new eqg(this, ((od) this.binding).l1, this.c, false);
        List<rkg> latestData = this.F ? this.c.getLatestData() : new ArrayList<>();
        if (qc2.isEmpty(latestData)) {
            ((od) this.binding).g1.setVisibility(8);
            rkg rkgVar = new rkg();
            rkgVar.setResult(ou6.a.d);
            rkgVar.setTransResult(ou6.a.d);
            this.a.addData(rkgVar);
            this.b.addData(rkgVar);
            showEmptyView();
        } else {
            ((od) this.binding).C.setVisibility(8);
            ((od) this.binding).m.setVisibility(0);
            Collections.reverse(latestData);
            rkg rkgVar2 = new rkg();
            rkgVar2.setResult(ou6.a.d);
            rkgVar2.setTransResult(ou6.a.d);
            latestData.add(rkgVar2);
            this.a.setData(latestData);
            this.b.setData(latestData);
            ((od) this.binding).m1.setVisibility(8);
        }
        ((od) this.binding).k1.scrollToPosition(this.a.getItemCount() - 1);
        ((od) this.binding).k1.setAdapter(this.a);
        ((od) this.binding).k1.setItemAnimator(null);
        ((od) this.binding).l1.scrollToPosition(this.b.getItemCount() - 1);
        ((od) this.binding).l1.setAdapter(this.b);
        ((od) this.binding).l1.setItemAnimator(null);
        knc kncVar = new knc();
        this.h1 = kncVar;
        T t2 = this.binding;
        kncVar.syncPositions(((od) t2).k1, ((od) t2).l1);
    }

    @nrf({"ClickableViewAccessibility"})
    private void initUI() {
        initRv();
        ((od) this.binding).N.setOnClickListener(new View.OnClickListener() { // from class: xpg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initUI$1(view);
            }
        });
        ((od) this.binding).X.setOnClickListener(new View.OnClickListener() { // from class: ypg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initUI$2(view);
            }
        });
        ((od) this.binding).c.setOnClickListener(new s());
        ((od) this.binding).H.setOnClickListener(new t());
        ((od) this.binding).f.setOnClickListener(new u());
        ((od) this.binding).d.setOnClickListener(new v());
        ((od) this.binding).Y.setOnClickListener(new w());
        ((od) this.binding).j1.setOnClickListener(new a());
        ((od) this.binding).h1.setOnClickListener(new View.OnClickListener() { // from class: zpg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.a.lambda$initUI$3(view);
            }
        });
        ((od) this.binding).k1.setOnTouchListener(new b());
        ((od) this.binding).l1.setOnTouchListener(new c());
        ((od) this.binding).p1.setOnClickListener(new d());
        ((od) this.binding).Q.setOnClickListener(new e());
        AudioPlayerManager.getInstance().setAudioPlayerListener(new f());
        ((od) this.binding).g1.setOnClickListener(new g());
        ((od) this.binding).b.setOnEditClickListener(new h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$autoStartAsr$0() {
        ((od) this.binding).Y.performClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hideVoiceView$4() {
        if (((od) this.binding).p1.getVisibility() == 0) {
            ((od) this.binding).p1.setVisibility(8);
        }
        if (((od) this.binding).M.getVisibility() == 0) {
            ((od) this.binding).M.setVisibility(8);
        }
        this.f = System.currentTimeMillis();
        eqg eqgVar = this.a;
        if (eqgVar == null || eqgVar.getItemCount() <= 0) {
            ((od) this.binding).m.setVisibility(8);
            ((od) this.binding).g1.setVisibility(8);
            showEmptyView();
        } else {
            ((od) this.binding).m.setVisibility(0);
        }
        ((od) this.binding).n1.setText("");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initUI$1(View view) {
        kxd.getInstance().putBoolean("SP_KEY_AI_CHAT_SAVE_DATA", true);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initUI$2(View view) {
        kxd.getInstance().putBoolean("SP_KEY_AI_CHAT_SAVE_DATA", false);
        com.blankj.utilcode.util.k.getSinglePool().execute(new r());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initUI$3(View view) {
        if (isAsring()) {
            setClearScreen(!this.g1);
        } else {
            setClearScreen(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAsrResultOnce$5(boolean z, String str, String str2, String str3, String str4) {
        if (z) {
            Log.i("TranslationMachineActivity", "msg ==========================================");
            Log.e("TranslationMachineActivity", "msg =" + str + " isFinal=" + z + " mp3Filepath =" + str2);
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
            if (this.H && !this.Y) {
                loopStartPlaying();
            }
            rkg rkgVarQueryByVoicePath = this.c.queryByVoicePath(str2);
            this.X = rkgVarQueryByVoicePath;
            if (rkgVarQueryByVoicePath == null) {
                rkg rkgVar = new rkg();
                rkgVar.setMessageTime(Long.parseLong(str3));
                rkgVar.setPause(false);
                if (this.type == this.phoneType && this.toLanguageData.isUseMicTTS()) {
                    rkgVar.setIsGptOrXF(3);
                } else if (this.type == this.earType && this.fromLanguageData.isUseMicTTS()) {
                    rkgVar.setIsGptOrXF(3);
                } else {
                    rkgVar.setIsGptOrXF(1);
                }
                rkgVar.setType(this.type);
                rkgVar.setIsLangCode((this.type == this.phoneType ? this.toLanguageData : this.fromLanguageData).getIatLanguage());
                rkgVar.setResult(str);
                rkgVar.setTransResult(str4);
                if (!TextUtils.isEmpty(str2)) {
                    rkgVar.setVoicePath(str2);
                }
                this.C.offer(rkgVar);
                Log.i("TranslationMachineActivity", "msg =插入内容：" + str + " id=" + this.c.insert(rkgVar) + " 音频文件:" + rkgVar.getVoicePath());
            } else {
                Log.i("TranslationMachineActivity", "msg = 需要更新内容");
            }
        }
        showTextGPTResult(str, str4, str2, str3, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupMediaPlayer$7(MediaPlayer mediaPlayer) {
        this.d.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$showTextGPTResult$6(ArrayList arrayList, String str, int i2) {
        if (TextUtils.isEmpty(((skg) arrayList.get(i2)).getXfTransFreelyMessage().getVoicePath())) {
            return false;
        }
        return ((skg) arrayList.get(i2)).getXfTransFreelyMessage().getVoicePath().equals(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loopStartPlaying() {
        if (this.L) {
            return;
        }
        com.blankj.utilcode.util.k.runOnUiThreadDelayed(new l(), 200L);
    }

    private void registerBluetoothReceiver() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
        registerReceiver(this.m1, intentFilter);
        this.j1 = true;
    }

    private void scrollToBottom() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClearScreen(boolean isClear) {
        this.g1 = isClear;
        ((od) this.binding).N.setVisibility(isClear ? 4 : 0);
        ((od) this.binding).c.setVisibility(isClear ? 4 : 0);
        ((od) this.binding).H.setVisibility(isClear ? 4 : 0);
        ((od) this.binding).f.setVisibility(isClear ? 4 : 0);
        ((od) this.binding).i1.setVisibility(isClear ? 4 : 0);
        Handler handler = q1;
        handler.removeCallbacks(this.n1);
        if (isClear || !isAsring()) {
            return;
        }
        handler.postDelayed(this.n1, 30000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setupMediaPlayer() {
        try {
            this.d.reset();
            this.d.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).build());
            this.d.setDataSource(this, Uri.parse("android.resource://" + getPackageName() + rc4.b + R.raw.aaa));
            this.d.prepareAsync();
            sendPauseKeyEvent(this.e);
            this.d.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: aqg
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer) {
                    this.a.lambda$setupMediaPlayer$7(mediaPlayer);
                }
            });
            this.d.setOnCompletionListener(new o());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    private void showDialog() {
        new PhoneEarModelShowTipDialog(this, 2, 2, new m()).show();
    }

    private void showEmptyView() {
        com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.ic_volume_blue)).diskCacheStrategy(q74.d).into(((od) this.binding).L);
    }

    private void showGptVoice() {
        this.a.setBeginning(true);
        this.b.setBeginning(true);
        ((od) this.binding).g1.setVisibility(8);
        if (this.a.getData() != null && (this.a.getData().isEmpty() || this.a.getData().size() == 1)) {
            ((od) this.binding).m1.setVisibility(0);
        }
        ((od) this.binding).M.setVisibility(0);
        ((od) this.binding).n1.setText("");
        ((od) this.binding).m.setVisibility(0);
        if (!isDestroyed() && !isFinishing()) {
            com.bumptech.glide.a.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.translate_foot_voice)).diskCacheStrategy(q74.d).into(((od) this.binding).M);
        }
        ((od) this.binding).C.setVisibility(8);
        if (isAsring()) {
            stopAsr();
        }
        startAsrNoVad();
    }

    private void showTextGPTResult(String text, String translateString, final String mp3Filepath, String startTimeId, boolean isFinalResult) {
        if (TextUtils.isEmpty(text) || text.equals("null")) {
            return;
        }
        long j2 = Long.parseLong(startTimeId);
        final ArrayList<skg> data = this.a.getData();
        OptionalInt optionalIntFindFirst = IntStream.range(0, data.size()).filter(new IntPredicate() { // from class: vpg
            @Override // java.util.function.IntPredicate
            public final boolean test(int i2) {
                return TranslationMachinePublicActivity.lambda$showTextGPTResult$6(data, mp3Filepath, i2);
            }
        }).findFirst();
        if (optionalIntFindFirst.isPresent() && !this.Q) {
            if (isFinalResult) {
                this.Q = true;
            }
            rkg xfTransFreelyMessage = data.get(optionalIntFindFirst.getAsInt()).getXfTransFreelyMessage();
            xfTransFreelyMessage.setResult(text);
            xfTransFreelyMessage.setTransResult(translateString);
            rkg rkgVarCopyMessage = copyMessage(xfTransFreelyMessage);
            rkg rkgVarCopyMessage2 = copyMessage(xfTransFreelyMessage);
            eqg eqgVar = this.a;
            eqgVar.updateMessage(rkgVarCopyMessage, eqgVar.getItemCount() - 2);
            eqg eqgVar2 = this.b;
            eqgVar2.updateMessage(rkgVarCopyMessage2, eqgVar2.getItemCount() - 2);
            ((od) this.binding).k1.scrollToPosition(this.a.getItemCount() - 1);
            ((od) this.binding).l1.scrollToPosition(this.b.getItemCount() - 1);
            scrollToBottom();
            return;
        }
        this.Q = false;
        rkg rkgVar = new rkg();
        rkgVar.setMessageTime(j2);
        rkgVar.setPause(false);
        if (this.type == this.phoneType && this.toLanguageData.isUseMicTTS()) {
            rkgVar.setIsGptOrXF(3);
        } else if (this.type == this.earType && this.fromLanguageData.isUseMicTTS()) {
            rkgVar.setIsGptOrXF(3);
        } else {
            rkgVar.setIsGptOrXF(1);
        }
        rkgVar.setType(this.type);
        rkgVar.setIsLangCode((this.type == this.phoneType ? this.toLanguageData : this.fromLanguageData).getIatLanguage());
        rkgVar.setResult(text);
        rkgVar.setTransResult(translateString);
        if (!TextUtils.isEmpty(mp3Filepath)) {
            rkgVar.setVoicePath(mp3Filepath);
        }
        rkg rkgVarCopyMessage3 = copyMessage(rkgVar);
        rkg rkgVarCopyMessage4 = copyMessage(rkgVar);
        ((od) this.binding).m1.setVisibility(8);
        eqg eqgVar3 = this.a;
        eqgVar3.addData(eqgVar3.getItemCount() - 1, rkgVarCopyMessage3);
        eqg eqgVar4 = this.b;
        eqgVar4.addData(eqgVar4.getItemCount() - 1, rkgVarCopyMessage4);
        ((od) this.binding).k1.scrollToPosition(this.a.getItemCount() - 1);
        ((od) this.binding).l1.scrollToPosition(this.b.getItemCount() - 1);
        scrollToBottom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startGptVoice() {
        if (checkAndRequestPermissions()) {
            if (!NetworkUtils.isConnected()) {
                udg.showToastShort(getString(R.string.loading_no_net_view_text_hint));
                return;
            }
            ((od) this.binding).l1.setVisibility(0);
            ((od) this.binding).i1.setVisibility(0);
            ((od) this.binding).o1.setVisibility(0);
            eqg eqgVar = this.a;
            if (eqgVar != null && eqgVar.getItemCount() > 0) {
                ((od) this.binding).k1.scrollToPosition(this.a.getItemCount() - 1);
            }
            eqg eqgVar2 = this.b;
            if (eqgVar2 != null && eqgVar2.getItemCount() > 0) {
                ((od) this.binding).l1.scrollToPosition(this.b.getItemCount() - 1);
            }
            this.type = this.phoneType;
            ((od) this.binding).Y.setImageResource(R.drawable.ic_broadcast_pause);
            gptVoice();
        }
    }

    private void startPlayFile(skg transMachineMessageSelect, String voicePath) {
        if (transMachineMessageSelect != null && !transMachineMessageSelect.isAlreadyPlayed()) {
            transMachineMessageSelect.setAlreadyPlayed(true);
            if (this.b.getItemCount() - 3 >= 0) {
                this.b.getData().get(this.b.getItemCount() - 3).setAlreadyPlayed(true);
            }
        }
        this.Z = 0;
        playFile(yi5.getFileByPath(voicePath));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void startPlaying() {
        skg skgVar;
        if (this.N) {
            Log.i("TranslationMachineActivity", "msg =选择语言中，停止...");
            return;
        }
        this.Y = true;
        if (AudioPlayerManager.getInstance().isPlaying()) {
            Log.i("TranslationMachineActivity", "msg =播报中，请等待");
            loopStartPlaying();
            return;
        }
        if (!this.H) {
            ((od) this.binding).Q.setImageResource(R.drawable.ic_trans_ban_playing);
            ((od) this.binding).Q.setScaleX(1.0f);
            ((od) this.binding).Q.setScaleY(1.0f);
            Log.i("TranslationMachineActivity", "msg =停止播报中");
            return;
        }
        rkg rkgVarPoll = this.C.poll();
        ((od) this.binding).Q.setImageResource(R.drawable.ic_trans_playing);
        skg skgVar2 = this.b.getItemCount() + (-2) >= 0 ? this.b.getData().get(this.b.getItemCount() - 2) : null;
        if (rkgVarPoll == null || TextUtils.isEmpty(rkgVarPoll.getVoicePath())) {
            if (isAsring()) {
                if (this.b.getItemCount() - 2 >= 0) {
                    skgVar2 = this.b.getData().get(this.b.getItemCount() - 2);
                }
                if ((skgVar2 == null || skgVar2.isAlreadyPlayed() || !yi5.isFileExists(skgVar2.getXfTransFreelyMessage().getVoicePath())) && this.b.getItemCount() - 3 >= 0 && (skgVar = this.b.getData().get(this.b.getItemCount() - 2)) != null && !skgVar.isAlreadyPlayed()) {
                    skgVar2 = this.b.getData().get(this.b.getItemCount() - 3);
                }
            }
            if (skgVar2 == null || skgVar2.isAlreadyPlayed()) {
                Log.i("TranslationMachineActivity", "msg =音频全部播报完毕");
                this.Y = false;
                ((od) this.binding).Q.setScaleX(1.0f);
                ((od) this.binding).Q.setScaleY(1.0f);
            } else {
                String voicePath = skgVar2.getXfTransFreelyMessage().getVoicePath();
                if (yi5.isFileExists(voicePath)) {
                    skgVar2.setAlreadyPlayed(true);
                    Log.e("TranslationMachineActivity", "msg =列表，播报:" + skgVar2.getXfTransFreelyMessage().getTransResult() + " 音频文件:" + voicePath);
                    playFile(yi5.getFileByPath(voicePath));
                } else {
                    Log.i("TranslationMachineActivity", "msg =列表，音频文件未生成:" + voicePath);
                    com.blankj.utilcode.util.k.runOnUiThreadDelayed(new j(), 1000L);
                }
            }
        } else {
            ((od) this.binding).Q.setScaleX(1.2f);
            ((od) this.binding).Q.setScaleY(1.2f);
            if (yi5.isFileExists(rkgVarPoll.getVoicePath())) {
                Log.e("TranslationMachineActivity", "msg =队列，播报:" + rkgVarPoll.getTransResult() + " 音频文件:" + rkgVarPoll.getVoicePath());
                if (skgVar2 != null && !skgVar2.isAlreadyPlayed()) {
                    skgVar2.setAlreadyPlayed(true);
                    if (this.b.getItemCount() - 3 >= 0) {
                        this.b.getData().get(this.b.getItemCount() - 3).setAlreadyPlayed(true);
                    }
                }
                this.Z = 0;
                playFile(yi5.getFileByPath(rkgVarPoll.getVoicePath()));
            } else {
                Log.i("TranslationMachineActivity", "msg =队列，音频文件未生成,重试:" + (this.Z + 1) + " path:" + rkgVarPoll.getVoicePath());
                int i2 = this.Z;
                if (i2 <= 3) {
                    this.Z = i2 + 1;
                    this.C.offer(rkgVarPoll);
                    this.H = true;
                } else {
                    this.Z = 0;
                }
                com.blankj.utilcode.util.k.runOnUiThreadDelayed(new i(), 1000L);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopRecognizerAndRecord() {
        Log.e("TranslationMachineActivity", "msg = 停止播报.");
        stopPlayback();
        AudioPlayerManager.getInstance().stopAudio();
        ((od) this.binding).Q.setScaleX(1.0f);
        ((od) this.binding).Q.setScaleY(1.0f);
        if (this.N) {
            return;
        }
        ((od) this.binding).Q.setImageResource(R.drawable.ic_trans_ban_playing);
        this.H = false;
    }

    private void unRegisterBluetoothReceiver() {
        BroadcastReceiver broadcastReceiver = this.m1;
        if (broadcastReceiver != null && this.j1) {
            unregisterReceiver(broadcastReceiver);
        }
        this.j1 = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void voiceViewGone() {
        ((od) this.binding).Y.setImageResource(R.drawable.ic_start_recording);
        hideVoiceView();
        stopAsr();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public String getSpKeyFrom() {
        return kxd.b.V;
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public String getSpKeyTo() {
        return kxd.b.U;
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void initFromLanguageView(TransLanguageData fromLanguageData) {
        super.initFromLanguageView(fromLanguageData);
        this.k1 = fromLanguageData.getIatLanguage();
        ((od) this.binding).c.setText(AiLangUtil.getValue(this, fromLanguageData.getKeyName()));
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void initToLanguageView(TransLanguageData toLanguageData) {
        super.initToLanguageView(toLanguageData);
        this.l1 = toLanguageData.getIatLanguage();
        ((od) this.binding).f.setText(AiLangUtil.getValue(this, toLanguageData.getKeyName()));
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        this.m = true;
        registerBluetoothReceiver();
        this.F = kxd.getInstance().getBoolean("SP_KEY_AI_CHAT_SAVE_DATA", false);
        initMedia();
        audioStopMusic();
        setupMediaPlayer();
        this.c = ((TransMachinePublicDatabase) this.database).messageDao();
        initUI();
        startAsrSocket();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public TransMachinePublicDatabase getDatabase() {
        return TransMachinePublicDatabase.getDatabase(this);
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity, com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public od getViewBinding() {
        return od.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.transcommon.gpt.GPTContract.AiGPTTextToAudioView
    public void loadAudioListSuccess(File responseData) {
        playFile(responseData);
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void onAsrResultOnce(String sourLangeuage, final String result, final String transText, final String mp3Filepath, final String startTimeId, final boolean isFinal) {
        runOnUiThread(new Runnable() { // from class: cqg
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onAsrResultOnce$5(isFinal, result, mp3Filepath, startTimeId, transText);
            }
        });
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        stopRecognizerAndRecord();
        Handler handler = q1;
        if (handler != null) {
            handler.removeCallbacks(this.n1);
        }
        this.L = true;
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
        stopRecognizerAndRecord();
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void onStopAsrView() {
        super.onStopAsrView();
        Log.i("TranslationMachineActivity", "msg = 收到停止语音识别回调.");
        voiceViewGone();
        q1.removeCallbacks(this.n1);
        runOnUiThread(new q());
    }

    @Override // com.watchfun.transcommon.base.BaseAsrActivity
    public void onWebSocketOpen() {
        super.onWebSocketOpen();
        Log.e("TranslationMachineActivity", "msg = WebSocket连接成功.");
        autoStartAsr();
    }

    public void playFile(File file) {
        MediaPlayer mediaPlayer = this.d;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
        AudioPlayerManager.getInstance().playAudioFile(this.e, file, 3);
    }

    public void stopPlayback() {
        MediaPlayer mediaPlayer = this.d;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.d = null;
        }
    }
}
