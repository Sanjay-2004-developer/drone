package com.bytedance.sdk.openadsdk.core.video.p253b;

import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.p178c.C2348a;
import com.bytedance.sdk.component.p206f.C2483b;
import com.bytedance.sdk.component.p206f.p207a.AbstractC2482a;
import com.bytedance.sdk.component.p206f.p208b.AbstractC2486c;
import com.bytedance.sdk.component.p206f.p208b.C2484a;
import com.bytedance.sdk.component.p211g.AbstractRunnableC2513h;
import com.bytedance.sdk.component.utils.C2517a;
import com.bytedance.sdk.component.utils.C2521e;
import com.bytedance.sdk.component.utils.C2522f;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.component.utils.C2530n;
import com.bytedance.sdk.component.utils.C2541y;
import com.bytedance.sdk.openadsdk.core.C2852a;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3162aa;
import com.ironsource.sdk.constants.C7199b;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: PlayableCache.java */
/* renamed from: com.bytedance.sdk.openadsdk.core.video.b.a */
/* loaded from: classes2.dex */
public class C3011a {

    /* renamed from: a */
    private static volatile C3011a f12005a;

    /* renamed from: b */
    private String f12006b;

    /* renamed from: c */
    private final Map<AbstractC2944q, b> f12007c = Collections.synchronizedMap(new HashMap());

    /* renamed from: d */
    private final Map<String, JSONObject> f12008d = Collections.synchronizedMap(new HashMap());

    /* renamed from: e */
    private final AtomicBoolean f12009e = new AtomicBoolean(false);

    /* renamed from: f */
    private final Set<String> f12010f = Collections.synchronizedSet(new HashSet());

    /* compiled from: PlayableCache.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.video.b.a$a */
    public interface a {
        /* renamed from: a */
        void mo15187a(boolean z);
    }

    /* renamed from: a */
    public static C3011a m17032a() {
        if (f12005a == null) {
            synchronized (C3011a.class) {
                if (f12005a == null) {
                    f12005a = new C3011a();
                }
            }
        }
        return f12005a;
    }

    private C3011a() {
    }

