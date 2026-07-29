package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public interface bd7 {
    boolean acceptProvidedExtensionAsClient(String str);

    boolean acceptProvidedExtensionAsServer(String str);

    bd7 copyInstance();

    void decodeFrame(jj6 jj6Var) throws b18;

    void encodeFrame(jj6 jj6Var);

    String getProvidedExtensionAsClient();

    String getProvidedExtensionAsServer();

    void isFrameValid(jj6 jj6Var) throws b18;

    void reset();

    String toString();
}
