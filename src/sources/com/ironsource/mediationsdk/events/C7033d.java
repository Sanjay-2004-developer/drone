package com.ironsource.mediationsdk.events;

import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;

/* renamed from: com.ironsource.mediationsdk.events.d */
/* loaded from: classes3.dex */
class C7033d {

    /* renamed from: a */
    static final String f15734a = "ironbeast";

    /* renamed from: b */
    static final String f15735b = "outcome";

    /* renamed from: c */
    static final int f15736c = 3;

    /* renamed from: d */
    static final int f15737d = 2;

    /* renamed from: e */
    static final int f15738e = 0;

    C7033d() {
    }

    /* renamed from: a */
    static AbstractC7030a m21480a(String str, int i2) {
        if (f15734a.equals(str)) {
            return new C7035f(i2);
        }
        if (f15735b.equals(str)) {
            return new C7036g(i2);
        }
        if (i2 == 2) {
            return new C7035f(i2);
        }
        if (i2 == 3) {
            return new C7036g(i2);
        }
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.NATIVE, "EventsFormatterFactory failed to instantiate a formatter (type: " + str + ", adUnit: " + i2 + ")", 2);
        return null;
    }
}
