package kotlinx.serialization.json.internal;

import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import kotlin.Metadata;
import kotlin.UByte;
import kotlin.UByte$$ExternalSyntheticBackport0;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Composers.kt */
@Metadata(m29323d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0005\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0010\n\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u000bH\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\fH\u0016J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\rH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m29324d2 = {"Lkotlinx/serialization/json/internal/ComposerForUnsignedNumbers;", "Lkotlinx/serialization/json/internal/Composer;", "writer", "Lkotlinx/serialization/json/internal/JsonWriter;", "forceQuoting", "", "(Lkotlinx/serialization/json/internal/JsonWriter;Z)V", "print", "", ApsMetricsDataMap.APSMETRICS_FIELD_VERSION, "", "", "", "", "kotlinx-serialization-json"}, m29325k = 1, m29326mv = {1, 7, 1}, m29328xi = 48)
/* loaded from: classes4.dex */
public final class ComposerForUnsignedNumbers extends Composer {
    private final boolean forceQuoting;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComposerForUnsignedNumbers(JsonWriter writer, boolean z) {
        super(writer);
        Intrinsics.checkNotNullParameter(writer, "writer");
        this.forceQuoting = z;
    }

    @Override // kotlinx.serialization.json.internal.Composer
    public void print(int v) {
        String m29339m;
        String m29339m2;
        boolean z = this.forceQuoting;
        int m32298constructorimpl = UInt.m32298constructorimpl(v);
        if (z) {
            m29339m2 = UByte$$ExternalSyntheticBackport0.m29339m(m32298constructorimpl, 10);
            printQuoted(m29339m2);
        } else {
            m29339m = UByte$$ExternalSyntheticBackport0.m29339m(m32298constructorimpl, 10);
            print(m29339m);
        }
    }

    @Override // kotlinx.serialization.json.internal.Composer
    public void print(long v) {
        String m$1;
        String m$12;
        boolean z = this.forceQuoting;
        long m32377constructorimpl = ULong.m32377constructorimpl(v);
        if (z) {
            m$12 = UByte$$ExternalSyntheticBackport0.m$1(m32377constructorimpl, 10);
            printQuoted(m$12);
        } else {
            m$1 = UByte$$ExternalSyntheticBackport0.m$1(m32377constructorimpl, 10);
            print(m$1);
        }
    }

    @Override // kotlinx.serialization.json.internal.Composer
    public void print(byte v) {
        boolean z = this.forceQuoting;
        String m32265toStringimpl = UByte.m32265toStringimpl(UByte.m32221constructorimpl(v));
        if (z) {
            printQuoted(m32265toStringimpl);
        } else {
            print(m32265toStringimpl);
        }
    }

    @Override // kotlinx.serialization.json.internal.Composer
    public void print(short v) {
        boolean z = this.forceQuoting;
        String m32528toStringimpl = UShort.m32528toStringimpl(UShort.m32484constructorimpl(v));
        if (z) {
            printQuoted(m32528toStringimpl);
        } else {
            print(m32528toStringimpl);
        }
    }
}
