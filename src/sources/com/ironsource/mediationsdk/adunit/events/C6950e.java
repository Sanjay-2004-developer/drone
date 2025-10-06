package com.ironsource.mediationsdk.adunit.events;

import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;

/* renamed from: com.ironsource.mediationsdk.adunit.events.e */
/* loaded from: classes3.dex */
public class C6950e extends AbstractC6951f {
    public C6950e(C6949d c6949d) {
        super(c6949d);
    }

    /* renamed from: a */
    public void m20830a() {
        m20837a(EnumC6947b.AUCTION_REQUEST);
    }

    /* renamed from: a */
    public void m20831a(int i2, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2));
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("reason", str);
        }
        m20838a(EnumC6947b.AUCTION_FAILED_NO_CANDIDATES, hashMap);
    }

    /* renamed from: a */
    public void m20832a(long j2, int i2, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2));
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2));
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("reason", str);
        }
        m20838a(EnumC6947b.AUCTION_FAILED, hashMap);
    }

    /* renamed from: a */
    public void m20833a(long j2, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2));
        hashMap.put(IronSourceConstants.EVENTS_EXT1, str);
        m20838a(EnumC6947b.AUCTION_SUCCESS, hashMap);
    }

    /* renamed from: a */
    public void m20834a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("auctionId", str);
        m20838a(EnumC6947b.AD_UNIT_CAPPED, hashMap);
    }

    /* renamed from: b */
    public void m20835b(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_EXT1, str);
        m20838a(EnumC6947b.AUCTION_REQUEST_WATERFALL, hashMap);
    }

    /* renamed from: c */
    public void m20836c(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_EXT1, str);
        m20838a(EnumC6947b.AUCTION_RESULT_WATERFALL, hashMap);
    }
}
