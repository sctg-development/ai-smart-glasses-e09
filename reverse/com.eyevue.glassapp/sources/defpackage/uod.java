package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@g17
@i48
@tp4
public final class uod {

    public class a implements nt8<List<String>> {
        public final List<String> a = dy8.newArrayList();

        @Override // defpackage.nt8
        public boolean processLine(String line) {
            this.a.add(line);
            return true;
        }

        @Override // defpackage.nt8
        public List<String> getResult() {
            return this.a;
        }
    }

    public static final class b extends qi1 {
        public final URL a;

        public /* synthetic */ b(URL url, a aVar) {
            this(url);
        }

        @Override // defpackage.qi1
        public InputStream openStream() throws IOException {
            return this.a.openStream();
        }

        public String toString() {
            return "Resources.asByteSource(" + this.a + wja.d;
        }

        private b(URL url) {
            this.a = (URL) bqc.checkNotNull(url);
        }
    }

    private uod() {
    }

    public static qi1 asByteSource(URL url) {
        return new b(url, null);
    }

    public static du1 asCharSource(URL url, Charset charset) {
        return asByteSource(url).asCharSource(charset);
    }

    public static void copy(URL from, OutputStream to) throws IOException {
        asByteSource(from).copyTo(to);
    }

    @vn1
    public static URL getResource(String resourceName) {
        URL resource = ((ClassLoader) tia.firstNonNull(Thread.currentThread().getContextClassLoader(), uod.class.getClassLoader())).getResource(resourceName);
        bqc.checkArgument(resource != null, "resource %s not found.", resourceName);
        return resource;
    }

    @vn1
    @qzb
    public static <T> T readLines(URL url, Charset charset, nt8<T> nt8Var) throws IOException {
        return (T) asCharSource(url, charset).readLines(nt8Var);
    }

    public static byte[] toByteArray(URL url) throws IOException {
        return asByteSource(url).read();
    }

    public static String toString(URL url, Charset charset) throws IOException {
        return asCharSource(url, charset).read();
    }

    public static List<String> readLines(URL url, Charset charset) throws IOException {
        return (List) readLines(url, charset, new a());
    }

    @vn1
    public static URL getResource(Class<?> contextClass, String resourceName) {
        URL resource = contextClass.getResource(resourceName);
        bqc.checkArgument(resource != null, "resource %s relative to %s not found.", resourceName, contextClass.getName());
        return resource;
    }
}
