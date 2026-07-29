package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public interface p67 {

    public enum a {
        NONE(0),
        SDK(1),
        GLOBAL(2),
        COMBINED(3);

        public final int a;

        a(int i) {
            this.a = i;
        }

        public int getCode() {
            return this.a;
        }
    }

    @kya
    a getHeartBeatCode(@kya String str);
}
