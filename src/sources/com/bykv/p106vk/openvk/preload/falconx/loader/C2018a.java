package com.bykv.p106vk.openvk.preload.falconx.loader;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.p106vk.openvk.preload.geckox.p139a.C2030c;
import com.bykv.p106vk.openvk.preload.geckox.p152f.C2072a;
import com.bykv.p106vk.openvk.preload.geckox.p152f.C2076b;
import com.bykv.p106vk.openvk.preload.geckox.p154g.C2078b;
import com.bykv.p106vk.openvk.preload.geckox.p154g.C2079c;
import com.bykv.p106vk.openvk.preload.geckox.p155h.C2081b;
import java.io.File;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: GeckoResLoader.java */
/* renamed from: com.bykv.vk.openvk.preload.falconx.loader.a */
/* loaded from: classes.dex */
public final class C2018a implements ILoader {

    /* renamed from: a */
    public C2076b f6558a;

    /* renamed from: b */
    public AtomicBoolean f6559b = new AtomicBoolean(false);

    public C2018a(Context context, String str, File file) {
        if (context == null) {
            throw new RuntimeException("context == null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("access key empty");
        }
        if (file == null) {
            throw new RuntimeException("resRootDir == null");
        }
        this.f6558a = new C2076b(context, str, file);
    }

    @Override // com.bykv.p106vk.openvk.preload.falconx.loader.ILoader
    public final InputStream getInputStream(String str) throws Exception {
        if (this.f6559b.get()) {
            throw new RuntimeException("released!");
        }
        C2081b.m11022a("WebOffline-falcon", "GeckoResLoader ready to load, file:", str);
        C2076b c2076b = this.f6558a;
        if (c2076b.f6689b.get()) {
            throw new RuntimeException("released");
        }
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("relativePath empty");
        }
        C2072a m11009a = c2076b.m11009a(str.trim());
        return m11009a.m11003a(m11009a.f6682b).m11006a(C2072a.m11001a(m11009a.f6682b, str));
    }

    @Override // com.bykv.p106vk.openvk.preload.falconx.loader.ILoader
    public final boolean exist(String str) throws Exception {
        if (this.f6559b.get()) {
            throw new RuntimeException("released!");
        }
        C2076b c2076b = this.f6558a;
        if (c2076b.f6689b.get()) {
            throw new RuntimeException("released");
        }
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("relativePath empty");
        }
        C2072a m11009a = c2076b.m11009a(str.trim());
        return m11009a.m11003a(m11009a.f6682b).m11008b(C2072a.m11001a(m11009a.f6682b, str));
    }

    @Override // com.bykv.p106vk.openvk.preload.falconx.loader.ILoader
    public final String getResRootDir() {
        return this.f6558a.f6690c;
    }

    @Override // com.bykv.p106vk.openvk.preload.falconx.loader.ILoader
    public final Map<String, Long> getChannelVersion() {
        return this.f6558a.m11010a();
    }

    @Override // com.bykv.p106vk.openvk.preload.falconx.loader.ILoader
    public final void release() throws Exception {
        if (this.f6559b.getAndSet(true)) {
            return;
        }
        C2076b c2076b = this.f6558a;
        if (c2076b.f6689b.getAndSet(true)) {
            return;
        }
        C2081b.m11022a("Loader", "release version res loader");
        synchronized (c2076b.f6688a) {
            for (C2072a c2072a : c2076b.f6688a.values()) {
                if (!c2072a.f6685e.getAndSet(true)) {
                    C2078b m11013a = C2078b.m11013a(c2072a.f6681a + File.separator + c2072a.f6682b + File.separator + "select.lock");
                    C2081b.m11022a("gecko-file-lock", "channel version loader clean");
                    try {
                        if (c2072a.f6683c != null) {
                            C2079c.m11016b(c2072a.f6683c.getAbsolutePath() + File.separator + "using.lock");
                            m11013a.m11014a();
                            C2030c.m10958a(c2072a.f6681a + File.separator + c2072a.f6682b);
                        }
                    } finally {
                        m11013a.m11014a();
                    }
                }
            }
            c2076b.f6688a.clear();
        }
    }
}
