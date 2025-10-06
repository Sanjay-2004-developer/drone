package com.bytedance.sdk.openadsdk.core.video.b;

import android.text.TextUtils;
import android.webkit.WebResourceResponse;
import com.bytedance.sdk.component.g.h;
import com.bytedance.sdk.component.utils.e;
import com.bytedance.sdk.component.utils.f;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.n;
import com.bytedance.sdk.component.utils.y;
import com.bytedance.sdk.openadsdk.core.model.q;
import com.bytedance.sdk.openadsdk.core.o;
import com.bytedance.sdk.openadsdk.utils.aa;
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
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile a f6859a;

    /* renamed from: b, reason: collision with root package name */
    private String f6860b;

    /* renamed from: c, reason: collision with root package name */
    private final Map<q, b> f6861c = Collections.synchronizedMap(new HashMap());

    /* renamed from: d, reason: collision with root package name */
    private final Map<String, JSONObject> f6862d = Collections.synchronizedMap(new HashMap());

    /* renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f6863e = new AtomicBoolean(false);

    /* renamed from: f, reason: collision with root package name */
    private final Set<String> f6864f = Collections.synchronizedSet(new HashSet());

    /* compiled from: PlayableCache.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.video.b.a$a, reason: collision with other inner class name */
    public interface InterfaceC0147a {
        void a(boolean z);
    }

    public static a a() {
        if (f6859a == null) {
            synchronized (a.class) {
                if (f6859a == null) {
                    f6859a = new a();
                }
            }
        }
        return f6859a;
    }

    private a() {
    }

    public boolean a(q qVar) {
        if (this.f6863e.get() && qVar != null && qVar.K() != null && qVar.K().m() != null) {
            try {
                String a2 = e.a(qVar.K().m());
                if (this.f6862d.get(a2) == null) {
                    return false;
                }
                return e(new File(c(), a2));
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public void b() {
        if (this.f6863e.get()) {
            return;
        }
        aa.a(new h("PlayableCache_init") { // from class: com.bytedance.sdk.openadsdk.core.video.b.a.1
            @Override // java.lang.Runnable
            public void run() {
                File[] listFiles;
                try {
                    String c2 = a.this.c();
                    if (!TextUtils.isEmpty(c2)) {
                        File file = new File(c2);
                        if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
                            for (File file2 : listFiles) {
                                try {
                                    a.this.a(a.this.a(file2), true);
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    }
                } catch (Throwable unused2) {
                }
                a.this.f6863e.set(true);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JSONObject a(File file, boolean z) {
        byte[] d2;
        String b2;
        try {
            if (!b(file) || (d2 = f.d(file)) == null || d2.length <= 0) {
                return null;
            }
            if (TextUtils.equals(file.getName(), "tt_open_ad_sdk_check_res.dat")) {
                b2 = com.bytedance.sdk.component.utils.a.c(new String(d2));
            } else {
                b2 = com.bytedance.sdk.component.c.a.b(new String(d2), com.bytedance.sdk.openadsdk.core.a.b());
            }
            if (TextUtils.isEmpty(b2)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(b2);
            if (z && jSONObject.length() > 0) {
                this.f6862d.put(file.getParentFile().getName(), jSONObject);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public File a(File file) {
        File file2 = new File(file, "tt_open_ad_sdk_check_res.dat");
        return b(file2) ? file2 : new File(file, "tt_open_ad_sdk_check_res.dat");
    }

    private boolean b(File file) {
        return file != null && file.exists() && file.isFile() && file.canRead();
    }

    public WebResourceResponse a(String str, String str2, String str3) {
        try {
        } catch (Throwable th) {
            l.c("PlayableCache", "playable intercept error: ", th);
        }
        if (!this.f6863e.get() || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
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
        String a2 = n.a(o.a(), str3);
        if (TextUtils.isEmpty(a2)) {
            return null;
        }
        String a3 = e.a(str);
        if (TextUtils.isEmpty(a3)) {
            return null;
        }
        File file = new File(c(), a3);
        if (e(file)) {
            String a4 = a(str2);
            if (TextUtils.isEmpty(a4)) {
                return null;
            }
            String replace = str3.replace(a4, "");
            if (TextUtils.isEmpty(replace)) {
                return null;
            }
            File file2 = new File(file, replace);
            if (a(a3, replace, file2) && file2.getCanonicalPath().startsWith(file.getCanonicalPath())) {
                return new WebResourceResponse(a2, com.ironsource.sdk.constants.b.L, new FileInputStream(file2));
            }
        }
        return null;
    }

    private String a(String str) {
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

    private boolean a(String str, String str2, File file) {
        JSONObject jSONObject;
        String optString;
        return (file == null || !file.exists() || (jSONObject = this.f6862d.get(str)) == null || (optString = jSONObject.optString(str2)) == null || !optString.equalsIgnoreCase(e.a(file))) ? false : true;
    }

    public void a(final q qVar, final InterfaceC0147a interfaceC0147a) {
        if (qVar == null || qVar.K() == null || TextUtils.isEmpty(qVar.K().m())) {
            com.bytedance.sdk.openadsdk.core.video.b.b.a(qVar, -701, (String) null);
            a(interfaceC0147a, false);
            return;
        }
        final String m2 = qVar.K().m();
        if (this.f6864f.contains(m2)) {
            return;
        }
        this.f6861c.put(qVar, new b().a(System.currentTimeMillis()));
        com.bytedance.sdk.openadsdk.core.video.b.b.a(qVar);
        String a2 = e.a(m2);
        final File file = new File(c(), a2);
        if (e(file)) {
            com.bytedance.sdk.openadsdk.core.video.b.b.a(qVar, -702, (String) null);
            d(file);
            this.f6861c.remove(qVar);
            a(interfaceC0147a, true);
            return;
        }
        try {
            f.c(file);
        } catch (Throwable unused) {
        }
        this.f6864f.add(m2);
        File file2 = new File(d(), a2 + ".zip");
        com.bytedance.sdk.component.f.b.a d2 = com.bytedance.sdk.openadsdk.k.c.a().b().d();
        d2.a(m2);
        d2.a(file2.getParent(), file2.getName());
        d2.a(new com.bytedance.sdk.component.f.a.a() { // from class: com.bytedance.sdk.openadsdk.core.video.b.a.2
            @Override // com.bytedance.sdk.component.f.a.a
            public void a(com.bytedance.sdk.component.f.b.c cVar, final com.bytedance.sdk.component.f.b bVar) {
                a.this.f6864f.remove(m2);
                final b bVar2 = (b) a.this.f6861c.remove(qVar);
                if (bVar2 != null) {
                    bVar2.b(System.currentTimeMillis());
                }
                if (bVar.f() && bVar.e() != null && bVar.e().exists()) {
                    l.c("PlayableCache", "onResponse: Playable zip download success");
                    aa.b(new h("downloadZip") { // from class: com.bytedance.sdk.openadsdk.core.video.b.a.2.1
                        @Override // java.lang.Runnable
                        public void run() {
                            boolean z;
                            long j2;
                            long j3;
                            try {
                                b bVar3 = bVar2;
                                if (bVar3 != null) {
                                    bVar3.c(System.currentTimeMillis());
                                }
                                y.a(bVar.e().getAbsolutePath(), a.this.c());
                                b bVar4 = bVar2;
                                if (bVar4 != null) {
                                    bVar4.d(System.currentTimeMillis());
                                }
                                b bVar5 = bVar2;
                                if (bVar5 != null) {
                                    j2 = bVar5.a();
                                    j3 = bVar2.b();
                                } else {
                                    j2 = 0;
                                    j3 = 0;
                                }
                                com.bytedance.sdk.openadsdk.core.video.b.b.a(qVar, j2, j3);
                                a.this.c(file);
                                z = true;
                                try {
                                    a.this.a(a.this.a(file), true);
                                } catch (Throwable unused2) {
                                }
                            } catch (Throwable th) {
                                l.c("PlayableCache", "unzip error: ", th);
                                com.bytedance.sdk.openadsdk.core.video.b.b.a(qVar, -704, th.getMessage());
                                z = false;
                            }
                            try {
                                bVar.e().delete();
                            } catch (Throwable unused3) {
                            }
                            a.this.a(interfaceC0147a, z);
                        }
                    });
                } else {
                    com.bytedance.sdk.openadsdk.core.video.b.b.a(qVar, bVar.a() != 0 ? bVar.a() : -700, (String) null);
                    l.c("PlayableCache", "onResponse: Playable zip download fail");
                    a.this.a(interfaceC0147a, false);
                }
            }

            @Override // com.bytedance.sdk.component.f.a.a
            public void a(com.bytedance.sdk.component.f.b.c cVar, IOException iOException) {
                a.this.f6864f.remove(m2);
                a.this.f6861c.remove(qVar);
                com.bytedance.sdk.openadsdk.core.video.b.b.a(qVar, -700, iOException.getMessage());
                a.this.a(interfaceC0147a, false);
                l.c("PlayableCache", "onFailure: Playable zip download fail");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final InterfaceC0147a interfaceC0147a, final boolean z) {
        aa.a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.b.a.3
            @Override // java.lang.Runnable
            public void run() {
                InterfaceC0147a interfaceC0147a2 = interfaceC0147a;
                if (interfaceC0147a2 != null) {
                    interfaceC0147a2.a(z);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(File file) {
        d(file);
        try {
            com.bytedance.sdk.openadsdk.core.h.b().n().a(file);
        } catch (Throwable unused) {
        }
    }

    private void d(File file) {
        try {
            if (!file.exists() || file.setLastModified(System.currentTimeMillis())) {
                return;
            }
            file.renameTo(file);
            file.lastModified();
        } catch (Throwable unused) {
        }
    }

    private boolean e(File file) {
        String[] list;
        if (file == null || !file.isDirectory() || (list = file.list()) == null || list.length <= 0) {
            return false;
        }
        return Arrays.asList(list).contains("index.html");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String c() {
        File file = new File(d(), "games");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    private String d() {
        if (TextUtils.isEmpty(this.f6860b)) {
            try {
                File file = new File(o.a().getCacheDir(), "playable");
                if (!file.exists()) {
                    file.mkdirs();
                }
                this.f6860b = file.getAbsolutePath();
            } catch (Throwable th) {
                l.e("PlayableCache", "init root path error: " + th);
            }
        }
        return this.f6860b;
    }

    /* compiled from: PlayableCache.java */
    private static class b {

        /* renamed from: a, reason: collision with root package name */
        long f6877a;

        /* renamed from: b, reason: collision with root package name */
        long f6878b;

        /* renamed from: c, reason: collision with root package name */
        long f6879c;

        /* renamed from: d, reason: collision with root package name */
        long f6880d;

        private b() {
        }

        public long a() {
            return this.f6878b - this.f6877a;
        }

        public long b() {
            return this.f6880d - this.f6879c;
        }

        public b a(long j2) {
            this.f6877a = j2;
            return this;
        }

        public b b(long j2) {
            this.f6878b = j2;
            return this;
        }

        public b c(long j2) {
            this.f6879c = j2;
            return this;
        }

        public b d(long j2) {
            this.f6880d = j2;
            return this;
        }
    }
}
