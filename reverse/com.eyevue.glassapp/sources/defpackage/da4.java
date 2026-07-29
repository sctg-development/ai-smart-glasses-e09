package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public interface da4 extends nca {
    long getBucketCounts(int i);

    int getBucketCountsCount();

    List<Long> getBucketCountsList();

    ca4.b getBucketOptions();

    long getCount();

    ca4.e getExemplars(int i);

    int getExemplarsCount();

    List<ca4.e> getExemplarsList();

    double getMean();

    ca4.g getRange();

    double getSumOfSquaredDeviation();

    boolean hasBucketOptions();

    boolean hasRange();
}
