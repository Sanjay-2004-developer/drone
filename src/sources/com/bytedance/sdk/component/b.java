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
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private static boolean f3251a = false;

    /* renamed from: k, reason: collision with root package name */
    private static ArrayMap<String, File> f3252k;

    /* renamed from: l, reason: collision with root package name */
    private static ArrayMap<File, b> f3253l;

    /* renamed from: m, reason: collision with root package name */
    private static ExecutorService f3254m;

    /* renamed from: b, reason: collision with root package name */
    private final Object f3255b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f3256c;

    /* renamed from: d, reason: collision with root package name */
    private Properties f3257d;

    /* renamed from: e, reason: collision with root package name */
    private volatile boolean f3258e;

    /* renamed from: f, reason: collision with root package name */
    private int f3259f;

    /* renamed from: g, reason: collision with root package name */
    private long f3260g;

    /* renamed from: h, reason: collision with root package name */
    private long f3261h;

    /* renamed from: i, reason: collision with root package name */
    private final File f3262i;

    /* renamed from: j, reason: collision with root package name */
    private final File f3263j;

    static /* synthetic */ int e(b bVar) {
        int i2 = bVar.f3259f;
        bVar.f3259f = i2 + 1;
        return i2;
    }

    static /* synthetic */ long f(b bVar) {
        long j2 = bVar.f3260g;
        bVar.f3260g = 1 + j2;
        return j2;
    }

    static /* synthetic */ int i(b bVar) {
        int i2 = bVar.f3259f;
        bVar.f3259f = i2 - 1;
        return i2;
    }

    /* compiled from: TTPropHelper.java */
    public static class a {
        public static void a(ExecutorService executorService) {
            ExecutorService unused = b.f3254m = executorService;
        }
    }

    public static b a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_prop";
        }
        synchronized (b.class) {
            if (f3252k == null) {
                f3252k = new ArrayMap<>();
            }
            File file = f3252k.get(str);
            if (file == null) {
                file = new File(context.getFilesDir(), str);
                f3252k.put(str, file);
            }
            if (f3253l == null) {
                f3253l = new ArrayMap<>();
            }
            b bVar = f3253l.get(file);
            if (bVar != null) {
                return bVar;
            }
            b bVar2 = new b(file);
            f3253l.put(file, bVar2);
            return bVar2;
        }
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [com.bytedance.sdk.component.b$1] */
    private b(File file) {
        Object obj = new Object();
        this.f3255b = obj;
        this.f3256c = new Object();
        this.f3257d = new Properties();
        this.f3258e = false;
        this.f3259f = 0;
        this.f3262i = file;
        this.f3263j = a(file);
        synchronized (obj) {
            this.f3258e = false;
        }
        ExecutorService executorService = f3254m;
        if (executorService == null) {
            new Thread("TTPropHelper") { // from class: com.bytedance.sdk.component.b.1
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    b.this.a();
                }
            }.start();
        } else {
            executorService.execute(new Runnable() { // from class: com.bytedance.sdk.component.b.2
                @Override // java.lang.Runnable
                public void run() {
                    b.this.a();
                }
            });
        }
    }

    static File a(File file) {
        return new File(file.getPath() + ".bak");
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00cb  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00ab -> B:30:0x00b4). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a() {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.b.a():void");
    }

    private void d() {
        while (!this.f3258e) {
            try {
                this.f3255b.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    public String a(String str, String str2) {
        String property;
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        synchronized (this.f3255b) {
            d();
            property = this.f3257d.getProperty(str, str2);
        }
        return property;
    }

    public int a(String str, int i2) {
        int parseInt;
        if (TextUtils.isEmpty(str)) {
            return i2;
        }
        synchronized (this.f3255b) {
            try {
                try {
                    d();
                    parseInt = Integer.parseInt(this.f3257d.getProperty(str, String.valueOf(i2)));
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

    public long a(String str, long j2) {
        long parseLong;
        if (TextUtils.isEmpty(str)) {
            return j2;
        }
        synchronized (this.f3255b) {
            try {
                try {
                    d();
                    parseLong = Long.parseLong(this.f3257d.getProperty(str, String.valueOf(j2)));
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

    public float a(String str, float f2) {
        float parseFloat;
        if (TextUtils.isEmpty(str)) {
            return f2;
        }
        synchronized (this.f3255b) {
            try {
                try {
                    d();
                    parseFloat = Float.parseFloat(this.f3257d.getProperty(str, String.valueOf(f2)));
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

    public boolean a(String str, boolean z) {
        boolean parseBoolean;
        if (TextUtils.isEmpty(str)) {
            return z;
        }
        synchronized (this.f3255b) {
            try {
                try {
                    d();
                    parseBoolean = Boolean.parseBoolean(this.f3257d.getProperty(str, String.valueOf(z)));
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

    public boolean a(String str) {
        boolean containsKey;
        synchronized (this.f3255b) {
            try {
                try {
                    d();
                    containsKey = this.f3257d.containsKey(str);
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

    public c b() {
        return new c();
    }

    /* compiled from: TTPropHelper.java */
    /* renamed from: com.bytedance.sdk.component.b$b, reason: collision with other inner class name */
    private static class C0118b {

        /* renamed from: a, reason: collision with root package name */
        final long f3379a;

        /* renamed from: b, reason: collision with root package name */
        final Properties f3380b;

        /* renamed from: c, reason: collision with root package name */
        final CountDownLatch f3381c;

        /* renamed from: d, reason: collision with root package name */
        volatile boolean f3382d;

        /* renamed from: e, reason: collision with root package name */
        boolean f3383e;

        private C0118b(long j2, Properties properties) {
            this.f3381c = new CountDownLatch(1);
            this.f3382d = false;
            this.f3383e = false;
            this.f3379a = j2;
            this.f3380b = properties;
        }

        void a(boolean z, boolean z2) {
            this.f3383e = z;
            this.f3382d = z2;
            this.f3381c.countDown();
        }
    }

    /* compiled from: TTPropHelper.java */
    public class c implements SharedPreferences.Editor {

        /* renamed from: b, reason: collision with root package name */
        private final Object f3385b = new Object();

        /* renamed from: c, reason: collision with root package name */
        private final Map<String, Object> f3386c = new HashMap();

        /* renamed from: d, reason: collision with root package name */
        private boolean f3387d = false;

        public c() {
        }

        @Override // android.content.SharedPreferences.Editor
        public /* synthetic */ SharedPreferences.Editor putStringSet(String str, Set set) {
            return a(str, (Set<String>) set);
        }

        public c a(String str, Set<String> set) {
            synchronized (this.f3385b) {
                this.f3386c.put(str, set == null ? null : new HashSet(set));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c putInt(String str, int i2) {
            synchronized (this.f3385b) {
                this.f3386c.put(str, Integer.valueOf(i2));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c putLong(String str, long j2) {
            synchronized (this.f3385b) {
                this.f3386c.put(str, Long.valueOf(j2));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c putFloat(String str, float f2) {
            synchronized (this.f3385b) {
                this.f3386c.put(str, Float.valueOf(f2));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c putString(String str, String str2) {
            synchronized (this.f3385b) {
                this.f3386c.put(str, str2);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c putBoolean(String str, boolean z) {
            synchronized (this.f3385b) {
                this.f3386c.put(str, Boolean.valueOf(z));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c remove(String str) {
            synchronized (this.f3385b) {
                this.f3386c.put(str, this);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public c clear() {
            synchronized (this.f3385b) {
                this.f3387d = true;
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            long currentTimeMillis = b.f3251a ? System.currentTimeMillis() : 0L;
            C0118b b2 = b();
            b.this.a(b2, true);
            try {
                b2.f3381c.await();
                if (b.f3251a) {
                    Log.d("TTPropHelper", b.this.f3262i.getName() + ":" + b2.f3379a + " committed after " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
                }
                return b2.f3382d;
            } catch (InterruptedException unused) {
                if (!b.f3251a) {
                    return false;
                }
                Log.d("TTPropHelper", b.this.f3262i.getName() + ":" + b2.f3379a + " committed after " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
                return false;
            } catch (Throwable th) {
                if (b.f3251a) {
                    Log.d("TTPropHelper", b.this.f3262i.getName() + ":" + b2.f3379a + " committed after " + (System.currentTimeMillis() - currentTimeMillis) + " ms");
                }
                throw th;
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            b.this.a(b(), false);
        }

        private C0118b b() {
            Properties properties;
            long j2;
            Object obj;
            boolean z;
            synchronized (b.this.f3255b) {
                if (b.this.f3259f > 0) {
                    Properties properties2 = new Properties();
                    properties2.putAll(b.this.f3257d);
                    b.this.f3257d = properties2;
                }
                properties = b.this.f3257d;
                b.e(b.this);
                synchronized (this.f3385b) {
                    boolean z2 = false;
                    if (this.f3387d) {
                        if (properties.isEmpty()) {
                            z = false;
                        } else {
                            properties.clear();
                            z = true;
                        }
                        this.f3387d = false;
                        z2 = z;
                    }
                    for (Map.Entry<String, Object> entry : this.f3386c.entrySet()) {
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
                    this.f3386c.clear();
                    if (z2) {
                        b.f(b.this);
                    }
                    j2 = b.this.f3260g;
                }
            }
            return new C0118b(j2, properties);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final C0118b c0118b, final boolean z) {
        boolean z2;
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.b.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (b.this.f3256c) {
                    b.this.b(c0118b, z);
                }
                synchronized (b.this.f3255b) {
                    b.i(b.this);
                }
            }
        };
        if (z) {
            synchronized (this.f3255b) {
                z2 = this.f3259f == 1;
            }
            if (z2) {
                runnable.run();
                return;
            }
        }
        com.bytedance.sdk.component.c.a(runnable, true ^ z);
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(com.bytedance.sdk.component.b.C0118b r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.b.b(com.bytedance.sdk.component.b$b, boolean):void");
    }
}
