package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class hk {
    public String a;
    public String b;
    public String c;
    public int d = 44100;
    public String e = "Gummy";
    public float f = 1.0f;

    public String getAiModel() {
        return this.c;
    }

    public String getCommand() {
        return this.a;
    }

    public int getSampleRate() {
        return this.d;
    }

    public String getSourceLanguage() {
        return this.b;
    }

    public String getSpeechProvider() {
        return this.e;
    }

    public float getVoiceSpeed() {
        return this.f;
    }

    public void setAiModel(String str) {
        this.c = str;
    }

    public void setCommand(String str) {
        this.a = str;
    }

    public void setSampleRate(int i) {
        this.d = i;
    }

    public void setSourceLanguage(String str) {
        this.b = str;
    }

    public void setSpeechProvider(String str) {
        this.e = str;
    }

    public void setVoiceSpeed(float f) {
        this.f = f;
    }
}
