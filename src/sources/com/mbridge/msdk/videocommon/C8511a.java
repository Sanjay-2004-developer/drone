package com.mbridge.msdk.videocommon;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: TemplateWebviewCache.java */
/* renamed from: com.mbridge.msdk.videocommon.a */
/* loaded from: classes4.dex */
public final class C8511a {

    /* renamed from: a */
    private static ConcurrentHashMap<String, a> f24328a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private static ConcurrentHashMap<String, a> f24329b = new ConcurrentHashMap<>();

    /* renamed from: c */
    private static ConcurrentHashMap<String, a> f24330c = new ConcurrentHashMap<>();

    /* renamed from: d */
    private static ConcurrentHashMap<String, a> f24331d = new ConcurrentHashMap<>();

    /* renamed from: e */
    private static ConcurrentHashMap<String, a> f24332e = new ConcurrentHashMap<>();

    /* renamed from: f */
    private static ConcurrentHashMap<String, a> f24333f = new ConcurrentHashMap<>();

    /* renamed from: g */
    private static ConcurrentHashMap<String, a> f24334g = new ConcurrentHashMap<>();

    /* renamed from: h */
    private static ConcurrentHashMap<String, a> f24335h = new ConcurrentHashMap<>();

    /* renamed from: i */
    private static ConcurrentHashMap<String, a> f24336i = new ConcurrentHashMap<>();

    /* renamed from: j */
    private static ConcurrentHashMap<String, a> f24337j = new ConcurrentHashMap<>();

    /* compiled from: TemplateWebviewCache.java */
    /* renamed from: com.mbridge.msdk.videocommon.a$a */
    public static class a {

        /* renamed from: a */
        private WindVaneWebView f24338a;

        /* renamed from: b */
        private boolean f24339b;

        /* renamed from: a */
        public final WindVaneWebView m28690a() {
            return this.f24338a;
        }

        /* renamed from: a */
        public final void m28691a(WindVaneWebView windVaneWebView) {
            this.f24338a = windVaneWebView;
        }

        /* renamed from: a */
        public final void m28692a(String str) {
            WindVaneWebView windVaneWebView = this.f24338a;
            if (windVaneWebView != null) {
                windVaneWebView.setTag(str);
            }
        }

        /* renamed from: b */
        public final String m28694b() {
            WindVaneWebView windVaneWebView = this.f24338a;
            return windVaneWebView != null ? (String) windVaneWebView.getTag() : "";
        }

        /* renamed from: c */
        public final boolean m28695c() {
            return this.f24339b;
        }

        /* renamed from: a */
        public final void m28693a(boolean z) {
            this.f24339b = z;
        }
    }

    /* renamed from: a */
    public static a m28680a(String str) {
        if (f24334g.containsKey(str)) {
            return f24334g.get(str);
        }
        if (f24335h.containsKey(str)) {
            return f24335h.get(str);
        }
        if (f24336i.containsKey(str)) {
            return f24336i.get(str);
        }
        if (f24337j.containsKey(str)) {
            return f24337j.get(str);
        }
        return null;
    }

    /* renamed from: a */
    public static void m28683a(String str, a aVar, boolean z, boolean z2) {
        if (z) {
            if (z2) {
                f24335h.put(str, aVar);
                return;
            } else {
                f24334g.put(str, aVar);
                return;
            }
        }
        if (z2) {
            f24337j.put(str, aVar);
        } else {
            f24336i.put(str, aVar);
        }
    }

    /* renamed from: b */
    public static void m28686b(String str) {
        if (f24334g.containsKey(str)) {
            f24334g.remove(str);
        }
        if (f24336i.containsKey(str)) {
            f24336i.remove(str);
        }
        if (f24335h.containsKey(str)) {
            f24335h.remove(str);
        }
        if (f24337j.containsKey(str)) {
            f24337j.remove(str);
        }
    }

    /* renamed from: c */
    public static void m28687c(String str) {
        if (!TextUtils.isEmpty(str)) {
            for (String str2 : f24334g.keySet()) {
                if (!TextUtils.isEmpty(str2) && str2.startsWith(str)) {
                    f24334g.remove(str2);
                }
            }
        } else {
            f24334g.clear();
        }
        f24335h.clear();
    }

    /* renamed from: a */
    public static void m28681a() {
        f24336i.clear();
        f24337j.clear();
    }

    /* renamed from: d */
    public static void m28688d(String str) {
        for (Map.Entry<String, a> entry : f24334g.entrySet()) {
            if (entry.getKey().contains(str)) {
                f24334g.remove(entry.getKey());
            }
        }
    }

