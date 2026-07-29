package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.eyevue.common.R;
import com.eyevue.glassapp.view.translate.headsetmodel.TransAiActivity;
import com.eyevue.glassapp.view.translate.simultaneous.RealTimeTranslationActivity;
import com.eyevue.glassapp.view.translate.text.TextTranslateActivity;
import com.eyevue.glassapp.view.translate.transfreely.TransChatFreelyActivity;
import com.watchfun.aichat.ChatGptAiActivity;
import com.watchfun.callvideo.activity.TransVideoActivity;
import com.watchfun.trans.freedomtalk.FreedomTalkActivity;
import com.watchfun.trans.twoear.TransTwoEarAiActivity;
import com.watchfun.transphoto.PhotoTransActivity;
import com.watchfun.voicenotes.VoiceNoteActivity;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public enum fvf {
    GLASSES_PAIR(1, R.string.glasses_pair, null, new b() { // from class: fvf.a
        @Override // fvf.b
        public void execute(Context context) {
            Intent intent = new Intent("android.settings.BLUETOOTH_SETTINGS");
            intent.addFlags(268435456);
            context.startActivity(intent);
        }
    }),
    AI_DIALOG(2, R.string.ai_mode, ChatGptAiActivity.class, null),
    FREEDOM_TALK(3, R.string.trans_freedom_talk, FreedomTalkActivity.class, null),
    TRANSLATOR(4, R.string.trans_phone_tip, TransChatFreelyActivity.class, null),
    PHONE_HEADSET(5, R.string.trans_ear, TransAiActivity.class, null),
    GLASSES_HEADSET(6, R.string.trans_ear_glasses_tip, TransAiActivity.class, null),
    DUAL_EAR(7, R.string.trans_two_ear, TransTwoEarAiActivity.class, null),
    VOICE_NOTE(8, R.string.trans_voice_notes, VoiceNoteActivity.class, null),
    PHOTO_TRANSLATE(9, R.string.trans_photo_tip, PhotoTransActivity.class, null),
    AUDIO_VIDEO(10, R.string.trans_video_or_audio_tip, TransVideoActivity.class, null),
    SIMULTANEOUS(11, R.string.string_realtime_trans_tip, RealTimeTranslationActivity.class, null),
    TEXT_TRANS(12, R.string.trans_text_tip, TextTranslateActivity.class, null);

    public final int a;
    public final int b;
    public final Class<? extends Activity> c;
    public final b d;

    public interface b {
        void execute(Context context);
    }

    fvf(int id, int description, Class activityClass, b action) {
        this.a = id;
        this.b = description;
        this.c = activityClass;
        this.d = action;
    }

    public static fvf fromCode(int code) {
        for (fvf fvfVar : values()) {
            if (fvfVar.getId() == code) {
                return fvfVar;
            }
        }
        throw new IllegalArgumentException("无效的模式代码: " + code);
    }

    public static Class<? extends Activity> getActivityClassByCode(int code) {
        for (fvf fvfVar : values()) {
            if (fvfVar.getId() == code) {
                return fvfVar.getActivityClass();
            }
        }
        throw new IllegalArgumentException("无效的模式代码: " + code);
    }

    public static fvf[] getTabNameModes(Map<fvf, Boolean> visibilityMap) {
        ArrayList arrayList = new ArrayList();
        for (fvf fvfVar : values()) {
            if (Boolean.TRUE.equals(visibilityMap.getOrDefault(fvfVar, Boolean.FALSE))) {
                arrayList.add(fvfVar);
            }
        }
        return (fvf[]) arrayList.toArray(new fvf[0]);
    }

    public void executeAction(Context context) {
        b bVar = this.d;
        if (bVar != null) {
            bVar.execute(context);
        }
    }

    public b getAction() {
        return this.d;
    }

    public Class<? extends Activity> getActivityClass() {
        return this.c;
    }

    public int getDescription() {
        return this.b;
    }

    public int getId() {
        return this.a;
    }
}
