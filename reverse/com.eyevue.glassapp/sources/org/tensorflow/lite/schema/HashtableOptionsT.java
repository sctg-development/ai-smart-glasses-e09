package org.tensorflow.lite.schema;

/* JADX INFO: loaded from: classes7.dex */
public class HashtableOptionsT {
    private int tableId = 0;
    private byte keyDtype = 0;
    private byte valueDtype = 0;

    public byte getKeyDtype() {
        return this.keyDtype;
    }

    public int getTableId() {
        return this.tableId;
    }

    public byte getValueDtype() {
        return this.valueDtype;
    }

    public void setKeyDtype(byte b) {
        this.keyDtype = b;
    }

    public void setTableId(int i) {
        this.tableId = i;
    }

    public void setValueDtype(byte b) {
        this.valueDtype = b;
    }
}
