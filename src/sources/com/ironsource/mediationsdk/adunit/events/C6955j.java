package com.ironsource.mediationsdk.adunit.events;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.ironsource.mediationsdk.adunit.events.j */
/* loaded from: classes3.dex */
public class C6955j extends AbstractC6951f {
    public C6955j(C6949d c6949d) {
        super(c6949d);
    }

    /* renamed from: a */
    public void m20863a(int i2, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2));
        hashMap.put("reason", str);
        m20838a(EnumC6947b.TROUBLESHOOT_AUCTION_SUCCESSFUL_RECOVERY_ERROR, hashMap);
    }

    /* renamed from: a */
    public void m20864a(int i2, String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2));
        hashMap.put("reason", str);
        hashMap.put(IronSourceConstants.EVENTS_EXT1, str2);
        m20838a(EnumC6947b.TROUBLESHOOT_NOTIFICATION_ERROR, hashMap);
    }

    /* renamed from: a */
    public void m20865a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("reason", str);
        m20838a(EnumC6947b.TROUBLESHOOT_AD_EXPIRED, hashMap);
    }

    /* renamed from: a */
    public void m20866a(Map<String, Object> map, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("reason", str);
        if (map != null && !map.isEmpty()) {
            hashMap.putAll(map);
        }
        m20838a(EnumC6947b.TROUBLESHOOT_BIDDING_DATA_MISSING, hashMap);
    }

    /* renamed from: b */
    public void m20867b(int i2, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2));
        hashMap.put("reason", str);
        m20838a(EnumC6947b.TROUBLESHOOT_LOAD_FAILED, hashMap);
    }

    /* renamed from: b */
    public void m20868b(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("reason", str);
        m20838a(EnumC6947b.TROUBLESHOOTING_BN_RELOAD_EXCEPTION, hashMap);
    }

    /* renamed from: c */
    public void m20869c(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("reason", str);
        m20838a(EnumC6947b.TROUBLESHOOT_INTERNAL_ERROR, hashMap);
    }

    /* renamed from: d */
    public void m20870d(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("reason", str);
        m20838a(EnumC6947b.TROUBLESHOOT_PROVIDER_SETTINGS_MISSING, hashMap);
    }

    /* renamed from: e */
    public void m20871e(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("reason", str);
        m20838a(EnumC6947b.TROUBLESHOOT_UNEXPECTED_AUCTION_FAILED, hashMap);
    }

    /* renamed from: f */
    public void m20872f(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("reason", str);
        m20838a(EnumC6947b.TROUBLESHOOT_UNEXPECTED_AUCTION_SUCCESS, hashMap);
    }

    /* renamed from: g */
    public void m20873g(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("reason", str);
        m20838a(EnumC6947b.TROUBLESHOOT_UNEXPECTED_CLOSED, hashMap);
    }

    /* renamed from: h */
    public void m20874h(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("reason", str);
        m20838a(EnumC6947b.TROUBLESHOOT_UNEXPECTED_INIT_FAILED, hashMap);
    }

    /* renamed from: i */
    public void m20875i(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("reason", str);
        m20838a(EnumC6947b.TROUBLESHOOT_UNEXPECTED_INIT_SUCCESS, hashMap);
    }

    /* renamed from: j */
    public void m20876j(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("reason", str);
        m20838a(EnumC6947b.TROUBLESHOOT_UNEXPECTED_LOAD_FAILED, hashMap);
    }

    /* renamed from: k */
    public void m20877k(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("reason", str);
        m20838a(EnumC6947b.TROUBLESHOOT_UNEXPECTED_LOAD_SUCCESS, hashMap);
    }

    /* renamed from: l */
    public void m20878l(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("reason", str);
        m20838a(EnumC6947b.TROUBLESHOOT_UNEXPECTED_OPENED, hashMap);
    }

    /* renamed from: m */
    public void m20879m(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("reason", str);
        m20838a(EnumC6947b.TROUBLESHOOT_UNEXPECTED_RELOAD_FAILED, hashMap);
    }

    /* renamed from: n */
    public void m20880n(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("reason", str);
        m20838a(EnumC6947b.TROUBLESHOOT_UNEXPECTED_RELOAD_SUCCESS, hashMap);
    }

    /* renamed from: o */
    public void m20881o(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("reason", str);
        m20838a(EnumC6947b.TROUBLESHOOT_UNEXPECTED_SHOW_FAILED, hashMap);
    }

    /* renamed from: p */
    public void m20882p(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("reason", str);
        m20838a(EnumC6947b.TROUBLESHOOT_UNEXPECTED_TIMEOUT, hashMap);
    }

    /* renamed from: q */
    public void m20883q(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("reason", str);
        m20838a(EnumC6947b.TROUBLESHOOTING_WATERFALL_OVERHEAD, hashMap);
    }
}
