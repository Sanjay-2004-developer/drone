package kotlin.time;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;

/* compiled from: TimeSources.kt */
@Metadata(m29323d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\nJ\b\u0010\r\u001a\u00020\u0004H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, m29324d2 = {"Lkotlin/time/TestTimeSource;", "Lkotlin/time/AbstractLongTimeSource;", "()V", "reading", "", "overflow", "", IronSourceConstants.EVENTS_DURATION, "Lkotlin/time/Duration;", "overflow-LRDsOJo", "(J)V", "plusAssign", "plusAssign-LRDsOJo", "read", "kotlin-stdlib"}, m29325k = 1, m29326mv = {1, 8, 0}, m29328xi = 48)
/* loaded from: classes4.dex */
public final class TestTimeSource extends AbstractLongTimeSource {
    private long reading;

    public TestTimeSource() {
        super(DurationUnit.NANOSECONDS);
    }

    @Override // kotlin.time.AbstractLongTimeSource
    /* renamed from: read, reason: from getter */
    protected long getReading() {
        return this.reading;
    }

    /* renamed from: plusAssign-LRDsOJo, reason: not valid java name */
    public final void m33664plusAssignLRDsOJo(long duration) {
        long j2;
        long m33575toLongimpl = Duration.m33575toLongimpl(duration, getUnit());
        if (m33575toLongimpl != Long.MIN_VALUE && m33575toLongimpl != Long.MAX_VALUE) {
            long j3 = this.reading;
            j2 = j3 + m33575toLongimpl;
            if ((m33575toLongimpl ^ j3) >= 0 && (j3 ^ j2) < 0) {
                m33663overflowLRDsOJo(duration);
            }
        } else {
            double m33572toDoubleimpl = this.reading + Duration.m33572toDoubleimpl(duration, getUnit());
            if (m33572toDoubleimpl > 9.223372036854776E18d || m33572toDoubleimpl < -9.223372036854776E18d) {
                m33663overflowLRDsOJo(duration);
            }
            j2 = (long) m33572toDoubleimpl;
        }
        this.reading = j2;
    }

    /* renamed from: overflow-LRDsOJo, reason: not valid java name */
    private final void m33663overflowLRDsOJo(long duration) {
        throw new IllegalStateException("TestTimeSource will overflow if its reading " + this.reading + DurationUnitKt.shortName(getUnit()) + " is advanced by " + ((Object) Duration.m33578toStringimpl(duration)) + '.');
    }
}
