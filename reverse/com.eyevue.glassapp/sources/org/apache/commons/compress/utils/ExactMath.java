package org.apache.commons.compress.utils;

/* JADX INFO: loaded from: classes7.dex */
public class ExactMath {
    private ExactMath() {
    }

    public static int add(int i, long j) {
        return Math.addExact(i, Math.toIntExact(j));
    }
}
