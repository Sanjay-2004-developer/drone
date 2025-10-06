package com.mbridge.msdk.foundation.same.a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ak;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: StaticDataPoll.java */
/* loaded from: classes3.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public static Map<String, Long> f13646a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static Map<String, List<com.mbridge.msdk.foundation.same.d.a>> f13647b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static Map<String, List<com.mbridge.msdk.foundation.same.d.a>> f13648c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static Map<String, List<com.mbridge.msdk.foundation.same.d.a>> f13649d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public static Map<String, List<com.mbridge.msdk.foundation.same.d.a>> f13650e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public static Map<String, List<com.mbridge.msdk.foundation.same.d.a>> f13651f = new HashMap();

    /* renamed from: g, reason: collision with root package name */
    public static Map<String, List<com.mbridge.msdk.foundation.same.d.a>> f13652g = new HashMap();

    /* renamed from: h, reason: collision with root package name */
    public static Map<String, List<com.mbridge.msdk.foundation.same.d.a>> f13653h = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public static Map<String, List<com.mbridge.msdk.foundation.same.d.a>> f13654i = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    public static ConcurrentHashMap<String, ConcurrentHashMap<String, com.mbridge.msdk.foundation.entity.b>> f13655j = null;

    /* renamed from: k, reason: collision with root package name */
    public static ConcurrentHashMap<String, CopyOnWriteArrayList<String>> f13656k = null;

    /* renamed from: l, reason: collision with root package name */
    public static ConcurrentHashMap<String, ConcurrentHashMap<String, String>> f13657l = null;

    /* renamed from: m, reason: collision with root package name */
    private static final String f13658m = "d";

    public static void a(String str, CampaignEx campaignEx, String str2) {
        Map<String, List<com.mbridge.msdk.foundation.same.d.a>> d2 = d(str2);
        if (campaignEx == null || d2 == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty(campaignEx.getId())) {
                return;
            }
            com.mbridge.msdk.foundation.same.d.a aVar = new com.mbridge.msdk.foundation.same.d.a(campaignEx.getId(), campaignEx.getRequestIdNotice());
            if (d2.containsKey(str)) {
                List<com.mbridge.msdk.foundation.same.d.a> list = d2.get(str);
                if (list != null && list.size() == 20) {
                    list.remove(0);
                }
                if (list != null) {
                    list.add(aVar);
                    return;
                }
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(aVar);
            d2.put(str, arrayList);
        } catch (Throwable th) {
            aa.b(f13658m, th.getMessage(), th);
        }
    }

    public static String a(String str, String str2) {
        Map<String, List<com.mbridge.msdk.foundation.same.d.a>> d2;
        List<com.mbridge.msdk.foundation.same.d.a> list;
        JSONArray jSONArray = new JSONArray();
        if (!TextUtils.isEmpty(str2)) {
            d2 = d(str2);
        } else if (f13648c.containsKey(str)) {
            d2 = f13648c;
        } else if (f13649d.containsKey(str)) {
            d2 = f13649d;
        } else if (f13650e.containsKey(str)) {
            d2 = f13650e;
        } else if (f13651f.containsKey(str)) {
            d2 = f13651f;
        } else if (f13652g.containsKey(str)) {
            d2 = f13652g;
        } else if (f13653h.containsKey(str)) {
            d2 = f13653h;
        } else {
            d2 = f13654i.containsKey(str) ? f13654i : null;
        }
        if (d2 != null) {
            try {
                if (ak.b(str) && d2.containsKey(str) && (list = d2.get(str)) != null && list.size() > 0) {
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("2", list.get(i2).a());
                        jSONObject.put("1", list.get(i2).b());
                        jSONArray.put(jSONObject);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return jSONArray.toString();
    }

    public static void a(String str, String str2, String str3, long j2, long j3, long j4) {
        if (f13655j == null) {
            f13655j = new ConcurrentHashMap<>();
        }
        try {
            if (f13655j.containsKey(str)) {
                ConcurrentHashMap<String, com.mbridge.msdk.foundation.entity.b> concurrentHashMap = f13655j.get(str);
                if (concurrentHashMap != null) {
                    com.mbridge.msdk.foundation.entity.b bVar = concurrentHashMap.get(str2);
                    if (bVar == null) {
                        com.mbridge.msdk.foundation.entity.b bVar2 = new com.mbridge.msdk.foundation.entity.b();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(str3);
                        bVar2.a(arrayList);
                        bVar2.a(j2);
                        bVar2.b(j3);
                        bVar2.c(j4);
                        concurrentHashMap.put(str2, bVar2);
                        return;
                    }
                    if (bVar.c() != null) {
                        bVar.a(j2);
                        bVar.b(j3);
                        bVar.c(j4);
                        bVar.c().add(str3);
                        return;
                    }
                    return;
                }
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(str3);
            ConcurrentHashMap<String, com.mbridge.msdk.foundation.entity.b> concurrentHashMap2 = new ConcurrentHashMap<>();
            com.mbridge.msdk.foundation.entity.b bVar3 = new com.mbridge.msdk.foundation.entity.b();
            bVar3.a(arrayList2);
            bVar3.a(j2);
            bVar3.b(j3);
            bVar3.c(j4);
            concurrentHashMap2.put(str2, bVar3);
            f13655j.put(str, concurrentHashMap2);
        } catch (Throwable th) {
            aa.d(f13658m, th.getMessage());
        }
    }

    public static void b(String str, String str2) {
        ConcurrentHashMap<String, ConcurrentHashMap<String, com.mbridge.msdk.foundation.entity.b>> concurrentHashMap;
        if (TextUtils.isEmpty(str) || (concurrentHashMap = f13655j) == null || !concurrentHashMap.containsKey(str)) {
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            f13655j.remove(str);
            return;
        }
        ConcurrentHashMap<String, com.mbridge.msdk.foundation.entity.b> concurrentHashMap2 = f13655j.get(str);
        if (concurrentHashMap2 == null || !concurrentHashMap2.containsKey(str2)) {
            return;
        }
        concurrentHashMap2.remove(str2);
    }

    public static ConcurrentHashMap<String, com.mbridge.msdk.foundation.entity.b> a(String str) {
        ConcurrentHashMap<String, ConcurrentHashMap<String, com.mbridge.msdk.foundation.entity.b>> concurrentHashMap = f13655j;
        if (concurrentHashMap == null) {
            f a2 = f.a(h.a(com.mbridge.msdk.foundation.controller.b.d().g()));
            if (a2 != null) {
                a2.d(str, "");
                f13655j = new ConcurrentHashMap<>();
            }
        } else if (concurrentHashMap.containsKey(str)) {
            return f13655j.get(str);
        }
        return null;
    }

    public static void a(String str, String str2, int i2) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        int size;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
            return;
        }
        if (f13656k == null) {
            f13656k = new ConcurrentHashMap<>();
        }
        try {
            if (f13656k.containsKey(str)) {
                copyOnWriteArrayList = f13656k.get(str);
                copyOnWriteArrayList.add(str2);
            } else {
                CopyOnWriteArrayList<String> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                copyOnWriteArrayList2.add(str2);
                f13656k.put(str, copyOnWriteArrayList2);
                copyOnWriteArrayList = copyOnWriteArrayList2;
            }
            if (copyOnWriteArrayList == null || (size = copyOnWriteArrayList.size() - i2) < 0) {
                return;
            }
            for (int i3 = 0; i3 < size; i3++) {
                copyOnWriteArrayList.remove(i3);
            }
        } catch (Exception e2) {
            aa.a(f13658m, e2.getMessage());
        }
    }

    public static void b(String str) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<String>> concurrentHashMap;
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (TextUtils.isEmpty(str) || (concurrentHashMap = f13656k) == null || !concurrentHashMap.containsKey(str) || (copyOnWriteArrayList = f13656k.get(str)) == null || copyOnWriteArrayList.size() <= 0) {
            return;
        }
        copyOnWriteArrayList.remove(0);
    }

    public static String c(String str) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<String>> concurrentHashMap;
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        return (TextUtils.isEmpty(str) || (concurrentHashMap = f13656k) == null || !concurrentHashMap.containsKey(str) || (copyOnWriteArrayList = f13656k.get(str)) == null || copyOnWriteArrayList.size() <= 0) ? "" : copyOnWriteArrayList.get(0);
    }

    public static void a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        try {
            if (f13657l == null) {
                f13657l = new ConcurrentHashMap<>();
            }
            if (f13657l.containsKey(str)) {
                if (f13657l.get(str) == null) {
                    ConcurrentHashMap<String, String> concurrentHashMap = new ConcurrentHashMap<>();
                    concurrentHashMap.put(str2, str3);
                    f13657l.put(str, concurrentHashMap);
                    return;
                }
                return;
            }
            ConcurrentHashMap<String, String> concurrentHashMap2 = new ConcurrentHashMap<>();
            concurrentHashMap2.put(str2, str3);
            f13657l.put(str, concurrentHashMap2);
        } catch (Exception e2) {
            aa.a(f13658m, e2.getMessage());
        }
    }

    public static com.mbridge.msdk.foundation.entity.c c(String str, String str2) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        com.mbridge.msdk.foundation.entity.c cVar = new com.mbridge.msdk.foundation.entity.c();
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return cVar;
        }
        try {
            ConcurrentHashMap<String, ConcurrentHashMap<String, String>> concurrentHashMap2 = f13657l;
            if (concurrentHashMap2 != null && concurrentHashMap2.containsKey(str) && (concurrentHashMap = f13657l.get(str)) != null && concurrentHashMap.containsKey(str2)) {
                cVar.b(1);
                cVar.c(concurrentHashMap.get(str2));
            }
        } catch (Exception e2) {
            aa.a(f13658m, e2.getMessage());
        }
        return cVar;
    }

    public static void d(String str, String str2) {
        ConcurrentHashMap<String, String> concurrentHashMap;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            ConcurrentHashMap<String, ConcurrentHashMap<String, String>> concurrentHashMap2 = f13657l;
            if (concurrentHashMap2 == null || !concurrentHashMap2.containsKey(str) || (concurrentHashMap = f13657l.get(str2)) == null || !concurrentHashMap.containsKey(str2)) {
                return;
            }
            concurrentHashMap.remove(str2);
        } catch (Exception e2) {
            aa.a(f13658m, e2.getMessage());
        }
    }

    private static Map<String, List<com.mbridge.msdk.foundation.same.d.a>> d(String str) {
        str.hashCode();
        switch (str) {
            case "banner":
                return f13652g;
            case "native":
                return f13648c;
            case "reward":
                return f13649d;
            case "splash":
                return f13653h;
            case "h5_native":
                return f13654i;
            case "interstitial":
                return f13651f;
            case "interactive":
                return f13650e;
            default:
                return null;
        }
    }
}
