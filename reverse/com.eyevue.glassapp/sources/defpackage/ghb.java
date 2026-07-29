package defpackage;

/* JADX INFO: loaded from: classes6.dex */
@ev4(tableName = "offline_language_pack")
public class ghb {
    public String a;
    public String b;
    public String c;
    public String d;
    public long e;
    public long f;
    public a g = a.NOT_DOWNLOADED;
    public String h;

    public enum a {
        NOT_DOWNLOADED,
        WAITING,
        DOWNLOADING,
        DOWNLOADED,
        DOWNLOAD_FAILED,
        PARSE_FAILED
    }

    public String getDownloadUrl() {
        return this.c;
    }

    public long getDownloadedSize() {
        return this.f;
    }

    public String getErrorMessage() {
        return this.h;
    }

    public String getId() {
        return this.a;
    }

    public String getLocalPath() {
        return this.d;
    }

    public String getName() {
        return this.b;
    }

    public a getState() {
        return this.g;
    }

    public long getTotalSize() {
        return this.e;
    }

    public void setDownloadUrl(String downloadUrl) {
        this.c = downloadUrl;
    }

    public void setDownloadedSize(long downloadedSize) {
        this.f = downloadedSize;
    }

    public void setErrorMessage(String errorMessage) {
        this.h = errorMessage;
    }

    public void setId(String id) {
        this.a = id;
    }

    public void setLocalPath(String localPath) {
        this.d = localPath;
    }

    public void setName(String name) {
        this.b = name;
    }

    public void setState(a state) {
        this.g = state;
    }

    public void setTotalSize(long totalSize) {
        this.e = totalSize;
    }

    public String toString() {
        return "LanguagePack{id='" + this.a + "', name='" + this.b + "', downloadUrl='" + this.c + "', localPath='" + this.d + "', totalSize=" + this.e + ", downloadedSize=" + this.f + ", state=" + this.g + ", errorMessage='" + this.h + "'}";
    }
}
