package com.mbridge.msdk.foundation.tools;

import android.text.TextUtils;
import com.mbridge.msdk.p312c.C7353e;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* compiled from: SameOptimizedController.java */
/* renamed from: com.mbridge.msdk.foundation.tools.ac */
/* loaded from: classes3.dex */
public final class C7714ac {

    /* renamed from: a */
    public volatile JSONObject f21072a;

    /* renamed from: b */
    private volatile ConcurrentHashMap<String, Boolean> f21073b;

    /* renamed from: c */
    private volatile ConcurrentHashMap<String, Integer> f21074c;

    /* renamed from: d */
    private volatile C7353e f21075d;

    /* renamed from: e */
    private final Object f21076e;

    /* renamed from: f */
    private final Object f21077f;

    /* renamed from: g */
    private final Object f21078g;

    /* renamed from: h */
    private String f21079h;

    private C7714ac() {
        this.f21076e = new Object();
        this.f21077f = new Object();
        this.f21078g = new Object();
    }

    /* renamed from: a */
    public static C7714ac m26204a() {
        return a.f21080a;
    }

    /* renamed from: a */
    public final int m26214a(String str, String str2, int i2) {
        Integer valueOf;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                String str3 = str + "_" + str2;
                ConcurrentHashMap<String, Integer> m26212d = m26212d();
                Integer m26208b = m26208b(str3, m26212d);
                if (m26208b != null) {
                    return m26208b.intValue();
                }
                try {
                    valueOf = Integer.valueOf(m26207b(str, str2, i2));
                } catch (Exception unused) {
                    valueOf = Integer.valueOf(i2);
                }
                m26212d.put(str3, valueOf);
                return valueOf.intValue();
            }
            return m26213a(str2, i2);
        } catch (Exception unused2) {
            return i2;
        }
    }

    /* renamed from: b */
    private int m26207b(String str, String str2, int i2) {
        if (m26209b()) {
            return i2;
        }
        try {
            String optString = this.f21072a.optString(str, "");
            if (TextUtils.isEmpty(optString)) {
                return i2;
            }
            String m26415b = C7746u.m26415b(optString);
            return TextUtils.isEmpty(m26415b) ? i2 : new JSONObject(m26415b).optInt(str2, i2);
        } catch (Exception unused) {
            return i2;
        }
    }

    /* renamed from: a */
    public final int m26213a(String str, int i2) {
        Integer valueOf;
        try {
            if (TextUtils.isEmpty(str)) {
                return i2;
            }
            ConcurrentHashMap<String, Integer> m26212d = m26212d();
            Integer m26208b = m26208b(str, m26212d);
            if (m26208b != null) {
                return m26208b.intValue();
            }
            try {
                valueOf = Integer.valueOf(m26206b(str, i2));
            } catch (Exception unused) {
                valueOf = Integer.valueOf(i2);
            }
            m26212d.put(str, valueOf);
            return valueOf.intValue();
        } catch (Exception unused2) {
            return i2;
        }
    }

    /* renamed from: a */
    public final boolean m26215a(String str, boolean z) {
        Boolean valueOf;
        try {
            if (TextUtils.isEmpty(str)) {
                return z;
            }
            ConcurrentHashMap<String, Boolean> m26211c = m26211c();
            Boolean m26205a = m26205a(str, m26211c);
            if (m26205a != null) {
                return m26205a.booleanValue();
            }
            try {
                valueOf = Boolean.valueOf(m26210b(str, z));
            } catch (Exception unused) {
                valueOf = Boolean.valueOf(z);
            }
            m26211c.put(str, valueOf);
            return valueOf.booleanValue();
        } catch (Exception unused2) {
            return z;
        }
    }

    /* renamed from: a */
    private static Boolean m26205a(String str, ConcurrentHashMap<String, Boolean> concurrentHashMap) {
        try {
            return concurrentHashMap.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    private static Integer m26208b(String str, ConcurrentHashMap<String, Integer> concurrentHashMap) {
        try {
            return concurrentHashMap.get(str);
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: b */
    private boolean m26210b(String str, boolean z) {
        if (m26209b()) {
            return z;
        }
        try {
            return this.f21072a.optInt(str, z ? 1 : 0) != 0;
        } catch (Exception unused) {
            return z;
        }
    }

    /* renamed from: b */
    private int m26206b(String str, int i2) {
        if (m26209b()) {
            return i2;
        }
        try {
            return this.f21072a.optInt(str, i2);
        } catch (Exception unused) {
            return i2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0014, code lost:
    
        if ((r5.f21075d.m24278aG() == 1) != false) goto L33;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean m26209b() {
        /*
            r5 = this;
            java.lang.Object r0 = r5.f21078g
            monitor-enter(r0)
            com.mbridge.msdk.c.e r1 = r5.f21075d     // Catch: java.lang.Throwable -> L51
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L16
            com.mbridge.msdk.c.e r1 = r5.f21075d     // Catch: java.lang.Throwable -> L51
            int r1 = r1.m24278aG()     // Catch: java.lang.Throwable -> L51
            if (r1 != r3) goto L13
            r1 = 1
            goto L14
        L13:
            r1 = 0
        L14:
            if (r1 == 0) goto L3a
        L16:
            java.lang.String r1 = r5.f21079h     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L51
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L51
            if (r1 == 0) goto L2a
            com.mbridge.msdk.foundation.a.a.a r1 = com.mbridge.msdk.foundation.p332a.p333a.C7525a.m25066a()     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L51
            java.lang.String r4 = "sdk_app_id"
            java.lang.String r1 = r1.m25072b(r4)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L51
            r5.f21079h = r1     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L51
        L2a:
            com.mbridge.msdk.c.f r1 = com.mbridge.msdk.p312c.C7354f.m24384a()     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L51
            java.lang.String r4 = r5.f21079h     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L51
            com.mbridge.msdk.c.e r1 = r1.m24403g(r4)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L51
            r5.f21075d = r1     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L51
            goto L3a
        L37:
            r1 = 0
            r5.f21075d = r1     // Catch: java.lang.Throwable -> L51
        L3a:
            com.mbridge.msdk.c.e r1 = r5.f21075d     // Catch: java.lang.Throwable -> L51
            if (r1 == 0) goto L46
            com.mbridge.msdk.c.e r1 = r5.f21075d     // Catch: java.lang.Throwable -> L51
            org.json.JSONObject r1 = r1.m24339j()     // Catch: java.lang.Throwable -> L51
            r5.f21072a = r1     // Catch: java.lang.Throwable -> L51
        L46:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L51
            com.mbridge.msdk.c.e r0 = r5.f21075d
            if (r0 == 0) goto L4f
            org.json.JSONObject r0 = r5.f21072a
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
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.C7714ac.m26209b():boolean");
    }

    /* renamed from: c */
    private ConcurrentHashMap<String, Boolean> m26211c() {
        synchronized (this.f21076e) {
            if (this.f21073b == null) {
                this.f21073b = new ConcurrentHashMap<>();
            }
        }
        return this.f21073b;
    }

    /* renamed from: d */
    private ConcurrentHashMap<String, Integer> m26212d() {
        synchronized (this.f21077f) {
            if (this.f21074c == null) {
                this.f21074c = new ConcurrentHashMap<>();
            }
        }
        return this.f21074c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SameOptimizedController.java */
    /* renamed from: com.mbridge.msdk.foundation.tools.ac$a */
    static final class a {

        /* renamed from: a */
        private static final C7714ac f21080a = new C7714ac();
    }
}
