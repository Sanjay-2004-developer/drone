package com.bytedance.sdk.component;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.util.Log;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;

/* compiled from: TTPropHelper.java */
/* renamed from: com.bytedance.sdk.component.b */
/* loaded from: classes2.dex */
public class C2312b {

    /* renamed from: a */
    private static boolean f7893a = false;

    /* renamed from: k */
    private static ArrayMap<String, File> f7894k;

    /* renamed from: l */
    private static ArrayMap<File, C2312b> f7895l;

    /* renamed from: m */
    private static ExecutorService f7896m;

    /* renamed from: b */
    private final Object f7897b;

    /* renamed from: c */
    private final Object f7898c;

    /* renamed from: d */
    private Properties f7899d;

    /* renamed from: e */
    private volatile boolean f7900e;

    /* renamed from: f */
    private int f7901f;

    /* renamed from: g */
    private long f7902g;

    /* renamed from: h */
    private long f7903h;

    /* renamed from: i */
    private final File f7904i;

    /* renamed from: j */
    private final File f7905j;

    /* renamed from: e */
    static /* synthetic */ int m12289e(C2312b c2312b) {
        int i2 = c2312b.f7901f;
        c2312b.f7901f = i2 + 1;
        return i2;
    }

    /* renamed from: f */
    static /* synthetic */ long m12290f(C2312b c2312b) {
        long j2 = c2312b.f7902g;
        c2312b.f7902g = 1 + j2;
        return j2;
    }

    /* renamed from: i */
    static /* synthetic */ int m12293i(C2312b c2312b) {
        int i2 = c2312b.f7901f;
        c2312b.f7901f = i2 - 1;
        return i2;
    }

    /* compiled from: TTPropHelper.java */
    /* renamed from: com.bytedance.sdk.component.b$a */
    public static class a {
        /* renamed from: a */
        public static void m12302a(ExecutorService executorService) {
            ExecutorService unused = C2312b.f7896m = executorService;
        }
    }

