package defpackage;

import android.os.ParcelFileDescriptor;
import androidx.datastore.core.NativeSharedCounter;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class rqe {

    @dza
    public static final a b = new a(null);

    @dza
    public static final NativeSharedCounter c = new NativeSharedCounter();
    public final long a;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private final rqe createCounterFromFd(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
            int fd = parcelFileDescriptor.getFd();
            if (getNativeSharedCounter$datastore_core_release().nativeTruncateFile(fd) != 0) {
                throw new IOException("Failed to truncate counter file");
            }
            long jNativeCreateSharedCounter = getNativeSharedCounter$datastore_core_release().nativeCreateSharedCounter(fd);
            if (jNativeCreateSharedCounter >= 0) {
                return new rqe(jNativeCreateSharedCounter, null);
            }
            throw new IOException("Failed to mmap counter file");
        }

        @dza
        public final rqe create$datastore_core_release(@dza dm6<? extends File> dm6Var) throws Throwable {
            ParcelFileDescriptor parcelFileDescriptorOpen;
            t08.checkNotNullParameter(dm6Var, "produceFile");
            try {
                parcelFileDescriptorOpen = ParcelFileDescriptor.open(dm6Var.invoke(), 939524096);
                try {
                    rqe rqeVarCreateCounterFromFd = createCounterFromFd(parcelFileDescriptorOpen);
                    if (parcelFileDescriptorOpen != null) {
                        parcelFileDescriptorOpen.close();
                    }
                    return rqeVarCreateCounterFromFd;
                } catch (Throwable th) {
                    th = th;
                    if (parcelFileDescriptorOpen != null) {
                        parcelFileDescriptorOpen.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                parcelFileDescriptorOpen = null;
            }
        }

        @dza
        public final NativeSharedCounter getNativeSharedCounter$datastore_core_release() {
            return rqe.c;
        }

        public final void loadLib() {
            System.loadLibrary("datastore_shared_counter");
        }

        private a() {
        }
    }

    public /* synthetic */ rqe(long j, oo3 oo3Var) {
        this(j);
    }

    public final int getValue() {
        return c.nativeGetCounterValue(this.a);
    }

    public final int incrementAndGetValue() {
        return c.nativeIncrementAndGetCounterValue(this.a);
    }

    private rqe(long j) {
        this.a = j;
    }
}
