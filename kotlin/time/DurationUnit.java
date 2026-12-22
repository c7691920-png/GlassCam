package kotlin.time;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public enum DurationUnit {
    /* JADX INFO: Fake field, exist only in values array */
    NANOSECONDS(TimeUnit.NANOSECONDS),
    /* JADX INFO: Fake field, exist only in values array */
    MICROSECONDS(TimeUnit.MICROSECONDS),
    /* JADX INFO: Fake field, exist only in values array */
    MILLISECONDS(TimeUnit.MILLISECONDS),
    /* JADX INFO: Fake field, exist only in values array */
    SECONDS(TimeUnit.SECONDS),
    /* JADX INFO: Fake field, exist only in values array */
    MINUTES(TimeUnit.MINUTES),
    /* JADX INFO: Fake field, exist only in values array */
    HOURS(TimeUnit.HOURS),
    /* JADX INFO: Fake field, exist only in values array */
    DAYS(TimeUnit.DAYS);

    DurationUnit(TimeUnit timeUnit) {
    }
}
