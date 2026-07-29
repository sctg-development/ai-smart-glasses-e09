package defpackage;

/* JADX INFO: loaded from: classes6.dex */
@ev4(tableName = "chatAiNew")
public class tk {

    @jtc(autoGenerate = true)
    public int a;
    public String b;
    public int c;
    public int d;
    public String e;
    public long f;
    public long g;
    public boolean h;

    public int getId() {
        return this.a;
    }

    public long getMessageTime() {
        return this.g;
    }

    public int getMultipleOptions() {
        return this.d;
    }

    public String getResult() {
        return this.b;
    }

    public int getType() {
        return this.c;
    }

    public String getVoicePath() {
        return this.e;
    }

    public long getVoiceTime() {
        return this.f;
    }

    public boolean isPause() {
        return this.h;
    }

    public void setId(int id) {
        this.a = id;
    }

    public void setMessageTime(long messageTime) {
        this.g = messageTime;
    }

    public void setMultipleOptions(int multipleOptions) {
        this.d = multipleOptions;
    }

    public void setPause(boolean pause) {
        this.h = pause;
    }

    public void setResult(String result) {
        this.b = result;
    }

    public void setType(int type) {
        this.c = type;
    }

    public void setVoicePath(String voicePath) {
        this.e = voicePath;
    }

    public void setVoiceTime(long voiceTime) {
        this.f = voiceTime;
    }
}
