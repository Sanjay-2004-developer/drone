package com.bytedance.sdk.openadsdk.core.settings;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2533q;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.settings.InterfaceC2993d;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.bytedance.sdk.openadsdk.utils.C3173h;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;

/* compiled from: SettingsPropRepository.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.settings.n */
/* loaded from: classes2.dex */
public abstract class AbstractC3003n implements InterfaceC2993d {

    /* renamed from: c */
    private final ConcurrentHashMap<String, Object> f11918c = new ConcurrentHashMap<>();

    /* renamed from: d */
    private final Object f11919d = new Object();

    /* renamed from: e */
    private final Object f11920e = new Object();

    /* renamed from: f */
    private final CountDownLatch f11921f = new CountDownLatch(1);

    /* renamed from: g */
    private Properties f11922g = new Properties();

    /* renamed from: h */
    private volatile boolean f11923h = false;

    /* renamed from: i */
    private final String f11924i;

    public AbstractC3003n(String str) {
        this.f11924i = str;
        C3162aa.m18251a(new AbstractRunnableC2513h("SetL_" + str) { // from class: com.bytedance.sdk.openadsdk.core.settings.n.1
            @Override // java.lang.Runnable
            public void run() {
                AbstractC3003n.this.m16955a(false);
            }
        });
    }

