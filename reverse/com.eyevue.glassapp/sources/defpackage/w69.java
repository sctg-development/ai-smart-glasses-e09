package defpackage;

import android.app.Activity;
import com.eyevue.glassapp.view.translate.headsetmodel.TransAiActivity;
import com.eyevue.glassapp.view.translate.simultaneous.RealTimeTranslationActivity;
import com.eyevue.glassapp.view.translate.text.TextTranslateActivity;
import com.eyevue.glassapp.view.translate.transfreely.TransChatFreelyActivity;
import com.watchfun.callvideo.activity.TransVideoActivity;
import com.watchfun.trans.freedomtalk.FreedomTalkActivity;
import com.watchfun.trans.twoear.TransTwoEarAiActivity;
import com.watchfun.transphoto.PhotoTransActivity;
import com.watchfun.voicenotes.VoiceNoteActivityV1;
import com.watchfun.voicenotes.VoiceNoteActivityV2;

/* JADX INFO: loaded from: classes4.dex */
public enum w69 {
    TRANSLATOR(2, "翻译机页面", TransChatFreelyActivity.class),
    PHONE_HEADSET(3, "手机眼镜模式", TransAiActivity.class),
    DUAL_EAR(4, "双耳模式", TransTwoEarAiActivity.class),
    FREEDOM_TALK(5, "自由说模式", FreedomTalkActivity.class),
    VOICE_NOTE(6, "语音笔记", VoiceNoteActivityV1.class),
    VIDEO_AUDIO_CALL(7, "音视频翻译", TransVideoActivity.class),
    TEXT_TRANS(8, "文本翻译", TextTranslateActivity.class),
    PHOTO_TRANS(9, "拍照翻译", PhotoTransActivity.class),
    REAL_TIME_TRANS(10, "同声传译", RealTimeTranslationActivity.class),
    AI_RECORD(11, "AI录音", VoiceNoteActivityV2.class);

    public final int a;
    public final String b;
    public final Class<? extends Activity> c;

    w69(int code, String description, Class activityClass) {
        this.a = code;
        this.b = description;
        this.c = activityClass;
    }

    public static w69 fromCode(int code) {
        for (w69 w69Var : values()) {
            if (w69Var.getCode() == code) {
                return w69Var;
            }
        }
        throw new IllegalArgumentException("无效的模式代码: " + code);
    }

    public static Class<? extends Activity> getActivityClassByCode(int code) {
        for (w69 w69Var : values()) {
            if (w69Var.getCode() == code) {
                return w69Var.getActivityClass();
            }
        }
        throw new IllegalArgumentException("无效的模式代码: " + code);
    }

    public Class<? extends Activity> getActivityClass() {
        return this.c;
    }

    public int getCode() {
        return this.a;
    }

    public String getDescription() {
        return this.b;
    }
}
