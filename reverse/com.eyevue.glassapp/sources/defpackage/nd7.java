package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public interface nd7 {
    void changeCommunicationWay(int i, int i2, qc7<Integer> qc7Var);

    void enterUpdateMode(qc7<Integer> qc7Var);

    void exitUpdateMode(qc7<Integer> qc7Var);

    void inquiryDeviceCanOTA(byte[] bArr, qc7<Integer> qc7Var);

    void queryUpdateResult(qc7<Integer> qc7Var);

    void readUpgradeFileFlag(qc7<ci5> qc7Var);

    void rebootDevice(qc7<Boolean> qc7Var);

    <T extends sb2<? extends ar0, ? extends nc2>> void sendCommandResponse(T t);

    <T extends sb2<? extends ar0, ? extends nc2>> void sendCommandResponse(T t, vb2<T> vb2Var);

    void stopADVInfo(qc7<Boolean> qc7Var);
}
