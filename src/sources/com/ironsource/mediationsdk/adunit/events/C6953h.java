package com.ironsource.mediationsdk.adunit.events;

import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;

/* renamed from: com.ironsource.mediationsdk.adunit.events.h */
/* loaded from: classes3.dex */
public class C6953h extends AbstractC6951f {
    public C6953h(C6949d c6949d) {
        super(c6949d);
    }

    /* renamed from: a */
    public void m20844a() {
        m20838a(EnumC6947b.RELOAD_AD, new HashMap());
    }

    /* renamed from: a */
    public void m20845a(int i2) {
        HashMap hashMap = new HashMap();
        hashMap.put("sessionDepth", Integer.valueOf(i2));
        m20838a(EnumC6947b.DESTROY_AD, hashMap);
    }

    /* renamed from: a */
    public void m20846a(long j2) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2));
        m20838a(EnumC6947b.RELOAD_AD_SUCCESS, hashMap);
    }

    /* renamed from: a */
    public void m20847a(long j2, int i2) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2));
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2));
        m20838a(EnumC6947b.LOAD_AD_FAILED, hashMap);
    }

    /* renamed from: a */
    public void m20848a(long j2, int i2, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2));
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2));
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("reason", str);
        }
        m20838a(EnumC6947b.LOAD_AD_FAILED_WITH_REASON, hashMap);
    }

    /* renamed from: a */
    public void m20849a(long j2, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2));
        if (z) {
            hashMap.put(IronSourceConstants.EVENTS_PUBLISHER_LOAD, Boolean.TRUE);
        }
        m20838a(EnumC6947b.LOAD_AD_SUCCESS, hashMap);
    }

    /* renamed from: a */
    public void m20850a(boolean z) {
        HashMap hashMap = new HashMap();
        if (z) {
            hashMap.put(IronSourceConstants.EVENTS_PUBLISHER_LOAD, Boolean.TRUE);
        }
        m20838a(EnumC6947b.LOAD_AD, hashMap);
    }

    /* renamed from: a */
    public void m20851a(boolean z, long j2, boolean z2) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2));
        if (z2) {
            hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_RV_EXPIRED_ADS));
            hashMap.put("reason", "loaded ads are expired");
        }
        m20838a(z ? EnumC6947b.AD_AVAILABILITY_CHANGED_TRUE : EnumC6947b.AD_AVAILABILITY_CHANGED_FALSE, hashMap);
    }

    /* renamed from: b */
    public void m20852b(int i2) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2));
        m20838a(EnumC6947b.SKIP_RELOAD_AD, hashMap);
    }

    /* renamed from: b */
    public void m20853b(long j2, int i2) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2));
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2));
        m20838a(EnumC6947b.LOAD_AD_NO_FILL, hashMap);
    }

    /* renamed from: b */
    public void m20854b(long j2, int i2, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2));
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2));
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("reason", str);
        }
        m20838a(EnumC6947b.RELOAD_AD_FAILED_WITH_REASON, hashMap);
    }

    /* renamed from: c */
    public void m20855c(long j2, int i2) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2));
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2));
        m20838a(EnumC6947b.RELOAD_AD_NO_FILL, hashMap);
    }
}
