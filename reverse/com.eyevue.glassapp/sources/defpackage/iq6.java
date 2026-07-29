package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public class iq6 {
    public static byte[] generate16kMono16bitSilence() {
        byte[] bArr = new byte[(int) (((double) 16000) * 0.2d * ((double) 1) * ((double) 2))];
        Arrays.fill(bArr, (byte) 0);
        return bArr;
    }
}
