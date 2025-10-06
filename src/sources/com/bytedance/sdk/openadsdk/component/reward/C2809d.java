package com.bytedance.sdk.openadsdk.component.reward;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.p206f.C2483b;
import com.bytedance.sdk.component.p206f.p207a.AbstractC2482a;
import com.bytedance.sdk.component.p206f.p208b.AbstractC2486c;
import com.bytedance.sdk.component.p206f.p208b.C2484a;
import com.bytedance.sdk.component.utils.C2521e;
import com.bytedance.sdk.component.utils.C2522f;
import com.bytedance.sdk.component.utils.C2528l;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.core.C2855b;
import com.bytedance.sdk.openadsdk.core.C2922h;
import com.bytedance.sdk.openadsdk.core.C2985o;
import com.bytedance.sdk.openadsdk.core.model.AbstractC2944q;
import com.bytedance.sdk.openadsdk.core.model.C2928a;
import com.bytedance.sdk.openadsdk.core.model.C2947t;
import com.bytedance.sdk.openadsdk.p221b.C2703c;
import com.bytedance.sdk.openadsdk.p268k.C3105c;
import com.bytedance.sdk.openadsdk.utils.C3164ac;
import java.io.File;
import java.io.FileFilter;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: FullScreenVideoCache.java */
/* renamed from: com.bytedance.sdk.openadsdk.component.reward.d */
/* loaded from: classes2.dex */
class C2809d {

    /* renamed from: a */
    private static volatile C2809d f10404a;

    /* renamed from: b */
    private final Context f10405b;

    /* renamed from: c */
    private final C2818m f10406c;

    /* renamed from: d */
    private final Map<AbstractC2944q, Long> f10407d = Collections.synchronizedMap(new HashMap());

    /* compiled from: FullScreenVideoCache.java */
    /* renamed from: com.bytedance.sdk.openadsdk.component.reward.d$a */
    interface a<T> {
        /* renamed from: a */
        void mo15168a(boolean z, T t);
    }

    /* renamed from: a */
    public void m15166a(String str) {
        this.f10406c.m15243d(str);
    }

