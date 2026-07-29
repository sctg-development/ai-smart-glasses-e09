package defpackage;

/* JADX INFO: loaded from: classes7.dex */
@r88
public interface hy7 {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        private a() {
        }

        public final void doWriteEscaping(@dza String str, @dza an6<? super String, ? super Integer, ? super Integer, u1h> an6Var) {
            t08.checkNotNullParameter(str, "text");
            t08.checkNotNullParameter(an6Var, "writeImpl");
            int length = str.length();
            int i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                char cCharAt = str.charAt(i2);
                if (cCharAt < rkf.getESCAPE_STRINGS().length && rkf.getESCAPE_STRINGS()[cCharAt] != null) {
                    an6Var.invoke(str, Integer.valueOf(i), Integer.valueOf(i2));
                    String str2 = rkf.getESCAPE_STRINGS()[cCharAt];
                    t08.checkNotNull(str2);
                    an6Var.invoke(str2, 0, Integer.valueOf(str2.length()));
                    i = i2 + 1;
                }
            }
            an6Var.invoke(str, Integer.valueOf(i), Integer.valueOf(str.length()));
        }
    }

    void release();

    void write(@dza String str);

    void writeChar(char c);

    void writeLong(long j);

    void writeQuoted(@dza String str);
}
