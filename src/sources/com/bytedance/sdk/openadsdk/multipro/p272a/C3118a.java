package com.bytedance.sdk.openadsdk.multipro.p272a;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.p189e.p190a.InterfaceC2477g;
import com.bytedance.sdk.openadsdk.core.C2891e;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.multipro.C3136b;
import com.bytedance.sdk.openadsdk.multipro.C3140d;
import com.bytedance.sdk.openadsdk.multipro.aidl.C3122a;
import com.bytedance.sdk.openadsdk.multipro.aidl.p273a.BinderC3128f;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: DBMultiAdapter.java */
/* renamed from: com.bytedance.sdk.openadsdk.multipro.a.a */
/* loaded from: classes2.dex */
public class C3118a {

    /* renamed from: a */
    public static InterfaceC2477g f12904a;

    /* renamed from: b */
    private static final ConcurrentHashMap<String, Object> f12905b = new ConcurrentHashMap<>();

    /* renamed from: a */
    public static InterfaceC2477g m18029a(Context context) {
        if (context == null) {
            try {
                C2985o.m16723a();
            } catch (Throwable unused) {
                C3164ac.m18316h("binder error");
            }
        }
        if (f12904a == null) {
            if (C3136b.m18071c()) {
                f12904a = BinderC3128f.m13165a(C3122a.m18038a().m18045a(5));
            } else {
                f12904a = BinderC3128f.m18056b();
            }
        }
        return f12904a;
    }

    /* renamed from: a */
    private static String m18031a() {
        return C3140d.f12971b + "/t_db/ttopensdk.db/";
    }

    /* renamed from: a */
    public static void m18034a(Context context, String str, ContentValues contentValues) {
        if (contentValues == null || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (m18030a(str)) {
            if (!C3136b.m18071c()) {
                C2891e.m15628a(context).mo15629a().m15670a(str, (String) null, contentValues);
                return;
            }
            InterfaceC2477g m18029a = m18029a(context);
            if (m18029a != null) {
                m18029a.mo13162a(Uri.parse(m18031a() + str), contentValues);
            }
        }
    }

    /* renamed from: a */
    public static int m18028a(Context context, String str, String str2, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        synchronized (m18030a(str)) {
            if (!C3136b.m18071c()) {
                return C2891e.m15628a(context).mo15629a().m15669a(str, str2, strArr);
            }
            InterfaceC2477g m18029a = m18029a(context);
            if (m18029a != null) {
                return m18029a.mo13160a(Uri.parse(m18031a() + str), str2, strArr);
            }
            return 0;
        }
    }

    /* renamed from: a */
    public static int m18027a(Context context, String str, ContentValues contentValues, String str2, String[] strArr) {
        if (contentValues == null || TextUtils.isEmpty(str)) {
            return 0;
        }
        synchronized (m18030a(str)) {
            if (!C3136b.m18071c()) {
                return C2891e.m15628a(context).mo15629a().m15668a(str, contentValues, str2, strArr);
            }
            InterfaceC2477g m18029a = m18029a(context);
            if (m18029a != null) {
                return m18029a.mo13159a(Uri.parse(m18031a() + str), contentValues, str2, strArr);
            }
            return 0;
        }
    }

    /* renamed from: a */
    public static Map<String, List<String>> m18032a(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (m18030a(str)) {
            if (!C3136b.m18071c()) {
                return m18033a(C2891e.m15628a(context).mo15629a().m15671a(str, strArr, str2, strArr2, str3, str4, str5));
            }
            InterfaceC2477g m18029a = m18029a(context);
            if (m18029a != null) {
                return m18029a.mo13163a(Uri.parse(m18031a() + str), strArr, str2, strArr2, str5);
            }
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x003f, code lost:
    
        if (r6 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
    
        r6.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0043, code lost:
    
        if (r6 == null) goto L21;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map<java.lang.String, java.util.List<java.lang.String>> m18033a(android.database.Cursor r6) {
        /*
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            if (r6 == 0) goto L48
            java.lang.String[] r1 = r6.getColumnNames()     // Catch: java.lang.Throwable -> L42
        Lb:
            int r2 = r6.getCount()     // Catch: java.lang.Throwable -> L42
            if (r2 <= 0) goto L3f
            boolean r2 = r6.moveToNext()     // Catch: java.lang.Throwable -> L42
            if (r2 == 0) goto L3f
            int r2 = r1.length     // Catch: java.lang.Throwable -> L42
            r3 = 0
        L19:
            if (r3 >= r2) goto Lb
            r4 = r1[r3]     // Catch: java.lang.Throwable -> L42
            boolean r5 = r0.containsKey(r4)     // Catch: java.lang.Throwable -> L42
            if (r5 != 0) goto L2b
            java.util.LinkedList r5 = new java.util.LinkedList     // Catch: java.lang.Throwable -> L42
            r5.<init>()     // Catch: java.lang.Throwable -> L42
            r0.put(r4, r5)     // Catch: java.lang.Throwable -> L42
        L2b:
            java.lang.Object r5 = r0.get(r4)     // Catch: java.lang.Throwable -> L42
            java.util.List r5 = (java.util.List) r5     // Catch: java.lang.Throwable -> L42
            int r4 = r6.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L42
            java.lang.String r4 = r6.getString(r4)     // Catch: java.lang.Throwable -> L42
            r5.add(r4)     // Catch: java.lang.Throwable -> L42
            int r3 = r3 + 1
            goto L19
        L3f:
            if (r6 == 0) goto L48
            goto L45
        L42:
            if (r6 == 0) goto L48
        L45:
            r6.close()
        L48:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.multipro.p272a.C3118a.m18033a(android.database.Cursor):java.util.Map");
    }

    /* renamed from: a */
    private static Object m18030a(String str) {
        ConcurrentHashMap<String, Object> concurrentHashMap = f12905b;
        Object obj = concurrentHashMap.get(str);
        if (obj == null) {
            synchronized (C3118a.class) {
                obj = concurrentHashMap.get(str);
                if (obj == null) {
                    obj = new Object();
                    concurrentHashMap.put(str, obj);
                }
            }
        }
        return obj;
    }
}
