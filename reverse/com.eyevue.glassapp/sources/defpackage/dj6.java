package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import okio.BufferedSource;
import okio.ByteString;

/* JADX INFO: loaded from: classes6.dex */
public interface dj6 extends Closeable {

    public interface a {
        void ackSettings();

        void alternateService(int i, String str, ByteString byteString, String str2, int i2, long j);

        void data(boolean z, int i, BufferedSource bufferedSource, int i2, int i3) throws IOException;

        void goAway(int i, rw4 rw4Var, ByteString byteString);

        void headers(boolean z, boolean z2, int i, int i2, List<w57> list, d67 d67Var);

        void ping(boolean z, int i, int i2);

        void priority(int i, int i2, int i3, boolean z);

        void pushPromise(int i, int i2, List<w57> list) throws IOException;

        void rstStream(int i, rw4 rw4Var);

        void settings(boolean z, aoe aoeVar);

        void windowUpdate(int i, long j);
    }

    boolean nextFrame(a aVar) throws IOException;

    void readConnectionPreface() throws IOException;
}
