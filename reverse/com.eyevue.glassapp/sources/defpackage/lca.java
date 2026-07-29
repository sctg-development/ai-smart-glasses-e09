package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public interface lca extends oca {

    public interface a extends oca, Cloneable {
        lca build();

        lca buildPartial();

        @xn1
        a clear();

        /* JADX INFO: renamed from: clone */
        a mo1213clone();

        boolean mergeDelimitedFrom(InputStream input) throws IOException;

        boolean mergeDelimitedFrom(InputStream input, q75 extensionRegistry) throws IOException;

        @xn1
        a mergeFrom(InputStream input) throws IOException;

        @xn1
        a mergeFrom(InputStream input, q75 extensionRegistry) throws IOException;

        @xn1
        a mergeFrom(lca other);

        @xn1
        a mergeFrom(n42 input) throws IOException;

        @xn1
        a mergeFrom(n42 input, q75 extensionRegistry) throws IOException;

        @xn1
        a mergeFrom(vi1 data) throws i18;

        @xn1
        a mergeFrom(vi1 data, q75 extensionRegistry) throws i18;

        @xn1
        a mergeFrom(byte[] data) throws i18;

        @xn1
        a mergeFrom(byte[] data, int off, int len) throws i18;

        @xn1
        a mergeFrom(byte[] data, int off, int len, q75 extensionRegistry) throws i18;

        @xn1
        a mergeFrom(byte[] data, q75 extensionRegistry) throws i18;
    }

    z0c<? extends lca> getParserForType();

    int getSerializedSize();

    a newBuilderForType();

    a toBuilder();

    byte[] toByteArray();

    vi1 toByteString();

    void writeDelimitedTo(OutputStream output) throws IOException;

    void writeTo(OutputStream output) throws IOException;

    void writeTo(r42 output) throws IOException;
}
