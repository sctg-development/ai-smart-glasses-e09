package defpackage;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.Priority;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class xh5<Data> implements jga<File, Data> {
    public static final String b = "FileLoader";
    public final d<Data> a;

    public static class a<Data> implements kga<File, Data> {
        public final d<Data> a;

        public a(d<Data> dVar) {
            this.a = dVar;
        }

        @Override // defpackage.kga
        @kya
        public final jga<File, Data> build(@kya dma dmaVar) {
            return new xh5(this.a);
        }

        @Override // defpackage.kga
        public final void teardown() {
        }
    }

    public static class b extends a<ParcelFileDescriptor> {

        public class a implements d<ParcelFileDescriptor> {
            @Override // xh5.d
            public Class<ParcelFileDescriptor> getDataClass() {
                return ParcelFileDescriptor.class;
            }

            @Override // xh5.d
            public void close(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // xh5.d
            public ParcelFileDescriptor open(File file) throws FileNotFoundException {
                return ParcelFileDescriptor.open(file, 268435456);
            }
        }

        public b() {
            super(new a());
        }
    }

    public static final class c<Data> implements lf3<Data> {
        public final File a;
        public final d<Data> b;
        public Data c;

        public c(File file, d<Data> dVar) {
            this.a = file;
            this.b = dVar;
        }

        @Override // defpackage.lf3
        public void cancel() {
        }

        @Override // defpackage.lf3
        public void cleanup() {
            Data data = this.c;
            if (data != null) {
                try {
                    this.b.close(data);
                } catch (IOException unused) {
                }
            }
        }

        @Override // defpackage.lf3
        @kya
        public Class<Data> getDataClass() {
            return this.b.getDataClass();
        }

        @Override // defpackage.lf3
        @kya
        public ig3 getDataSource() {
            return ig3.LOCAL;
        }

        /* JADX WARN: Type inference failed for: r3v3, types: [Data, java.lang.Object] */
        @Override // defpackage.lf3
        public void loadData(@kya Priority priority, @kya lf3.a<? super Data> aVar) {
            try {
                Data dataOpen = this.b.open(this.a);
                this.c = dataOpen;
                aVar.onDataReady(dataOpen);
            } catch (FileNotFoundException e) {
                Log.isLoggable(xh5.b, 3);
                aVar.onLoadFailed(e);
            }
        }
    }

    public interface d<Data> {
        void close(Data data) throws IOException;

        Class<Data> getDataClass();

        Data open(File file) throws FileNotFoundException;
    }

    public static class e extends a<InputStream> {

        public class a implements d<InputStream> {
            @Override // xh5.d
            public Class<InputStream> getDataClass() {
                return InputStream.class;
            }

            @Override // xh5.d
            public void close(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // xh5.d
            public InputStream open(File file) throws FileNotFoundException {
                return new FileInputStream(file);
            }
        }

        public e() {
            super(new a());
        }
    }

    public xh5(d<Data> dVar) {
        this.a = dVar;
    }

    @Override // defpackage.jga
    public jga.a<Data> buildLoadData(@kya File file, int i, int i2, @kya oqb oqbVar) {
        return new jga.a<>(new h3b(file), new c(file, this.a));
    }

    @Override // defpackage.jga
    public boolean handles(@kya File file) {
        return true;
    }
}
