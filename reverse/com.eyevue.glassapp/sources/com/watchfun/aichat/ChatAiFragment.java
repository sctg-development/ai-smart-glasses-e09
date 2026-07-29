package com.watchfun.aichat;

import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.speech.SpeechRecognizer;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.inputmethod.InputMethodManager;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.watchfun.aichat.database.GPTMessageDatabase;
import com.watchfun.base.BaseFragment;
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
import com.watchfun.transcommon.manager.trans.AudioPlayerManager;
import com.watchfun.transcommon.selectlau.SelectTransActivity;
import com.watchfun.transcommon.utils.AiLangUtil;
import com.watchfun.transcommon.widget.BottomEditView;
import defpackage.a8g;
import defpackage.b10;
import defpackage.bk;
import defpackage.ck;
import defpackage.cy2;
import defpackage.d07;
import defpackage.dpg;
import defpackage.dw6;
import defpackage.e0b;
import defpackage.eva;
import defpackage.gk;
import defpackage.gx2;
import defpackage.hk;
import defpackage.hv6;
import defpackage.ji6;
import defpackage.kxd;
import defpackage.kya;
import defpackage.nof;
import defpackage.nrf;
import defpackage.q59;
import defpackage.q74;
import defpackage.qc2;
import defpackage.r20;
import defpackage.sp6;
import defpackage.t4a;
import defpackage.u7g;
import defpackage.up6;
import defpackage.v7g;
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
public class ChatAiFragment extends BaseFragment<ji6> implements GPTContract.AiDialogueView, AudioManager.OnAudioFocusChangeListener, GPTContract.AiGPTAudioView, GPTContract.AiGPTTextToAudioView, AudioPlayerManager.AudioPlayerListener {
    public static final String y1 = "ChatAiFragment";
    public static View z1;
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
    public Handler m1;
    public sp6 n1;
    public String o1;
    public String p1;
    public boolean s1;
    public boolean t1;
    public CustomLoadingDialog u1;
    public String[] b = {y6c.G, "android.permission.MODIFY_AUDIO_SETTINGS", "android.permission.WAKE_LOCK"};
    public boolean m = true;
    public boolean C = false;
    public boolean M = false;
    public boolean N = false;
    public int X = -1;
    public boolean h1 = true;
    public final Map<String, List<String>> k1 = new HashMap();
    public final Map<String, List<String>> l1 = new HashMap();
    public String q1 = "";
    public String r1 = "";
    public List<AiModelBean> v1 = new ArrayList();
    public Runnable w1 = new p();
    public final nof<v7g> x1 = new nof() { // from class: xu1
        @Override // defpackage.nof
        public final void onEvent(Object obj) {
            this.a.lambda$new$0((v7g) obj);
        }
    };

    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            boolean z = !((ji6) ((BaseFragment) ChatAiFragment.this).binding).j1.isSelected();
            ((ji6) ((BaseFragment) ChatAiFragment.this).binding).j1.setSelected(z);
            kxd.getInstance().putBoolean("SP_KEY_AI_CHAT_ONLINE_SEARCH", z);
        }
    }

    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            q59.d(ChatAiFragment.y1, "llRecordSend...");
            if (ChatAiFragment.this.checkAndRequestPermissions()) {
                if (!eva.isNetworkAvailable(ChatAiFragment.this.getActivity())) {
                    vdg.showToastShort(ChatAiFragment.this.getActivity(), com.watchfun.transcommon.R.string.loading_no_net_view_text_hint);
                } else if (ChatAiFragment.this.a.isWorking()) {
                    vdg.showToastShort(ChatAiFragment.this.getActivity(), com.watchfun.transcommon.R.string.str_no_spack_tip);
                } else {
                    MediaPlayerManager.getInstance().stopAndClearData();
                    ChatAiFragment.this.showVoiceView();
                }
            }
        }
    }

    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChatAiFragment.this.voiceViewGptGone();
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
                ChatAiFragment.this.c.refreshData(this.a, new ChatMessageDTO("user", this.b));
            }
        }

        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ChatAiFragment chatAiFragment = ChatAiFragment.this;
            chatAiFragment.hideSoftInputFromWindow(((ji6) ((BaseFragment) chatAiFragment).binding).F);
            if (!gk.getInstance().isConnected()) {
                vdg.showToastShort(ChatAiFragment.this.getActivity(), com.watchfun.transcommon.R.string.loading_no_net_view_text_hint);
                return;
            }
            if (ChatAiFragment.this.a.isWorking()) {
                vdg.showToastShort(ChatAiFragment.this.getActivity(), com.watchfun.transcommon.R.string.str_no_spack_tip);
                return;
            }
            String string = ((ji6) ((BaseFragment) ChatAiFragment.this).binding).f.getText().toString();
            if (TextUtils.isEmpty(string)) {
                vdg.showToastShort(ChatAiFragment.this.getActivity(), com.watchfun.transcommon.R.string.string_empty_content);
                return;
            }
            String strReplace = string.replace("\n", "");
            MediaPlayerManager.getInstance().stopAndClearData();
            List<c.b> historyRecentMSg = ChatAiFragment.this.a.getHistoryRecentMSg();
            ChatAiFragment.this.showSendTextListAdapter(strReplace);
            MediaPlayerManager.getInstance().readyToPlayInRealTime();
            ChatAiFragment.this.m1.removeCallbacksAndMessages(null);
            ChatAiFragment.this.m1.postDelayed(new a(historyRecentMSg, strReplace), 200L);
            ((ji6) ((BaseFragment) ChatAiFragment.this).binding).f.setText("");
        }
    }

    public class e implements MediaPlayerManager.OnPlayListener {
        public e() {
        }

        @Override // com.watchfun.transcommon.manager.ai.MediaPlayerManager.OnPlayListener
        public void onHistoryPlayComplete() {
            ChatAiFragment.this.a.setCurrentPlayingMsgId("");
        }

        @Override // com.watchfun.transcommon.manager.ai.MediaPlayerManager.OnPlayListener
        public void onPlayPause() {
        }

        @Override // com.watchfun.transcommon.manager.ai.MediaPlayerManager.OnPlayListener
        public void onPlayResume() {
        }

        @Override // com.watchfun.transcommon.manager.ai.MediaPlayerManager.OnPlayListener
        public void onRealTimePlayComplete() {
            ChatAiFragment.this.a.setCurrentPlayingMsgId("");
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
            ChatAiFragment.this.s1 = z;
            ((ji6) ((BaseFragment) ChatAiFragment.this).binding).c.setViewSelected(ChatAiFragment.this.s1);
        }

        @Override // dw6.j
        public void onItemChatPlayVoice(View view, int i, sp6 sp6Var) {
            String msgId = sp6Var.getMsgId();
            view.setScaleX(1.2f);
            view.setScaleY(1.2f);
            view.postDelayed(new a(view), 5500L);
            q59.d(ChatAiFragment.y1, "onItemChatPlayVoice: " + msgId + ",currentMsgId " + ChatAiFragment.this.o1);
            if (TextUtils.equals(ChatAiFragment.this.o1, msgId) && MediaPlayerManager.getInstance().isPlayingRealTime()) {
                if (MediaPlayerManager.getInstance().getMediaPlayer().isPlaying()) {
                    MediaPlayerManager.getInstance().pause();
                    ChatAiFragment.this.a.setCurrentPlayingMsgId("");
                    return;
                } else {
                    MediaPlayerManager.getInstance().resume();
                    ChatAiFragment.this.a.setCurrentPlayingMsgId(msgId);
                    return;
                }
            }
            if (!MediaPlayerManager.getInstance().isPlayingHistory()) {
                File[] aiVoiceFiles = gk.getInstance().getAiVoiceFiles(msgId);
                MediaPlayerManager.getInstance().playHistory(aiVoiceFiles);
                if (aiVoiceFiles == null || aiVoiceFiles.length == 0) {
                    return;
                }
                ChatAiFragment.this.a.setCurrentPlayingMsgId(msgId);
                return;
            }
            if (MediaPlayerManager.getInstance().getHistoryPlayFileName().contains(msgId)) {
                if (MediaPlayerManager.getInstance().getMediaPlayer().isPlaying()) {
                    MediaPlayerManager.getInstance().pause();
                    ChatAiFragment.this.a.setCurrentPlayingMsgId("");
                    return;
                } else {
                    MediaPlayerManager.getInstance().resume();
                    ChatAiFragment.this.a.setCurrentPlayingMsgId(msgId);
                    return;
                }
            }
            File[] aiVoiceFiles2 = gk.getInstance().getAiVoiceFiles(msgId);
            MediaPlayerManager.getInstance().playHistory(aiVoiceFiles2);
            if (aiVoiceFiles2 == null || aiVoiceFiles2.length == 0) {
                return;
            }
            ChatAiFragment.this.a.setCurrentPlayingMsgId(msgId);
        }

        @Override // dw6.j
        public void onItemChatVoice(View view, int i, String str) {
        }

        @Override // dw6.j
        public void onItemLongClick(boolean z, boolean z2) {
            ChatAiFragment.this.s1 = z2;
            ChatAiFragment.this.t1 = z;
            ((ji6) ((BaseFragment) ChatAiFragment.this).binding).c.setEditMode(z);
            ((ji6) ((BaseFragment) ChatAiFragment.this).binding).d.setVisibility(z ? 8 : 0);
        }

        @Override // dw6.j
        public void onItemTranslate(int i, sp6 sp6Var) {
        }
    }

    public class g implements BottomEditView.OnEditClickListener {
        public g() {
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onCancel() {
            ChatAiFragment.this.t1 = false;
            ChatAiFragment.this.a.setEditMode(false);
            ((ji6) ((BaseFragment) ChatAiFragment.this).binding).d.setVisibility(0);
            if (qc2.isEmpty(ChatAiFragment.this.f.getLatestTen())) {
                ((ji6) ((BaseFragment) ChatAiFragment.this).binding).i1.setVisibility(0);
                ((ji6) ((BaseFragment) ChatAiFragment.this).binding).m1.setVisibility(8);
            } else {
                ((ji6) ((BaseFragment) ChatAiFragment.this).binding).i1.setVisibility(8);
                ((ji6) ((BaseFragment) ChatAiFragment.this).binding).m1.setVisibility(0);
            }
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onDelete(boolean z) {
            if (z) {
                ChatAiFragment.this.f.deleteAll();
                if (qc2.isEmpty(ChatAiFragment.this.f.getLatestTen())) {
                    ((ji6) ((BaseFragment) ChatAiFragment.this).binding).i1.setVisibility(0);
                    ((ji6) ((BaseFragment) ChatAiFragment.this).binding).m1.setVisibility(8);
                }
            } else {
                Iterator<sp6> it = ChatAiFragment.this.a.getSelectData().iterator();
                while (it.hasNext()) {
                    ChatAiFragment.this.f.deleteSelectData(it.next().getMessageTime());
                }
            }
            ChatAiFragment.this.a.removeSelectData();
        }

        @Override // com.watchfun.transcommon.widget.BottomEditView.OnEditClickListener
        public void onSelect(boolean z) {
            ChatAiFragment.this.a.setAllSelectState(z);
        }
    }

    public class h implements View.OnClickListener {
        public h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ChatAiFragment.this.a.isWorking() || gk.getInstance().isVoiceSpeechStart()) {
                return;
            }
            ChatAiFragment chatAiFragment = ChatAiFragment.this;
            chatAiFragment.t1 = !chatAiFragment.t1;
            if (ChatAiFragment.this.a != null) {
                ChatAiFragment.this.a.setEditMode(ChatAiFragment.this.t1);
            }
            ((ji6) ((BaseFragment) ChatAiFragment.this).binding).c.setEditMode(ChatAiFragment.this.t1);
        }
    }

    public class i implements View.OnClickListener {
        public i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent(ChatAiFragment.this.getActivity(), (Class<?>) SelectTransActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString(SelectTransActivity.KEY_TITLE, ((ji6) ((BaseFragment) ChatAiFragment.this).binding).m.getText().toString());
            bundle.putString(SelectTransActivity.KEY_OTHER_TITLE, "");
            bundle.putInt(SelectTransActivity.KEY_TYPE, 1);
            bundle.putInt(SelectTransActivity.KEY_ACTION_TYPE, 5);
            intent.putExtras(bundle);
            ChatAiFragment.this.startActivity(intent);
        }
    }

    public class j implements Runnable {
        public j() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((ji6) ((BaseFragment) ChatAiFragment.this).binding).p1.setText("");
            ((ji6) ((BaseFragment) ChatAiFragment.this).binding).r1.setVisibility(0);
            ((ji6) ((BaseFragment) ChatAiFragment.this).binding).r1.requestLayout();
            ((ji6) ((BaseFragment) ChatAiFragment.this).binding).r1.invalidate();
            ((ji6) ((BaseFragment) ChatAiFragment.this).binding).d.setVisibility(8);
            if (kxd.getInstance().getInt(kxd.b.o1, u7g.a) == u7g.a) {
                com.bumptech.glide.a.with(ChatAiFragment.this.getActivity()).asGif().load(Integer.valueOf(com.watchfun.transcommon.R.drawable.ic_volume_blue)).diskCacheStrategy(q74.d).into(((ji6) ((BaseFragment) ChatAiFragment.this).binding).Z);
            } else {
                com.bumptech.glide.a.with(ChatAiFragment.this.getActivity()).asGif().load(Integer.valueOf(com.watchfun.transcommon.R.drawable.ic_volume_green)).diskCacheStrategy(q74.d).into(((ji6) ((BaseFragment) ChatAiFragment.this).binding).Z);
            }
            int iApplyDimension = (int) TypedValue.applyDimension(1, 200.0f, ChatAiFragment.this.getResources().getDisplayMetrics());
            q59.d(ChatAiFragment.y1, "Calculated offset in pixels: " + iApplyDimension);
            ((ji6) ((BaseFragment) ChatAiFragment.this).binding).b.setPadding(0, 0, 0, iApplyDimension);
            ((ji6) ((BaseFragment) ChatAiFragment.this).binding).b.setClipToPadding(false);
        }
    }

    public class k implements Runnable {
        public final /* synthetic */ String a;

        public k(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ChatAiFragment.this.a.setCurrentPlayingMsgId(this.a);
        }
    }

    public class l implements Runnable {
        public l() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ((ji6) ((BaseFragment) ChatAiFragment.this).binding).r1.setVisibility(8);
            ((ji6) ((BaseFragment) ChatAiFragment.this).binding).d.setVisibility(0);
        }
    }

    public class m implements PermissionExplanationDialog.OnClickListListener {
        public m() {
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onOk() {
            ChatAiFragment.this.checkPermission();
        }

        @Override // com.watchfun.transcommon.dialog.PermissionExplanationDialog.OnClickListListener
        public void onRefuse() {
            Toast.makeText(ChatAiFragment.this.getActivity(), com.watchfun.transcommon.R.string.permission_tip5, 0).show();
        }
    }

    public class n implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ sp6 b;

        public n(String str, sp6 sp6Var) {
            this.a = str;
            this.b = sp6Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a != null) {
                ChatAiFragment.this.f.insert(this.b);
            } else {
                q59.d(ChatAiFragment.y1, "messageDao.insert fail, because msgId is null");
            }
            ChatAiFragment.this.a.refreshData(this.b, false, false);
            ChatAiFragment.this.updateRecyclerViewScrollPosition();
        }
    }

    public class o implements Runnable {
        public final /* synthetic */ List a;
        public final /* synthetic */ String b;

        public o(List list, String str) {
            this.a = list;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ChatAiFragment.this.c.refreshData(this.a, new ChatMessageDTO("user", this.b));
        }
    }

    public class p implements Runnable {
        public p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            String string = ((ji6) ((BaseFragment) ChatAiFragment.this).binding).p1.getText().toString();
            if (TextUtils.isEmpty(string) || !TextUtils.equals(string, ChatAiFragment.this.q1) || ChatAiFragment.this.a.isWorking()) {
                return;
            }
            ChatAiFragment.this.voiceViewGptGone();
        }
    }

    public class q implements gk.f {
        public q() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onClosed$1(int i) {
            if (i != 1000) {
                vdg.showToastShort(ChatAiFragment.this.getString(com.watchfun.transcommon.R.string.loading_no_net_view_text_hint));
            }
            ChatAiFragment.this.hideVoiceView();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFailure$2() {
            ChatAiFragment.this.hideVoiceView();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onVoiceTranscribe$0(String str, boolean z) {
            if (TextUtils.isEmpty(str) || ChatAiFragment.this.M) {
                return;
            }
            ChatAiFragment.this.showGptText(str, false, z);
        }

        @Override // gk.f
        public void onClosed(final int i) {
            if (ChatAiFragment.this.getActivity() != null) {
                ChatAiFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: av1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onClosed$1(i);
                    }
                });
            }
        }

        @Override // gk.f
        public void onFailure() {
            if (ChatAiFragment.this.getActivity() != null) {
                ChatAiFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: zu1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onFailure$2();
                    }
                });
            }
        }

        @Override // gk.f
        public void onMessage(bk bkVar) {
            if (TextUtils.equals(bkVar.getType(), "chatMessage")) {
                ChatAiFragment.this.dealChatMsgOnRecv(bkVar);
            }
        }

        @Override // gk.f
        public void onMessageBytes(byte[] bArr) {
            if (!gk.getInstance().isVoiceSpeechStart() || !t4a.getInstance().isPlayingHistory()) {
                MediaPlayerManager.getInstance().setContext(ChatAiFragment.this.getActivity());
                MediaPlayerManager.getInstance().addSound(bArr);
            }
            gk.getInstance().cacheAudioFile(ChatAiFragment.this.o1, bArr);
        }

        @Override // gk.f
        public void onOpen() {
            if (ChatAiFragment.this.a != null) {
                ChatAiFragment.this.a.setWorking(false);
            }
            ChatAiFragment.this.sendWsConfig(kxd.getInstance().getString("SP_KEY_AI_CHAT_AI_MODEL", ""));
        }

        @Override // gk.f
        public void onServerResponseTimeout() {
            if (ChatAiFragment.this.a != null) {
                ChatAiFragment.this.a.setWorking(false);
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
                if (ChatAiFragment.this.getActivity() != null) {
                    ChatAiFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: yu1
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.lambda$onVoiceTranscribe$0(text, zEquals);
                        }
                    });
                }
                ChatAiFragment.this.m1.removeCallbacks(ChatAiFragment.this.w1);
                ChatAiFragment.this.m1.postDelayed(ChatAiFragment.this.w1, 1500L);
            }
        }
    }

    public class r implements com.watchfun.aichat.a.c {
        public r() {
        }

        @Override // com.watchfun.aichat.a.c
        public void onItemClick(int i, AiModelBean aiModelBean) {
            String code = aiModelBean.getCode();
            kxd.getInstance().putString("SP_KEY_AI_CHAT_AI_MODEL", code);
            kxd.getInstance().putString("SP_KEY_AI_CHAT_AI_MODEL_NAME", aiModelBean.getEnglishName());
            ((ji6) ((BaseFragment) ChatAiFragment.this).binding).l1.setText(aiModelBean.getEnglishName());
            ChatAiFragment.this.sendWsConfig(code);
        }
    }

    public class s extends TypeToken<List<AiModelBean>> {
        public s() {
        }
    }

    public class t implements AudioManager.OnAudioFocusChangeListener {
        public t() {
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
        }
    }

    public class u implements ViewTreeObserver.OnGlobalLayoutListener {
        public u() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (ChatAiFragment.this.m) {
                return;
            }
            Rect rect = new Rect();
            ((ji6) ((BaseFragment) ChatAiFragment.this).binding).F.getWindowVisibleDisplayFrame(rect);
            int height = (((ji6) ((BaseFragment) ChatAiFragment.this).binding).F.getHeight() - rect.bottom) + 135;
            if (height > 0) {
                ((ji6) ((BaseFragment) ChatAiFragment.this).binding).F.setTranslationY(-height);
            } else {
                ((ji6) ((BaseFragment) ChatAiFragment.this).binding).F.setTranslationY(0.0f);
            }
        }
    }

    public class v implements View.OnClickListener {
        public v() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!ChatAiFragment.this.isAdded() || ChatAiFragment.this.isDetached() || ChatAiFragment.this.isRemoving() || qc2.isEmpty(ChatAiFragment.this.v1) || ChatAiFragment.this.v1.size() <= 1) {
                return;
            }
            ChatAiFragment chatAiFragment = ChatAiFragment.this;
            chatAiFragment.showAiModelDlg(chatAiFragment.v1);
        }
    }

    public class w implements View.OnClickListener {
        public w() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (ChatAiFragment.this.checkAndRequestPermissions()) {
                if (!eva.isNetworkAvailable(ChatAiFragment.this.getActivity())) {
                    vdg.showToastShort(ChatAiFragment.this.getActivity(), com.watchfun.transcommon.R.string.loading_no_net_view_text_hint);
                    return;
                }
                cy2 cy2Var = new cy2(ChatAiFragment.this.getContext(), kxd.getInstance().getInt(kxd.b.o1, u7g.a));
                if (ChatAiFragment.this.m) {
                    ((ji6) ((BaseFragment) ChatAiFragment.this).binding).M.setImageDrawable(r20.getDrawable(cy2Var, com.watchfun.transcommon.R.drawable.ic_ai_voice));
                    ((ji6) ((BaseFragment) ChatAiFragment.this).binding).L.setVisibility(0);
                    ((ji6) ((BaseFragment) ChatAiFragment.this).binding).k1.setVisibility(8);
                    ((ji6) ((BaseFragment) ChatAiFragment.this).binding).f.requestFocus();
                    ((InputMethodManager) ChatAiFragment.this.getActivity().getSystemService("input_method")).showSoftInput(((ji6) ((BaseFragment) ChatAiFragment.this).binding).f, 1);
                    ChatAiFragment.this.m = false;
                    return;
                }
                ChatAiFragment.this.m = true;
                ((ji6) ((BaseFragment) ChatAiFragment.this).binding).M.setImageDrawable(r20.getDrawable(cy2Var, com.watchfun.transcommon.R.drawable.ic_keyboard));
                ((ji6) ((BaseFragment) ChatAiFragment.this).binding).k1.setVisibility(0);
                ((ji6) ((BaseFragment) ChatAiFragment.this).binding).L.setVisibility(8);
                ChatAiFragment chatAiFragment = ChatAiFragment.this;
                chatAiFragment.hideSoftInputFromWindow(((ji6) ((BaseFragment) chatAiFragment).binding).F);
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
            if (gx2.checkSelfPermission(getActivity(), str) != 0) {
                ActivityCompat.requestPermissions(getActivity(), this.b, 200);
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
        this.o1 = id;
        if (this.k1.containsKey(id)) {
            arrayList = this.k1.get(id);
            arrayList2 = this.l1.get(id);
        } else {
            arrayList = new ArrayList<>();
            arrayList2 = new ArrayList<>();
            this.k1.put(id, arrayList);
            this.l1.put(id, arrayList2);
        }
        if (TextUtils.equals(bkVar.getStatus(), bk.h)) {
            if (arrayList != null) {
                processingData(convertListToString(arrayList2), convertListToString(arrayList), id, true);
                dw6 dw6Var = this.a;
                if (dw6Var != null) {
                    dw6Var.setWorking(false);
                }
                this.n1 = null;
                this.k1.remove(id);
                this.l1.remove(id);
            }
        } else if (TextUtils.equals(bkVar.getStatus(), bk.g) && arrayList != null) {
            if (!TextUtils.equals(id, this.p1)) {
                getActivity().runOnUiThread(new k(id));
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
        this.p1 = id;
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
            if (gx2.checkSelfPermission(getActivity(), str) != 0) {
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
        InputMethodManager inputMethodManager = (InputMethodManager) getActivity().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideVoiceView() {
        if (((ji6) this.binding).r1.getVisibility() == 0) {
            getActivity().runOnUiThread(new l());
        }
    }

    private void initAiChatWebSocket() {
        gk.getInstance().setWebSocketListener(new q());
        gk.getInstance().init(getContext(), b10.e, b10.f, b10.j);
        gk.getInstance().connect();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0060  */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:34:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:45:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:? A[LOOP:0: B:23:0x006a->B:47:?, LOOP_END, SYNTHETIC] */
    private void initAiModelData(String str) {
        ArrayList arrayList;
        JsonSyntaxException e2;
        List list;
        String englishName;
        String string;
        Iterator it;
        boolean z;
        AiModelBean aiModelBean;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        try {
            try {
                list = (List) d07.fromJson(str, new s().getType());
            } catch (JsonSyntaxException e3) {
                arrayList = arrayList2;
                e2 = e3;
                Log.e("JSON_PARSE", "Invalid JSON format: " + str, e2);
                list = arrayList;
            }
        } catch (JsonSyntaxException unused) {
            AiModelBean aiModelBean2 = (AiModelBean) d07.fromJson(str, AiModelBean.class);
            arrayList = new ArrayList();
            if (aiModelBean2 != null) {
                try {
                    arrayList.add(aiModelBean2);
                } catch (JsonSyntaxException e4) {
                    e2 = e4;
                    Log.e("JSON_PARSE", "Invalid JSON format: " + str, e2);
                    list = arrayList;
                    englishName = "";
                    string = kxd.getInstance().getString("SP_KEY_AI_CHAT_AI_MODEL", "");
                    this.v1.clear();
                    if (list != null) {
                        it = list.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z = false;
                                break;
                            }
                            aiModelBean = (AiModelBean) it.next();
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
                            AiModelBean aiModelBean3 = (AiModelBean) list.get(0);
                            aiModelBean3.setSelected(true);
                            englishName = aiModelBean3.getEnglishName();
                            kxd.getInstance().putString("SP_KEY_AI_CHAT_AI_MODEL", aiModelBean3.getCode());
                            kxd.getInstance().putString("SP_KEY_AI_CHAT_AI_MODEL_NAME", englishName);
                        }
                        this.v1.addAll(list);
                    }
                    if (!qc2.isEmpty(this.v1)) {
                        ((ji6) this.binding).l1.setText(englishName);
                    } else if (hv6.x) {
                        ((ji6) this.binding).l1.setText("Default");
                    } else {
                        ((ji6) this.binding).l1.setText("openai");
                    }
                }
            }
            list = arrayList;
            englishName = "";
            string = kxd.getInstance().getString("SP_KEY_AI_CHAT_AI_MODEL", "");
            this.v1.clear();
            if (list != null) {
                it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                        break;
                    }
                    aiModelBean = (AiModelBean) it.next();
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
                    AiModelBean aiModelBean4 = (AiModelBean) list.get(0);
                    aiModelBean4.setSelected(true);
                    englishName = aiModelBean4.getEnglishName();
                    kxd.getInstance().putString("SP_KEY_AI_CHAT_AI_MODEL", aiModelBean4.getCode());
                    kxd.getInstance().putString("SP_KEY_AI_CHAT_AI_MODEL_NAME", englishName);
                }
                this.v1.addAll(list);
            }
            if (!qc2.isEmpty(this.v1)) {
                ((ji6) this.binding).l1.setText(englishName);
            } else if (hv6.x) {
                ((ji6) this.binding).l1.setText("openai");
            } else {
                ((ji6) this.binding).l1.setText("Default");
            }
        }
        englishName = "";
        string = kxd.getInstance().getString("SP_KEY_AI_CHAT_AI_MODEL", "");
        this.v1.clear();
        if (list != null && !list.isEmpty()) {
            it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                aiModelBean = (AiModelBean) it.next();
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
                AiModelBean aiModelBean5 = (AiModelBean) list.get(0);
                aiModelBean5.setSelected(true);
                englishName = aiModelBean5.getEnglishName();
                kxd.getInstance().putString("SP_KEY_AI_CHAT_AI_MODEL", aiModelBean5.getCode());
                kxd.getInstance().putString("SP_KEY_AI_CHAT_AI_MODEL_NAME", englishName);
            }
            this.v1.addAll(list);
        }
        if (!qc2.isEmpty(this.v1)) {
            ((ji6) this.binding).l1.setText(englishName);
        } else if (hv6.x) {
            ((ji6) this.binding).l1.setText("openai");
        } else {
            ((ji6) this.binding).l1.setText("Default");
        }
    }

    private void initLanguage() {
        TransLanguageData transLanguageData = getTransLanguageData(kxd.getInstance().getString(kxd.b.a0));
        this.j1 = transLanguageData;
        if (transLanguageData != null) {
            ((ji6) this.binding).m.setText(AiLangUtil.getValue(getActivity(), this.j1.getKeyName()));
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
        ((ji6) this.binding).m.setText(com.watchfun.transcommon.R.string.ai_trans_zh);
        kxd.getInstance().putString(kxd.b.a0, TransLanguageData.toJson(this.j1));
    }

    @nrf({"ClickableViewAccessibility"})
    private void initUI() {
        initAiModelData(hv6.w);
        if (hv6.x) {
            ((ji6) this.binding).h1.setVisibility(8);
        } else {
            ((ji6) this.binding).h1.setVisibility(8);
        }
        this.m1 = new Handler();
        ((ji6) this.binding).j1.setSelected(kxd.getInstance().getBoolean("SP_KEY_AI_CHAT_ONLINE_SEARCH", false));
        this.H = new GptAiAudioFilePresenter(this);
        this.c = new GptCompletionsPresenter(this);
        this.L = new TalkNetManager();
        this.Z = (AudioManager) getActivity().getSystemService("audio");
        this.Z.requestAudioFocus(new t(), 3, 1);
        initLanguage();
        MediaPlayerManager.getInstance().init();
        initAiChatWebSocket();
        this.f = GPTMessageDatabase.getDatabase(getActivity()).messageDao();
        ((ji6) this.binding).b.setLayoutManager(new LinearLayoutManager(getActivity(), 1, false));
        this.a = new dw6(getActivity(), ((ji6) this.binding).b);
        List<sp6> latestTen = this.f.getLatestTen();
        if (qc2.isEmpty(latestTen)) {
            ((ji6) this.binding).i1.setVisibility(0);
            ((ji6) this.binding).m1.setVisibility(8);
        } else {
            Collections.reverse(latestTen);
            this.a.setData(latestTen, false, false);
            T t2 = this.binding;
            ((ji6) t2).b.scrollToPosition(((ji6) t2).b.getAdapter().getItemCount() - 1);
            ((ji6) this.binding).i1.setVisibility(8);
            ((ji6) this.binding).m1.setVisibility(0);
        }
        ((ji6) this.binding).F.getViewTreeObserver().addOnGlobalLayoutListener(new u());
        ((ji6) this.binding).h1.setOnClickListener(new v());
        ((ji6) this.binding).M.setOnClickListener(new w());
        ((ji6) this.binding).j1.setOnClickListener(new a());
        ((ji6) this.binding).k1.setOnClickListener(new b());
        ((ji6) this.binding).r1.setOnClickListener(new c());
        ((ji6) this.binding).N.setOnClickListener(new d());
        MediaPlayerManager.getInstance().setPlayListener(new e());
        AudioPlayerManager.getInstance().setAudioPlayerListener(this);
        this.a.setItemClickListener(new f());
        ((ji6) this.binding).c.setOnEditClickListener(new g());
        ((ji6) this.binding).m1.setOnClickListener(new h());
        ((ji6) this.binding).m.setOnClickListener(new i());
    }

    private boolean isUseMicrosoft() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(v7g v7gVar) {
        if (v7gVar.a == 1) {
            updateTheme();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onAudioPlaybackCompleted$1() {
        this.N = false;
        this.C = false;
        sp6 sp6Var = this.Y;
        if (sp6Var != null) {
            sp6Var.setPause(false);
            this.a.updateMessage(this.Y, this.X);
        }
    }

    public static ChatAiFragment newInstance() {
        return new ChatAiFragment();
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
        com.watchfun.aichat.a aVar = new com.watchfun.aichat.a(getActivity(), (ViewGroup) getActivity().findViewById(android.R.id.content));
        aVar.setData(list);
        aVar.setListener(new r());
        int[] iArr = new int[2];
        ((ji6) this.binding).h1.getLocationOnScreen(iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        int width = (((ji6) this.binding).h1.getWidth() - aVar.getWidth()) / 2;
        aVar.showAtLocation(((ji6) this.binding).h1, 0, i2 + width, i3 + ((ji6) this.binding).h1.getHeight() + ((int) TypedValue.applyDimension(1, 10.0f, getResources().getDisplayMetrics())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showGptText(String str, boolean z, boolean z2) {
        if (!TextUtils.isEmpty(str) || z) {
            if (!z) {
                this.q1 = this.r1 + str;
                if (z2) {
                    this.r1 += str;
                }
                ((ji6) this.binding).p1.setText(this.q1);
                return;
            }
            String strReplace = str.replace("\n", "");
            hideSoftInputFromWindow(((ji6) this.binding).F);
            MediaPlayerManager.getInstance().stopAndClearData();
            List<c.b> historyRecentMSg = this.a.getHistoryRecentMSg();
            showSendTextListAdapter(strReplace);
            MediaPlayerManager.getInstance().readyToPlayInRealTime();
            gk.getInstance().setVoiceSpeechStart(false);
            this.m1.postDelayed(new o(historyRecentMSg, strReplace), 200L);
            ((ji6) this.binding).f.setText("");
            ((ji6) this.binding).p1.setText("");
            T t2 = this.binding;
            ((ji6) t2).b.smoothScrollToPosition(((ji6) t2).b.getAdapter().getItemCount() - 1);
            this.q1 = "";
            this.r1 = "";
        }
    }

    private void showPermissionExplanationDialog() {
        dismissPermissionExplanationDialog();
        if (this.i1 == null) {
            this.i1 = new PermissionExplanationDialog(getActivity(), new m());
        }
        if (this.i1.isShowing()) {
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
        ((ji6) t2).b.smoothScrollToPosition(((ji6) t2).b.getAdapter().getItemCount() - 1);
        ((ji6) this.binding).i1.setVisibility(8);
        ((ji6) this.binding).m1.setVisibility(0);
        this.a.setWorking(true);
    }

    private void showVoice() {
        getActivity().runOnUiThread(new j());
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

    private void updateIcons(Context context) {
        T t2 = this.binding;
        if (t2 == 0) {
            return;
        }
        ((ji6) t2).M.setImageDrawable(r20.getDrawable(context, this.m ? com.watchfun.transcommon.R.drawable.ic_ai_voice : com.watchfun.transcommon.R.drawable.ic_keyboard));
        a8g.invalidateView(((ji6) this.binding).M);
        ((ji6) this.binding).H.setImageDrawable(a8g.resolveThemeDrawable(context, com.watchfun.transcommon.R.attr.aiEmptyIcon));
        a8g.invalidateView(((ji6) this.binding).H);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateRecyclerViewScrollPosition() {
        ((ji6) this.binding).b.smoothScrollToPosition((((((ji6) this.binding).b.getMeasuredHeight() == 0 || ((ji6) this.binding).b.getLayoutManager().getItemCount() == 0) ? 20 : ((ji6) this.binding).b.getMeasuredHeight() / ((ji6) this.binding).b.getLayoutManager().getItemCount()) / 60) + 100);
    }

    private void updateTheme() {
        cy2 cy2Var = new cy2(getContext(), kxd.getInstance().getInt(kxd.b.o1, u7g.a));
        updateViewColors(cy2Var, a8g.resolveThemeColor(cy2Var, com.watchfun.transcommon.R.attr.imgbg));
        updateIcons(cy2Var);
        this.a.notifyDataSetChanged();
    }

    private void updateViewColors(Context context, int i2) {
        T t2 = this.binding;
        if (t2 == 0) {
            return;
        }
        ((ji6) t2).C.setTextColor(i2);
        a8g.invalidateView(((ji6) this.binding).C);
        a8g.updateStrokeColor(context, ((ji6) this.binding).k1, i2, com.watchfun.transcommon.R.dimen.dp_1);
        a8g.applyTintToBackground(((ji6) this.binding).n1, i2);
        a8g.applyTintToBackground(((ji6) this.binding).Y, i2);
        a8g.applyTintToBackground(((ji6) this.binding).Q, i2);
        a8g.applyTintToBackground(((ji6) this.binding).m1, i2);
    }

    private void voiceViewGone() {
        hideVoiceView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void voiceViewGptGone() {
        AudioRecorder.getInstance().stopRecord();
        gk.getInstance().sendStopVoiceCmd();
        this.H.refreshData(this.L.stopRecordAndUpload(getActivity()), dpg.c);
        String string = ((ji6) this.binding).p1.getText().toString();
        if (!TextUtils.isEmpty(string)) {
            showGptText(string, true, false);
        }
        voiceViewGone();
    }

    public void dismissLoadingView() {
        CustomLoadingDialog customLoadingDialog = this.u1;
        if (customLoadingDialog != null) {
            customLoadingDialog.dismiss();
        }
    }

    @Override // com.watchfun.base.BaseFragment, defpackage.us0
    public String getPageName() {
        return "ai";
    }

    @Override // com.watchfun.base.BaseFragment
    public void initView() {
        super.initView();
        e0b.defaultCenter().subscriber(v7g.class, this.x1);
        initUI();
        setListener();
    }

    @Override // com.watchfun.transcommon.gpt.GPTContract.AiGPTTextToAudioView
    public void loadAudioListSuccess(File file) {
        AudioPlayerManager.getInstance().playAudioFile(this.Z, file, 1);
    }

    @Override // com.watchfun.base.BaseFragment
    public void loadData() {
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
        getActivity().runOnUiThread(new Runnable() { // from class: wu1
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$onAudioPlaybackCompleted$1();
            }
        });
    }

    @Override // com.watchfun.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(@kya LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.onCreateView(layoutInflater, viewGroup, bundle);
    }

    @Override // com.watchfun.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        q59.d(y1, "onDestory");
        Handler handler = this.m1;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        e0b.defaultCenter().unsubscribe(v7g.class, this.x1);
        AudioRecorder.getInstance().stopRecord();
        gk.getInstance().release();
        MediaPlayerManager.getInstance().release();
        AudioPlayerManager.getInstance().stopAudio();
    }

    @Override // com.watchfun.base.LazyLoadFragment
    public void onFragmentPause() {
        super.onFragmentPause();
        AudioRecorder.getInstance().stopRecord();
        gk.getInstance().sendStopVoiceCmd();
        voiceViewGone();
        stopPlay();
        this.M = true;
    }

    @Override // com.watchfun.base.BaseFragment, com.watchfun.base.LazyLoadFragment
    public void onFragmentResume() {
        super.onFragmentResume();
        initLanguage();
        sendWsConfig(kxd.getInstance().getString("SP_KEY_AI_CHAT_AI_MODEL", ""));
        this.M = false;
    }

    @Override // com.watchfun.base.LazyLoadFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        voiceViewGone();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i2, @kya String[] strArr, @kya int[] iArr) {
        super.onRequestPermissionsResult(i2, strArr, iArr);
        q59.d(y1, "onRequestPermissionsResult =" + i2);
        if (i2 == 200) {
            for (int i3 : iArr) {
                if (i3 != 0) {
                    vdg.showToastShort(getActivity(), com.watchfun.transcommon.R.string.permission_system_set);
                    return;
                }
            }
            kxd.getInstance().putBoolean("SP_KEY_PERMISSIONSGRANTED", true);
        }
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
        this.n1 = sp6Var;
        this.m1.postDelayed(new n(str3, sp6Var), 900L);
    }

    public void showLoadingView() {
        if (this.u1 == null) {
            this.u1 = new CustomLoadingDialog(getActivity());
        }
        this.u1.show();
    }

    @Override // com.watchfun.base.BaseFragment
    /* JADX INFO: renamed from: u0, reason: merged with bridge method [inline-methods] */
    public ji6 provideViewBinding(ViewGroup viewGroup) {
        return ji6.inflate(getLayoutInflater(), viewGroup, false);
    }
}
