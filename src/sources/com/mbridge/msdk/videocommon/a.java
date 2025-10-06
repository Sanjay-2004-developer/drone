package com.mbridge.msdk.videocommon;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: TemplateWebviewCache.java */
/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0306a> f16822a = new ConcurrentHashMap<>();

    /* renamed from: b, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0306a> f16823b = new ConcurrentHashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0306a> f16824c = new ConcurrentHashMap<>();

    /* renamed from: d, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0306a> f16825d = new ConcurrentHashMap<>();

    /* renamed from: e, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0306a> f16826e = new ConcurrentHashMap<>();

    /* renamed from: f, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0306a> f16827f = new ConcurrentHashMap<>();

    /* renamed from: g, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0306a> f16828g = new ConcurrentHashMap<>();

    /* renamed from: h, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0306a> f16829h = new ConcurrentHashMap<>();

    /* renamed from: i, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0306a> f16830i = new ConcurrentHashMap<>();

    /* renamed from: j, reason: collision with root package name */
    private static ConcurrentHashMap<String, C0306a> f16831j = new ConcurrentHashMap<>();

    /* compiled from: TemplateWebviewCache.java */
    /* renamed from: com.mbridge.msdk.videocommon.a$a, reason: collision with other inner class name */
    public static class C0306a {

        /* renamed from: a, reason: collision with root package name */
        private WindVaneWebView f16832a;

        /* renamed from: b, reason: collision with root package name */
        private boolean f16833b;

        public final WindVaneWebView a() {
            return this.f16832a;
        }

        public final void a(WindVaneWebView windVaneWebView) {
            this.f16832a = windVaneWebView;
        }

        public final void a(String str) {
            WindVaneWebView windVaneWebView = this.f16832a;
            if (windVaneWebView != null) {
                windVaneWebView.setTag(str);
            }
        }

        public final String b() {
            WindVaneWebView windVaneWebView = this.f16832a;
            return windVaneWebView != null ? (String) windVaneWebView.getTag() : "";
        }

        public final boolean c() {
            return this.f16833b;
        }

        public final void a(boolean z) {
            this.f16833b = z;
        }
    }

    public static C0306a a(String str) {
        if (f16828g.containsKey(str)) {
            return f16828g.get(str);
        }
        if (f16829h.containsKey(str)) {
            return f16829h.get(str);
        }
        if (f16830i.containsKey(str)) {
            return f16830i.get(str);
        }
        if (f16831j.containsKey(str)) {
            return f16831j.get(str);
        }
        return null;
    }

    public static void a(String str, C0306a c0306a, boolean z, boolean z2) {
        if (z) {
            if (z2) {
                f16829h.put(str, c0306a);
                return;
            } else {
                f16828g.put(str, c0306a);
                return;
            }
        }
        if (z2) {
            f16831j.put(str, c0306a);
        } else {
            f16830i.put(str, c0306a);
        }
    }

    public static void b(String str) {
        if (f16828g.containsKey(str)) {
            f16828g.remove(str);
        }
        if (f16830i.containsKey(str)) {
            f16830i.remove(str);
        }
        if (f16829h.containsKey(str)) {
            f16829h.remove(str);
        }
        if (f16831j.containsKey(str)) {
            f16831j.remove(str);
        }
    }

    public static void c(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : f16828g.keySet()) {
                if (!TextUtils.isEmpty(str2) && str2.startsWith(str)) {
                    f16828g.remove(str2);
                }
            }
        } else {
            f16828g.clear();
        }
        f16829h.clear();
    }

    public static void a() {
        f16830i.clear();
        f16831j.clear();
    }

    public static void d(String str) {
        for (Map.Entry<String, C0306a> entry : f16828g.entrySet()) {
            if (entry.getKey().contains(str)) {
                f16828g.remove(entry.getKey());
            }
        }
    }

    public static void e(String str) {
        for (Map.Entry<String, C0306a> entry : f16829h.entrySet()) {
            if (entry.getKey().contains(str)) {
                f16829h.remove(entry.getKey());
            }
        }
    }

    public static C0306a a(int i2, CampaignEx campaignEx) {
        if (campaignEx == null) {
            return null;
        }
        try {
            String requestIdNotice = campaignEx.getRequestIdNotice();
            if (i2 == 288) {
                requestIdNotice = campaignEx.getKeyIaUrl();
            }
            if (i2 != 94) {
                if (i2 != 287) {
                    if (i2 == 288) {
                        ConcurrentHashMap<String, C0306a> concurrentHashMap = f16825d;
                        if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
                            return f16825d.get(requestIdNotice);
                        }
                    } else {
                        ConcurrentHashMap<String, C0306a> concurrentHashMap2 = f16822a;
                        if (concurrentHashMap2 != null && concurrentHashMap2.size() > 0) {
                            return f16822a.get(requestIdNotice);
                        }
                    }
                } else if (campaignEx.isBidCampaign()) {
                    ConcurrentHashMap<String, C0306a> concurrentHashMap3 = f16824c;
                    if (concurrentHashMap3 != null && concurrentHashMap3.size() > 0) {
                        return f16824c.get(requestIdNotice);
                    }
                } else {
                    ConcurrentHashMap<String, C0306a> concurrentHashMap4 = f16827f;
                    if (concurrentHashMap4 != null && concurrentHashMap4.size() > 0) {
                        return f16827f.get(requestIdNotice);
                    }
                }
            } else if (campaignEx.isBidCampaign()) {
                ConcurrentHashMap<String, C0306a> concurrentHashMap5 = f16823b;
                if (concurrentHashMap5 != null && concurrentHashMap5.size() > 0) {
                    return f16823b.get(requestIdNotice);
                }
            } else {
                ConcurrentHashMap<String, C0306a> concurrentHashMap6 = f16826e;
                if (concurrentHashMap6 != null && concurrentHashMap6.size() > 0) {
                    return f16826e.get(requestIdNotice);
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    public static void b(int i2, CampaignEx campaignEx) {
        if (campaignEx == null) {
            return;
        }
        try {
            String requestIdNotice = campaignEx.getRequestIdNotice();
            if (i2 == 288) {
                requestIdNotice = campaignEx.getKeyIaUrl();
            }
            if (i2 == 94) {
                if (campaignEx.isBidCampaign()) {
                    ConcurrentHashMap<String, C0306a> concurrentHashMap = f16823b;
                    if (concurrentHashMap != null) {
                        concurrentHashMap.remove(requestIdNotice);
                        return;
                    }
                    return;
                }
                ConcurrentHashMap<String, C0306a> concurrentHashMap2 = f16826e;
                if (concurrentHashMap2 != null) {
                    concurrentHashMap2.remove(requestIdNotice);
                    return;
                }
                return;
            }
            if (i2 != 287) {
                if (i2 == 288) {
                    ConcurrentHashMap<String, C0306a> concurrentHashMap3 = f16825d;
                    if (concurrentHashMap3 != null) {
                        concurrentHashMap3.remove(requestIdNotice);
                        return;
                    }
                    return;
                }
                ConcurrentHashMap<String, C0306a> concurrentHashMap4 = f16822a;
                if (concurrentHashMap4 != null) {
                    concurrentHashMap4.remove(requestIdNotice);
                    return;
                }
                return;
            }
            if (campaignEx.isBidCampaign()) {
                ConcurrentHashMap<String, C0306a> concurrentHashMap5 = f16824c;
                if (concurrentHashMap5 != null) {
                    concurrentHashMap5.remove(requestIdNotice);
                    return;
                }
                return;
            }
            ConcurrentHashMap<String, C0306a> concurrentHashMap6 = f16827f;
            if (concurrentHashMap6 != null) {
                concurrentHashMap6.remove(requestIdNotice);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public static void a(int i2, String str, C0306a c0306a) {
        try {
            if (i2 == 94) {
                if (f16823b == null) {
                    f16823b = new ConcurrentHashMap<>();
                }
                f16823b.put(str, c0306a);
            } else {
                if (i2 != 287) {
                    return;
                }
                if (f16824c == null) {
                    f16824c = new ConcurrentHashMap<>();
                }
                f16824c.put(str, c0306a);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    public static void b(int i2, String str, C0306a c0306a) {
        try {
            if (i2 == 94) {
                if (f16826e == null) {
                    f16826e = new ConcurrentHashMap<>();
                }
                f16826e.put(str, c0306a);
            } else if (i2 == 287) {
                if (f16827f == null) {
                    f16827f = new ConcurrentHashMap<>();
                }
                f16827f.put(str, c0306a);
            } else if (i2 == 288) {
                if (f16825d == null) {
                    f16825d = new ConcurrentHashMap<>();
                }
                f16825d.put(str, c0306a);
            } else {
                if (f16822a == null) {
                    f16822a = new ConcurrentHashMap<>();
                }
                f16822a.put(str, c0306a);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }
}
