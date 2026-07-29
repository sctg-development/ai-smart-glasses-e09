package defpackage;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface sda {
    public static final sda a = new a();

    public class a implements sda {
        @Override // defpackage.sda
        public rda createDecoder(androidx.media3.common.a aVar) {
            String str = aVar.o;
            if (str != null) {
                switch (str) {
                    case "application/vnd.dvb.ait":
                        return new f30();
                    case "application/x-icy":
                        return new be7();
                    case "application/id3":
                        return new fe7();
                    case "application/x-emsg":
                        return new ey4();
                    case "application/x-scte35":
                        return new sbf();
                }
            }
            throw new IllegalArgumentException("Attempted to create decoder for unsupported MIME type: " + str);
        }

        @Override // defpackage.sda
        public boolean supportsFormat(androidx.media3.common.a aVar) {
            String str = aVar.o;
            return hfa.y0.equals(str) || hfa.N0.equals(str) || hfa.J0.equals(str) || hfa.Q0.equals(str) || hfa.R0.equals(str);
        }
    }

    rda createDecoder(androidx.media3.common.a aVar);

    boolean supportsFormat(androidx.media3.common.a aVar);
}
