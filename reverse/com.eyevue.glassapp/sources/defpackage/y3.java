package defpackage;

import defpackage.mca;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public abstract class y3<MessageType extends mca> implements y0c<MessageType> {
    public static final r75 a = r75.getEmptyRegistry();

    private MessageType checkMessageInitialized(MessageType message) throws j18 {
        if (message == null || message.isInitialized()) {
            return message;
        }
        throw newUninitializedMessageException(message).asInvalidProtocolBufferException().setUnfinishedMessage(message);
    }

    private l1h newUninitializedMessageException(MessageType message) {
        return message instanceof e3 ? ((e3) message).f() : new l1h(message);
    }

    @Override // defpackage.y0c
    public MessageType parseDelimitedFrom(InputStream inputStream, r75 r75Var) throws j18 {
        return (MessageType) checkMessageInitialized(parsePartialDelimitedFrom(inputStream, r75Var));
    }

    @Override // defpackage.y0c
    public MessageType parsePartialDelimitedFrom(InputStream inputStream, r75 r75Var) throws j18 {
        try {
            int i = inputStream.read();
            if (i == -1) {
                return null;
            }
            return (MessageType) parsePartialFrom((InputStream) new e3.a.C0330a(inputStream, o42.readRawVarint32(i, inputStream)), r75Var);
        } catch (IOException e) {
            throw new j18(e);
        }
    }

    @Override // defpackage.y0c
    public MessageType parseDelimitedFrom(InputStream inputStream) throws j18 {
        return (MessageType) parseDelimitedFrom(inputStream, a);
    }

    @Override // defpackage.y0c
    public MessageType parsePartialDelimitedFrom(InputStream inputStream) throws j18 {
        return (MessageType) parsePartialDelimitedFrom(inputStream, a);
    }

    @Override // defpackage.y0c
    public MessageType parsePartialFrom(o42 input) throws j18 {
        return parsePartialFrom(input, a);
    }

    @Override // defpackage.y0c
    public MessageType parsePartialFrom(ui1 data, r75 extensionRegistry) throws j18 {
        o42 o42VarNewCodedInput = data.newCodedInput();
        MessageType partialFrom = parsePartialFrom(o42VarNewCodedInput, extensionRegistry);
        try {
            o42VarNewCodedInput.checkLastTagWas(0);
            return partialFrom;
        } catch (j18 e) {
            throw e.setUnfinishedMessage(partialFrom);
        }
    }

    @Override // defpackage.y0c
    public MessageType parseFrom(o42 o42Var, r75 r75Var) throws j18 {
        return (MessageType) checkMessageInitialized(parsePartialFrom(o42Var, r75Var));
    }

    @Override // defpackage.y0c
    public MessageType parseFrom(o42 o42Var) throws j18 {
        return (MessageType) parseFrom(o42Var, a);
    }

    @Override // defpackage.y0c
    public MessageType parseFrom(ui1 ui1Var, r75 r75Var) throws j18 {
        return (MessageType) checkMessageInitialized(parsePartialFrom(ui1Var, r75Var));
    }

    @Override // defpackage.y0c
    public MessageType parsePartialFrom(ui1 ui1Var) throws j18 {
        return (MessageType) parsePartialFrom(ui1Var, a);
    }

    @Override // defpackage.y0c
    public MessageType parseFrom(ui1 ui1Var) throws j18 {
        return (MessageType) parseFrom(ui1Var, a);
    }

    @Override // defpackage.y0c
    public MessageType parsePartialFrom(byte[] data, int off, int len, r75 extensionRegistry) throws j18 {
        o42 o42VarNewInstance = o42.newInstance(data, off, len);
        MessageType partialFrom = parsePartialFrom(o42VarNewInstance, extensionRegistry);
        try {
            o42VarNewInstance.checkLastTagWas(0);
            return partialFrom;
        } catch (j18 e) {
            throw e.setUnfinishedMessage(partialFrom);
        }
    }

    @Override // defpackage.y0c
    public MessageType parseFrom(ByteBuffer byteBuffer, r75 r75Var) throws j18 {
        o42 o42VarNewInstance = o42.newInstance(byteBuffer);
        MessageType partialFrom = parsePartialFrom(o42VarNewInstance, r75Var);
        try {
            o42VarNewInstance.checkLastTagWas(0);
            return (MessageType) checkMessageInitialized(partialFrom);
        } catch (j18 e) {
            throw e.setUnfinishedMessage(partialFrom);
        }
    }

    @Override // defpackage.y0c
    public MessageType parsePartialFrom(byte[] bArr, int i, int i2) throws j18 {
        return (MessageType) parsePartialFrom(bArr, i, i2, a);
    }

    @Override // defpackage.y0c
    public MessageType parsePartialFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (MessageType) parsePartialFrom(bArr, 0, bArr.length, r75Var);
    }

    @Override // defpackage.y0c
    public MessageType parseFrom(ByteBuffer byteBuffer) throws j18 {
        return (MessageType) parseFrom(byteBuffer, a);
    }

    @Override // defpackage.y0c
    public MessageType parsePartialFrom(byte[] bArr) throws j18 {
        return (MessageType) parsePartialFrom(bArr, 0, bArr.length, a);
    }

    @Override // defpackage.y0c
    public MessageType parseFrom(byte[] bArr, int i, int i2, r75 r75Var) throws j18 {
        return (MessageType) checkMessageInitialized(parsePartialFrom(bArr, i, i2, r75Var));
    }

    @Override // defpackage.y0c
    public MessageType parsePartialFrom(InputStream input, r75 extensionRegistry) throws j18 {
        o42 o42VarNewInstance = o42.newInstance(input);
        MessageType partialFrom = parsePartialFrom(o42VarNewInstance, extensionRegistry);
        try {
            o42VarNewInstance.checkLastTagWas(0);
            return partialFrom;
        } catch (j18 e) {
            throw e.setUnfinishedMessage(partialFrom);
        }
    }

    @Override // defpackage.y0c
    public MessageType parseFrom(byte[] bArr, int i, int i2) throws j18 {
        return (MessageType) parseFrom(bArr, i, i2, a);
    }

    @Override // defpackage.y0c
    public MessageType parseFrom(byte[] bArr, r75 r75Var) throws j18 {
        return (MessageType) parseFrom(bArr, 0, bArr.length, r75Var);
    }

    @Override // defpackage.y0c
    public MessageType parseFrom(byte[] bArr) throws j18 {
        return (MessageType) parseFrom(bArr, a);
    }

    @Override // defpackage.y0c
    public MessageType parseFrom(InputStream inputStream, r75 r75Var) throws j18 {
        return (MessageType) checkMessageInitialized(parsePartialFrom(inputStream, r75Var));
    }

    @Override // defpackage.y0c
    public MessageType parsePartialFrom(InputStream inputStream) throws j18 {
        return (MessageType) parsePartialFrom(inputStream, a);
    }

    @Override // defpackage.y0c
    public MessageType parseFrom(InputStream inputStream) throws j18 {
        return (MessageType) parseFrom(inputStream, a);
    }
}
