package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public interface ed9 {
    long getNativeLogHandler();

    void mmkvLog(fd9 fd9Var, String str, int i, String str2, String str3);

    hd9 onMMKVCRCCheckFail(String str);

    hd9 onMMKVFileLengthError(String str);

    boolean wantLogRedirecting();
}
