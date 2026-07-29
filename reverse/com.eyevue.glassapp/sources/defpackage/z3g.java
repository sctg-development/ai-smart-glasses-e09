package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class z3g {

    public class a implements c {
        public final /* synthetic */ vi1 a;

        public a(final vi1 val$input) {
            this.a = val$input;
        }

        @Override // z3g.c
        public byte byteAt(int offset) {
            return this.a.byteAt(offset);
        }

        @Override // z3g.c
        public int size() {
            return this.a.size();
        }
    }

    public class b implements c {
        public final /* synthetic */ byte[] a;

        public b(final byte[] val$input) {
            this.a = val$input;
        }

        @Override // z3g.c
        public byte byteAt(int offset) {
            return this.a[offset];
        }

        @Override // z3g.c
        public int size() {
            return this.a.length;
        }
    }

    public interface c {
        byte byteAt(int offset);

        int size();
    }

    private z3g() {
    }

    public static String a(final vi1 input) {
        return b(new a(input));
    }

    public static String b(c input) {
        StringBuilder sb = new StringBuilder(input.size());
        for (int i = 0; i < input.size(); i++) {
            byte bByteAt = input.byteAt(i);
            if (bByteAt == 34) {
                sb.append("\\\"");
            } else if (bByteAt == 39) {
                sb.append("\\'");
            } else if (bByteAt != 92) {
                switch (bByteAt) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bByteAt < 32 || bByteAt > 126) {
                            sb.append('\\');
                            sb.append((char) (((bByteAt >>> 6) & 3) + 48));
                            sb.append((char) (((bByteAt >>> 3) & 7) + 48));
                            sb.append((char) ((bByteAt & 7) + 48));
                        } else {
                            sb.append((char) bByteAt);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static String c(final byte[] input) {
        return b(new b(input));
    }

    public static String d(String input) {
        return input.replace(kj1.h, "\\\\").replace("\"", "\\\"");
    }

    public static String e(String input) {
        return a(vi1.copyFromUtf8(input));
    }
}
