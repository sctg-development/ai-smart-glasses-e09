package defpackage;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
public final class qei extends o8 {
    public final String b;

    public qei(String str, String str2) {
        this.a = Preconditions.checkNotEmpty(str);
        this.b = Preconditions.checkNotEmpty(str2);
    }

    @Override // defpackage.o8
    public final String getPreviousEmail() {
        return this.b;
    }
}
