package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class rlg {
    public kxd a;

    public static class b {
        public static final String a = "SP_KEY_AI_CHAT_SAVE_DATA";
    }

    public static class c {
        public static final rlg a = new rlg();

        private c() {
        }
    }

    public static rlg getInstance() {
        return c.a;
    }

    public String getString(String key) {
        return this.a.getString(key);
    }

    public void putString(String key, String value) {
        this.a.putString(key, value);
    }

    private rlg() {
        this.a = kxd.getInstance();
    }
}