    /* renamed from: a */
    public String m16954a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        m16947d();
        return this.f11922g.getProperty(str, str2);
    }

    /* renamed from: d */
    private void m16947d() {
        while (!this.f11923h) {
            try {
                this.f11921f.await();
            } catch (InterruptedException e2) {
                C2528l.m13483c("SdkSettings.Prop", "awaitLoadedLocked: ", e2);
            }
        }
    }

    /* renamed from: a */
    public int m16950a(String str, int i2) {
        if (TextUtils.isEmpty(str)) {
            return i2;
        }
        m16947d();
        try {
            return Integer.parseInt(this.f11922g.getProperty(str, String.valueOf(i2)));
        } catch (NumberFormatException e2) {
            C2528l.m13483c("SdkSettings.Prop", "", e2);
            return i2;
        }
    }

    /* renamed from: a */
    public long m16951a(String str, long j2) {
        if (TextUtils.isEmpty(str)) {
            return j2;
        }
        m16947d();
        try {
            return Long.parseLong(this.f11922g.getProperty(str, String.valueOf(j2)));
        } catch (NumberFormatException e2) {
            C2528l.m13483c("SdkSettings.Prop", "", e2);
            return j2;
        }
    }

    /* renamed from: a */
    public float m16949a(String str, float f2) {
        if (TextUtils.isEmpty(str)) {
            return f2;
        }
        m16947d();
        try {
            return Float.parseFloat(this.f11922g.getProperty(str, String.valueOf(f2)));
        } catch (NumberFormatException e2) {
            C2528l.m13483c("SdkSettings.Prop", "", e2);
            return f2;
        }
    }

    /* renamed from: a */
    public boolean m16956a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return z;
        }
        m16947d();
        try {
            return Boolean.parseBoolean(this.f11922g.getProperty(str, String.valueOf(z)));
        } catch (Exception e2) {
            C2528l.m13483c("SdkSettings.Prop", "", e2);
            return z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.String] */
    /* renamed from: a */
    public void m16955a(boolean z) {
        Object obj;
        FileInputStream fileInputStream;
        synchronized (this.f11919d) {
            if (this.f11923h && !z) {
                C2528l.m13477b("SdkSettings.Prop", "reload: already loaded, ignore");
                return;
            }
            File m16948e = m16948e();
            boolean z2 = false;
            if (m16948e.exists()) {
                Properties properties = new Properties();
                FileInputStream fileInputStream2 = null;
                FileInputStream fileInputStream3 = null;
                try {
                    try {
                        fileInputStream = new FileInputStream(m16948e);
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                try {
                    properties.load(fileInputStream);
                    ?? r5 = "SdkSettings.Prop";
                    C2528l.m13473a("SdkSettings.Prop", "reload: find", Integer.valueOf(properties.size()), "items from " + m16948e.getAbsolutePath());
                    if (!properties.isEmpty()) {
                        this.f11922g = properties;
                        this.f11918c.clear();
                    }
                    C3173h.m18426a(fileInputStream);
                    obj = this.f11919d;
                    fileInputStream2 = r5;
                } catch (Exception e3) {
                    e = e3;
                    fileInputStream3 = fileInputStream;
                    C2528l.m13483c("SdkSettings.Prop", "reload: ", e);
                    if (fileInputStream3 != null) {
                        C3173h.m18426a(fileInputStream3);
                    }
                    obj = this.f11919d;
                    fileInputStream2 = fileInputStream3;
                    obj.notifyAll();
                    this.f11923h = true;
                    this.f11921f.countDown();
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream2 = fileInputStream;
                    if (fileInputStream2 != null) {
                        C3173h.m18426a(fileInputStream2);
                    }
                    this.f11919d.notifyAll();
                    throw th;
                }
                obj.notifyAll();
            } else if (C2533q.m13517a(C2985o.m16723a()) && "tt_sdk_settings.prop".equals(this.f11924i)) {
                try {
                    SharedPreferences sharedPreferences = C2985o.m16723a().getSharedPreferences("tt_sdk_settings", 0);
                    if (!sharedPreferences.getAll().isEmpty()) {
                        InterfaceC2993d.a m16952a = m16952a();
                        for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                            String key = entry.getKey();
                            Object value = entry.getValue();
                            if (!TextUtils.isEmpty(key) && value != null) {
                                m16952a.mo16829a(key, value.toString());
                                z2 = true;
                            }
                        }
                        if (z2) {
                            m16952a.mo16831a();
                        }
                        sharedPreferences.edit().clear().commit();
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
            }
            this.f11923h = true;
            this.f11921f.countDown();
        }
    }

    /* renamed from: e */
    private File m16948e() {
        return new File(C2985o.m16723a().getFilesDir(), this.f11924i);
    }

    /* renamed from: a */
    public InterfaceC2993d.a m16952a() {
        return new a();
    }

    /* renamed from: a */
    public <T> T m16953a(String str, T t, InterfaceC2993d.b<T> bVar) {
        T mo16823b;
        if (TextUtils.isEmpty(str)) {
            return t;
        }
        if (this.f11918c.containsKey(str)) {
            try {
                return (T) this.f11918c.get(str);
            } catch (Exception e2) {
                C2528l.m13483c("SdkSettings.Prop", "", e2);
                return t;
            }
        }
        m16947d();
        String property = this.f11922g.getProperty(str, null);
        if (property == null || bVar == null || (mo16823b = bVar.mo16823b(property)) == null) {
            return t;
        }
        this.f11918c.put(str, mo16823b);
        return mo16823b;
    }

    /* renamed from: b */
    public boolean m16957b() {
        return this.f11923h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m16944a(Properties properties) {
        FileOutputStream fileOutputStream;
        synchronized (this.f11920e) {
            File m16948e = m16948e();
            FileOutputStream fileOutputStream2 = null;
            FileOutputStream fileOutputStream3 = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(m16948e);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Exception e2) {
                e = e2;
            }
            try {
                properties.store(fileOutputStream, (String) null);
                Object[] objArr = {"saveToLocal: save to", m16948e.getAbsolutePath(), "success"};
                C2528l.m13473a("SdkSettings.Prop", objArr);
                C3173h.m18426a(fileOutputStream);
                fileOutputStream2 = objArr;
            } catch (Exception e3) {
                e = e3;
                fileOutputStream3 = fileOutputStream;
                C2528l.m13483c("SdkSettings.Prop", "saveToLocal: ", e);
                fileOutputStream2 = fileOutputStream3;
                if (fileOutputStream3 != null) {
                    C3173h.m18426a(fileOutputStream3);
                    fileOutputStream2 = fileOutputStream3;
                }
                C3004o.m16960ai();
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    C3173h.m18426a(fileOutputStream2);
                }
                throw th;
            }
        }
        C3004o.m16960ai();
    }

    /* compiled from: SettingsPropRepository.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.settings.n$a */
    public class a implements InterfaceC2993d.a {

        /* renamed from: b */
        private final Map<String, Object> f11927b = new HashMap();

        /* renamed from: c */
        private final Object f11928c = new Object();

        public a() {
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2993d.a
        /* renamed from: a */
        public void mo16831a() {
            Object obj;
            boolean z = false;
            C2528l.m13473a("SdkSettings.Prop", "commit: ", this.f11927b);
            Properties properties = new Properties();
            synchronized (this.f11928c) {
                properties.putAll(AbstractC3003n.this.f11922g);
                for (Map.Entry<String, Object> entry : this.f11927b.entrySet()) {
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
                this.f11927b.clear();
                if (z) {
                    AbstractC3003n.this.m16944a(properties);
                    AbstractC3003n.this.f11922g = properties;
                    AbstractC3003n.this.f11918c.clear();
                }
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2993d.a
        /* renamed from: a */
        public InterfaceC2993d.a mo16829a(String str, String str2) {
            synchronized (this.f11928c) {
                this.f11927b.put(str, str2);
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2993d.a
        /* renamed from: a */
        public InterfaceC2993d.a mo16827a(String str, int i2) {
            synchronized (this.f11928c) {
                this.f11927b.put(str, Integer.valueOf(i2));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2993d.a
        /* renamed from: a */
        public InterfaceC2993d.a mo16828a(String str, long j2) {
            synchronized (this.f11928c) {
                this.f11927b.put(str, Long.valueOf(j2));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2993d.a
        /* renamed from: a */
        public InterfaceC2993d.a mo16825a(String str) {
            synchronized (this.f11928c) {
                this.f11927b.put(str, this);
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2993d.a
        /* renamed from: a */
        public InterfaceC2993d.a mo16826a(String str, float f2) {
            synchronized (this.f11928c) {
                this.f11927b.put(str, Float.valueOf(f2));
            }
            return this;
        }

        @Override // com.bytedance.sdk.openadsdk.core.settings.InterfaceC2993d.a
        /* renamed from: a */
        public InterfaceC2993d.a mo16830a(String str, boolean z) {
            synchronized (this.f11928c) {
                this.f11927b.put(str, Boolean.valueOf(z));
            }
            return this;
        }
    }

    /* renamed from: c */
    public void m16958c() {
        File m16948e = m16948e();
        if (m16948e.exists()) {
            m16948e.delete();
        }
    }
}
