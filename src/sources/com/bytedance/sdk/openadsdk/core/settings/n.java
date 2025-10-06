package com.bytedance.sdk.openadsdk.core.settings;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.q;
import com.bytedance.sdk.openadsdk.core.settings.d;
import com.bytedance.sdk.openadsdk.utils.aa;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;

/* compiled from: SettingsPropRepository.java */
/* loaded from: classes2.dex */
public abstract class n implements d {

    /* renamed from: c, reason: collision with root package name */
    private final ConcurrentHashMap<String, Object> f6788c = new ConcurrentHashMap<>();

    /* renamed from: d, reason: collision with root package name */
    private final Object f6789d = new Object();

    /* renamed from: e, reason: collision with root package name */
    private final Object f6790e = new Object();

    /* renamed from: f, reason: collision with root package name */
    private final CountDownLatch f6791f = new CountDownLatch(1);

    /* renamed from: g, reason: collision with root package name */
    private Properties f6792g = new Properties();

    /* renamed from: h, reason: collision with root package name */
    private volatile boolean f6793h = false;

    /* renamed from: i, reason: collision with root package name */
    private final String f6794i;

    public n(String str) {
        this.f6794i = str;
        aa.a(new com.bytedance.sdk.component.g.h("SetL_" + str) { // from class: com.bytedance.sdk.openadsdk.core.settings.n.1
            @Override // java.lang.Runnable
            public void run() {
                n.this.a(false);
            }
        });
    }

