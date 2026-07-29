package defpackage;

/* JADX INFO: loaded from: classes6.dex */
public class llg {
    public boolean a;
    public tkg b;

    public llg(boolean isSelect, tkg transMachineRecord) {
        this.a = isSelect;
        this.b = transMachineRecord;
    }

    public tkg getTransMachineRecord() {
        return this.b;
    }

    public boolean isSelect() {
        return this.a;
    }

    public void setSelect(boolean select) {
        this.a = select;
    }

    public void setTransMachineRecord(tkg transMachineRecord) {
        this.b = transMachineRecord;
    }
}
