package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class rhf extends ija {
    public shf a;
    public qcf b;
    public qhf c;

    public rhf() {
        shf shfVar = new shf();
        this.a = shfVar;
        this.c = shfVar;
    }

    public void config(float currentPos, float destination, float currentVelocity, float maxTime, float maxAcceleration, float maxVelocity) {
        shf shfVar = this.a;
        this.c = shfVar;
        shfVar.config(currentPos, destination, currentVelocity, maxTime, maxAcceleration, maxVelocity);
    }

    public String debug(String desc, float time) {
        return this.c.debug(desc, time);
    }

    @Override // defpackage.ija, android.animation.TimeInterpolator
    public float getInterpolation(float v) {
        return this.c.getInterpolation(v);
    }

    public float getVelocity(float x) {
        return this.c.getVelocity(x);
    }

    public boolean isStopped() {
        return this.c.isStopped();
    }

    public void springConfig(float currentPos, float destination, float currentVelocity, float mass, float stiffness, float damping, float stopThreshold, int boundaryMode) {
        if (this.b == null) {
            this.b = new qcf();
        }
        qcf qcfVar = this.b;
        this.c = qcfVar;
        qcfVar.springConfig(currentPos, destination, currentVelocity, mass, stiffness, damping, stopThreshold, boundaryMode);
    }

    @Override // defpackage.ija
    public float getVelocity() {
        return this.c.getVelocity();
    }
}