    /* renamed from: a */
    public boolean m17054a(AbstractC2944q abstractC2944q) {
        if (this.f12009e.get() && abstractC2944q != null && abstractC2944q.mo16236K() != null && abstractC2944q.mo16236K().m10567m() != null) {
            try {
                String m13443a = C2521e.m13443a(abstractC2944q.mo16236K().m10567m());
                if (this.f12008d.get(m13443a) == null) {
                    return false;
                }
                return m17051e(new File(m17045c(), m13443a));
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* renamed from: b */
    public void m17055b() {
        if (this.f12009e.get()) {
            return;
        }
        C3162aa.m18251a(new AbstractRunnableC2513h("PlayableCache_init") { // from class: com.bytedance.sdk.openadsdk.core.video.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                File[] listFiles;
                try {
                    String m17045c = C3011a.this.m17045c();
                    if (!TextUtils.isEmpty(m17045c)) {
                        File file = new File(m17045c);
                        if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
                            for (File file2 : listFiles) {
                                try {
                                    C3011a.this.m17038a(C3011a.this.m17034a(file2), true);
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
                C3011a.this.f12009e.set(true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public JSONObject m17038a(File file, boolean z) {
        byte[] m13453d;
        String m12479b;
        try {
            if (!m17044b(file) || (m13453d = C2522f.m13453d(file)) == null || m13453d.length <= 0) {
                return null;
            }
            if (TextUtils.equals(file.getName(), "tt_open_ad_sdk_check_res.dat")) {
                m12479b = C2517a.m13429c(new String(m13453d));
            } else {
                m12479b = C2348a.m12479b(new String(m13453d), C2852a.m15435b());
            }
            if (TextUtils.isEmpty(m12479b)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(m12479b);
            if (z && jSONObject.length() > 0) {
                this.f12008d.put(file.getParentFile().getName(), jSONObject);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public File m17034a(File file) {
        File file2 = new File(file, "tt_open_ad_sdk_check_res.dat");
        return m17044b(file2) ? file2 : new File(file, "tt_open_ad_sdk_check_res.dat");
    }

    /* renamed from: b */
    private boolean m17044b(File file) {
        return file != null && file.exists() && file.isFile() && file.canRead();
    }

    /* renamed from: a */
    public WebResourceResponse m17052a(String str, String str2, String str3) {
        try {
        } catch (Throwable th) {
            C2528l.m13483c("PlayableCache", "playable intercept error: ", th);
        }
        if (!this.f12009e.get() || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return null;
        }
        try {
            if (str3.startsWith("http") && str3.contains("?")) {
                str3 = str3.split("\\?")[0];
                if (str3.endsWith("/")) {
                    str3 = str3.substring(0, str3.length() - 1);
                }
            }
        } catch (Throwable unused) {
        }
        String m13495a = C2530n.m13495a(C2985o.m16723a(), str3);
        if (TextUtils.isEmpty(m13495a)) {
            return null;
        }
        String m13443a = C2521e.m13443a(str);
        if (TextUtils.isEmpty(m13443a)) {
            return null;
        }
        File file = new File(m17045c(), m13443a);
        if (m17051e(file)) {
            String m17036a = m17036a(str2);
            if (TextUtils.isEmpty(m17036a)) {
                return null;
            }
            String replace = str3.replace(m17036a, "");
            if (TextUtils.isEmpty(replace)) {
                return null;
            }
            File file2 = new File(file, replace);
            if (m17041a(m13443a, replace, file2) && file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
                return new WebResourceResponse(m13495a, C7199b.f17716L, new FileInputStream(file2));
            }
        }
        return null;
    }

    /* renamed from: a */
    private String m17036a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("\\?");
        if (split != null && split.length == 2) {
            String str2 = split[0];
            if (str2 != null && str2.endsWith("/")) {
                str = str.substring(0, split.length - 1);
            }
            String str3 = split[0];
            if (str3 != null && str3.endsWith("index.html")) {
                str = split[0];
            }
        }
        return str.replace("index.html", "");
    }

    /* renamed from: a */
    private boolean m17041a(String str, String str2, File file) {
        JSONObject jSONObject;
        String optString;
        return (file == null || !file.exists() || (jSONObject = this.f12008d.get(str)) == null || (optString = jSONObject.optString(str2)) == null || !optString.equalsIgnoreCase(C2521e.m13442a(file))) ? false : true;
    }

    /* renamed from: a */
    public void m17053a(final AbstractC2944q abstractC2944q, final a aVar) {
        if (abstractC2944q == null || abstractC2944q.mo16236K() == null || TextUtils.isEmpty(abstractC2944q.mo16236K().m10567m())) {
            C3012b.m17063a(abstractC2944q, -701, (String) null);
            m17039a(aVar, false);
            return;
        }
        final String m10567m = abstractC2944q.mo16236K().m10567m();
        if (this.f12010f.contains(m10567m)) {
            return;
        }
        this.f12007c.put(abstractC2944q, new b().m17057a(System.currentTimeMillis()));
        C3012b.m17062a(abstractC2944q);
        String m13443a = C2521e.m13443a(m10567m);
        final File file = new File(m17045c(), m13443a);
        if (m17051e(file)) {
            C3012b.m17063a(abstractC2944q, -702, (String) null);
            m17050d(file);
            this.f12007c.remove(abstractC2944q);
            m17039a(aVar, true);
            return;
        }
        try {
            C2522f.m13452c(file);
        } catch (Throwable unused) {
        }
        this.f12010f.add(m10567m);
        File file2 = new File(m17048d(), m13443a + ".zip");
        C2484a m13208d = C3105c.m17819a().m17824b().m13208d();
        m13208d.m13248a(m10567m);
        m13208d.m13242a(file2.getParent(), file2.getName());
        m13208d.m13241a(new AbstractC2482a() { // from class: com.bytedance.sdk.openadsdk.core.video.b.a.2
            @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
            /* renamed from: a */
            public void mo13211a(AbstractC2486c abstractC2486c, final C2483b c2483b) {
                C3011a.this.f12010f.remove(m10567m);
                final b bVar = (b) C3011a.this.f12007c.remove(abstractC2944q);
                if (bVar != null) {
                    bVar.m17059b(System.currentTimeMillis());
                }
                if (c2483b.m13229f() && c2483b.m13228e() != null && c2483b.m13228e().exists()) {
                    C2528l.m13482c("PlayableCache", "onResponse: Playable zip download success");
                    C3162aa.m18255b(new AbstractRunnableC2513h("downloadZip") { // from class: com.bytedance.sdk.openadsdk.core.video.b.a.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            boolean z;
                            long j2;
                            long j3;
                            try {
                                b bVar2 = bVar;
                                if (bVar2 != null) {
                                    bVar2.m17060c(System.currentTimeMillis());
                                }
                                C2541y.m13566a(c2483b.m13228e().getAbsolutePath(), C3011a.this.m17045c());
                                b bVar3 = bVar;
                                if (bVar3 != null) {
                                    bVar3.m17061d(System.currentTimeMillis());
                                }
                                b bVar4 = bVar;
                                if (bVar4 != null) {
                                    j2 = bVar4.m17056a();
                                    j3 = bVar.m17058b();
                                } else {
                                    j2 = 0;
                                    j3 = 0;
                                }
                                C3012b.m17064a(abstractC2944q, j2, j3);
                                C3011a.this.m17047c(file);
                                z = true;
                                try {
                                    C3011a.this.m17038a(C3011a.this.m17034a(file), true);
                                } catch (Throwable unused2) {
                                }
                            } catch (Throwable th) {
                                C2528l.m13483c("PlayableCache", "unzip error: ", th);
                                C3012b.m17063a(abstractC2944q, -704, th.getMessage());
                                z = false;
                            }
                            try {
                                c2483b.m13228e().delete();
                            } catch (Throwable unused3) {
                            }
                            C3011a.this.m17039a(aVar, z);
                        }
                    });
                } else {
                    C3012b.m17063a(abstractC2944q, c2483b.m13221a() != 0 ? c2483b.m13221a() : -700, (String) null);
                    C2528l.m13482c("PlayableCache", "onResponse: Playable zip download fail");
                    C3011a.this.m17039a(aVar, false);
                }
            }

            @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
            /* renamed from: a */
            public void mo13212a(AbstractC2486c abstractC2486c, IOException iOException) {
                C3011a.this.f12010f.remove(m10567m);
                C3011a.this.f12007c.remove(abstractC2944q);
                C3012b.m17063a(abstractC2944q, -700, iOException.getMessage());
                C3011a.this.m17039a(aVar, false);
                C2528l.m13482c("PlayableCache", "onFailure: Playable zip download fail");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m17039a(final a aVar, final boolean z) {
        C3162aa.m18253a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.b.a.3
            @Override // java.lang.Runnable
            public void run() {
                a aVar2 = aVar;
                if (aVar2 != null) {
                    aVar2.mo15187a(z);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m17047c(File file) {
        m17050d(file);
        try {
            C2922h.m15900b().m15938n().m13669a(file);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: d */
    private void m17050d(File file) {
        try {
            if (!file.exists() || file.setLastModified(System.currentTimeMillis())) {
                return;
            }
            file.renameTo(file);
            file.lastModified();
        } catch (Throwable unused) {
        }
    }

    /* renamed from: e */
    private boolean m17051e(File file) {
        String[] list;
        if (file == null || !file.isDirectory() || (list = file.list()) == null || list.length <= 0) {
            return false;
        }
        return Arrays.asList(list).contains("index.html");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public String m17045c() {
        File file = new File(m17048d(), "games");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* renamed from: d */
    private String m17048d() {
        if (TextUtils.isEmpty(this.f12006b)) {
            try {
                File file = new File(C2985o.m16723a().getCacheDir(), "playable");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.f12006b = file.getAbsolutePath();
            } catch (Throwable th) {
                C2528l.m13490e("PlayableCache", "init root path error: " + th);
            }
        }
        return this.f12006b;
    }

    /* compiled from: PlayableCache.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.video.b.a$b */
    private static class b {

        /* renamed from: a */
        long f12023a;

        /* renamed from: b */
        long f12024b;

        /* renamed from: c */
        long f12025c;

        /* renamed from: d */
        long f12026d;

        private b() {
        }

        /* renamed from: a */
        public long m17056a() {
            return this.f12024b - this.f12023a;
        }

        /* renamed from: b */
        public long m17058b() {
            return this.f12026d - this.f12025c;
        }

        /* renamed from: a */
        public b m17057a(long j2) {
            this.f12023a = j2;
            return this;
        }

        /* renamed from: b */
        public b m17059b(long j2) {
            this.f12024b = j2;
            return this;
        }

        /* renamed from: c */
        public b m17060c(long j2) {
            this.f12025c = j2;
            return this;
        }

        /* renamed from: d */
        public b m17061d(long j2) {
            this.f12026d = j2;
            return this;
        }
    }
}
