package com.watchfun.aichat;

import android.content.Intent;
import android.graphics.Rect;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.speech.SpeechRecognizer;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.watchfun.aichat.database.GPTMessageDatabase;
import com.watchfun.base.BaseActivity;
import com.watchfun.transcommon.bean.TransLanguageData;
import com.watchfun.transcommon.bean.ai.AiModelBean;
import com.watchfun.transcommon.bean.ai.ChatMessageDTO;
import com.watchfun.transcommon.dialog.CustomLoadingDialog;
import com.watchfun.transcommon.dialog.PermissionExplanationDialog;
import com.watchfun.transcommon.gpt.GPTContract;
import com.watchfun.transcommon.gpt.presenter.GptAiAudioFilePresenter;
import com.watchfun.transcommon.gpt.presenter.GptCompletionsPresenter;
import com.watchfun.transcommon.manager.AudioRecorder;
import com.watchfun.transcommon.manager.TalkNetManager;
import com.watchfun.transcommon.manager.ai.MediaPlayerManager;
import com.watchfun.transcommon.manager.trans.AsrWebSocketManager;
import com.watchfun.transcommon.manager.trans.AudioPlayerManager;
import com.watchfun.transcommon.selectlau.SelectTransActivity;
import com.watchfun.transcommon.utils.AiLangUtil;
import defpackage.b10;
import defpackage.bk;
import defpackage.ck;
import defpackage.d07;
import defpackage.dpg;
import defpackage.dw6;
import defpackage.eva;
import defpackage.gk;
import defpackage.gx2;
import defpackage.hk;
import defpackage.hv6;
import defpackage.kxd;
import defpackage.kya;
import defpackage.nrf;
import defpackage.q59;
import defpackage.q74;
import defpackage.qc2;
import defpackage.s9;
import defpackage.sp6;
import defpackage.t4a;
import defpackage.up6;
import defpackage.vdg;
import defpackage.y6c;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class ChatGptAiActivity extends BaseActivity<s9> implements GPTContract.AiDialogueView, AudioManager.OnAudioFocusChangeListener, GPTContract.AiGPTAudioView, GPTContract.AiGPTTextToAudioView, AudioPlayerManager.AudioPlayerListener {
    public static final String w1 = "ChatGptAiActivity";
    public static View x1;
    public boolean F;
    public GptAiAudioFilePresenter H;
    public TalkNetManager L;
    public String Q;
    public sp6 Y;
    public AudioManager Z;
    public dw6 a;
    public GptCompletionsPresenter c;
    public int d;
    public GPTMessageDatabase e;
    public up6 f;
    public SpeechRecognizer g1;
    public PermissionExplanationDialog i1;
    public TransLanguageData j1;
    public AsrWebSocketManager k1;
    public Handler n1;
    public sp6 o1;
    public String p1;
    public String q1;
    public CustomLoadingDialog t1;
    public String[] b = {y6c.G, "android.permission.MODIFY_AUDIO_SETTINGS", "android.permission.WAKE_LOCK"};
    public boolean m = true;
    public boolean C = false;
    public boolean M = false;
    public boolean N = false;
    public int X = -1;
    public boolean h1 = true;
    public final Map<String, List<String>> l1 = new HashMap();
    public final Map<String, List<String>> m1 = new HashMap();
    public String r1 = "";
    public String s1 = "";
    public List<AiModelBean> u1 = new ArrayList();
    public Runnable v1 = new o();

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z = !((s9) ((BaseActivity) ChatGptAiActivity.this).binding).g1.isSelected();
            ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).g1.setSelected(z);
            kxd.getInstance().putBoolean("SP_KEY_AI_CHAT_ONLINE_SEARCH", z);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            q59.d(ChatGptAiActivity.w1, "llRecordSend...");
            if (ChatGptAiActivity.this.checkAndRequestPermissions()) {
                if (!eva.isNetworkAvailable(ChatGptAiActivity.this)) {
                    vdg.showToastShort(ChatGptAiActivity.this, com.watchfun.transcommon.R.string.loading_no_net_view_text_hint);
                } else if (ChatGptAiActivity.this.a.isWorking()) {
                    vdg.showToastShort(ChatGptAiActivity.this, com.watchfun.transcommon.R.string.str_no_spack_tip);
                } else {
                    MediaPlayerManager.getInstance().stopAndClearData();
                    ChatGptAiActivity.this.showVoiceView();
                }
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChatGptAiActivity.this.voiceViewGptGone();
        }
    }

    public class d implements View.OnClickListener {

        public class a implements Runnable {
            public final /* synthetic */ List a;
            public final /* synthetic */ String b;

            public a(List list, String str) {
                this.a = list;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                ChatGptAiActivity.this.c.refreshData(this.a, new ChatMessageDTO("user", this.b));
            }
        }

        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChatGptAiActivity chatGptAiActivity = ChatGptAiActivity.this;
            chatGptAiActivity.hideSoftInputFromWindow(((s9) ((BaseActivity) chatGptAiActivity).binding).C);
            if (!gk.getInstance().isConnected()) {
                vdg.showToastShort(ChatGptAiActivity.this, com.watchfun.transcommon.R.string.loading_no_net_view_text_hint);
                return;
            }
            if (ChatGptAiActivity.this.a.isWorking()) {
                vdg.showToastShort(ChatGptAiActivity.this, com.watchfun.transcommon.R.string.str_no_spack_tip);
                return;
            }
            String string = ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).e.getText().toString();
            if (TextUtils.isEmpty(string)) {
                vdg.showToastShort(ChatGptAiActivity.this, com.watchfun.transcommon.R.string.string_empty_content);
                return;
            }
            String strReplace = string.replace("\n", "");
            MediaPlayerManager.getInstance().stopAndClearData();
            List<c.b> historyRecentMSg = ChatGptAiActivity.this.a.getHistoryRecentMSg();
            ChatGptAiActivity.this.showSendTextListAdapter(strReplace);
            MediaPlayerManager.getInstance().readyToPlayInRealTime();
            ChatGptAiActivity.this.n1.removeCallbacksAndMessages(null);
            ChatGptAiActivity.this.n1.postDelayed(new a(historyRecentMSg, strReplace), 200L);
            ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).e.setText("");
        }
    }

    public class e implements MediaPlayerManager.OnPlayListener {
        public e() {
        }

        @Override // com.watchfun.transcommon.manager.ai.MediaPlayerManager.OnPlayListener
        public void onHistoryPlayComplete() {
            ChatGptAiActivity.this.a.setCurrentPlayingMsgId("");
        }

        @Override // com.watchfun.transcommon.manager.ai.MediaPlayerManager.OnPlayListener
        public void onPlayPause() {
        }

        @Override // com.watchfun.transcommon.manager.ai.MediaPlayerManager.OnPlayListener
        public void onPlayResume() {
        }

        @Override // com.watchfun.transcommon.manager.ai.MediaPlayerManager.OnPlayListener
        public void onRealTimePlayComplete() {
            ChatGptAiActivity.this.a.setCurrentPlayingMsgId("");
        }
    }

    public class f implements dw6.j {

        public class a implements Runnable {
            public final /* synthetic */ View a;

            public a(View view) {
                this.a = view;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.setScaleX(1.0f);
                this.a.setScaleY(1.0f);
            }
        }

        public f() {
        }

        @Override // dw6.j
        public void click(boolean z) {
        }

        @Override // dw6.j
        public void onItemChatPlayVoice(View view, int i, sp6 sp6Var) {
            String msgId = sp6Var.getMsgId();
            view.setScaleX(1.2f);
            view.setScaleY(1.2f);
            view.postDelayed(new a(view), 5500L);
            q59.d(ChatGptAiActivity.w1, "onItemChatPlayVoice: " + msgId + ",currentMsgId " + ChatGptAiActivity.this.p1);
            if (TextUtils.equals(ChatGptAiActivity.this.p1, msgId) && MediaPlayerManager.getInstance().isPlayingRealTime()) {
                if (MediaPlayerManager.getInstance().getMediaPlayer().isPlaying()) {
                    MediaPlayerManager.getInstance().pause();
                    ChatGptAiActivity.this.a.setCurrentPlayingMsgId("");
                    return;
                } else {
                    MediaPlayerManager.getInstance().resume();
                    ChatGptAiActivity.this.a.setCurrentPlayingMsgId(msgId);
                    return;
                }
            }
            if (!MediaPlayerManager.getInstance().isPlayingHistory()) {
                File[] aiVoiceFiles = gk.getInstance().getAiVoiceFiles(msgId);
                MediaPlayerManager.getInstance().playHistory(aiVoiceFiles);
                if (aiVoiceFiles == null || aiVoiceFiles.length == 0) {
                    return;
                }
                ChatGptAiActivity.this.a.setCurrentPlayingMsgId(msgId);
                return;
            }
            if (MediaPlayerManager.getInstance().getHistoryPlayFileName().contains(msgId)) {
                if (MediaPlayerManager.getInstance().getMediaPlayer().isPlaying()) {
                    MediaPlayerManager.getInstance().pause();
                    ChatGptAiActivity.this.a.setCurrentPlayingMsgId("");
                    return;
                } else {
                    MediaPlayerManager.getInstance().resume();
                    ChatGptAiActivity.this.a.setCurrentPlayingMsgId(msgId);
                    return;
                }
            }
            File[] aiVoiceFiles2 = gk.getInstance().getAiVoiceFiles(msgId);
            MediaPlayerManager.getInstance().playHistory(aiVoiceFiles2);
            if (aiVoiceFiles2 == null || aiVoiceFiles2.length == 0) {
                return;
            }
            ChatGptAiActivity.this.a.setCurrentPlayingMsgId(msgId);
        }

        @Override // dw6.j
        public void onItemChatVoice(View view, int i, String str) {
        }

        @Override // dw6.j
        public void onItemLongClick(boolean z, boolean z2) {
        }

        @Override // dw6.j
        public void onItemTranslate(int i, sp6 sp6Var) {
        }
    }

    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(ChatGptAiActivity.this, (Class<?>) SelectTransActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString(SelectTransActivity.KEY_TITLE, ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).f.getText().toString());
            bundle.putString(SelectTransActivity.KEY_OTHER_TITLE, "");
            bundle.putInt(SelectTransActivity.KEY_TYPE, 1);
            bundle.putInt(SelectTransActivity.KEY_ACTION_TYPE, 5);
            intent.putExtras(bundle);
            ChatGptAiActivity.this.startActivity(intent);
        }
    }

    public class h extends TypeToken<List<AiModelBean>> {
        public h() {
        }
    }

    public class i implements Runnable {
        public i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).m1.setText("");
            ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).o1.setVisibility(0);
            ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).o1.requestLayout();
            ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).o1.invalidate();
            ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).c.setVisibility(8);
            if (!ChatGptAiActivity.this.isFinishing() && !ChatGptAiActivity.this.isDestroyed()) {
                com.bumptech.glide.a.with((FragmentActivity) ChatGptAiActivity.this).asGif().load(Integer.valueOf(com.watchfun.transcommon.R.drawable.ic_volume_black)).diskCacheStrategy(q74.d).into(((s9) ((BaseActivity) ChatGptAiActivity.this).binding).Q);
            }
            int iApplyDimension = (int) TypedValue.applyDimension(1, 200.0f, ChatGptAiActivity.this.getResources().getDisplayMetrics());
            q59.d(ChatGptAiActivity.w1, "Calculated offset in pixels: " + iApplyDimension);
            ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).b.setPadding(0, 0, 0, iApplyDimension);
            ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).b.setClipToPadding(false);
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).o1.setVisibility(8);
            ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).c.setVisibility(0);
        }
    }

    public class k implements Runnable {
        public final /* synthetic */ String a;

        public k(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ChatGptAiActivity.this.a.setCurrentPlayingMsgId(this.a);
        }
    }

    public class l implements PermissionExplanationDialog.OnClickListListener {
        public l() {
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onOk() {
            ChatGptAiActivity.this.checkPermission();
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onRefuse() {
            Toast.makeText(ChatGptAiActivity.this, com.watchfun.transcommon.R.string.permission_tip5, 0).show();
        }
    }

    public class m implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ sp6 b;

        public m(String str, sp6 sp6Var) {
            this.a = str;
            this.b = sp6Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a != null) {
                ChatGptAiActivity.this.f.insert(this.b);
            } else {
                q59.d(ChatGptAiActivity.w1, "messageDao.insert fail, because msgId is null");
            }
            ChatGptAiActivity.this.a.refreshData(this.b, false, false);
            ChatGptAiActivity.this.updateRecyclerViewScrollPosition();
        }
    }

    public class n implements Runnable {
        public final /* synthetic */ List a;
        public final /* synthetic */ String b;

        public n(List list, String str) {
            this.a = list;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ChatGptAiActivity.this.c.refreshData(this.a, new ChatMessageDTO("user", this.b));
        }
    }

    public class o implements Runnable {
        public o() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String string = ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).m1.getText().toString();
            if (TextUtils.isEmpty(string) || !TextUtils.equals(string, ChatGptAiActivity.this.r1) || ChatGptAiActivity.this.a.isWorking()) {
                return;
            }
            ChatGptAiActivity.this.voiceViewGptGone();
        }
    }

    public class p implements gk.f {
        public p() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onClosed$1(int i) {
            if (i != 1000) {
                vdg.showToastShort(ChatGptAiActivity.this.getString(com.watchfun.transcommon.R.string.loading_no_net_view_text_hint));
            }
            ChatGptAiActivity.this.hideVoiceView();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFailure$2() {
            ChatGptAiActivity.this.hideVoiceView();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onVoiceTranscribe$0(String str, boolean z) {
            if (TextUtils.isEmpty(str) || ChatGptAiActivity.this.M) {
                return;
            }
            ChatGptAiActivity.this.showGptText(str, false, z);
        }

        @Override // gk.f
        public void onClosed(final int i) {
            ChatGptAiActivity.this.runOnUiThread(new Runnable() { // from class: dv1
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onClosed$1(i);
                }
            });
        }

        @Override // gk.f
        public void onFailure() {
            ChatGptAiActivity.this.runOnUiThread(new Runnable() { // from class: cv1
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onFailure$2();
                }
            });
        }

        @Override // gk.f
        public void onMessage(bk bkVar) {
            if (TextUtils.equals(bkVar.getType(), "chatMessage")) {
                ChatGptAiActivity.this.dealChatMsgOnRecv(bkVar);
            }
        }

        @Override // gk.f
        public void onMessageBytes(byte[] bArr) {
            if (!gk.getInstance().isVoiceSpeechStart() || !t4a.getInstance().isPlayingHistory()) {
                MediaPlayerManager.getInstance().setContext(ChatGptAiActivity.this);
                MediaPlayerManager.getInstance().addSound(bArr);
            }
            gk.getInstance().cacheAudioFile(ChatGptAiActivity.this.p1, bArr);
        }

        @Override // gk.f
        public void onOpen() {
            if (ChatGptAiActivity.this.a != null) {
                ChatGptAiActivity.this.a.setWorking(false);
            }
            ChatGptAiActivity.this.sendWsConfig(kxd.getInstance().getString("SP_KEY_AI_CHAT_AI_MODEL", ""));
        }

        @Override // gk.f
        public void onServerResponseTimeout() {
            if (ChatGptAiActivity.this.a != null) {
                ChatGptAiActivity.this.a.setWorking(false);
            }
        }

        @Override // gk.f
        public void onSpeechStarted() {
        }

        @Override // gk.f
        public void onSpeechStoped() {
        }

        @Override // gk.f
        public void onVoiceTranscribe(ck ckVar) {
            if (gk.getInstance().isVoiceSpeechStart()) {
                final String text = ckVar.getText();
                final boolean zEquals = TextUtils.equals(ckVar.getStatus(), ck.f);
                ChatGptAiActivity.this.runOnUiThread(new Runnable() { // from class: ev1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onVoiceTranscribe$0(text, zEquals);
                    }
                });
                ChatGptAiActivity.this.n1.removeCallbacks(ChatGptAiActivity.this.v1);
                ChatGptAiActivity.this.n1.postDelayed(ChatGptAiActivity.this.v1, 1500L);
            }
        }
    }

    public class q implements com.watchfun.aichat.a.c {
        public q() {
        }

        @Override // com.watchfun.aichat.a.c
        public void onItemClick(int i, AiModelBean aiModelBean) {
            String code = aiModelBean.getCode();
            kxd.getInstance().putString("SP_KEY_AI_CHAT_AI_MODEL", code);
            kxd.getInstance().putString("SP_KEY_AI_CHAT_AI_MODEL_NAME", aiModelBean.getEnglishName());
            ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).j1.setText(aiModelBean.getEnglishName());
            ChatGptAiActivity.this.sendWsConfig(code);
        }
    }

    public class r implements View.OnClickListener {
        public r() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChatGptAiActivity.this.finish();
        }
    }

    public class s implements AudioManager.OnAudioFocusChangeListener {
        public s() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
        }
    }

    public class t implements ViewTreeObserver.OnGlobalLayoutListener {
        public t() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (ChatGptAiActivity.this.m) {
                return;
            }
            Rect rect = new Rect();
            ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).C.getWindowVisibleDisplayFrame(rect);
            int height = (((s9) ((BaseActivity) ChatGptAiActivity.this).binding).C.getHeight() - rect.bottom) + 135;
            if (height > 0) {
                ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).C.setTranslationY(-height);
            } else {
                ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).C.setTranslationY(0.0f);
            }
        }
    }

    public class u implements View.OnClickListener {
        public u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (qc2.isEmpty(ChatGptAiActivity.this.u1) || ChatGptAiActivity.this.u1.size() <= 1) {
                return;
            }
            ChatGptAiActivity chatGptAiActivity = ChatGptAiActivity.this;
            chatGptAiActivity.showAiModelDlg(chatGptAiActivity.u1);
        }
    }

    public class v implements View.OnClickListener {
        public v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ChatGptAiActivity.this.checkAndRequestPermissions()) {
                if (!eva.isNetworkAvailable(ChatGptAiActivity.this)) {
                    vdg.showToastShort(ChatGptAiActivity.this, com.watchfun.transcommon.R.string.loading_no_net_view_text_hint);
                    return;
                }
                if (ChatGptAiActivity.this.m) {
                    ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).H.setImageResource(com.watchfun.transcommon.R.drawable.ic_ai_voice);
                    ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).F.setVisibility(0);
                    ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).h1.setVisibility(8);
                    ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).e.requestFocus();
                    ((InputMethodManager) ChatGptAiActivity.this.getSystemService("input_method")).showSoftInput(((s9) ((BaseActivity) ChatGptAiActivity.this).binding).e, 1);
                    ChatGptAiActivity.this.m = false;
                    return;
                }
                ChatGptAiActivity.this.m = true;
                ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).H.setImageResource(com.watchfun.transcommon.R.drawable.ic_keyboard);
                ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).h1.setVisibility(0);
                ((s9) ((BaseActivity) ChatGptAiActivity.this).binding).F.setVisibility(8);
                ChatGptAiActivity chatGptAiActivity = ChatGptAiActivity.this;
                chatGptAiActivity.hideSoftInputFromWindow(((s9) ((BaseActivity) chatGptAiActivity).binding).C);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkAndRequestPermissions() {
        if (findUnaskedPermissions(this.b).length <= 0) {
            return true;
        }
        showPermissionExplanationDialog();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkPermission() {
        for (String str : this.b) {
            if (gx2.checkSelfPermission(this, str) != 0) {
                ActivityCompat.requestPermissions(this, this.b, 200);
                return;
            }
        }
    }

    private String convertListToString(List<String> list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealChatMsgOnRecv(bk bkVar) {
        List<String> arrayList;
        List<String> arrayList2;
        String id = bkVar.getId();
        this.p1 = id;
        if (this.l1.containsKey(id)) {
            arrayList = this.l1.get(id);
            arrayList2 = this.m1.get(id);
        } else {
            arrayList = new ArrayList<>();
            arrayList2 = new ArrayList<>();
            this.l1.put(id, arrayList);
            this.m1.put(id, arrayList2);
        }
        if (TextUtils.equals(bkVar.getStatus(), bk.h)) {
            if (arrayList != null) {
                processingData(convertListToString(arrayList2), convertListToString(arrayList), id, true);
                dw6 dw6Var = this.a;
                if (dw6Var != null) {
                    dw6Var.setWorking(false);
                }
                this.o1 = null;
                this.l1.remove(id);
                this.m1.remove(id);
            }
        } else if (TextUtils.equals(bkVar.getStatus(), bk.g) && arrayList != null) {
            if (!TextUtils.equals(id, this.q1)) {
                runOnUiThread(new k(id));
            }
            if (!TextUtils.equals(bkVar.getContentType(), bk.k)) {
                arrayList.add(bkVar.getContent());
            } else if (arrayList2 != null) {
                arrayList2.add(bkVar.getContent());
            }
            processingData(convertListToString(arrayList2), convertListToString(arrayList), id, false);
            dw6 dw6Var2 = this.a;
            if (dw6Var2 != null) {
                dw6Var2.setWorking(true);
            }
        }
        this.q1 = id;
    }

    private void dismissPermissionExplanationDialog() {
        PermissionExplanationDialog permissionExplanationDialog = this.i1;
        if (permissionExplanationDialog != null) {
            if (permissionExplanationDialog.isShowing()) {
                this.i1.dismiss();
            }
            this.i1 = null;
        }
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

    private TransLanguageData getTransLanguageData(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return (TransLanguageData) new Gson().fromJson(str, TransLanguageData.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideSoftInputFromWindow(View view) {
        InputMethodManager inputMethodManager = (InputMethodManager) getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideVoiceView() {
        if (((s9) this.binding).o1.getVisibility() == 0) {
            runOnUiThread(new j());
        }
    }

    private void initAiChatWebSocket() {
        gk.getInstance().setWebSocketListener(new p());
        gk.getInstance().init(this, b10.e, b10.f, b10.j);
        gk.getInstance().connect();
    }

    private void initAiModelData(String str) {
        boolean z;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        List list = (List) d07.fromJson(str, new h().getType());
        String englishName = "";
        String string = kxd.getInstance().getString("SP_KEY_AI_CHAT_AI_MODEL", "");
        this.u1.clear();
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                AiModelBean aiModelBean = (AiModelBean) it.next();
                if (TextUtils.equals(aiModelBean.getCode(), string)) {
                    aiModelBean.setSelected(true);
                    englishName = aiModelBean.getEnglishName();
                    kxd.getInstance().putString("SP_KEY_AI_CHAT_AI_MODEL", aiModelBean.getCode());
                    kxd.getInstance().putString("SP_KEY_AI_CHAT_AI_MODEL_NAME", englishName);
                    z = true;
                    break;
                }
            }
            if (!z) {
                AiModelBean aiModelBean2 = (AiModelBean) list.get(0);
                aiModelBean2.setSelected(true);
                englishName = aiModelBean2.getEnglishName();
                kxd.getInstance().putString("SP_KEY_AI_CHAT_AI_MODEL", aiModelBean2.getCode());
                kxd.getInstance().putString("SP_KEY_AI_CHAT_AI_MODEL_NAME", englishName);
            }
            this.u1.addAll(list);
        }
        if (!qc2.isEmpty(this.u1)) {
            ((s9) this.binding).j1.setText(englishName);
        } else if (hv6.x) {
            ((s9) this.binding).j1.setText("Default");
        } else {
            ((s9) this.binding).j1.setText("openai");
        }
    }

    private void initLanguage() {
        TransLanguageData transLanguageData = getTransLanguageData(kxd.getInstance().getString(kxd.b.a0));
        this.j1 = transLanguageData;
        if (transLanguageData != null) {
            ((s9) this.binding).f.setText(AiLangUtil.getValue(this, transLanguageData.getKeyName()));
            return;
        }
        TransLanguageData transLanguageData2 = new TransLanguageData();
        this.j1 = transLanguageData2;
        transLanguageData2.setTransId(1);
        this.j1.setVoiceName("xiaoyan");
        this.j1.setIatLanguage("zh-CN");
        this.j1.setLangKey("zh-Hans");
        this.j1.setDefaultName("中文");
        this.j1.setKeyName("zh_name");
        this.j1.setSelect(true);
        this.j1.setUseMicTTS(true);
        ((s9) this.binding).f.setText(com.watchfun.transcommon.R.string.ai_trans_zh);
        kxd.getInstance().putString(kxd.b.a0, TransLanguageData.toJson(this.j1));
    }

    @nrf({"ClickableViewAccessibility"})
    private void initUI() {
        initAiModelData(hv6.w);
        if (hv6.x || qc2.isEmpty(this.u1)) {
            ((s9) this.binding).Y.setVisibility(8);
        } else {
            ((s9) this.binding).Y.setVisibility(0);
        }
        this.n1 = new Handler();
        ((s9) this.binding).X.setOnClickListener(new r());
        ((s9) this.binding).g1.setSelected(kxd.getInstance().getBoolean("SP_KEY_AI_CHAT_ONLINE_SEARCH", false));
        checkAndRequestPermissions();
        this.H = new GptAiAudioFilePresenter(this);
        this.c = new GptCompletionsPresenter(this);
        this.L = new TalkNetManager();
        this.Z = (AudioManager) getSystemService("audio");
        this.Z.requestAudioFocus(new s(), 3, 1);
        initLanguage();
        MediaPlayerManager.getInstance().init();
        initAiChatWebSocket();
        this.f = GPTMessageDatabase.getDatabase(this).messageDao();
        ((s9) this.binding).b.setLayoutManager(new LinearLayoutManager(this, 1, false));
        this.a = new dw6(this, ((s9) this.binding).b);
        List<sp6> latestTen = this.f.getLatestTen();
        if (qc2.isEmpty(latestTen)) {
            ((s9) this.binding).Z.setVisibility(0);
        } else {
            Collections.reverse(latestTen);
            this.a.setData(latestTen, false, false);
            T t2 = this.binding;
            ((s9) t2).b.scrollToPosition(((s9) t2).b.getAdapter().getItemCount() - 1);
        }
        this.c.getAiModelList(false);
        ((s9) this.binding).C.getViewTreeObserver().addOnGlobalLayoutListener(new t());
        ((s9) this.binding).Y.setOnClickListener(new u());
        ((s9) this.binding).H.setOnClickListener(new v());
        ((s9) this.binding).g1.setOnClickListener(new a());
        ((s9) this.binding).h1.setOnClickListener(new b());
        ((s9) this.binding).o1.setOnClickListener(new c());
        ((s9) this.binding).L.setOnClickListener(new d());
        MediaPlayerManager.getInstance().setPlayListener(new e());
        AudioPlayerManager.getInstance().setAudioPlayerListener(this);
        this.a.setItemClickListener(new f());
        ((s9) this.binding).f.setOnClickListener(new g());
    }

    private boolean isUseMicrosoft() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAudioPlaybackCompleted$0() {
        this.N = false;
        this.C = false;
        sp6 sp6Var = this.Y;
        if (sp6Var != null) {
            sp6Var.setPause(false);
            this.a.updateMessage(this.Y, this.X);
        }
    }

    private void loadMoreDate() {
    }

    public static ChatGptAiActivity newInstance() {
        return new ChatGptAiActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendWsConfig(String str) {
        hk hkVar = new hk();
        hkVar.setCommand("config");
        hkVar.setSourceLanguage(this.j1.getIatLanguage());
        hkVar.setSampleRate(44100);
        hkVar.setAiModel(str);
        gk.getInstance().sendConfig(hkVar);
    }

    private void setListener() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showAiModelDlg(List<AiModelBean> list) {
        com.watchfun.aichat.a aVar = new com.watchfun.aichat.a(this, (ViewGroup) findViewById(android.R.id.content));
        aVar.setData(list);
        aVar.setListener(new q());
        aVar.showAsDropDown(((s9) this.binding).i1, aVar.getXOffset(this), 0, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showGptText(String str, boolean z, boolean z2) {
        if (!TextUtils.isEmpty(str) || z) {
            if (!z) {
                this.r1 = this.s1 + str;
                if (z2) {
                    this.s1 += str;
                }
                ((s9) this.binding).m1.setText(this.r1);
                return;
            }
            String strReplace = str.replace("\n", "");
            hideSoftInputFromWindow(((s9) this.binding).C);
            MediaPlayerManager.getInstance().stopAndClearData();
            List<c.b> historyRecentMSg = this.a.getHistoryRecentMSg();
            showSendTextListAdapter(strReplace);
            MediaPlayerManager.getInstance().readyToPlayInRealTime();
            gk.getInstance().setVoiceSpeechStart(false);
            this.n1.postDelayed(new n(historyRecentMSg, strReplace), 200L);
            ((s9) this.binding).e.setText("");
            ((s9) this.binding).m1.setText("");
            T t2 = this.binding;
            ((s9) t2).b.smoothScrollToPosition(((s9) t2).b.getAdapter().getItemCount() - 1);
            this.r1 = "";
            this.s1 = "";
        }
    }

    private void showPermissionExplanationDialog() {
        dismissPermissionExplanationDialog();
        if (this.i1 == null) {
            this.i1 = new PermissionExplanationDialog(this, new l());
        }
        if (this.i1.isShowing() || isDestroyed() || isFinishing()) {
            return;
        }
        this.i1.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSendTextListAdapter(String str) {
        ArrayList arrayList = new ArrayList();
        sp6 sp6Var = new sp6();
        sp6Var.setDefaultCharacters(str);
        sp6Var.setType(2);
        sp6Var.setMultipleOptions(1);
        sp6Var.setMessageTime(System.currentTimeMillis());
        sp6Var.setPause(false);
        sp6Var.setMsgId(System.currentTimeMillis() + "");
        this.f.insert(sp6Var);
        arrayList.add(sp6Var);
        this.a.setData(arrayList, false, true);
        T t2 = this.binding;
        ((s9) t2).b.smoothScrollToPosition(((s9) t2).b.getAdapter().getItemCount() - 1);
        ((s9) this.binding).Z.setVisibility(8);
        this.a.setWorking(true);
    }

    private void showVoice() {
        runOnUiThread(new i());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showVoiceView() {
        showVoice();
        stopPlay();
        AudioPlayerManager.getInstance().stopAudio();
        gk.getInstance().sendStartVoiceCmd();
    }

    private void stopPlay() {
        sp6 sp6Var = this.Y;
        if (sp6Var != null && this.a != null) {
            sp6Var.setPause(false);
            this.C = false;
            this.N = true;
            this.a.updateMessage(this.Y, this.X);
        }
        AudioPlayerManager.getInstance().stopAudio();
        MediaPlayerManager.getInstance().stopAndClearData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRecyclerViewScrollPosition() {
        ((s9) this.binding).b.smoothScrollToPosition((((((s9) this.binding).b.getMeasuredHeight() == 0 || ((s9) this.binding).b.getLayoutManager().getItemCount() == 0) ? 20 : ((s9) this.binding).b.getMeasuredHeight() / ((s9) this.binding).b.getLayoutManager().getItemCount()) / 60) + 100);
    }

    private void voiceViewGone() {
        AsrWebSocketManager asrWebSocketManager;
        if (isUseMicrosoft() && (asrWebSocketManager = this.k1) != null) {
            asrWebSocketManager.stopSocket();
        }
        hideVoiceView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void voiceViewGptGone() {
        AudioRecorder.getInstance().stopRecord();
        gk.getInstance().sendStopVoiceCmd();
        this.H.refreshData(this.L.stopRecordAndUpload(this), dpg.c);
        String string = ((s9) this.binding).m1.getText().toString();
        if (!TextUtils.isEmpty(string)) {
            showGptText(string, true, false);
        }
        voiceViewGone();
    }

    public void dismissLoadingView() {
        CustomLoadingDialog customLoadingDialog = this.t1;
        if (customLoadingDialog != null) {
            customLoadingDialog.dismiss();
        }
    }

    @Override // com.watchfun.base.BaseActivity
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public s9 getViewBinding() {
        return s9.inflate(getLayoutInflater());
    }

    @Override // com.watchfun.base.BaseActivity, defpackage.us0
    public String getPageName() {
        return "ai";
    }

    @Override // com.watchfun.base.BaseActivity
    public void initView() {
        super.initView();
        initUI();
        setListener();
    }

    @Override // com.watchfun.transcommon.gpt.GPTContract.AiGPTTextToAudioView
    public void loadAudioListSuccess(File file) {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        AudioPlayerManager.getInstance().playAudioFile(this.Z, file, 1);
    }

    @Override // com.watchfun.transcommon.gpt.GPTContract.AiDialogueView
    public void loadDataSuccess(String str) {
        sp6 sp6Var = new sp6();
        if (!TextUtils.isEmpty(str)) {
            sp6Var.setResult(str.replace("*", "").replace("\n\n", "\n"));
        }
        sp6Var.setType(1);
        sp6Var.setMultipleOptions(1);
        sp6Var.setMessageTime(System.currentTimeMillis());
        sp6Var.setPause(false);
        this.f.insert(sp6Var);
    }

    @Override // com.watchfun.transcommon.gpt.GPTContract.AiGPTAudioView
    public void loadRecListSuccess(String str, boolean z, boolean z2, boolean z3) {
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i2) {
    }

    @Override // com.watchfun.transcommon.manager.trans.AudioPlayerManager.AudioPlayerListener
    public void onAudioPlaybackCompleted() {
        runOnUiThread(new Runnable() { // from class: bv1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onAudioPlaybackCompleted$0();
            }
        });
    }

    @Override // com.watchfun.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        q59.d(w1, "onDestory");
        Handler handler = this.n1;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        AudioRecorder.getInstance().stopRecord();
        gk.getInstance().release();
        MediaPlayerManager.getInstance().release();
        AudioPlayerManager.getInstance().stopAudio();
        AsrWebSocketManager asrWebSocketManager = this.k1;
        if (asrWebSocketManager != null) {
            asrWebSocketManager.release();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        voiceViewGone();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i2, @kya String[] strArr, @kya int[] iArr) {
        super.onRequestPermissionsResult(i2, strArr, iArr);
        q59.d(w1, "onRequestPermissionsResult =" + i2);
        if (i2 == 200) {
            for (int i3 : iArr) {
                if (i3 != 0) {
                    vdg.showToastShort(this, com.watchfun.transcommon.R.string.permission_system_set);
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
        sendWsConfig(kxd.getInstance().getString("SP_KEY_AI_CHAT_AI_MODEL", ""));
        this.M = false;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        voiceViewGone();
        stopPlay();
        this.M = true;
    }

    public void processingData(String str, String str2, String str3, boolean z) {
        sp6 sp6Var = new sp6();
        if (!TextUtils.isEmpty(str2)) {
            sp6Var.setResult(str2);
        }
        if (!TextUtils.isEmpty(str)) {
            sp6Var.setReasoningResult(str);
        }
        sp6Var.setType(1);
        sp6Var.setMultipleOptions(1);
        sp6Var.setMessageTime(System.currentTimeMillis());
        sp6Var.setPause(false);
        sp6Var.setMsgId(str3);
        this.o1 = sp6Var;
        this.n1.postDelayed(new m(str3, sp6Var), 900L);
    }

    public void showLoadingView() {
        if (this.t1 == null) {
            this.t1 = new CustomLoadingDialog(this);
        }
        this.t1.show();
    }
}
