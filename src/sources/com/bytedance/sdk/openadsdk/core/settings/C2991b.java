package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.C2522f;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.multipro.p277d.C3141a;
import com.bytedance.sdk.openadsdk.utils.C3190y;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AdSlotSettings.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.settings.b */
/* loaded from: classes2.dex */
public class C2991b {

    /* renamed from: a */
    private static final ConcurrentHashMap<String, C2990a> f11881a = new ConcurrentHashMap<>();

    /* renamed from: a */
    public static void m16810a(boolean z) {
        String m18496a;
        File m16812b = m16812b();
        if (!m16812b.exists()) {
            if (C3136b.m18071c()) {
                m18496a = C3141a.m18112b("tt_sdk_settings", "ad_slot_conf", null);
            } else {
                m18496a = C3190y.m18495a("tt_sdk_settings", C2985o.m16723a()).m18496a("ad_slot_conf", (String) null);
            }
            if (TextUtils.isEmpty(m18496a)) {
                return;
            }
            try {
                HashMap<String, C2990a> m16813b = m16813b(new JSONArray(m18496a));
                if (m16813b.isEmpty()) {
                    return;
                }
                ConcurrentHashMap<String, C2990a> concurrentHashMap = f11881a;
                concurrentHashMap.clear();
                concurrentHashMap.putAll(m16813b);
                return;
            } catch (Exception unused) {
                return;
            }
        }
        try {
            HashMap<String, C2990a> m16813b2 = m16813b(new JSONArray(new String(C2522f.m13453d(m16812b))));
            if (m16813b2.isEmpty()) {
                return;
            }
            for (Map.Entry<String, C2990a> entry : m16813b2.entrySet()) {
                String key = entry.getKey();
                C2990a value = entry.getValue();
                if (value.f11845G && !z) {
                    C2990a c2990a = f11881a.get(key);
                    if (c2990a != null) {
                        c2990a.f11852N = value.f11851M;
                    }
                } else {
                    f11881a.put(key, value);
                }
            }
        } catch (Exception unused2) {
        }
    }

    /* renamed from: b */
    private static HashMap<String, C2990a> m16813b(JSONArray jSONArray) {
        HashMap<String, C2990a> hashMap = new HashMap<>();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                C2990a m16807a = m16807a(jSONArray.getJSONObject(i2));
                if (m16807a != null) {
                    hashMap.put(m16807a.f11855a, m16807a);
                }
            } catch (Exception unused) {
            }
        }
        return hashMap;
    }

    /* renamed from: b */
    private static File m16812b() {
        return new File(C2985o.m16723a().getFilesDir(), "tt_ads_conf");
    }

    /* renamed from: a */
    private static C2990a m16807a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return new C2990a(jSONObject);
    }

    /* renamed from: a */
    public static C2990a m16806a(String str) {
        C2990a c2990a = f11881a.get(str);
        return c2990a == null ? m16811b(str) : c2990a;
    }

    /* renamed from: b */
    private static C2990a m16811b(String str) {
        return new C2990a(str, 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b9 A[ORIG_RETURN, RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m16809a(org.json.JSONArray r5) {
        /*
            if (r5 != 0) goto L3
            return
        L3:
            java.io.File r0 = m16812b()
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
            android.content.Context r2 = com.bytedance.sdk.openadsdk.core.C2985o.m16723a()     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5d
            com.bytedance.sdk.openadsdk.utils.y r0 = com.bytedance.sdk.openadsdk.utils.C3190y.m18495a(r0, r2)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5d
            java.lang.String r2 = "ad_slot_conf"
            r0.m18497a(r2)     // Catch: java.lang.Throwable -> L5a java.lang.Exception -> L5d
            boolean r0 = r1.exists()
            if (r0 == 0) goto L56
            r1.delete()
        L56:
            com.bytedance.sdk.openadsdk.utils.C3173h.m18426a(r3)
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
            com.bytedance.sdk.openadsdk.utils.C3173h.m18426a(r2)
        L76:
            java.util.HashMap r5 = m16813b(r5)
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
            com.bytedance.sdk.openadsdk.core.settings.a r0 = (com.bytedance.sdk.openadsdk.core.settings.C2990a) r0
            boolean r2 = r0.f11845G
            if (r2 == 0) goto Lb3
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.sdk.openadsdk.core.settings.a> r2 = com.bytedance.sdk.openadsdk.core.settings.C2991b.f11881a
            java.lang.Object r1 = r2.get(r1)
            com.bytedance.sdk.openadsdk.core.settings.a r1 = (com.bytedance.sdk.openadsdk.core.settings.C2990a) r1
            if (r1 == 0) goto L88
            java.lang.String r0 = r0.f11851M
            r1.f11852N = r0
            goto L88
        Lb3:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.sdk.openadsdk.core.settings.a> r2 = com.bytedance.sdk.openadsdk.core.settings.C2991b.f11881a
            r2.put(r1, r0)
            goto L88
        Lb9:
            return
        Lba:
            boolean r0 = r1.exists()
            if (r0 == 0) goto Lc3
            r1.delete()
        Lc3:
            com.bytedance.sdk.openadsdk.utils.C3173h.m18426a(r2)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.settings.C2991b.m16809a(org.json.JSONArray):void");
    }

    /* renamed from: a */
    public static void m16808a() {
        File m16812b = m16812b();
        if (m16812b.exists()) {
            m16812b.delete();
        }
    }
}