    /* renamed from: a */
    public static C2312b m12275a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_prop";
        }
        synchronized (C2312b.class) {
            if (f7894k == null) {
                f7894k = new ArrayMap<>();
            }
            File file = f7894k.get(str);
            if (file == null) {
                file = new File(context.getFilesDir(), str);
                f7894k.put(str, file);
            }
            if (f7895l == null) {
                f7895l = new ArrayMap<>();
            }
            C2312b c2312b = f7895l.get(file);
            if (c2312b != null) {
                return c2312b;
            }
            C2312b c2312b2 = new C2312b(file);
            f7895l.put(file, c2312b2);
            return c2312b2;
        }
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [com.bytedance.sdk.component.b$1] */
    private C2312b(File file) {
        Object obj = new Object();
        this.f7897b = obj;
        this.f7898c = new Object();
        this.f7899d = new Properties();
        this.f7900e = false;
        this.f7901f = 0;
        this.f7904i = file;
        this.f7905j = m12277a(file);
        synchronized (obj) {
            this.f7900e = false;
        }
        ExecutorService executorService = f7896m;
        if (executorService == null) {
            new Thread("TTPropHelper") { // from class: com.bytedance.sdk.component.b.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    C2312b.this.m12298a();
                }
            }.start();
        } else {
            executorService.execute(new Runnable() { // from class: com.bytedance.sdk.component.b.2
                @Override // java.lang.Runnable
                public void run() {
                    C2312b.this.m12298a();
                }
            });
        }
    }

    /* renamed from: a */
    static File m12277a(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00cb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00ab -> B:30:0x00b4). Please report as a decompilation issue!!! */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m12298a() {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.C2312b.m12298a():void");
    }

    /* renamed from: d */
    private void m12288d() {
        while (!this.f7900e) {
            try {
                this.f7897b.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    /* renamed from: a */
    public String m12297a(String str, String str2) {
        String property;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        synchronized (this.f7897b) {
            m12288d();
            property = this.f7899d.getProperty(str, str2);
        }
        return property;
    }

    /* renamed from: a */
    public int m12295a(String str, int i2) {
        int parseInt;
        if (TextUtils.isEmpty(str)) {
            return i2;
        }
        synchronized (this.f7897b) {
            try {
                try {
                    m12288d();
                    parseInt = Integer.parseInt(this.f7899d.getProperty(str, String.valueOf(i2)));
                } catch (NumberFormatException e2) {
                    Log.e("TTPropHelper", e2.getMessage());
                    return i2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return parseInt;
    }

    /* renamed from: a */
    public long m12296a(String str, long j2) {
        long parseLong;
        if (TextUtils.isEmpty(str)) {
            return j2;
        }
        synchronized (this.f7897b) {
            try {
                try {
                    m12288d();
                    parseLong = Long.parseLong(this.f7899d.getProperty(str, String.valueOf(j2)));
                } catch (NumberFormatException e2) {
                    Log.e("TTPropHelper", e2.getMessage());
                    return j2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return parseLong;
    }

    /* renamed from: a */
    public float m12294a(String str, float f2) {
        float parseFloat;
        if (TextUtils.isEmpty(str)) {
            return f2;
        }
        synchronized (this.f7897b) {
            try {
                try {
                    m12288d();
                    parseFloat = Float.parseFloat(this.f7899d.getProperty(str, String.valueOf(f2)));
                } catch (NumberFormatException e2) {
                    Log.e("TTPropHelper", e2.getMessage());
                    return f2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return parseFloat;
    }

    /* renamed from: a */
    public boolean m12300a(String str, boolean z) {
        boolean parseBoolean;
        if (TextUtils.isEmpty(str)) {
            return z;
        }
        synchronized (this.f7897b) {
            try {
                try {
                    m12288d();
                    parseBoolean = Boolean.parseBoolean(this.f7899d.getProperty(str, String.valueOf(z)));
                } catch (NumberFormatException e2) {
                    Log.e("TTPropHelper", e2.getMessage());
                    return z;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return parseBoolean;
    }

    /* renamed from: a */
    public boolean m12299a(String str) {
        boolean containsKey;
        synchronized (this.f7897b) {
            try {
                try {
                    m12288d();
                    containsKey = this.f7899d.containsKey(str);
                } catch (NumberFormatException e2) {
                    Log.e("TTPropHelper", e2.getMessage());
                    return false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return containsKey;
    }

    /* renamed from: b */
    public c m12301b() {
        return new c();
    }

    /* compiled from: TTPropHelper.java */
    /* renamed from: com.bytedance.sdk.component.b$b */
    private static class b {

        /* renamed from: a */
        final long f8021a;

        /* renamed from: b */
        final Properties f8022b;

        /* renamed from: c */
        final CountDownLatch f8023c;

        /* renamed from: d */
        volatile boolean f8024d;

        /* renamed from: e */
        boolean f8025e;

        private b(long j2, Properties properties) {
            this.f8023c = new CountDownLatch(1);
            this.f8024d = false;
            this.f8025e = false;
            this.f8021a = j2;
            this.f8022b = properties;
        }

        /* renamed from: a */
        void m12461a(boolean z, boolean z2) {
            this.f8025e = z;
            this.f8024d = z2;
            this.f8023c.countDown();
        }
    }

    /* compiled from: TTPropHelper.java */
    /* renamed from: com.bytedance.sdk.component.b$c */
    public class c implements SharedPreferences.Editor {

        /* renamed from: b */
        private final Object f8027b = new Object();

        /* renamed from: c */
        private final Map<String, Object> f8028c = new HashMap();

        /* renamed from: d */
        private boolean f8029d = false;

        public c() {
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putStringSet(String str, Set set) {
            return m12469a(str, (Set<String>) set);
        }

        /* renamed from: a */
        public c m12469a(String str, Set<String> set) {
            synchronized (this.f8027b) {
                this.f8028c.put(str, set == null ? null : new HashSet(set));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c putInt(String str, int i2) {
            synchronized (this.f8027b) {
                this.f8028c.put(str, Integer.valueOf(i2));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c putLong(String str, long j2) {
            synchronized (this.f8027b) {
                this.f8028c.put(str, Long.valueOf(j2));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c putFloat(String str, float f2) {
            synchronized (this.f8027b) {
                this.f8028c.put(str, Float.valueOf(f2));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c putString(String str, String str2) {
            synchronized (this.f8027b) {
                this.f8028c.put(str, str2);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c putBoolean(String str, boolean z) {
            synchronized (this.f8027b) {
                this.f8028c.put(str, Boolean.valueOf(z));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c remove(String str) {
            synchronized (this.f8027b) {
                this.f8028c.put(str, this);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c clear() {
            synchronized (this.f8027b) {
                this.f8029d = true;
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            long currentTimeMillis = C2312b.f7893a ? System.currentTimeMillis() : 0L;
            b m12462b = m12462b();
            C2312b.this.m12280a(m12462b, true);
            try {
                m12462b.f8023c.await();
                if (C2312b.f7893a) {
                    Log.d("TTPropHelper", C2312b.this.f7904i.getName() + ":" + m12462b.f8021a + " committed after " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
                }
                return m12462b.f8024d;
            } catch (InterruptedException unused) {
                if (!C2312b.f7893a) {
                    return false;
                }
                Log.d("TTPropHelper", C2312b.this.f7904i.getName() + ":" + m12462b.f8021a + " committed after " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
                return false;
            } catch (Throwable th) {
                if (C2312b.f7893a) {
                    Log.d("TTPropHelper", C2312b.this.f7904i.getName() + ":" + m12462b.f8021a + " committed after " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
                }
                throw th;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            C2312b.this.m12280a(m12462b(), false);
        }

        /* renamed from: b */
        private b m12462b() {
            Properties properties;
            long j2;
            Object obj;
            boolean z;
            synchronized (C2312b.this.f7897b) {
                if (C2312b.this.f7901f > 0) {
                    Properties properties2 = new Properties();
                    properties2.putAll(C2312b.this.f7899d);
                    C2312b.this.f7899d = properties2;
                }
                properties = C2312b.this.f7899d;
                C2312b.m12289e(C2312b.this);
                synchronized (this.f8027b) {
                    boolean z2 = false;
                    if (this.f8029d) {
                        if (properties.isEmpty()) {
                            z = false;
                        } else {
                            properties.clear();
                            z = true;
                        }
                        this.f8029d = false;
                        z2 = z;
                    }
                    for (Map.Entry<String, Object> entry : this.f8028c.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value != this && value != null) {
                            if (!properties.containsKey(key) || (obj = properties.get(key)) == null || !obj.equals(String.valueOf(value))) {
                                properties.put(key, String.valueOf(value));
                                z2 = true;
                            }
                        }
                        if (properties.containsKey(key)) {
                            properties.remove(key);
                            z2 = true;
                        }
                    }
                    this.f8028c.clear();
                    if (z2) {
                        C2312b.m12290f(C2312b.this);
                    }
                    j2 = C2312b.this.f7902g;
                }
            }
            return new b(j2, properties);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m12280a(final b bVar, final boolean z) {
        boolean z2;
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.b.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (C2312b.this.f7898c) {
                    C2312b.this.m12283b(bVar, z);
                }
                synchronized (C2312b.this.f7897b) {
                    C2312b.m12293i(C2312b.this);
                }
            }
        };
        if (z) {
            synchronized (this.f7897b) {
                z2 = this.f7901f == 1;
            }
            if (z2) {
                runnable.run();
                return;
            }
        }
        C2347c.m12472a(runnable, true ^ z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012b A[Catch: all -> 0x01a0, TryCatch #0 {all -> 0x01a0, blocks: (B:45:0x009c, B:46:0x009e, B:65:0x0127, B:67:0x012b, B:68:0x0132, B:70:0x013b, B:71:0x0146, B:73:0x0152, B:116:0x019f, B:64:0x0126, B:82:0x00f0, B:83:0x00f6, B:93:0x011f, B:106:0x019c, B:105:0x0193, B:62:0x00ea), top: B:44:0x009c, inners: #8, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013b A[Catch: all -> 0x01a0, TryCatch #0 {all -> 0x01a0, blocks: (B:45:0x009c, B:46:0x009e, B:65:0x0127, B:67:0x012b, B:68:0x0132, B:70:0x013b, B:71:0x0146, B:73:0x0152, B:116:0x019f, B:64:0x0126, B:82:0x00f0, B:83:0x00f6, B:93:0x011f, B:106:0x019c, B:105:0x0193, B:62:0x00ea), top: B:44:0x009c, inners: #8, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0152 A[Catch: all -> 0x01a0, TRY_LEAVE, TryCatch #0 {all -> 0x01a0, blocks: (B:45:0x009c, B:46:0x009e, B:65:0x0127, B:67:0x012b, B:68:0x0132, B:70:0x013b, B:71:0x0146, B:73:0x0152, B:116:0x019f, B:64:0x0126, B:82:0x00f0, B:83:0x00f6, B:93:0x011f, B:106:0x019c, B:105:0x0193, B:62:0x00ea), top: B:44:0x009c, inners: #8, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r7v12, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v9, types: [boolean] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m12283b(com.bytedance.sdk.component.C2312b.b r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.C2312b.m12283b(com.bytedance.sdk.component.b$b, boolean):void");
    }
}
