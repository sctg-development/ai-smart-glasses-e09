package defpackage;

import com.google.firebase.Timestamp;

/* JADX INFO: loaded from: classes5.dex */
public class n2b implements gng {
    public fah a;

    public n2b(fah fahVar) {
        n80.hardAssert(wah.isNumber(fahVar), "NumericIncrementTransformOperation expects a NumberValue operand", new Object[0]);
        this.a = fahVar;
    }

    private double operandAsDouble() {
        if (wah.isDouble(this.a)) {
            return this.a.getDoubleValue();
        }
        if (wah.isInteger(this.a)) {
            return this.a.getIntegerValue();
        }
        throw n80.fail("Expected 'operand' to be of Number type, but was " + this.a.getClass().getCanonicalName(), new Object[0]);
    }

    private long operandAsLong() {
        if (wah.isDouble(this.a)) {
            return (long) this.a.getDoubleValue();
        }
        if (wah.isInteger(this.a)) {
            return this.a.getIntegerValue();
        }
        throw n80.fail("Expected 'operand' to be of Number type, but was " + this.a.getClass().getCanonicalName(), new Object[0]);
    }

    private long safeIncrement(long j, long j2) {
        long j3 = j + j2;
        if (((j ^ j3) & (j2 ^ j3)) >= 0) {
            return j3;
        }
        return j3 >= 0 ? Long.MIN_VALUE : Long.MAX_VALUE;
    }

    @Override // defpackage.gng
    public fah applyToLocalView(@l1b fah fahVar, Timestamp timestamp) {
        fah fahVarComputeBaseValue = computeBaseValue(fahVar);
        if (wah.isInteger(fahVarComputeBaseValue) && wah.isInteger(this.a)) {
            return fah.newBuilder().setIntegerValue(safeIncrement(fahVarComputeBaseValue.getIntegerValue(), operandAsLong())).build();
        }
        if (wah.isInteger(fahVarComputeBaseValue)) {
            return fah.newBuilder().setDoubleValue(fahVarComputeBaseValue.getIntegerValue() + operandAsDouble()).build();
        }
        n80.hardAssert(wah.isDouble(fahVarComputeBaseValue), "Expected NumberValue to be of type DoubleValue, but was ", fahVar.getClass().getCanonicalName());
        return fah.newBuilder().setDoubleValue(fahVarComputeBaseValue.getDoubleValue() + operandAsDouble()).build();
    }

    @Override // defpackage.gng
    public fah applyToRemoteDocument(@l1b fah fahVar, fah fahVar2) {
        return fahVar2;
    }

    @Override // defpackage.gng
    public fah computeBaseValue(@l1b fah fahVar) {
        return wah.isNumber(fahVar) ? fahVar : fah.newBuilder().setIntegerValue(0L).build();
    }

    public fah getOperand() {
        return this.a;
    }
}
