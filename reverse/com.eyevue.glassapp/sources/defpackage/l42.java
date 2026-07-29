package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes6.dex */
@h55("https://github.com/grpc/grpc-java/issues/1704")
public interface l42 extends mo2, fk3 {

    public static final class a implements l42 {
        @Override // defpackage.mo2
        public OutputStream compress(OutputStream outputStream) throws IOException {
            return new GZIPOutputStream(outputStream);
        }

        @Override // defpackage.fk3
        public InputStream decompress(InputStream inputStream) throws IOException {
            return new GZIPInputStream(inputStream);
        }

        @Override // defpackage.mo2, defpackage.fk3
        public String getMessageEncoding() {
            return "gzip";
        }
    }

    public static final class b implements l42 {
        public static final l42 a = new b();

        private b() {
        }

        @Override // defpackage.mo2
        public OutputStream compress(OutputStream outputStream) {
            return outputStream;
        }

        @Override // defpackage.fk3
        public InputStream decompress(InputStream inputStream) {
            return inputStream;
        }

        @Override // defpackage.mo2, defpackage.fk3
        public String getMessageEncoding() {
            return "identity";
        }
    }
}
