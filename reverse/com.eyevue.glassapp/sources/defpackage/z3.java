package defpackage;

import defpackage.lca;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
public abstract class z3<MessageType extends lca> implements z0c<MessageType> {
    public static final q75 a = q75.getEmptyRegistry();

    private MessageType checkMessageInitialized(MessageType message) throws i18 {
        if (message == null || message.isInitialized()) {
            return message;
        }
        throw newUninitializedMessageException(message).asInvalidProtocolBufferException().setUnfinishedMessage(message);
    }

    private m1h newUninitializedMessageException(MessageType message) {
        return message instanceof d3 ? ((d3) message).e() : new m1h(message);
    }

    @Override // defpackage.z0c
    public MessageType parseDelimitedFrom(InputStream inputStream, q75 q75Var) throws i18 {
        return (MessageType) checkMessageInitialized(parsePartialDelimitedFrom(inputStream, q75Var));
    }

    @Override // defpackage.z0c
    public MessageType parsePartialDelimitedFrom(InputStream inputStream, q75 q75Var) throws i18 {
        try {
            int i = inputStream.read();
            if (i == -1) {
                return null;
            }
            return (MessageType) parsePartialFrom((InputStream) new d3.a.C0315a(inputStream, n42.readRawVarint32(i, inputStream)), q75Var);
        } catch (IOException e) {
            throw new i18(e);
        }
    }

    @Override // defpackage.z0c
    public MessageType parseDelimitedFrom(InputStream inputStream) throws i18 {
        return (MessageType) parseDelimitedFrom(inputStream, a);
    }

    @Override // defpackage.z0c
    public MessageType parsePartialDelimitedFrom(InputStream inputStream) throws i18 {
        return (MessageType) parsePartialDelimitedFrom(inputStream, a);
    }

    @Override // defpackage.z0c
    public MessageType parsePartialFrom(n42 input) throws i18 {
        return parsePartialFrom(input, a);
    }

    @Override // defpackage.z0c
    public MessageType parsePartialFrom(vi1 data, q75 extensionRegistry) throws i18 {
        n42 n42VarNewCodedInput = data.newCodedInput();
        MessageType partialFrom = parsePartialFrom(n42VarNewCodedInput, extensionRegistry);
        try {
            n42VarNewCodedInput.checkLastTagWas(0);
            return partialFrom;
        } catch (i18 e) {
            throw e.setUnfinishedMessage(partialFrom);
        }
    }

    @Override // defpackage.z0c
    public MessageType parseFrom(n42 n42Var, q75 q75Var) throws i18 {
        return (MessageType) checkMessageInitialized(parsePartialFrom(n42Var, q75Var));
    }

    @Override // defpackage.z0c
    public MessageType parseFrom(n42 n42Var) throws i18 {
        return (MessageType) parseFrom(n42Var, a);
    }

    @Override // defpackage.z0c
    public MessageType parseFrom(vi1 vi1Var, q75 q75Var) throws i18 {
        return (MessageType) checkMessageInitialized(parsePartialFrom(vi1Var, q75Var));
    }

    @Override // defpackage.z0c
    public MessageType parsePartialFrom(vi1 vi1Var) throws i18 {
        return (MessageType) parsePartialFrom(vi1Var, a);
    }

    @Override // defpackage.z0c
    public MessageType parseFrom(vi1 vi1Var) throws i18 {
        return (MessageType) parseFrom(vi1Var, a);
    }

    @Override // defpackage.z0c
    public MessageType parsePartialFrom(byte[] data, int off, int len, q75 extensionRegistry) throws i18 {
        n42 n42VarNewInstance = n42.newInstance(data, off, len);
        MessageType partialFrom = parsePartialFrom(n42VarNewInstance, extensionRegistry);
        try {
            n42VarNewInstance.checkLastTagWas(0);
            return partialFrom;
        } catch (i18 e) {
            throw e.setUnfinishedMessage(partialFrom);
        }
    }

    @Override // defpackage.z0c
    public MessageType parseFrom(ByteBuffer byteBuffer, q75 q75Var) throws i18 {
        n42 n42VarNewInstance = n42.newInstance(byteBuffer);
        MessageType partialFrom = parsePartialFrom(n42VarNewInstance, q75Var);
        try {
            n42VarNewInstance.checkLastTagWas(0);
            return (MessageType) checkMessageInitialized(partialFrom);
        } catch (i18 e) {
            throw e.setUnfinishedMessage(partialFrom);
        }
    }

    @Override // defpackage.z0c
    public MessageType parsePartialFrom(byte[] bArr, int i, int i2) throws i18 {
        return (MessageType) parsePartialFrom(bArr, i, i2, a);
    }

    @Override // defpackage.z0c
    public MessageType parsePartialFrom(byte[] bArr, q75 q75Var) throws i18 {
        return (MessageType) parsePartialFrom(bArr, 0, bArr.length, q75Var);
    }

    @Override // defpackage.z0c
    public MessageType parseFrom(ByteBuffer byteBuffer) throws i18 {
        return (MessageType) parseFrom(byteBuffer, a);
    }

    @Override // defpackage.z0c
    public MessageType parsePartialFrom(byte[] bArr) throws i18 {
        return (MessageType) parsePartialFrom(bArr, 0, bArr.length, a);
    }

    @Override // defpackage.z0c
    public MessageType parseFrom(byte[] bArr, int i, int i2, q75 q75Var) throws i18 {
        return (MessageType) checkMessageInitialized(parsePartialFrom(bArr, i, i2, q75Var));
    }

    @Override // defpackage.z0c
    public MessageType parsePartialFrom(InputStream input, q75 extensionRegistry) throws i18 {
        n42 n42VarNewInstance = n42.newInstance(input);
        MessageType partialFrom = parsePartialFrom(n42VarNewInstance, extensionRegistry);
        try {
            n42VarNewInstance.checkLastTagWas(0);
            return partialFrom;
        } catch (i18 e) {
            throw e.setUnfinishedMessage(partialFrom);
        }
    }

    @Override // defpackage.z0c
    public MessageType parseFrom(byte[] bArr, int i, int i2) throws i18 {
        return (MessageType) parseFrom(bArr, i, i2, a);
    }

    @Override // defpackage.z0c
    public MessageType parseFrom(byte[] bArr, q75 q75Var) throws i18 {
        return (MessageType) parseFrom(bArr, 0, bArr.length, q75Var);
    }

    @Override // defpackage.z0c
    public MessageType parseFrom(byte[] bArr) throws i18 {
        return (MessageType) parseFrom(bArr, a);
    }

    @Override // defpackage.z0c
    public MessageType parseFrom(InputStream inputStream, q75 q75Var) throws i18 {
        return (MessageType) checkMessageInitialized(parsePartialFrom(inputStream, q75Var));
    }

    @Override // defpackage.z0c
    public MessageType parsePartialFrom(InputStream inputStream) throws i18 {
        return (MessageType) parsePartialFrom(inputStream, a);
    }

    @Override // defpackage.z0c
    public MessageType parseFrom(InputStream inputStream) throws i18 {
        return (MessageType) parseFrom(inputStream, a);
    }
}
