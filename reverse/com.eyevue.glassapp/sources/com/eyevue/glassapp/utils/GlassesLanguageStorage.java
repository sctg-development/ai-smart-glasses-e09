package com.eyevue.glassapp.utils;

import defpackage.gd7;
import defpackage.kxd;

/* JADX INFO: loaded from: classes4.dex */
public class GlassesLanguageStorage implements gd7 {
    @Override // defpackage.gd7
    public boolean getBoolean(String key, boolean values) {
        return kxd.getInstance().getBoolean(key, values);
    }

    @Override // defpackage.gd7
    public String getString(String key, String values) {
        return kxd.getInstance().getString(key, values);
    }

    @Override // defpackage.gd7
    public void putBoolean(String key, boolean values) {
        kxd.getInstance().putBoolean(key, values);
    }

    @Override // defpackage.gd7
    public void putString(String key, String values) {
        kxd.getInstance().putString(key, values);
    }
}
