package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@ev4(primaryKeys = {"id", "msgId"}, tableName = "gptAiChat")
public class sp6 {
    public int a;
    public String b;
    public String c;
    public String d;
    public int e;
    public int f;
    public String g;

    @kya
    public String h;
    public long i;
    public long j;
    public boolean k;

    public String getDefaultCharacters() {
        return this.b;
    }

    public int getId() {
        return this.a;
    }

    public long getMessageTime() {
        return this.j;
    }

    public String getMsgId() {
        return this.h;
    }

    public int getMultipleOptions() {
        return this.f;
    }

    public String getReasoningResult() {
        return this.c;
    }

    public String getResult() {
        return this.d;
    }

    public int getType() {
        return this.e;
    }

    public String getVoicePath() {
        return this.g;
    }

    public long getVoiceTime() {
        return this.i;
    }

    public boolean isPause() {
        return this.k;
    }

    public void setDefaultCharacters(String str) {
        this.b = str;
    }

    public void setId(int i) {
        this.a = i;
    }

    public void setMessageTime(long j) {
        this.j = j;
    }

    public void setMsgId(String str) {
        this.h = str;
    }

    public void setMultipleOptions(int i) {
        this.f = i;
    }

    public void setPause(boolean z) {
        this.k = z;
    }

    public void setReasoningResult(String str) {
        this.c = str;
    }

    public void setResult(String str) {
        this.d = str;
    }

    public void setType(int i) {
        this.e = i;
    }

    public void setVoicePath(String str) {
        this.g = str;
    }

    public void setVoiceTime(long j) {
        this.i = j;
    }
}
