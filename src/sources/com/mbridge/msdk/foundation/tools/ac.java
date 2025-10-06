package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: SameOptimizedController.java */
/* loaded from: classes3.dex */
public final class ac {

    /* renamed from: a, reason: collision with root package name */
    public volatile JSONObject f14163a;

    /* renamed from: b, reason: collision with root package name */
    private volatile ConcurrentHashMap<String, Boolean> f14164b;

    /* renamed from: c, reason: collision with root package name */
    private volatile ConcurrentHashMap<String, Integer> f14165c;

    /* renamed from: d, reason: collision with root package name */
    private volatile com.mbridge.msdk.c.e f14166d;

    /* renamed from: e, reason: collision with root package name */
    private final Object f14167e;

    /* renamed from: f, reason: collision with root package name */
    private final Object f14168f;

    /* renamed from: g, reason: collision with root package name */
    private final Object f14169g;

    /* renamed from: h, reason: collision with root package name */
    private String f14170h;

    private ac() {
        this.f14167e = new Object();
        this.f14168f = new Object();
        this.f14169g = new Object();
    }

    public static ac a() {
        return a.f14171a;
    }

    public final int a(String str, String str2, int i2) {
        Integer valueOf;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                String str3 = str + "_" + str2;
                ConcurrentHashMap<String, Integer> d2 = d();
                Integer b2 = b(str3, d2);
                if (b2 != null) {
                    return b2.intValue();
                }
                try {
                    valueOf = Integer.valueOf(b(str, str2, i2));
                } catch (Exception unused) {
                    valueOf = Integer.valueOf(i2);
                }
                d2.put(str3, valueOf);
                return valueOf.intValue();
            }
            return a(str2, i2);
        } catch (Exception unused2) {
            return i2;
        }
    }

    private int b(String str, String str2, int i2) {
        if (b()) {
            return i2;
        }
        try {
            String optString = this.f14163a.optString(str, "");
            if (TextUtils.isEmpty(optString)) {
                return i2;
            }
            String b2 = u.b(optString);
            return TextUtils.isEmpty(b2) ? i2 : new JSONObject(b2).optInt(str2, i2);
        } catch (Exception unused) {
            return i2;
        }
    }

    public final int a(String str, int i2) {
        Integer valueOf;
        try {
            if (TextUtils.isEmpty(str)) {
                return i2;
            }
            ConcurrentHashMap<String, Integer> d2 = d();
            Integer b2 = b(str, d2);
            if (b2 != null) {
                return b2.intValue();
            }
            try {
                valueOf = Integer.valueOf(b(str, i2));
            } catch (Exception unused) {
                valueOf = Integer.valueOf(i2);
            }
            d2.put(str, valueOf);
            return valueOf.intValue();
        } catch (Exception unused2) {
            return i2;
        }
    }

    public final boolean a(String str, boolean z) {
        Boolean valueOf;
        try {
            if (TextUtils.isEmpty(str)) {
                return z;
            }
            ConcurrentHashMap<String, Boolean> c2 = c();
            Boolean a2 = a(str, c2);
            if (a2 != null) {
                return a2.booleanValue();
            }
            try {
                valueOf = Boolean.valueOf(b(str, z));
            } catch (Exception unused) {
                valueOf = Boolean.valueOf(z);
            }
            c2.put(str, valueOf);
            return valueOf.booleanValue();
        } catch (Exception unused2) {
            return z;
        }
    }

    private static Boolean a(String str, ConcurrentHashMap<String, Boolean> concurrentHashMap) {
        try {
            return concurrentHashMap.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private static Integer b(String str, ConcurrentHashMap<String, Integer> concurrentHashMap) {
        try {
            return concurrentHashMap.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private boolean b(String str, boolean z) {
        if (b()) {
            return z;
        }
        try {
            return this.f14163a.optInt(str, z ? 1 : 0) != 0;
        } catch (Exception unused) {
            return z;
        }
    }

    private int b(String str, int i2) {
        if (b()) {
            return i2;
        }
        try {
            return this.f14163a.optInt(str, i2);
        } catch (Exception unused) {
            return i2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0014, code lost:
    
        if ((r5.f14166d.aG() == 1) != false) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean b() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f14169g
            monitor-enter(r0)
            com.mbridge.msdk.c.e r1 = r5.f14166d     // Catch: java.lang.Throwable -> L51
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L16
            com.mbridge.msdk.c.e r1 = r5.f14166d     // Catch: java.lang.Throwable -> L51
            int r1 = r1.aG()     // Catch: java.lang.Throwable -> L51
            if (r1 != r3) goto L13
            r1 = 1
            goto L14
        L13:
            r1 = 0
        L14:
            if (r1 == 0) goto L3a
        L16:
            java.lang.String r1 = r5.f14170h     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L51
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L51
            if (r1 == 0) goto L2a
            com.mbridge.msdk.foundation.a.a.a r1 = com.mbridge.msdk.foundation.a.a.a.a()     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L51
            java.lang.String r4 = "sdk_app_id"
            java.lang.String r1 = r1.b(r4)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L51
            r5.f14170h = r1     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L51
        L2a:
            com.mbridge.msdk.c.f r1 = com.mbridge.msdk.c.f.a()     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L51
            java.lang.String r4 = r5.f14170h     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L51
            com.mbridge.msdk.c.e r1 = r1.g(r4)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L51
            r5.f14166d = r1     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L51
            goto L3a
        L37:
            r1 = 0
            r5.f14166d = r1     // Catch: java.lang.Throwable -> L51
        L3a:
            com.mbridge.msdk.c.e r1 = r5.f14166d     // Catch: java.lang.Throwable -> L51
            if (r1 == 0) goto L46
            com.mbridge.msdk.c.e r1 = r5.f14166d     // Catch: java.lang.Throwable -> L51
            org.json.JSONObject r1 = r1.j()     // Catch: java.lang.Throwable -> L51
            r5.f14163a = r1     // Catch: java.lang.Throwable -> L51
        L46:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L51
            com.mbridge.msdk.c.e r0 = r5.f14166d
            if (r0 == 0) goto L4f
            org.json.JSONObject r0 = r5.f14163a
            if (r0 != 0) goto L50
        L4f:
            r2 = 1
        L50:
            return r2
        L51:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L51
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.ac.b():boolean");
    }

    private ConcurrentHashMap<String, Boolean> c() {
        synchronized (this.f14167e) {
            if (this.f14164b == null) {
                this.f14164b = new ConcurrentHashMap<>();
            }
        }
        return this.f14164b;
    }

    private ConcurrentHashMap<String, Integer> d() {
        synchronized (this.f14168f) {
            if (this.f14165c == null) {
                this.f14165c = new ConcurrentHashMap<>();
            }
        }
        return this.f14165c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SameOptimizedController.java */
    static final class a {

        /* renamed from: a, reason: collision with root package name */
        private static final ac f14171a = new ac();
    }
}
