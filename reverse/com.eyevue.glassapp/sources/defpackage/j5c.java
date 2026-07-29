package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class j5c extends i5c {

    public interface a {
        void onDecibel(int i);

        void onError(dbf dbfVar);

        void onRecordBuffer(byte[] bArr, int i, int i2);

        void onRecordReleased();

        void onRecordStarted(boolean z);
    }

    public j5c(i5c.d dVar, a aVar) {
        super(dVar, aVar);
    }
}
