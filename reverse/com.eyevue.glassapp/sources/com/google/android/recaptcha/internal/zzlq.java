package com.google.android.recaptcha.internal;

import defpackage.l04;

/* JADX INFO: loaded from: classes4.dex */
public enum zzlq implements zznf {
    EDITION_UNKNOWN(0),
    EDITION_LEGACY(900),
    EDITION_PROTO2(l04.d.Y),
    EDITION_PROTO3(999),
    EDITION_2023(1000),
    EDITION_2024(1001),
    EDITION_1_TEST_ONLY(1),
    EDITION_2_TEST_ONLY(2),
    EDITION_99997_TEST_ONLY(l04.d.k1),
    EDITION_99998_TEST_ONLY(l04.d.l1),
    EDITION_99999_TEST_ONLY(l04.d.m1),
    EDITION_MAX(Integer.MAX_VALUE);

    private final int zzn;

    zzlq(int i) {
        this.zzn = i;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.zzn);
    }

    @Override // com.google.android.recaptcha.internal.zznf
    public final int zza() {
        return this.zzn;
    }
}