    /* renamed from: e */
    public static void m28689e(String str) {
        for (Map.Entry<String, a> entry : f24335h.entrySet()) {
            if (entry.getKey().contains(str)) {
                f24335h.remove(entry.getKey());
            }
        }
    }

    /* renamed from: a */
    public static a m28679a(int i2, CampaignEx campaignEx) {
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
                        ConcurrentHashMap<String, a> concurrentHashMap = f24331d;
                        if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
                            return f24331d.get(requestIdNotice);
                        }
                    } else {
                        ConcurrentHashMap<String, a> concurrentHashMap2 = f24328a;
                        if (concurrentHashMap2 != null && concurrentHashMap2.size() > 0) {
                            return f24328a.get(requestIdNotice);
                        }
                    }
                } else if (campaignEx.isBidCampaign()) {
                    ConcurrentHashMap<String, a> concurrentHashMap3 = f24330c;
                    if (concurrentHashMap3 != null && concurrentHashMap3.size() > 0) {
                        return f24330c.get(requestIdNotice);
                    }
                } else {
                    ConcurrentHashMap<String, a> concurrentHashMap4 = f24333f;
                    if (concurrentHashMap4 != null && concurrentHashMap4.size() > 0) {
                        return f24333f.get(requestIdNotice);
                    }
                }
            } else if (campaignEx.isBidCampaign()) {
                ConcurrentHashMap<String, a> concurrentHashMap5 = f24329b;
                if (concurrentHashMap5 != null && concurrentHashMap5.size() > 0) {
                    return f24329b.get(requestIdNotice);
                }
            } else {
                ConcurrentHashMap<String, a> concurrentHashMap6 = f24332e;
                if (concurrentHashMap6 != null && concurrentHashMap6.size() > 0) {
                    return f24332e.get(requestIdNotice);
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: b */
    public static void m28684b(int i2, CampaignEx campaignEx) {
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
                    ConcurrentHashMap<String, a> concurrentHashMap = f24329b;
                    if (concurrentHashMap != null) {
                        concurrentHashMap.remove(requestIdNotice);
                        return;
                    }
                    return;
                }
                ConcurrentHashMap<String, a> concurrentHashMap2 = f24332e;
                if (concurrentHashMap2 != null) {
                    concurrentHashMap2.remove(requestIdNotice);
                    return;
                }
                return;
            }
            if (i2 != 287) {
                if (i2 == 288) {
                    ConcurrentHashMap<String, a> concurrentHashMap3 = f24331d;
                    if (concurrentHashMap3 != null) {
                        concurrentHashMap3.remove(requestIdNotice);
                        return;
                    }
                    return;
                }
                ConcurrentHashMap<String, a> concurrentHashMap4 = f24328a;
                if (concurrentHashMap4 != null) {
                    concurrentHashMap4.remove(requestIdNotice);
                    return;
                }
                return;
            }
            if (campaignEx.isBidCampaign()) {
                ConcurrentHashMap<String, a> concurrentHashMap5 = f24330c;
                if (concurrentHashMap5 != null) {
                    concurrentHashMap5.remove(requestIdNotice);
                    return;
                }
                return;
            }
            ConcurrentHashMap<String, a> concurrentHashMap6 = f24333f;
            if (concurrentHashMap6 != null) {
                concurrentHashMap6.remove(requestIdNotice);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m28682a(int i2, String str, a aVar) {
        try {
            if (i2 == 94) {
                if (f24329b == null) {
                    f24329b = new ConcurrentHashMap<>();
                }
                f24329b.put(str, aVar);
            } else {
                if (i2 != 287) {
                    return;
                }
                if (f24330c == null) {
                    f24330c = new ConcurrentHashMap<>();
                }
                f24330c.put(str, aVar);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public static void m28685b(int i2, String str, a aVar) {
        try {
            if (i2 == 94) {
                if (f24332e == null) {
                    f24332e = new ConcurrentHashMap<>();
                }
                f24332e.put(str, aVar);
            } else if (i2 == 287) {
                if (f24333f == null) {
                    f24333f = new ConcurrentHashMap<>();
                }
                f24333f.put(str, aVar);
            } else if (i2 == 288) {
                if (f24331d == null) {
                    f24331d = new ConcurrentHashMap<>();
                }
                f24331d.put(str, aVar);
            } else {
                if (f24328a == null) {
                    f24328a = new ConcurrentHashMap<>();
                }
                f24328a.put(str, aVar);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
    }
}
