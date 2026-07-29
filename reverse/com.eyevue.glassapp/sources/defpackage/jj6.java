package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public interface jj6 {
    void append(jj6 jj6Var);

    qob getOpcode();

    ByteBuffer getPayloadData();

    boolean getTransfereMasked();

    boolean isFin();

    boolean isRSV1();

    boolean isRSV2();

    boolean isRSV3();
}
