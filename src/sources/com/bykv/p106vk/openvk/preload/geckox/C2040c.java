package com.bykv.p106vk.openvk.preload.geckox;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.p106vk.openvk.preload.falconx.loader.C2018a;
import com.bykv.p106vk.openvk.preload.falconx.loader.ILoader;
import com.bykv.p106vk.openvk.preload.geckox.C2031b;
import com.bykv.p106vk.openvk.preload.geckox.model.CheckRequestBodyModel;
import com.bykv.p106vk.openvk.preload.geckox.net.INetWork;
import com.bykv.p106vk.openvk.preload.geckox.p139a.p140a.AbstractC2024b;
import com.bykv.p106vk.openvk.preload.geckox.p139a.p140a.C2023a;
import com.bykv.p106vk.openvk.preload.geckox.p151e.AbstractC2070a;
import com.bykv.p106vk.openvk.preload.geckox.p152f.C2076b;
import com.bykv.p106vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2095c;
import com.bykv.p106vk.openvk.preload.geckox.utils.C2098f;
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
/* renamed from: com.bykv.vk.openvk.preload.geckox.c */
/* loaded from: classes.dex */
public final class C2040c {

    /* renamed from: a */
    private static File f6644a;

    /* renamed from: b */
    private static Context f6645b;

    /* renamed from: c */
    private static String f6646c;

    /* renamed from: f */
    private static final Set<String> f6647f = new HashSet(Arrays.asList("js", "css", "html", "ico", "jpeg", "jpg", "png", "gif", "woff", "svg", "ttf", "woff2", "webp", "otf", "sfnt"));

    /* renamed from: d */
    private Map.Entry<String, JSONObject> f6648d;

    /* renamed from: e */
    private Map.Entry<String, JSONObject> f6649e;

    /* synthetic */ C2040c(byte b2) {
        this();
    }

    /* compiled from: GeckoHubUtil.java */
    /* renamed from: com.bykv.vk.openvk.preload.geckox.c$a */
    static class a {

        /* renamed from: a */
        private static C2040c f6650a = new C2040c(0);
    }

    /* renamed from: a */
    public static C2040c m10980a(Context context) {
        f6645b = context;
        if (f6644a == null) {
            f6644a = new File(f6645b.getCacheDir() + File.separator + "gecko");
        }
        return a.f6650a;
    }

    /* renamed from: a */
    public static C2040c m10979a() {
        return a.f6650a;
    }

    private C2040c() {
    }

    /* renamed from: a */
    public static void m10984a(String str) {
        f6646c = str;
    }

