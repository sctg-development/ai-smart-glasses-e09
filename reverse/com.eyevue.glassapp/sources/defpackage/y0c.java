package defpackage;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public interface y0c<MessageType> {
    MessageType parseDelimitedFrom(InputStream input) throws j18;

    MessageType parseDelimitedFrom(InputStream input, r75 extensionRegistry) throws j18;

    MessageType parseFrom(InputStream input) throws j18;

    MessageType parseFrom(InputStream input, r75 extensionRegistry) throws j18;

    MessageType parseFrom(ByteBuffer data) throws j18;

    MessageType parseFrom(ByteBuffer data, r75 extensionRegistry) throws j18;

    MessageType parseFrom(o42 input) throws j18;

    MessageType parseFrom(o42 input, r75 extensionRegistry) throws j18;

    MessageType parseFrom(ui1 data) throws j18;

    MessageType parseFrom(ui1 data, r75 extensionRegistry) throws j18;

    MessageType parseFrom(byte[] data) throws j18;

    MessageType parseFrom(byte[] data, int off, int len) throws j18;

    MessageType parseFrom(byte[] data, int off, int len, r75 extensionRegistry) throws j18;

    MessageType parseFrom(byte[] data, r75 extensionRegistry) throws j18;

    MessageType parsePartialDelimitedFrom(InputStream input) throws j18;

    MessageType parsePartialDelimitedFrom(InputStream input, r75 extensionRegistry) throws j18;

    MessageType parsePartialFrom(InputStream input) throws j18;

    MessageType parsePartialFrom(InputStream input, r75 extensionRegistry) throws j18;

    MessageType parsePartialFrom(o42 input) throws j18;

    MessageType parsePartialFrom(o42 input, r75 extensionRegistry) throws j18;

    MessageType parsePartialFrom(ui1 data) throws j18;

    MessageType parsePartialFrom(ui1 data, r75 extensionRegistry) throws j18;

    MessageType parsePartialFrom(byte[] data) throws j18;

    MessageType parsePartialFrom(byte[] data, int off, int len) throws j18;

    MessageType parsePartialFrom(byte[] data, int off, int len, r75 extensionRegistry) throws j18;

    MessageType parsePartialFrom(byte[] data, r75 extensionRegistry) throws j18;
}
