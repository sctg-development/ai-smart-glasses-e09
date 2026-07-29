package okhttp3;

import com.arthenica.ffmpegkit.MediaInformation;
import defpackage.bkd;
import defpackage.dza;
import defpackage.fb8;
import defpackage.gb8;
import defpackage.jqe;
import defpackage.k1b;
import defpackage.oo3;
import defpackage.qz3;
import defpackage.t08;
import defpackage.uz3;
import java.io.EOFException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSink;

/* JADX INFO: loaded from: classes7.dex */
public final class FormBody extends RequestBody {

    @dza
    private final List<String> encodedNames;

    @dza
    private final List<String> encodedValues;

    @dza
    public static final Companion Companion = new Companion(null);

    @dza
    private static final MediaType CONTENT_TYPE = MediaType.Companion.get(jqe.k);

    public static final class Builder {

        @k1b
        private final Charset charset;

        @dza
        private final List<String> names;

        @dza
        private final List<String> values;

        /* JADX WARN: Multi-variable type inference failed */
        @gb8
        public Builder() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @dza
        public final Builder add(@dza String str, @dza String str2) {
            t08.checkNotNullParameter(str, "name");
            t08.checkNotNullParameter(str2, "value");
            List<String> list = this.names;
            HttpUrl.Companion companion = HttpUrl.Companion;
            list.add(HttpUrl.Companion.canonicalize$okhttp$default(companion, str, 0, 0, HttpUrl.FORM_ENCODE_SET, false, false, true, false, this.charset, 91, null));
            this.values.add(HttpUrl.Companion.canonicalize$okhttp$default(companion, str2, 0, 0, HttpUrl.FORM_ENCODE_SET, false, false, true, false, this.charset, 91, null));
            return this;
        }

        @dza
        public final Builder addEncoded(@dza String str, @dza String str2) {
            t08.checkNotNullParameter(str, "name");
            t08.checkNotNullParameter(str2, "value");
            List<String> list = this.names;
            HttpUrl.Companion companion = HttpUrl.Companion;
            list.add(HttpUrl.Companion.canonicalize$okhttp$default(companion, str, 0, 0, HttpUrl.FORM_ENCODE_SET, true, false, true, false, this.charset, 83, null));
            this.values.add(HttpUrl.Companion.canonicalize$okhttp$default(companion, str2, 0, 0, HttpUrl.FORM_ENCODE_SET, true, false, true, false, this.charset, 83, null));
            return this;
        }

        @dza
        public final FormBody build() {
            return new FormBody(this.names, this.values);
        }

        @gb8
        public Builder(@k1b Charset charset) {
            this.charset = charset;
            this.names = new ArrayList();
            this.values = new ArrayList();
        }

        public /* synthetic */ Builder(Charset charset, int i, oo3 oo3Var) {
            this((i & 1) != 0 ? null : charset);
        }
    }

    public static final class Companion {
        public /* synthetic */ Companion(oo3 oo3Var) {
            this();
        }

        private Companion() {
        }
    }

    public FormBody(@dza List<String> list, @dza List<String> list2) {
        t08.checkNotNullParameter(list, "encodedNames");
        t08.checkNotNullParameter(list2, "encodedValues");
        this.encodedNames = Util.toImmutableList(list);
        this.encodedValues = Util.toImmutableList(list2);
    }

    private final long writeOrCountBytes(BufferedSink bufferedSink, boolean z) throws EOFException {
        Buffer buffer;
        if (z) {
            buffer = new Buffer();
        } else {
            t08.checkNotNull(bufferedSink);
            buffer = bufferedSink.getBuffer();
        }
        int size = this.encodedNames.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            if (i > 0) {
                buffer.writeByte(38);
            }
            buffer.writeUtf8(this.encodedNames.get(i));
            buffer.writeByte(61);
            buffer.writeUtf8(this.encodedValues.get(i));
            i = i2;
        }
        if (!z) {
            return 0L;
        }
        long size2 = buffer.size();
        buffer.clear();
        return size2;
    }

    @fb8(name = "-deprecated_size")
    @qz3(level = uz3.ERROR, message = "moved to val", replaceWith = @bkd(expression = MediaInformation.KEY_SIZE, imports = {}))
    /* JADX INFO: renamed from: -deprecated_size, reason: not valid java name */
    public final int m3651deprecated_size() {
        return size();
    }

    @Override // okhttp3.RequestBody
    public long contentLength() {
        return writeOrCountBytes(null, true);
    }

    @Override // okhttp3.RequestBody
    @dza
    public MediaType contentType() {
        return CONTENT_TYPE;
    }

    @dza
    public final String encodedName(int i) {
        return this.encodedNames.get(i);
    }

    @dza
    public final String encodedValue(int i) {
        return this.encodedValues.get(i);
    }

    @dza
    public final String name(int i) {
        return HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, encodedName(i), 0, 0, true, 3, null);
    }

    @fb8(name = MediaInformation.KEY_SIZE)
    public final int size() {
        return this.encodedNames.size();
    }

    @dza
    public final String value(int i) {
        return HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, encodedValue(i), 0, 0, true, 3, null);
    }

    @Override // okhttp3.RequestBody
    public void writeTo(@dza BufferedSink bufferedSink) throws IOException {
        t08.checkNotNullParameter(bufferedSink, "sink");
        writeOrCountBytes(bufferedSink, false);
    }
}
