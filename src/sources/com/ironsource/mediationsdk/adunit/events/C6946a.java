package com.ironsource.mediationsdk.adunit.events;

import android.app.Activity;
import android.text.TextUtils;
import com.ironsource.mediationsdk.metadata.C7069a;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.ironsource.mediationsdk.adunit.events.a */
/* loaded from: classes3.dex */
public class C6946a extends AbstractC6951f {
    public C6946a(C6949d c6949d) {
        super(c6949d);
    }

    /* renamed from: a */
    public void m20802a() {
        m20837a(EnumC6947b.SESSION_CAPPED);
    }

    /* renamed from: a */
    public void m20803a(Activity activity, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("placement", str);
        if (activity != null) {
            hashMap.put(IronSourceConstants.EVENTS_EXT1, IronSourceConstants.EVENTS_INIT_CONTEXT_FLOW);
        }
        m20838a(EnumC6947b.SHOW_AD, hashMap);
    }

    /* renamed from: a */
    public void m20804a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("placement", str);
        m20838a(EnumC6947b.AD_CLICKED, hashMap);
    }

    /* renamed from: a */
    public void m20805a(String str, int i2, String str2, String str3) {
        HashMap hashMap = new HashMap();
        hashMap.put("placement", str);
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2));
        hashMap.put("reason", str2);
        if (!TextUtils.isEmpty(str3)) {
            hashMap.put(IronSourceConstants.EVENTS_EXT1, str3);
        }
        m20838a(EnumC6947b.SHOW_AD_FAILED, hashMap);
    }

    /* renamed from: a */
    public void m20806a(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("placement", str);
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put(IronSourceConstants.EVENTS_EXT1, str2);
        }
        m20838a(EnumC6947b.AD_CLOSED, hashMap);
    }

    /* renamed from: a */
    public void m20807a(String str, String str2, int i2, long j2, String str3, long j3, Map<String, Object> map, String str4) {
        HashMap hashMap = new HashMap();
        hashMap.put("placement", str);
        hashMap.put(IronSourceConstants.EVENTS_REWARD_NAME, str2);
        hashMap.put(IronSourceConstants.EVENTS_REWARD_AMOUNT, Integer.valueOf(i2));
        hashMap.put(IronSourceConstants.EVENTS_TRANS_ID, str3);
        if (j3 != 0) {
            hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j3));
        }
        if (map != null) {
            hashMap.putAll(map);
        }
        if (!TextUtils.isEmpty(str4)) {
            hashMap.put(IronSourceConstants.EVENTS_DYNAMIC_USER_ID, str4);
        }
        m20839a(EnumC6947b.AD_REWARDED, hashMap, j2);
    }

    /* renamed from: a */
    public void m20808a(boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("status", z ? C7069a.f16126e : "false");
        m20838a(EnumC6947b.SHOW_AD_CHANCE, hashMap);
    }

    /* renamed from: b */
    public void m20809b(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("placement", str);
        m20838a(EnumC6947b.AD_DISMISS_SCREEN, hashMap);
    }

    /* renamed from: c */
    public void m20810c(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("placement", str);
        m20838a(EnumC6947b.AD_ENDED, hashMap);
    }

    /* renamed from: d */
    public void m20811d(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("placement", str);
        m20838a(EnumC6947b.AD_LEFT_APPLICATION, hashMap);
    }

    /* renamed from: e */
    public void m20812e(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("placement", str);
        m20838a(EnumC6947b.AD_OPENED, hashMap);
    }

    /* renamed from: f */
    public void m20813f(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("placement", str);
        m20838a(EnumC6947b.AD_PRESENT_SCREEN, hashMap);
    }

    /* renamed from: g */
    public void m20814g(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("placement", str);
        m20838a(EnumC6947b.AD_STARTED, hashMap);
    }

    /* renamed from: h */
    public void m20815h(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("placement", str);
        m20838a(EnumC6947b.AD_VISIBLE, hashMap);
    }

    /* renamed from: i */
    public void m20816i(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("placement", str);
        m20838a(EnumC6947b.PLACEMENT_CAPPED, hashMap);
    }

    /* renamed from: j */
    public void m20817j(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("placement", str);
        m20838a(EnumC6947b.SHOW_AD_SUCCESS, hashMap);
    }
}
