package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class ce4 {
    public String a;
    public String b;
    public int c;
    public String d;
    public String e;
    public String f;
    public of4 g = of4.NOT_START;

    public of4 getDownloadStatus() {
        return this.g;
    }

    public String getName() {
        return this.b;
    }

    public int getProgress() {
        return this.c;
    }

    public String getResourceCode() {
        return this.e;
    }

    public String getSize() {
        return this.f;
    }

    public String getTaskId() {
        return this.a;
    }

    public String getUrl() {
        return this.d;
    }

    public void setDownloadStatus(of4 of4Var) {
        this.g = of4Var;
    }

    public void setName(String str) {
        this.b = str;
    }

    public void setProgress(int i) {
        this.c = i;
    }

    public void setResourceCode(String str) {
        this.e = str;
    }

    public void setSize(String str) {
        this.f = str;
    }

    public void setTaskId(String str) {
        this.a = str;
    }

    public void setUrl(String str) {
        this.d = str;
    }

    public String toString() {
        return "DownloadBean{taskId='" + this.a + "', name='" + this.b + "', progress=" + this.c + ", url='" + this.d + "', resourceCode='" + this.e + "', downloadStatus=" + this.g + '}';
    }
}
