package com.bykv.vk.openvk.preload.geckox;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.vk.openvk.preload.geckox.a.a.a;
import com.bykv.vk.openvk.preload.geckox.b;
import com.bykv.vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.bykv.vk.openvk.preload.geckox.utils.f;
import java.io.File;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* compiled from: GeckoHubUtil.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    private static File f2139a;

    /* renamed from: b, reason: collision with root package name */
    private static Context f2140b;

    /* renamed from: c, reason: collision with root package name */
    private static String f2141c;

    /* renamed from: f, reason: collision with root package name */
    private static final Set<String> f2142f = new HashSet(Arrays.asList("js", "css", "html", "ico", "jpeg", "jpg", "png", "gif", "woff", "svg", "ttf", "woff2", "webp", "otf", "sfnt"));

    /* renamed from: d, reason: collision with root package name */
    private Map.Entry<String, JSONObject> f2143d;

    /* renamed from: e, reason: collision with root package name */
    private Map.Entry<String, JSONObject> f2144e;

    /* synthetic */ c(byte b2) {
        this();
    }

    /* compiled from: GeckoHubUtil.java */
    static class a {

        /* renamed from: a, reason: collision with root package name */
        private static c f2145a = new c(0);
    }

    public static c a(Context context) {
        f2140b = context;
        if (f2139a == null) {
            f2139a = new File(f2140b.getCacheDir() + File.separator + "gecko");
        }
        return a.f2145a;
    }

    public static c a() {
        return a.f2145a;
    }

    private c() {
    }

    public static void a(String str) {
        f2141c = str;
    }

    public static void a(String str, IStatisticMonitor iStatisticMonitor, Set<String> set, INetWork iNetWork) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        b.a aVar = new b.a(f2140b);
        aVar.f2113b = Arrays.asList("cca47107bfcbdb211d88f3385aeede40");
        aVar.f2114c = Arrays.asList("cca47107bfcbdb211d88f3385aeede40");
        aVar.f2122k = 38L;
        aVar.f2124m = str;
        aVar.f2123l = "9999999.0.0";
        a.C0103a c0103a = new a.C0103a();
        c0103a.f2079a = 20;
        com.bykv.vk.openvk.preload.geckox.a.a.b bVar = com.bykv.vk.openvk.preload.geckox.a.a.b.f2084c;
        if (bVar == null) {
            bVar = com.bykv.vk.openvk.preload.geckox.a.a.b.f2082a;
        }
        c0103a.f2080b = bVar;
        aVar.f2121j = new com.bykv.vk.openvk.preload.geckox.a.a.a(c0103a, (byte) 0);
        aVar.f2126o = f2139a;
        aVar.f2120i = false;
        aVar.f2125n = f2141c;
        aVar.f2117f = b.a();
        aVar.f2116e = b.a();
        aVar.f2119h = iStatisticMonitor;
        aVar.f2112a = iNetWork;
        b bVar2 = new b(aVar, (byte) 0);
        List<String> list = bVar2.f2098g;
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("access key empty");
        }
        Context context = bVar2.f2092a;
        if (context != null) {
            f.f2258a = context;
        }
        final com.bykv.vk.openvk.preload.geckox.a aVar2 = new com.bykv.vk.openvk.preload.geckox.a(bVar2);
        final HashMap hashMap = new HashMap();
        LinkedList linkedList = new LinkedList();
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            linkedList.add(new CheckRequestBodyModel.TargetChannel(it.next()));
        }
        hashMap.put("cca47107bfcbdb211d88f3385aeede40", linkedList);
        final String str2 = "default";
        if (TextUtils.isEmpty("default")) {
            throw new IllegalArgumentException("groupType == null");
        }
        if (!aVar2.a()) {
            throw new IllegalArgumentException("deployments keys not in local keys");
        }
        if (!aVar2.a(hashMap)) {
            throw new IllegalArgumentException("target keys not in deployments keys");
        }
        aVar2.f2060c.f2094c.execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.a.1

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ com.bykv.vk.openvk.preload.geckox.e.a f2064b = null;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ Map f2065c = null;

            /* JADX WARN: Removed duplicated region for block: B:34:0x0686 A[Catch: all -> 0x069f, TryCatch #16 {all -> 0x069f, blocks: (B:32:0x0676, B:34:0x0686, B:38:0x0690, B:40:0x069a), top: B:31:0x0676 }] */
            /* JADX WARN: Removed duplicated region for block: B:55:0x0648  */
            /* JADX WARN: Removed duplicated region for block: B:61:0x06a5  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 1729
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.geckox.a.AnonymousClass1.run():void");
            }
        });
    }

    private static String b(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf("?");
        return indexOf == -1 ? str : str.substring(0, indexOf);
    }

    private JSONObject a(String str, String str2) {
        if (str != null && str2 != null) {
            try {
                Map.Entry<String, JSONObject> entry = this.f2143d;
                if (entry == null || !str.equals(entry.getKey())) {
                    String a2 = com.bykv.vk.openvk.preload.geckox.utils.c.a(new com.bykv.vk.openvk.preload.falconx.loader.a(f2140b, "cca47107bfcbdb211d88f3385aeede40", f2139a).getInputStream(str + "/manifest.json"));
                    if (TextUtils.isEmpty(a2)) {
                        return null;
                    }
                    this.f2143d = new AbstractMap.SimpleEntry(str, new JSONObject(a2));
                }
                Map.Entry<String, JSONObject> entry2 = this.f2144e;
                if (entry2 == null || !str.equals(entry2.getKey())) {
                    String a3 = com.bykv.vk.openvk.preload.geckox.utils.c.a(new com.bykv.vk.openvk.preload.falconx.loader.a(f2140b, "cca47107bfcbdb211d88f3385aeede40", f2139a).getInputStream(str + "/md5_url_map.json"));
                    if (TextUtils.isEmpty(a3)) {
                        return null;
                    }
                    this.f2144e = new AbstractMap.SimpleEntry(str, new JSONObject(a3));
                }
                JSONObject value = this.f2143d.getValue();
                JSONObject value2 = this.f2144e.getValue();
                String a4 = a(str2, value2);
                if (value.has(a4)) {
                    JSONObject jSONObject = value.getJSONObject(a4);
                    a(value, a4);
                    return jSONObject;
                }
                String b2 = b(str2);
                if (b2 == null) {
                    return null;
                }
                String a5 = a(b2, value2);
                if (value.has(a5)) {
                    JSONObject jSONObject2 = value.getJSONObject(a5);
                    a(value, a5);
                    return jSONObject2;
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    private static String a(String str, JSONObject jSONObject) {
        try {
            return jSONObject.getJSONObject(str).getString("md5");
        } catch (Throwable unused) {
            return "";
        }
    }

    private static void a(JSONObject jSONObject, String str) {
        try {
            if ("once".equals(jSONObject.getJSONObject(str).optJSONObject("cacheStrategy").optString("hitStrategy"))) {
                jSONObject.remove(str);
            }
        } catch (Throwable unused) {
        }
    }

    public static com.bykv.vk.openvk.preload.falconx.loader.a b() {
        try {
            return new com.bykv.vk.openvk.preload.falconx.loader.a(f2140b, "cca47107bfcbdb211d88f3385aeede40", f2139a);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void a(ILoader iLoader) {
        if (iLoader != null) {
            try {
                iLoader.release();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0076, code lost:
    
        return new com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel(1, null);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel a(com.bykv.vk.openvk.preload.falconx.loader.ILoader r8, java.lang.String r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.geckox.c.a(com.bykv.vk.openvk.preload.falconx.loader.ILoader, java.lang.String, java.lang.String):com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel");
    }

    public static int a(ILoader iLoader, String str) {
        if (iLoader == null || str == null) {
            return 0;
        }
        try {
            com.bykv.vk.openvk.preload.falconx.loader.a aVar = new com.bykv.vk.openvk.preload.falconx.loader.a(f2140b, "cca47107bfcbdb211d88f3385aeede40", f2139a);
            String str2 = str + File.separator;
            if (aVar.f2056b.get()) {
                throw new RuntimeException("released!");
            }
            com.bykv.vk.openvk.preload.geckox.f.b bVar = aVar.f2055a;
            if (bVar.f2184b.get()) {
                throw new RuntimeException("released");
            }
            if (TextUtils.isEmpty(str2)) {
                throw new RuntimeException("relativePath empty");
            }
            return bVar.a(str2.trim()).b(str2);
        } catch (Throwable unused) {
            return 0;
        }
    }
}
