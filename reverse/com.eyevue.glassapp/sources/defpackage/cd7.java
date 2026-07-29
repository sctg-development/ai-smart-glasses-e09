package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class cd7 extends ecd {

    public static class a {
        public static cd7 a = new cd7();

        private a() {
        }
    }

    public static cd7 getInst() {
        return a.a;
    }

    public void initPcmRecorder(i5c.d dVar, j5c.a aVar) {
        ecd.getInst().init(ecd.genFrom(dVar), ecd.genFrom(aVar));
    }

    public void pausePlay() {
        bxe.getInst().pause();
    }

    public void playerInit(String str, axe.c cVar) {
        bxe.getInst().init(str, cVar);
    }

    public void startPcmPlay() {
        bxe.getInst().play();
    }

    public void stopPlay() {
        bxe.getInst().stop();
    }

    public void playerInit(byte[] bArr, axe.c cVar) {
        bxe.getInst().init(bArr, cVar);
    }
}
