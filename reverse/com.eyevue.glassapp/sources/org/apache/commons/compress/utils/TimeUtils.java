package org.apache.commons.compress.utils;

import java.nio.file.attribute.FileTime;
import java.time.Instant;
import java.util.Date;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public final class TimeUtils {
    static final long HUNDRED_NANOS_PER_MILLISECOND = TimeUnit.MILLISECONDS.toNanos(1) / 100;
    static final long HUNDRED_NANOS_PER_SECOND = TimeUnit.SECONDS.toNanos(1) / 100;
    static final long WINDOWS_EPOCH_OFFSET = -116444736000000000L;

    private TimeUtils() {
    }

    public static boolean isUnixTime(long j) {
        return -2147483648L <= j && j <= 2147483647L;
    }

    public static Date ntfsTimeToDate(long j) {
        return new Date(Math.floorDiv(Math.addExact(j, WINDOWS_EPOCH_OFFSET), HUNDRED_NANOS_PER_MILLISECOND));
    }

    public static FileTime ntfsTimeToFileTime(long j) {
        long jAddExact = Math.addExact(j, WINDOWS_EPOCH_OFFSET);
        long j2 = HUNDRED_NANOS_PER_SECOND;
        return FileTime.from(Instant.ofEpochSecond(Math.floorDiv(jAddExact, j2), Math.floorMod(jAddExact, j2) * 100));
    }

    public static Date toDate(FileTime fileTime) {
        if (fileTime != null) {
            return new Date(fileTime.toMillis());
        }
        return null;
    }

    public static FileTime toFileTime(Date date) {
        if (date != null) {
            return FileTime.fromMillis(date.getTime());
        }
        return null;
    }

    public static long toNtfsTime(Date date) {
        return toNtfsTime(date.getTime());
    }

    public static long toUnixTime(FileTime fileTime) {
        return fileTime.to(TimeUnit.SECONDS);
    }

    public static FileTime truncateToHundredNanos(FileTime fileTime) {
        Instant instant = fileTime.toInstant();
        return FileTime.from(Instant.ofEpochSecond(instant.getEpochSecond(), (instant.getNano() / 100) * 100));
    }

    public static FileTime unixTimeToFileTime(long j) {
        return FileTime.from(j, TimeUnit.SECONDS);
    }

    public static boolean isUnixTime(FileTime fileTime) {
        if (fileTime == null) {
            return true;
        }
        return isUnixTime(toUnixTime(fileTime));
    }

    public static long toNtfsTime(FileTime fileTime) {
        Instant instant = fileTime.toInstant();
        return Math.subtractExact((instant.getEpochSecond() * HUNDRED_NANOS_PER_SECOND) + ((long) (instant.getNano() / 100)), WINDOWS_EPOCH_OFFSET);
    }

    public static long toNtfsTime(long j) {
        return Math.subtractExact(j * HUNDRED_NANOS_PER_MILLISECOND, WINDOWS_EPOCH_OFFSET);
    }
}
