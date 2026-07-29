package defpackage;

/* JADX INFO: loaded from: classes6.dex */
@ev4(tableName = "transMachineAiPublic")
public class rkg {

    @jtc(autoGenerate = true)
    public Integer a;
    public String b;
    public String c;
    public int d;
    public int e;
    public String f;
    public long g;
    public long h;
    public boolean i;
    public String j;
    public int k;
    public String l;

    public Integer getId() {
        return this.a;
    }

    public int getIsGptOrXF() {
        return this.k;
    }

    public String getIsLangCode() {
        return this.l;
    }

    public long getMessageTime() {
        return this.h;
    }

    public int getMultipleOptions() {
        return this.e;
    }

    public String getResult() {
        return this.b;
    }

    public String getTransResult() {
        return this.c;
    }

    public int getType() {
        return this.d;
    }

    public String getVoiceName() {
        return this.j;
    }

    public String getVoicePath() {
        return this.f;
    }

    public long getVoiceTime() {
        return this.g;
    }

    public boolean isPause() {
        return this.i;
    }

    public void setId(Integer id) {
        this.a = id;
    }

    public void setIsGptOrXF(int isGptOrXF) {
        this.k = isGptOrXF;
    }

    public void setIsLangCode(String isLangCode) {
        this.l = isLangCode;
    }

    public void setMessageTime(long messageTime) {
        this.h = messageTime;
    }

    public void setMultipleOptions(int multipleOptions) {
        this.e = multipleOptions;
    }

    public void setPause(boolean pause) {
        this.i = pause;
    }

    public void setResult(String result) {
        this.b = result;
    }

    public void setTransResult(String transResult) {
        this.c = transResult;
    }

    public void setType(int type) {
        this.d = type;
    }

    public void setVoiceName(String voiceName) {
        this.j = voiceName;
    }

    public void setVoicePath(String voicePath) {
        this.f = voicePath;
    }

    public void setVoiceTime(long voiceTime) {
        this.g = voiceTime;
    }
}
