package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public interface zh5 {
    void closeLogFile();

    void deleteLogFile();

    @l1b
    byte[] getLogAsBytes();

    @l1b
    String getLogAsString();

    void writeToLog(long j, String str);
}
