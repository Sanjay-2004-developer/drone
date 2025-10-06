package com.ironsource.environment;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m29323d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002R\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\b¨\u0006\f"}, m29324d2 = {"Lcom/ironsource/environment/p;", "", "", "lastUpdateTimeInMills", "expirationThresholdInMillis", "", "a", "Lcom/ironsource/environment/m;", "Lcom/ironsource/environment/m;", "time", "<init>", "(Lcom/ironsource/environment/m;)V", "mediationsdk_release"}, m29325k = 1, m29326mv = {1, 8, 0})
/* renamed from: com.ironsource.environment.p */
/* loaded from: classes3.dex */
public final class C6907p {

    /* renamed from: a, reason: from kotlin metadata */
    private final InterfaceC6904m time;

    public C6907p(InterfaceC6904m time) {
        Intrinsics.checkNotNullParameter(time, "time");
        this.time = time;
    }

    /* renamed from: a */
    public final boolean m20624a(long lastUpdateTimeInMills, long expirationThresholdInMillis) {
        long mo20621a = this.time.mo20621a();
        return expirationThresholdInMillis <= 0 || lastUpdateTimeInMills <= 0 || mo20621a < lastUpdateTimeInMills || mo20621a - lastUpdateTimeInMills > expirationThresholdInMillis;
    }
}