    /* renamed from: a */
    public static void m10985a(String str, IStatisticMonitor iStatisticMonitor, Set<String> set, INetWork iNetWork) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C2031b.a aVar = new C2031b.a(f6645b);
        aVar.f6618b = Arrays.asList("cca47107bfcbdb211d88f3385aeede40");
        aVar.f6619c = Arrays.asList("cca47107bfcbdb211d88f3385aeede40");
        aVar.f6627k = 38L;
        aVar.f6629m = str;
        aVar.f6628l = "9999999.0.0";
        C2023a.a aVar2 = new C2023a.a();
        aVar2.f6584a = 20;
        AbstractC2024b abstractC2024b = AbstractC2024b.f6589c;
        if (abstractC2024b == null) {
            abstractC2024b = AbstractC2024b.f6587a;
        }
        aVar2.f6585b = abstractC2024b;
        aVar.f6626j = new C2023a(aVar2, (byte) 0);
        aVar.f6631o = f6644a;
        aVar.f6625i = false;
        aVar.f6630n = f6646c;
        aVar.f6622f = C2031b.m10961a();
        aVar.f6621e = C2031b.m10961a();
        aVar.f6624h = iStatisticMonitor;
        aVar.f6617a = iNetWork;
        C2031b c2031b = new C2031b(aVar, (byte) 0);
        List<String> list = c2031b.f6603g;
        if (list == null || list.isEmpty()) {
            throw new IllegalArgumentException("access key empty");
        }
        Context context = c2031b.f6597a;
        if (context != null) {
            C2098f.f6781a = context;
        }
        final C2021a c2021a = new C2021a(c2031b);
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
        if (!c2021a.m10947a()) {
            throw new IllegalArgumentException("deployments keys not in local keys");
        }
        if (!c2021a.m10948a(hashMap)) {
            throw new IllegalArgumentException("target keys not in deployments keys");
        }
        c2021a.f6565c.f6599c.execute(new Runnable() { // from class: com.bykv.vk.openvk.preload.geckox.a.1

            /* renamed from: b */
            final /* synthetic */ AbstractC2070a f6569b = null;

            /* renamed from: c */
            final /* synthetic */ Map f6570c = null;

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
                throw new UnsupportedOperationException("Method not decompiled: com.bykv.p106vk.openvk.preload.geckox.C2021a.AnonymousClass1.run():void");
            }
        });
    }

    /* renamed from: b */
    private static String m10988b(String str) {
        if (str == null) {
            return null;
        }
        int indexOf = str.indexOf("?");
        return indexOf == -1 ? str : str.substring(0, indexOf);
    }

    /* renamed from: a */
    private JSONObject m10982a(String str, String str2) {
        if (str != null && str2 != null) {
            try {
                Map.Entry<String, JSONObject> entry = this.f6648d;
                if (entry == null || !str.equals(entry.getKey())) {
                    String m11058a = C2095c.m11058a(new C2018a(f6645b, "cca47107bfcbdb211d88f3385aeede40", f6644a).getInputStream(str + "/manifest.json"));
                    if (TextUtils.isEmpty(m11058a)) {
                        return null;
                    }
                    this.f6648d = new AbstractMap.SimpleEntry(str, new JSONObject(m11058a));
                }
                Map.Entry<String, JSONObject> entry2 = this.f6649e;
                if (entry2 == null || !str.equals(entry2.getKey())) {
                    String m11058a2 = C2095c.m11058a(new C2018a(f6645b, "cca47107bfcbdb211d88f3385aeede40", f6644a).getInputStream(str + "/md5_url_map.json"));
                    if (TextUtils.isEmpty(m11058a2)) {
                        return null;
                    }
                    this.f6649e = new AbstractMap.SimpleEntry(str, new JSONObject(m11058a2));
                }
                JSONObject value = this.f6648d.getValue();
                JSONObject value2 = this.f6649e.getValue();
                String m10981a = m10981a(str2, value2);
                if (value.has(m10981a)) {
                    JSONObject jSONObject = value.getJSONObject(m10981a);
                    m10986a(value, m10981a);
                    return jSONObject;
                }
                String m10988b = m10988b(str2);
                if (m10988b == null) {
                    return null;
                }
                String m10981a2 = m10981a(m10988b, value2);
                if (value.has(m10981a2)) {
                    JSONObject jSONObject2 = value.getJSONObject(m10981a2);
                    m10986a(value, m10981a2);
                    return jSONObject2;
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* renamed from: a */
    private static String m10981a(String str, JSONObject jSONObject) {
        try {
            return jSONObject.getJSONObject(str).getString("md5");
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: a */
    private static void m10986a(JSONObject jSONObject, String str) {
        try {
            if ("once".equals(jSONObject.getJSONObject(str).optJSONObject("cacheStrategy").optString("hitStrategy"))) {
                jSONObject.remove(str);
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public static C2018a m10987b() {
        try {
            return new C2018a(f6645b, "cca47107bfcbdb211d88f3385aeede40", f6644a);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public static void m10983a(ILoader iLoader) {
        if (iLoader != null) {
            try {
                iLoader.release();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0076, code lost:
    
        return new com.bykv.p106vk.openvk.preload.geckox.model.WebResourceResponseModel(1, null);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bykv.p106vk.openvk.preload.geckox.model.WebResourceResponseModel m10989a(com.bykv.p106vk.openvk.preload.falconx.loader.ILoader r8, java.lang.String r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.p106vk.openvk.preload.geckox.C2040c.m10989a(com.bykv.vk.openvk.preload.falconx.loader.ILoader, java.lang.String, java.lang.String):com.bykv.vk.openvk.preload.geckox.model.WebResourceResponseModel");
    }

    /* renamed from: a */
    public static int m10978a(ILoader iLoader, String str) {
        if (iLoader == null || str == null) {
            return 0;
        }
        try {
            C2018a c2018a = new C2018a(f6645b, "cca47107bfcbdb211d88f3385aeede40", f6644a);
            String str2 = str + File.separator;
            if (c2018a.f6559b.get()) {
                throw new RuntimeException("released!");
            }
            C2076b c2076b = c2018a.f6558a;
            if (c2076b.f6689b.get()) {
                throw new RuntimeException("released");
            }
            if (TextUtils.isEmpty(str2)) {
                throw new RuntimeException("relativePath empty");
            }
            return c2076b.m11009a(str2.trim()).m11004b(str2);
        } catch (Throwable unused) {
            return 0;
        }
    }
}
