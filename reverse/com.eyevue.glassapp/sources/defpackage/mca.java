package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public interface mca extends nca {

    public interface a extends nca, Cloneable {
        mca build();

        mca buildPartial();

        @wn1
        a clear();

        /* JADX INFO: renamed from: clone */
        a mo1519clone();

        boolean mergeDelimitedFrom(InputStream input) throws IOException;

        boolean mergeDelimitedFrom(InputStream input, r75 extensionRegistry) throws IOException;

        @wn1
        a mergeFrom(InputStream input) throws IOException;

        @wn1
        a mergeFrom(InputStream input, r75 extensionRegistry) throws IOException;

        @wn1
        a mergeFrom(mca other);

        @wn1
        a mergeFrom(o42 input) throws IOException;

        @wn1
        a mergeFrom(o42 input, r75 extensionRegistry) throws IOException;

        @wn1
        a mergeFrom(ui1 data) throws j18;

        @wn1
        a mergeFrom(ui1 data, r75 extensionRegistry) throws j18;

        @wn1
        a mergeFrom(byte[] data) throws j18;

        @wn1
        a mergeFrom(byte[] data, int off, int len) throws j18;

        @wn1
        a mergeFrom(byte[] data, int off, int len, r75 extensionRegistry) throws j18;

        @wn1
        a mergeFrom(byte[] data, r75 extensionRegistry) throws j18;
    }

    y0c<? extends mca> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    byte[] toByteArray();

    ui1 toByteString();

    void writeDelimitedTo(OutputStream output) throws IOException;

    void writeTo(OutputStream output) throws IOException;

    void writeTo(s42 output) throws IOException;
}
