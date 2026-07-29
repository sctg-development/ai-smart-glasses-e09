package org.tensorflow.lite.schema;

import defpackage.jvf;
import defpackage.ss0;
import defpackage.vr5;
import defpackage.xt2;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes7.dex */
public final class AssignVariableOptions extends jvf {

    public static final class Vector extends ss0 {
        public Vector __assign(int i, int i2, ByteBuffer byteBuffer) {
            __reset(i, i2, byteBuffer);
            return this;
        }

        public AssignVariableOptions get(int i) {
            return get(new AssignVariableOptions(), i);
        }

        public AssignVariableOptions get(AssignVariableOptions assignVariableOptions, int i) {
            return assignVariableOptions.__assign(jvf.__indirect(__element(i), this.bb), this.bb);
        }
    }

    public static void ValidateVersion() {
        xt2.FLATBUFFERS_23_5_26();
    }

    public static int endAssignVariableOptions(vr5 vr5Var) {
        return vr5Var.endTable();
    }

    public static AssignVariableOptions getRootAsAssignVariableOptions(ByteBuffer byteBuffer) {
        return getRootAsAssignVariableOptions(byteBuffer, new AssignVariableOptions());
    }

    public static int pack(vr5 vr5Var, AssignVariableOptionsT assignVariableOptionsT) {
        if (assignVariableOptionsT == null) {
            return 0;
        }
        startAssignVariableOptions(vr5Var);
        return endAssignVariableOptions(vr5Var);
    }

    public static void startAssignVariableOptions(vr5 vr5Var) {
        vr5Var.startTable(0);
    }

    public AssignVariableOptions __assign(int i, ByteBuffer byteBuffer) {
        __init(i, byteBuffer);
        return this;
    }

    public void __init(int i, ByteBuffer byteBuffer) {
        __reset(i, byteBuffer);
    }

    public AssignVariableOptionsT unpack() {
        AssignVariableOptionsT assignVariableOptionsT = new AssignVariableOptionsT();
        unpackTo(assignVariableOptionsT);
        return assignVariableOptionsT;
    }

    public void unpackTo(AssignVariableOptionsT assignVariableOptionsT) {
    }

    public static AssignVariableOptions getRootAsAssignVariableOptions(ByteBuffer byteBuffer, AssignVariableOptions assignVariableOptions) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return assignVariableOptions.__assign(byteBuffer.getInt(byteBuffer.position()) + byteBuffer.position(), byteBuffer);
    }
}
