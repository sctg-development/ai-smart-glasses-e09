package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface r85 {
    public static final r85 w = new a();

    public class a implements r85 {
        @Override // defpackage.r85
        public void endTracks() {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.r85
        public void seekMap(lbe lbeVar) {
            throw new UnsupportedOperationException();
        }

        @Override // defpackage.r85
        public rgg track(int i, int i2) {
            throw new UnsupportedOperationException();
        }
    }

    void endTracks();

    void seekMap(lbe lbeVar);

    rgg track(int i, int i2);
}
