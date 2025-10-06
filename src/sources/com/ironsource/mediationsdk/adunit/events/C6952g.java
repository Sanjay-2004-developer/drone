package com.ironsource.mediationsdk.adunit.events;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;

/* renamed from: com.ironsource.mediationsdk.adunit.events.g */
/* loaded from: classes3.dex */
public class C6952g extends AbstractC6951f {
    public C6952g(C6949d c6949d) {
        super(c6949d);
    }

    /* renamed from: a */
    public void m20840a() {
        m20837a(EnumC6947b.INIT_SUCCESS);
    }

    /* renamed from: a */
    public void m20841a(int i2, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2));
        hashMap.put("reason", str);
        m20838a(EnumC6947b.INIT_FAILED, hashMap);
    }

    /* renamed from: a */
    public void m20842a(long j2) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2));
        m20838a(EnumC6947b.INIT_ENDED, hashMap);
    }

    /* renamed from: a */
    public void m20843a(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_EXT1, str + "|" + str2);
        m20838a(EnumC6947b.INIT_STARTED, hashMap);
    }
}
