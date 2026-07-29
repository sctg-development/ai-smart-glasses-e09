package defpackage;

import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public interface z0c<MessageType> {
    MessageType parseDelimitedFrom(InputStream input) throws i18;

    MessageType parseDelimitedFrom(InputStream input, q75 extensionRegistry) throws i18;

    MessageType parseFrom(InputStream input) throws i18;

    MessageType parseFrom(InputStream input, q75 extensionRegistry) throws i18;

    MessageType parseFrom(ByteBuffer data) throws i18;

    MessageType parseFrom(ByteBuffer data, q75 extensionRegistry) throws i18;

    MessageType parseFrom(n42 input) throws i18;

    MessageType parseFrom(n42 input, q75 extensionRegistry) throws i18;

    MessageType parseFrom(vi1 data) throws i18;

    MessageType parseFrom(vi1 data, q75 extensionRegistry) throws i18;

    MessageType parseFrom(byte[] data) throws i18;

    MessageType parseFrom(byte[] data, int off, int len) throws i18;

    MessageType parseFrom(byte[] data, int off, int len, q75 extensionRegistry) throws i18;

    MessageType parseFrom(byte[] data, q75 extensionRegistry) throws i18;

    MessageType parsePartialDelimitedFrom(InputStream input) throws i18;

    MessageType parsePartialDelimitedFrom(InputStream input, q75 extensionRegistry) throws i18;

    MessageType parsePartialFrom(InputStream input) throws i18;

    MessageType parsePartialFrom(InputStream input, q75 extensionRegistry) throws i18;

    MessageType parsePartialFrom(n42 input) throws i18;

    MessageType parsePartialFrom(n42 input, q75 extensionRegistry) throws i18;

    MessageType parsePartialFrom(vi1 data) throws i18;

    MessageType parsePartialFrom(vi1 data, q75 extensionRegistry) throws i18;

    MessageType parsePartialFrom(byte[] data) throws i18;

    MessageType parsePartialFrom(byte[] data, int off, int len) throws i18;

    MessageType parsePartialFrom(byte[] data, int off, int len, q75 extensionRegistry) throws i18;

    MessageType parsePartialFrom(byte[] data, q75 extensionRegistry) throws i18;
}
