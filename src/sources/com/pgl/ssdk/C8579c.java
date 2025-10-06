package com.pgl.ssdk;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.sdk.AppLovinMediationProvider;
import java.io.File;
import java.io.FileFilter;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: com.pgl.ssdk.c */
/* loaded from: classes4.dex */
public class C8579c {

    /* renamed from: a */
    private static final FileFilter f24622a = new C8578b();

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0022, code lost:
    
        if (r1 == null) goto L19;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String m29036a(java.lang.String r2) {
        /*
            r0 = 0
            java.io.FileReader r1 = new java.io.FileReader     // Catch: java.lang.Throwable -> L18
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L18
            java.io.BufferedReader r2 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L15
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L15
            java.lang.String r0 = r2.readLine()     // Catch: java.lang.Throwable -> L13
            r2.close()     // Catch: java.lang.Throwable -> L24
            goto L24
        L13:
            goto L1b
        L15:
            r2 = r0
            goto L1b
        L18:
            r2 = r0
            r1 = r2
        L1b:
            if (r2 == 0) goto L22
            r2.close()     // Catch: java.lang.Throwable -> L21
            goto L22
        L21:
        L22:
            if (r1 == 0) goto L29
        L24:
            r1.close()     // Catch: java.lang.Throwable -> L28
            goto L29
        L28:
        L29:
            if (r0 != 0) goto L2e
            java.lang.String r2 = "0"
            goto L32
        L2e:
            java.lang.String r2 = r0.trim()
        L32:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.C8579c.m29036a(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x004e, code lost:
    
        if (r2 == null) goto L26;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.util.HashMap m29037a() {
        /*
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1 = 0
            java.io.FileReader r2 = new java.io.FileReader     // Catch: java.lang.Throwable -> L45
            java.lang.String r3 = "/proc/cpuinfo"
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L45
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L43
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L43
        L12:
            java.lang.String r1 = r3.readLine()     // Catch: java.lang.Throwable -> L40
            if (r1 != 0) goto L1c
            r3.close()     // Catch: java.lang.Throwable -> L50
            goto L50
        L1c:
            java.lang.String r4 = ":"
            r5 = 2
            java.lang.String[] r1 = r1.split(r4, r5)     // Catch: java.lang.Throwable -> L40
            int r4 = r1.length     // Catch: java.lang.Throwable -> L40
            if (r4 >= r5) goto L27
            goto L12
        L27:
            r4 = 0
            r4 = r1[r4]     // Catch: java.lang.Throwable -> L40
            java.lang.String r4 = r4.trim()     // Catch: java.lang.Throwable -> L40
            r5 = 1
            r1 = r1[r5]     // Catch: java.lang.Throwable -> L40
            java.lang.String r1 = r1.trim()     // Catch: java.lang.Throwable -> L40
            java.lang.Object r5 = r0.get(r4)     // Catch: java.lang.Throwable -> L40
            if (r5 == 0) goto L3c
            goto L12
        L3c:
            r0.put(r4, r1)     // Catch: java.lang.Throwable -> L40
            goto L12
        L40:
            r1 = r3
            goto L47
        L43:
            goto L47
        L45:
            r2 = r1
        L47:
            if (r1 == 0) goto L4e
            r1.close()     // Catch: java.lang.Throwable -> L4d
            goto L4e
        L4d:
        L4e:
            if (r2 == 0) goto L53
        L50:
            r2.close()     // Catch: java.lang.Throwable -> L53
        L53:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.C8579c.m29037a():java.util.HashMap");
    }

    /* renamed from: b */
    public static String m29038b() {
        int i2;
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            HashMap m29037a = m29037a();
            try {
                i2 = new File("/sys/devices/system/cpu/").listFiles(f24622a).length;
            } catch (Throwable unused) {
                i2 = -1;
            }
            jSONObject.put("core", i2);
            String str2 = null;
            try {
                str = (String) m29037a.get("Hardware");
            } catch (Throwable unused2) {
                str = null;
            }
            jSONObject.put("hw", str == null ? "" : str.trim());
            jSONObject.put(AppLovinMediationProvider.MAX, m29036a("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq"));
            jSONObject.put("min", m29036a("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_min_freq"));
            try {
                str2 = (String) m29037a.get("Features");
            } catch (Throwable unused3) {
            }
            jSONObject.put("ft", str2 != null ? str2.trim() : "");
        } catch (Throwable unused4) {
        }
        String jSONObject2 = jSONObject.toString();
        return jSONObject2 == null ? JsonUtils.EMPTY_JSON : jSONObject2.trim();
    }
}
