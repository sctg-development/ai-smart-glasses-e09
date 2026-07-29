package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class eei extends rdi {
    public String a;
    public String b;
    public String c;

    @Override // defpackage.rdi
    public final rdi zza(@l1b String str) {
        this.b = str;
        return this;
    }

    @Override // defpackage.rdi
    public final rdi zzb(@l1b String str) {
        this.c = str;
        return this;
    }

    @Override // defpackage.rdi
    public final rdi zzc(@l1b String str) {
        this.a = str;
        return this;
    }

    @Override // defpackage.rdi
    public final xdi zza() {
        return new fei(this.a, this.b, this.c);
    }
}
