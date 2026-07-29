package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@iug({kca.class})
@ev4(tableName = "transMachineRecord")
public class tkg {

    @jtc(autoGenerate = true)
    public long a;
    public String b;
    public String c;
    public long d;
    public String e;
    public String f;
    public String g;
    public String h;
    public long i;

    public tkg() {
    }

    public String getDate() {
        return this.c;
    }

    public long getDuration() {
        return this.i;
    }

    public long getId() {
        return this.a;
    }

    public List<nkg> getMessageList() {
        return kca.toMessageList(this.h);
    }

    public String getMessageListJson() {
        return this.h;
    }

    public String getName() {
        return this.b;
    }

    public String getSourcePcmPath() {
        return this.e;
    }

    public String getSourceVoicePath() {
        return this.f;
    }

    public long getTime() {
        return this.d;
    }

    public String getTransVoicePath() {
        return this.g;
    }

    public void setDate(String date) {
        this.c = date;
    }

    public void setDuration(long duration) {
        this.i = duration;
    }

    public void setId(long id) {
        this.a = id;
    }

    public void setMessageList(List<nkg> messageList) {
        this.h = kca.fromMessageList(messageList);
    }

    public void setMessageListJson(String messageListJson) {
        this.h = messageListJson;
    }

    public void setName(String name) {
        this.b = name;
    }

    public void setSourcePcmPath(String sourcePcmPath) {
        this.e = sourcePcmPath;
    }

    public void setSourceVoicePath(String sourceVoicePath) {
        this.f = sourceVoicePath;
    }

    public void setTime(long time) {
        this.d = time;
    }

    public void setTransVoicePath(String transVoicePath) {
        this.g = transVoicePath;
    }

    @ue7
    public tkg(String name, String date, long time, String sourceVoicePath) {
        this.b = name;
        this.c = date;
        this.d = time;
        this.f = sourceVoicePath;
    }
}