    public String a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        d();
        return this.f6792g.getProperty(str, str2);
    }

    private void d() {
        while (!this.f6793h) {
            try {
                this.f6791f.await();
            } catch (InterruptedException e2) {
                com.bytedance.sdk.component.utils.l.c("SdkSettings.Prop", "awaitLoadedLocked: ", e2);
            }
        }
    }

    public int a(String str, int i2) {
        if (TextUtils.isEmpty(str)) {
            return i2;
        }
        d();
        try {
            return Integer.parseInt(this.f6792g.getProperty(str, String.valueOf(i2)));
        } catch (NumberFormatException e2) {
            com.bytedance.sdk.component.utils.l.c("SdkSettings.Prop", "", e2);
            return i2;
        }
    }

    public long a(String str, long j2) {
        if (TextUtils.isEmpty(str)) {
            return j2;
        }
        d();
        try {
            return Long.parseLong(this.f6792g.getProperty(str, String.valueOf(j2)));
        } catch (NumberFormatException e2) {
            com.bytedance.sdk.component.utils.l.c("SdkSettings.Prop", "", e2);
            return j2;
        }
    }

    public float a(String str, float f2) {
        if (TextUtils.isEmpty(str)) {
            return f2;
        }
        d();
        try {
            return Float.parseFloat(this.f6792g.getProperty(str, String.valueOf(f2)));
        } catch (NumberFormatException e2) {
            com.bytedance.sdk.component.utils.l.c("SdkSettings.Prop", "", e2);
            return f2;
        }
    }

    public boolean a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return z;
        }
        d();
        try {
            return Boolean.parseBoolean(this.f6792g.getProperty(str, String.valueOf(z)));
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.l.c("SdkSettings.Prop", "", e2);
            return z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.String] */
    public void a(boolean z) {
        Object obj;
        FileInputStream fileInputStream;
        synchronized (this.f6789d) {
            if (this.f6793h && !z) {
                com.bytedance.sdk.component.utils.l.b("SdkSettings.Prop", "reload: already loaded, ignore");
                return;
            }
            File e2 = e();
            boolean z2 = false;
            if (e2.exists()) {
                Properties properties = new Properties();
                FileInputStream fileInputStream2 = null;
                FileInputStream fileInputStream3 = null;
                try {
                    try {
                        fileInputStream = new FileInputStream(e2);
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Exception e3) {
                    e = e3;
                }
                try {
                    properties.load(fileInputStream);
                    ?? r5 = "SdkSettings.Prop";
                    com.bytedance.sdk.component.utils.l.a("SdkSettings.Prop", "reload: find", Integer.valueOf(properties.size()), "items from " + e2.getAbsolutePath());
                    if (!properties.isEmpty()) {
                        this.f6792g = properties;
                        this.f6788c.clear();
                    }
                    com.bytedance.sdk.openadsdk.utils.h.a(fileInputStream);
                    obj = this.f6789d;
                    fileInputStream2 = r5;
                } catch (Exception e4) {
                    e = e4;
                    fileInputStream3 = fileInputStream;
                    com.bytedance.sdk.component.utils.l.c("SdkSettings.Prop", "reload: ", e);
                    if (fileInputStream3 != null) {
                        com.bytedance.sdk.openadsdk.utils.h.a(fileInputStream3);
                    }
                    obj = this.f6789d;
                    fileInputStream2 = fileInputStream3;
                    obj.notifyAll();
                    this.f6793h = true;
                    this.f6791f.countDown();
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 != null) {
                        com.bytedance.sdk.openadsdk.utils.h.a(fileInputStream2);
                    }
                    this.f6789d.notifyAll();
                    throw th;
                }
                obj.notifyAll();
            } else if (q.a(com.bytedance.sdk.openadsdk.core.o.a()) && "tt_sdk_settings.prop".equals(this.f6794i)) {
                try {
                    SharedPreferences sharedPreferences = com.bytedance.sdk.openadsdk.core.o.a().getSharedPreferences("tt_sdk_settings", 0);
                    if (!sharedPreferences.getAll().isEmpty()) {
                        d.a a2 = a();
                        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (!TextUtils.isEmpty(key) && value != null) {
                                a2.a(key, value.toString());
                                z2 = true;
                            }
                        }
                        if (z2) {
                            a2.a();
                        }
                        sharedPreferences.edit().clear().commit();
                    }
                } catch (Exception e5) {
                    e5.printStackTrace();
                }
            }
            this.f6793h = true;
            this.f6791f.countDown();
        }
    }

    private File e() {
        return new File(com.bytedance.sdk.openadsdk.core.o.a().getFilesDir(), this.f6794i);
    }

    public d.a a() {
        return new a();
    }

    public <T> T a(String str, T t, d.b<T> bVar) {
        T b2;
        if (TextUtils.isEmpty(str)) {
            return t;
        }
        if (this.f6788c.containsKey(str)) {
            try {
                return (T) this.f6788c.get(str);
            } catch (Exception e2) {
                com.bytedance.sdk.component.utils.l.c("SdkSettings.Prop", "", e2);
                return t;
            }
        }
        d();
        String property = this.f6792g.getProperty(str, null);
        if (property == null || bVar == null || (b2 = bVar.b(property)) == null) {
            return t;
        }
        this.f6788c.put(str, b2);
        return b2;
    }

    public boolean b() {
        return this.f6793h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void a(Properties properties) {
        FileOutputStream fileOutputStream;
        synchronized (this.f6790e) {
            File e2 = e();
            FileOutputStream fileOutputStream2 = null;
            FileOutputStream fileOutputStream3 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(e2);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e3) {
                e = e3;
            }
            try {
                properties.store(fileOutputStream, (String) null);
                Object[] objArr = {"saveToLocal: save to", e2.getAbsolutePath(), "success"};
                com.bytedance.sdk.component.utils.l.a("SdkSettings.Prop", objArr);
                com.bytedance.sdk.openadsdk.utils.h.a(fileOutputStream);
                fileOutputStream2 = objArr;
            } catch (Exception e4) {
                e = e4;
                fileOutputStream3 = fileOutputStream;
                com.bytedance.sdk.component.utils.l.c("SdkSettings.Prop", "saveToLocal: ", e);
                fileOutputStream2 = fileOutputStream3;
                if (fileOutputStream3 != null) {
                    com.bytedance.sdk.openadsdk.utils.h.a(fileOutputStream3);
                    fileOutputStream2 = fileOutputStream3;
                }
                o.ai();
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    com.bytedance.sdk.openadsdk.utils.h.a(fileOutputStream2);
                }
                throw th;
            }
        }
        o.ai();
    }

    /* compiled from: SettingsPropRepository.java */
    public class a implements d.a {

        /* renamed from: b, reason: collision with root package name */
        private final Map<String, Object> f6797b = new HashMap();

        /* renamed from: c, reason: collision with root package name */
        private final Object f6798c = new Object();

        public a() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.d.a
        public void a() {
            Object obj;
            boolean z = false;
            com.bytedance.sdk.component.utils.l.a("SdkSettings.Prop", "commit: ", this.f6797b);
            Properties properties = new Properties();
            synchronized (this.f6798c) {
                properties.putAll(n.this.f6792g);
                for (Map.Entry<String, Object> entry : this.f6797b.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value != this && value != null) {
                        if (!properties.containsKey(key) || (obj = properties.get(key)) == null || !obj.equals(value)) {
                            properties.put(key, String.valueOf(value));
                            z = true;
                        }
                    }
                    if (properties.containsKey(key)) {
                        properties.remove(key);
                        z = true;
                    }
                }
                this.f6797b.clear();
                if (z) {
                    n.this.a(properties);
                    n.this.f6792g = properties;
                    n.this.f6788c.clear();
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.d.a
        public d.a a(String str, String str2) {
            synchronized (this.f6798c) {
                this.f6797b.put(str, str2);
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.d.a
        public d.a a(String str, int i2) {
            synchronized (this.f6798c) {
                this.f6797b.put(str, Integer.valueOf(i2));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.d.a
        public d.a a(String str, long j2) {
            synchronized (this.f6798c) {
                this.f6797b.put(str, Long.valueOf(j2));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.d.a
        public d.a a(String str) {
            synchronized (this.f6798c) {
                this.f6797b.put(str, this);
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.d.a
        public d.a a(String str, float f2) {
            synchronized (this.f6798c) {
                this.f6797b.put(str, Float.valueOf(f2));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.d.a
        public d.a a(String str, boolean z) {
            synchronized (this.f6798c) {
                this.f6797b.put(str, Boolean.valueOf(z));
            }
            return this;
        }
    }

    public void c() {
        File e2 = e();
        if (e2.exists()) {
            e2.delete();
        }
    }
}
