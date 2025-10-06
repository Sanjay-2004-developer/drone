package com.mbridge.msdk.mbbid.common;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.same.report.C7697m;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7719ah;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.mbbid.out.BidConstants;
import com.mbridge.msdk.p312c.C7354f;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;

/* compiled from: BidCommon.java */
/* renamed from: com.mbridge.msdk.mbbid.common.b */
/* loaded from: classes3.dex */
public final class C7816b extends C7813a {

    /* renamed from: a */
    public static Map<String, String> f21615a = new HashMap();

    /* renamed from: b */
    public static JSONArray f21616b;

    /* renamed from: a */
    public static String m26819a(Context context, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(BidConstants.BID_FILTER_KEY_UNIT_ID, str);
        return m26820a(context, hashMap);
    }

    /* renamed from: a */
    public static String m26820a(Context context, Map<String, String> map) {
        String str;
        f21615a = map;
        try {
            if (C7535b.m25216d().m25238g() == null) {
                C7535b.m25216d().m25229b(context);
            }
            if (f21616b == null) {
                f21616b = C7354f.m24384a().m24403g(C7535b.m25216d().m25239h()).m24337i();
            }
            str = SameMD5.getMD5(C7717af.m26279c());
            try {
                if (m26824b(context, str)) {
                    return "";
                }
                Map<String, String> map2 = f21615a;
                return C7813a.m26802a(context, (map2 == null || !map2.containsKey(BidConstants.BID_FILTER_KEY_UNIT_ID)) ? "" : f21615a.get(BidConstants.BID_FILTER_KEY_UNIT_ID), str);
            } catch (Exception unused) {
                return C7813a.m26802a(context, "", str);
            }
        } catch (Exception unused2) {
            str = "";
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x00ca, code lost:
    
        r3 = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00d0, code lost:
    
        if (r13 <= 0) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00e1, code lost:
    
        if ((r3 - r13) >= (r8.optInt("ttl") * 1000)) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x010a, code lost:
    
        m26821a(r18, r10, r3);
        r0 = 1;
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x010f, code lost:
    
        r4 = r3;
        r3 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00fb, code lost:
    
        if ((r8.optDouble("rate") * 100.0d) < new java.util.Random().nextInt(100)) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00fd, code lost:
    
        r0 = 1;
        r3 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0102, code lost:
    
        r5 = r0;
        r0 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0100, code lost:
    
        r0 = 2;
        r3 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0105, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0106, code lost:
    
        r4 = r0;
        r3 = r8;
        r0 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0112, code lost:
    
        m26821a(r18, r10, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0115, code lost:
    
        r3 = r8;
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0118, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0119, code lost:
    
        r4 = r0;
        r3 = r8;
        r0 = 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x013a A[Catch: all -> 0x0273, TryCatch #0 {all -> 0x0273, blocks: (B:27:0x0130, B:29:0x013a, B:31:0x018c, B:33:0x0192, B:34:0x01ad, B:36:0x01c8, B:38:0x01d0, B:39:0x01f3, B:41:0x01fd, B:42:0x0221, B:44:0x022b, B:45:0x024f, B:47:0x025f, B:48:0x026b), top: B:26:0x0130 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0282 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0284 A[ORIG_RETURN, RETURN] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean m26824b(android.content.Context r18, java.lang.String r19) {
        /*
            Method dump skipped, instructions count: 651
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbbid.common.C7816b.m26824b(android.content.Context, java.lang.String):boolean");
    }

    /* renamed from: a */
    private static void m26821a(Context context, String str, long j2) {
        C7719ah.m26314a(context, str, Long.valueOf(j2));
    }

    /* renamed from: a */
    private static boolean m26823a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        if (str.equals(str2)) {
            return true;
        }
        for (String str3 : str.split("-")) {
            if (!TextUtils.isEmpty(str3) && str3.length() > 2 && str3.startsWith("{") && str3.endsWith("}")) {
                String substring = str3.substring(1, str3.length() - 1);
                Map<String, String> map = f21615a;
                if (map != null && map.containsKey(substring)) {
                    String valueOf = String.valueOf(f21615a.get(substring));
                    if (!TextUtils.isEmpty(valueOf)) {
                        str = str.replace(str3, valueOf + "");
                    }
                } else if (BidConstants.BID_FILTER_KEY_NETWORK.equals(str3)) {
                    str = str.replace(str3, C7748w.m26456r(C7535b.m25216d().m25238g()) + "");
                }
            }
        }
        return str.equals(str2);
    }

    /* renamed from: a */
    private static void m26822a(String str, int i2) {
        String str2;
        String str3;
        Map<String, String> map = f21615a;
        if (map != null) {
            String str4 = map.containsKey(BidConstants.BID_FILTER_KEY_UNIT_ID) ? f21615a.get(BidConstants.BID_FILTER_KEY_UNIT_ID) : "";
            if (f21615a.containsKey(BidConstants.BID_FILTER_KEY_AD_TYPE)) {
                str2 = str4;
                str3 = f21615a.get(BidConstants.BID_FILTER_KEY_AD_TYPE);
            } else {
                str2 = str4;
                str3 = "";
            }
        } else {
            str2 = "";
            str3 = str2;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("filter", i2 + "");
        C7697m.m26065a().m26087a("2000124", str, "buyer_id", str2, str3, hashMap);
    }
}
