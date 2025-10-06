package com.mbridge.msdk.foundation.same.p339a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7589b;
import com.mbridge.msdk.foundation.entity.C7590c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7544f;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.same.p342d.C7624a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7722ak;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: StaticDataPoll.java */
/* renamed from: com.mbridge.msdk.foundation.same.a.d */
/* loaded from: classes3.dex */
public class C7608d {

    /* renamed from: a */
    public static Map<String, Long> f20509a = new HashMap();

    /* renamed from: b */
    public static Map<String, List<C7624a>> f20510b = new HashMap();

    /* renamed from: c */
    public static Map<String, List<C7624a>> f20511c = new HashMap();

    /* renamed from: d */
    public static Map<String, List<C7624a>> f20512d = new HashMap();

    /* renamed from: e */
    public static Map<String, List<C7624a>> f20513e = new HashMap();

    /* renamed from: f */
    public static Map<String, List<C7624a>> f20514f = new HashMap();

    /* renamed from: g */
    public static Map<String, List<C7624a>> f20515g = new HashMap();

    /* renamed from: h */
    public static Map<String, List<C7624a>> f20516h = new HashMap();

    /* renamed from: i */
    public static Map<String, List<C7624a>> f20517i = new HashMap();

    /* renamed from: j */
    public static ConcurrentHashMap<String, ConcurrentHashMap<String, C7589b>> f20518j = null;

    /* renamed from: k */
    public static ConcurrentHashMap<String, CopyOnWriteArrayList<String>> f20519k = null;

    /* renamed from: l */
    public static ConcurrentHashMap<String, ConcurrentHashMap<String, String>> f20520l = null;

    /* renamed from: m */
    private static final String f20521m = "d";