    /* renamed from: a */
    public void m15163a() {
        File[] listFiles;
        File file;
        File[] listFiles2;
        try {
            boolean z = C2922h.m15905e("sp_full_screen_video");
            String str = z ? "files" : "shared_prefs";
            if (Build.VERSION.SDK_INT >= 24) {
                file = new File(this.f10405b.getDataDir(), str);
            } else {
                file = new File(this.f10405b.getDatabasePath("1").getParentFile().getParentFile(), str);
            }
            if (file.exists() && file.isDirectory() && (listFiles2 = file.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.d.1
                @Override // java.io.FileFilter
                public boolean accept(File file2) {
                    if (file2 != null) {
                        return file2.getName().contains("sp_full_screen_video");
                    }
                    return false;
                }
            })) != null) {
                for (File file2 : listFiles2) {
                    if (z) {
                        try {
                            C2522f.m13452c(file2);
                        } catch (Throwable unused) {
                        }
                    } else {
                        String replace = file2.getName().replace(".xml", "");
                        if (Build.VERSION.SDK_INT >= 24) {
                            this.f10405b.deleteSharedPreferences(replace);
                        } else {
                            this.f10405b.getSharedPreferences(replace, 0).edit().clear().apply();
                            C2522f.m13452c(file2);
                        }
                    }
                }
            }
        } catch (Throwable unused2) {
        }
        try {
            File cacheDir = this.f10405b.getCacheDir();
            if (cacheDir == null || !cacheDir.exists() || !cacheDir.isDirectory() || (listFiles = cacheDir.listFiles(new FileFilter() { // from class: com.bytedance.sdk.openadsdk.component.reward.d.2
                @Override // java.io.FileFilter
                public boolean accept(File file3) {
                    if (file3 != null) {
                        return file3.getName().contains("full_screen_video_cache");
                    }
                    return false;
                }
            })) == null) {
                return;
            }
            for (File file3 : listFiles) {
                try {
                    C2522f.m13452c(file3);
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    /* renamed from: a */
    public void m15164a(AdSlot adSlot, C2928a c2928a) {
        if (c2928a != null) {
            try {
                this.f10406c.m15240a(adSlot.getCodeId(), c2928a.m15995k().toString());
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: a */
    public static C2809d m15156a(Context context) {
        if (f10404a == null) {
            synchronized (C2809d.class) {
                if (f10404a == null) {
                    f10404a = new C2809d(context);
                }
            }
        }
        return f10404a;
    }

    private C2809d(Context context) {
        this.f10405b = context == null ? C2985o.m16723a() : context.getApplicationContext();
        this.f10406c = new C2818m("sp_full_screen_video");
    }

    /* renamed from: a */
    public String m15161a(AbstractC2944q abstractC2944q) {
        if (abstractC2944q == null || abstractC2944q.mo16236K() == null || TextUtils.isEmpty(abstractC2944q.mo16236K().m10565k())) {
            return null;
        }
        return m15162a(abstractC2944q.mo16236K().m10565k(), abstractC2944q.mo16236K().m10568n(), abstractC2944q.mo16285aK());
    }

    /* renamed from: a */
    public String m15162a(String str, String str2, int i2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = C2521e.m13443a(str);
        }
        File m15157a = m15157a(str2, i2);
        if (m15157a == null || !m15157a.exists() || !m15157a.isFile() || m15157a.length() <= 0) {
            return null;
        }
        return m15157a.getAbsolutePath();
    }

    /* renamed from: b */
    public C2928a m15167b(String str) {
        C2928a c2928a;
        long m15241b = this.f10406c.m15241b(str);
        boolean m15242c = this.f10406c.m15242c(str);
        if ((System.currentTimeMillis() - m15241b < 10500000) && !m15242c) {
            try {
                String m15239a = this.f10406c.m15239a(str);
                if (!TextUtils.isEmpty(m15239a)) {
                    JSONObject jSONObject = new JSONObject(m15239a);
                    if (jSONObject.has("creatives")) {
                        c2928a = C2928a.m15973b(jSONObject);
                    } else {
                        AbstractC2944q m15447a = C2855b.m15447a(jSONObject);
                        C2928a c2928a2 = new C2928a();
                        c2928a2.m15979a(m15447a);
                        c2928a = c2928a2;
                    }
                    if (c2928a != null && c2928a.m15988d()) {
                        Iterator<AbstractC2944q> it = c2928a.m15986c().iterator();
                        while (it.hasNext()) {
                            if (!m15160b(it.next())) {
                                it.remove();
                            }
                        }
                        if (c2928a.m15988d()) {
                            return c2928a;
                        }
                    }
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    /* renamed from: b */
    private boolean m15160b(AbstractC2944q abstractC2944q) {
        if (abstractC2944q == null) {
            return false;
        }
        if (C2947t.m16469k(abstractC2944q)) {
            return true;
        }
        if (abstractC2944q.mo16236K() == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 23) {
            return !TextUtils.isEmpty(m15162a(r0.m10565k(), r0.m10568n(), abstractC2944q.mo16285aK()));
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m15159a(boolean z, AbstractC2944q abstractC2944q, long j2, String str) {
        Long remove = this.f10407d.remove(abstractC2944q);
        long elapsedRealtime = remove == null ? 0L : SystemClock.elapsedRealtime() - remove.longValue();
        String str2 = z ? "load_video_success" : "load_video_error";
        if (z || str == null) {
            str = null;
        }
        C2703c.m14240b(abstractC2944q, "fullscreen_interstitial_ad", str2, C3164ac.m18279a(z, abstractC2944q, elapsedRealtime, j2, str));
    }

    /* renamed from: a */
    public void m15165a(final AbstractC2944q abstractC2944q, final a<Object> aVar) {
        this.f10407d.put(abstractC2944q, Long.valueOf(SystemClock.elapsedRealtime()));
        if (abstractC2944q.mo16236K() == null || TextUtils.isEmpty(abstractC2944q.mo16236K().m10565k())) {
            if (aVar != null) {
                aVar.mo15168a(false, null);
            }
            m15159a(false, abstractC2944q, -1L, null);
        } else {
            String m10565k = abstractC2944q.mo16236K().m10565k();
            File m15157a = m15157a(abstractC2944q.mo16236K().m10568n(), abstractC2944q.mo16285aK());
            C2484a m13208d = C3105c.m17819a().m17824b().m13208d();
            m13208d.m13248a(m10565k);
            m13208d.m13242a(m15157a.getParent(), m15157a.getName());
            m13208d.m13241a(new AbstractC2482a() { // from class: com.bytedance.sdk.openadsdk.component.reward.d.3
                @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
                /* renamed from: a */
                public void mo13211a(AbstractC2486c abstractC2486c, C2483b c2483b) {
                    if (c2483b.m13229f() && c2483b.m13228e() != null && c2483b.m13228e().exists()) {
                        a aVar2 = aVar;
                        if (aVar2 != null) {
                            aVar2.mo15168a(true, null);
                        }
                        C2528l.m13482c("FullScreenVideoCache", "onResponse: FullScreenVideo preload success ");
                        C2809d.this.m15159a(true, abstractC2944q, c2483b.m13221a(), c2483b.m13225b());
                        return;
                    }
                    a aVar3 = aVar;
                    if (aVar3 != null) {
                        aVar3.mo15168a(false, null);
                    }
                    C2528l.m13482c("FullScreenVideoCache", "onResponse: FullScreenVideo preload Fail ");
                    C2809d.this.m15159a(false, abstractC2944q, c2483b.m13221a(), c2483b.m13225b());
                }

                @Override // com.bytedance.sdk.component.p206f.p207a.AbstractC2482a
                /* renamed from: a */
                public void mo13212a(AbstractC2486c abstractC2486c, IOException iOException) {
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.mo15168a(false, null);
                    }
                    C2528l.m13482c("FullScreenVideoCache", "onFailure: FullScreenVideo preload fail ");
                    C2809d.this.m15159a(false, abstractC2944q, -2L, iOException.getMessage());
                }
            });
        }
    }

    /* renamed from: a */
    private File m15157a(String str, int i2) {
        return new File(CacheDirFactory.getICacheDir(i2).mo10119a(), str);
    }
}
