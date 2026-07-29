package defpackage;

import com.tencent.mmkv.MMKV;

/* JADX INFO: loaded from: classes5.dex */
public final class csa {
    public final String a;

    public csa(String str) {
        this.a = str;
    }

    public boolean backupOneToDirectory(String str, String str2) {
        return MMKV.backupOneToDirectory(str, str2, this.a);
    }

    public boolean checkExist(String str) {
        return MMKV.checkExist(str, this.a);
    }

    public String getRootDir() {
        return this.a;
    }

    public boolean isFileValid(String str) {
        return MMKV.isFileValid(str, this.a);
    }

    @kya
    public MMKV mmkvWithID(String str) throws RuntimeException {
        return MMKV.a(MMKV.getMMKVWithID(str, 1, null, this.a, 0L), str, 1);
    }

    public boolean removeStorage(String str) {
        return MMKV.removeStorage(str, this.a);
    }

    public boolean restoreOneMMKVFromDirectory(String str, String str2) {
        return MMKV.restoreOneMMKVFromDirectory(str, str2, this.a);
    }

    @kya
    public MMKV mmkvWithID(String str, int i) throws RuntimeException {
        return MMKV.a(MMKV.getMMKVWithID(str, i, null, this.a, 0L), str, i);
    }

    @kya
    public MMKV mmkvWithID(String str, int i, long j) throws RuntimeException {
        return MMKV.a(MMKV.getMMKVWithID(str, i, null, this.a, j), str, i);
    }

    @kya
    public MMKV mmkvWithID(String str, int i, @l1b String str2) throws RuntimeException {
        return MMKV.a(MMKV.getMMKVWithID(str, i, str2, this.a, 0L), str, i);
    }

    @kya
    public MMKV mmkvWithID(String str, int i, @l1b String str2, long j) throws RuntimeException {
        return MMKV.a(MMKV.getMMKVWithID(str, i, str2, this.a, j), str, i);
    }
}
