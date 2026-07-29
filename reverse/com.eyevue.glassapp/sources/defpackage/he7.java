package defpackage;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class he7 {
    public final o0c a = new o0c(10);

    @l1b
    public ada peekId3Data(q85 q85Var, @l1b fe7.a aVar) throws IOException {
        ada adaVarDecode = null;
        int i = 0;
        while (true) {
            try {
                q85Var.peekFully(this.a.getData(), 0, 10);
                this.a.setPosition(0);
                if (this.a.readUnsignedInt24() != 4801587) {
                    break;
                }
                this.a.skipBytes(3);
                int synchSafeInt = this.a.readSynchSafeInt();
                int i2 = synchSafeInt + 10;
                if (adaVarDecode == null) {
                    byte[] bArr = new byte[i2];
                    System.arraycopy(this.a.getData(), 0, bArr, 0, 10);
                    q85Var.peekFully(bArr, 10, synchSafeInt);
                    adaVarDecode = new fe7(aVar).decode(bArr, i2);
                } else {
                    q85Var.advancePeekPosition(synchSafeInt);
                }
                i += i2;
            } catch (EOFException unused) {
            }
        }
        q85Var.resetPeekPosition();
        q85Var.advancePeekPosition(i);
        return adaVarDecode;
    }
}
