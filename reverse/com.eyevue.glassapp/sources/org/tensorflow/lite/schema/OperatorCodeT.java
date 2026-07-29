package org.tensorflow.lite.schema;

/* JADX INFO: loaded from: classes7.dex */
public class OperatorCodeT {
    private byte deprecatedBuiltinCode = 0;
    private String customCode = null;
    private int version = 1;
    private int builtinCode = 0;

    public int getBuiltinCode() {
        return this.builtinCode;
    }

    public String getCustomCode() {
        return this.customCode;
    }

    public byte getDeprecatedBuiltinCode() {
        return this.deprecatedBuiltinCode;
    }

    public int getVersion() {
        return this.version;
    }

    public void setBuiltinCode(int i) {
        this.builtinCode = i;
    }

    public void setCustomCode(String str) {
        this.customCode = str;
    }

    public void setDeprecatedBuiltinCode(byte b) {
        this.deprecatedBuiltinCode = b;
    }

    public void setVersion(int i) {
        this.version = i;
    }
}
