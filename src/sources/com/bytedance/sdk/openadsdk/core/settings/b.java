package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.utils.y;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AdSlotSettings.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static final ConcurrentHashMap<String, a> f6751a = new ConcurrentHashMap<>();

    public static void a(boolean z) {
        String a2;
        File b2 = b();
        if (!b2.exists()) {
            if (com.bytedance.sdk.openadsdk.multipro.b.c()) {
                a2 = com.bytedance.sdk.openadsdk.multipro.d.a.b("tt_sdk_settings", "ad_slot_conf", null);
            } else {
                a2 = y.a("tt_sdk_settings", com.bytedance.sdk.openadsdk.core.o.a()).a("ad_slot_conf", (String) null);
            }
            if (TextUtils.isEmpty(a2)) {
                return;
            }
            try {
                HashMap<String, a> b3 = b(new JSONArray(a2));
                if (b3.isEmpty()) {
                    return;
                }
                ConcurrentHashMap<String, a> concurrentHashMap = f6751a;
                concurrentHashMap.clear();
                concurrentHashMap.putAll(b3);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        try {
            HashMap<String, a> b4 = b(new JSONArray(new String(com.bytedance.sdk.component.utils.f.d(b2))));
            if (b4.isEmpty()) {
                return;
            }
            for (Map.Entry<String, a> entry : b4.entrySet()) {
                String key = entry.getKey();
                a value = entry.getValue();
                if (value.G && !z) {
                    a aVar = f6751a.get(key);
                    if (aVar != null) {
                        aVar.N = value.M;
                    }
                } else {
                    f6751a.put(key, value);
                }
            }
        } catch (Exception unused2) {
        }
    }

    private static HashMap<String, a> b(JSONArray jSONArray) {
        HashMap<String, a> hashMap = new HashMap<>();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                a a2 = a(jSONArray.getJSONObject(i2));
                if (a2 != null) {
                    hashMap.put(a2.f6732a, a2);
                }
            } catch (Exception unused) {
            }
        }
        return hashMap;
    }

    private static File b() {
        return new File(com.bytedance.sdk.openadsdk.core.o.a().getFilesDir(), "tt_ads_conf");
    }

    private static a a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return new a(jSONObject);
    }

    public static a a(String str) {
        a aVar = f6751a.get(str);
        return aVar == null ? b(str) : aVar;
    }

    private static a b(String str) {
        return new a(str, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b9 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(org.json.JSONArray r5) {
        /*
            if (r5 != 0) goto L3
            return
        L3:
            java.io.File r0 = b()
            java.io.File r1 = new java.io.File
            java.lang.String r2 = r0.getParent()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = r0.getName()
            r3.append(r4)
            java.lang.String r4 = ".tmp"
            r3.append(r4)
            java.lang.String r3 = r3.toString()
            r1.<init>(r2, r3)
            r2 = 0
            boolean r3 = r1.exists()     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L62
            if (r3 == 0) goto L2f
            r1.delete()     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L62
        L2f:
            java.io.FileWriter r3 = new java.io.FileWriter     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L62
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L60 java.lang.Exception -> L62
            java.lang.String r2 = r5.toString()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5d
            r3.write(r2)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5d
            r1.renameTo(r0)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5d
            java.lang.String r0 = "tt_sdk_settings"
            android.content.Context r2 = com.bytedance.sdk.openadsdk.core.o.a()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5d
            com.bytedance.sdk.openadsdk.utils.y r0 = com.bytedance.sdk.openadsdk.utils.y.a(r0, r2)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5d
            java.lang.String r2 = "ad_slot_conf"
            r0.a(r2)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5d
            boolean r0 = r1.exists()
            if (r0 == 0) goto L56
            r1.delete()
        L56:
            com.bytedance.sdk.openadsdk.utils.h.a(r3)
            goto L76
        L5a:
            r5 = move-exception
            r2 = r3
            goto Lba
        L5d:
            r0 = move-exception
            r2 = r3
            goto L63
        L60:
            r5 = move-exception
            goto Lba
        L62:
            r0 = move-exception
        L63:
            java.lang.String r3 = "SdkSettings.AdSlot"
            java.lang.String r4 = "saveAdSlotToLocal: "
            android.util.Log.e(r3, r4, r0)     // Catch: java.lang.Throwable -> L60
            boolean r0 = r1.exists()
            if (r0 == 0) goto L73
            r1.delete()
        L73:
            com.bytedance.sdk.openadsdk.utils.h.a(r2)
        L76:
            java.util.HashMap r5 = b(r5)
            boolean r0 = r5.isEmpty()
            if (r0 != 0) goto Lb9
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L88:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lb9
            java.lang.Object r0 = r5.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            com.bytedance.sdk.openadsdk.core.settings.a r0 = (com.bytedance.sdk.openadsdk.core.settings.a) r0
            boolean r2 = r0.G
            if (r2 == 0) goto Lb3
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.sdk.openadsdk.core.settings.a> r2 = com.bytedance.sdk.openadsdk.core.settings.b.f6751a
            java.lang.Object r1 = r2.get(r1)
            com.bytedance.sdk.openadsdk.core.settings.a r1 = (com.bytedance.sdk.openadsdk.core.settings.a) r1
            if (r1 == 0) goto L88
            java.lang.String r0 = r0.M
            r1.N = r0
            goto L88
        Lb3:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.sdk.openadsdk.core.settings.a> r2 = com.bytedance.sdk.openadsdk.core.settings.b.f6751a
            r2.put(r1, r0)
            goto L88
        Lb9:
            return
        Lba:
            boolean r0 = r1.exists()
            if (r0 == 0) goto Lc3
            r1.delete()
        Lc3:
            com.bytedance.sdk.openadsdk.utils.h.a(r2)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.settings.b.a(org.json.JSONArray):void");
    }

    public static void a() {
        File b2 = b();
        if (b2.exists()) {
            b2.delete();
        }
    }
}