    /* renamed from: a */
    public static void m25660a(String str, CampaignEx campaignEx, String str2) {
        Map<String, List<C7624a>> m25668d = m25668d(str2);
        if (campaignEx == null || m25668d == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(campaignEx.getId())) {
                return;
            }
            C7624a c7624a = new C7624a(campaignEx.getId(), campaignEx.getRequestIdNotice());
            if (m25668d.containsKey(str)) {
                List<C7624a> list = m25668d.get(str);
                if (list != null && list.size() == 20) {
                    list.remove(0);
                }
                if (list != null) {
                    list.add(c7624a);
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(c7624a);
            m25668d.put(str, arrayList);
        } catch (Throwable th) {
            C7712aa.m26196b(f20521m, th.getMessage(), th);
        }
    }

    /* renamed from: a */
    public static String m25658a(String str, String str2) {
        Map<String, List<C7624a>> m25668d;
        List<C7624a> list;
        JSONArray jSONArray = new JSONArray();
        if (!TextUtils.isEmpty(str2)) {
            m25668d = m25668d(str2);
        } else if (f20511c.containsKey(str)) {
            m25668d = f20511c;
        } else if (f20512d.containsKey(str)) {
            m25668d = f20512d;
        } else if (f20513e.containsKey(str)) {
            m25668d = f20513e;
        } else if (f20514f.containsKey(str)) {
            m25668d = f20514f;
        } else if (f20515g.containsKey(str)) {
            m25668d = f20515g;
        } else if (f20516h.containsKey(str)) {
            m25668d = f20516h;
        } else {
            m25668d = f20517i.containsKey(str) ? f20517i : null;
        }
        if (m25668d != null) {
            try {
                if (C7722ak.m26318b(str) && m25668d.containsKey(str) && (list = m25668d.get(str)) != null && list.size() > 0) {
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("2", list.get(i2).m25739a());
                        jSONObject.put("1", list.get(i2).m25740b());
                        jSONArray.put(jSONObject);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return jSONArray.toString();
    }

    /* renamed from: a */
    public static void m25663a(String str, String str2, String str3, long j2, long j3, long j4) {
        if (f20518j == null) {
            f20518j = new ConcurrentHashMap<>();
        }
        try {
            if (f20518j.containsKey(str)) {
                ConcurrentHashMap<String, C7589b> concurrentHashMap = f20518j.get(str);
                if (concurrentHashMap != null) {
                    C7589b c7589b = concurrentHashMap.get(str2);
                    if (c7589b == null) {
                        C7589b c7589b2 = new C7589b();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(str3);
                        c7589b2.m25420a(arrayList);
                        c7589b2.m25418a(j2);
                        c7589b2.m25423b(j3);
                        c7589b2.m25427c(j4);
                        concurrentHashMap.put(str2, c7589b2);
                        return;
                    }
                    if (c7589b.m25425c() != null) {
                        c7589b.m25418a(j2);
                        c7589b.m25423b(j3);
                        c7589b.m25427c(j4);
                        c7589b.m25425c().add(str3);
                        return;
                    }
                    return;
                }
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(str3);
            ConcurrentHashMap<String, C7589b> concurrentHashMap2 = new ConcurrentHashMap<>();
            C7589b c7589b3 = new C7589b();
            c7589b3.m25420a(arrayList2);
            c7589b3.m25418a(j2);
            c7589b3.m25423b(j3);
            c7589b3.m25427c(j4);
            concurrentHashMap2.put(str2, c7589b3);
            f20518j.put(str, concurrentHashMap2);
        } catch (Throwable th) {
            C7712aa.m26198d(f20521m, th.getMessage());
        }
    }

    /* renamed from: b */
    public static void m25665b(String str, String str2) {
        ConcurrentHashMap<String, ConcurrentHashMap<String, C7589b>> concurrentHashMap;
        if (TextUtils.isEmpty(str) || (concurrentHashMap = f20518j) == null || !concurrentHashMap.containsKey(str)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            f20518j.remove(str);
            return;
        }
        ConcurrentHashMap<String, C7589b> concurrentHashMap2 = f20518j.get(str);
        if (concurrentHashMap2 == null || !concurrentHashMap2.containsKey(str2)) {
            return;
        }
        concurrentHashMap2.remove(str2);
    }

    /* renamed from: a */
    public static ConcurrentHashMap<String, C7589b> m25659a(String str) {
        ConcurrentHashMap<String, ConcurrentHashMap<String, C7589b>> concurrentHashMap = f20518j;
        if (concurrentHashMap == null) {
            C7544f m25294a = C7544f.m25294a(C7546h.m25341a(C7535b.m25216d().m25238g()));
            if (m25294a != null) {
                m25294a.m25329d(str, "");
                f20518j = new ConcurrentHashMap<>();
            }
        } else if (concurrentHashMap.containsKey(str)) {
            return f20518j.get(str);
        }
        return null;
    }

    /* renamed from: a */
    public static void m25661a(String str, String str2, int i2) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        int size;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        if (f20519k == null) {
            f20519k = new ConcurrentHashMap<>();
        }
        try {
            if (f20519k.containsKey(str)) {
                copyOnWriteArrayList = f20519k.get(str);
                copyOnWriteArrayList.add(str2);
            } else {
                CopyOnWriteArrayList<String> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                copyOnWriteArrayList2.add(str2);
                f20519k.put(str, copyOnWriteArrayList2);
                copyOnWriteArrayList = copyOnWriteArrayList2;
            }
            if (copyOnWriteArrayList == null || (size = copyOnWriteArrayList.size() - i2) < 0) {
                return;
            }
            for (int i3 = 0; i3 < size; i3++) {
                copyOnWriteArrayList.remove(i3);
            }
        } catch (Exception e2) {
            C7712aa.m26192a(f20521m, e2.getMessage());
        }
    }

    /* renamed from: b */
    public static void m25664b(String str) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<String>> concurrentHashMap;
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (TextUtils.isEmpty(str) || (concurrentHashMap = f20519k) == null || !concurrentHashMap.containsKey(str) || (copyOnWriteArrayList = f20519k.get(str)) == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        copyOnWriteArrayList.remove(0);
    }

    /* renamed from: c */
    public static String m25667c(String str) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<String>> concurrentHashMap;
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        return (TextUtils.isEmpty(str) || (concurrentHashMap = f20519k) == null || !concurrentHashMap.containsKey(str) || (copyOnWriteArrayList = f20519k.get(str)) == null || copyOnWriteArrayList.size() <= 0) ? "" : copyOnWriteArrayList.get(0);
    }

    /* renamed from: a */
    public static void m25662a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        try {
            if (f20520l == null) {
                f20520l = new ConcurrentHashMap<>();
            }
            if (f20520l.containsKey(str)) {
                if (f20520l.get(str) == null) {
                    ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
                    concurrentHashMap.put(str2, str3);
                    f20520l.put(str, concurrentHashMap);
                    return;
                }
                return;
            }
            ConcurrentHashMap<String, String> concurrentHashMap2 = new ConcurrentHashMap<>();
            concurrentHashMap2.put(str2, str3);
            f20520l.put(str, concurrentHashMap2);
        } catch (Exception e2) {
            C7712aa.m26192a(f20521m, e2.getMessage());
        }
    }

    /* renamed from: c */
    public static C7590c m25666c(String str, String str2) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        C7590c c7590c = new C7590c();
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return c7590c;
        }
        try {
            ConcurrentHashMap<String, ConcurrentHashMap<String, String>> concurrentHashMap2 = f20520l;
            if (concurrentHashMap2 != null && concurrentHashMap2.containsKey(str) && (concurrentHashMap = f20520l.get(str)) != null && concurrentHashMap.containsKey(str2)) {
                c7590c.m25436b(1);
                c7590c.m25439c(concurrentHashMap.get(str2));
            }
        } catch (Exception e2) {
            C7712aa.m26192a(f20521m, e2.getMessage());
        }
        return c7590c;
    }

    /* renamed from: d */
    public static void m25669d(String str, String str2) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            ConcurrentHashMap<String, ConcurrentHashMap<String, String>> concurrentHashMap2 = f20520l;
            if (concurrentHashMap2 == null || !concurrentHashMap2.containsKey(str) || (concurrentHashMap = f20520l.get(str2)) == null || !concurrentHashMap.containsKey(str2)) {
                return;
            }
            concurrentHashMap.remove(str2);
        } catch (Exception e2) {
            C7712aa.m26192a(f20521m, e2.getMessage());
        }
    }

    /* renamed from: d */
    private static Map<String, List<C7624a>> m25668d(String str) {
        str.hashCode();
        switch (str) {
            case "banner":
                return f20515g;
            case "native":
                return f20511c;
            case "reward":
                return f20512d;
            case "splash":
                return f20516h;
            case "h5_native":
                return f20517i;
            case "interstitial":
                return f20514f;
            case "interactive":
                return f20513e;
            default:
                return null;
        }
    }
}
