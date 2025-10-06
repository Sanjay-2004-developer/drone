package com.ironsource.mediationsdk.adunit.events;

import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.ironsource.mediationsdk.adunit.events.i */
/* loaded from: classes3.dex */
public class C6954i extends AbstractC6951f {
    public C6954i(C6949d c6949d) {
        super(c6949d);
    }

    /* renamed from: a */
    public void m20856a() {
        m20838a(EnumC6947b.COLLECT_TOKEN, new HashMap());
    }

    /* renamed from: a */
    public void m20857a(long j2) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2));
        m20838a(EnumC6947b.COLLECT_TOKENS_COMPLETED, hashMap);
    }

    /* renamed from: a */
    public void m20858a(String str) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("reason", str);
        }
        m20838a(EnumC6947b.COLLECT_TOKENS_FAILED, hashMap);
    }

    /* renamed from: a */
    public void m20859a(Map<String, Object> map) {
        HashMap hashMap = new HashMap();
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        m20838a(EnumC6947b.INSTANCE_COLLECT_TOKEN, hashMap);
    }

    /* renamed from: a */
    public void m20860a(Map<String, Object> map, long j2) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2));
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        m20838a(EnumC6947b.INSTANCE_COLLECT_TOKEN_SUCCESS, hashMap);
    }

    /* renamed from: a */
    public void m20861a(Map<String, Object> map, long j2, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2));
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("reason", str);
        }
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        m20838a(EnumC6947b.INSTANCE_COLLECT_TOKEN_FAILED, hashMap);
    }

    /* renamed from: b */
    public void m20862b(Map<String, Object> map, long j2) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2));
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        m20838a(EnumC6947b.INSTANCE_COLLECT_TOKEN_TIMED_OUT, hashMap);
    }
}
