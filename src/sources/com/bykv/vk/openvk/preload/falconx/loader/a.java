package com.bykv.vk.openvk.preload.falconx.loader;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.f.b;
import com.bykv.vk.openvk.preload.geckox.g.c;
import java.io.File;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: GeckoResLoader.java */
/* loaded from: classes.dex */
public final class a implements ILoader {

    /* renamed from: a, reason: collision with root package name */
    public b f2055a;

    /* renamed from: b, reason: collision with root package name */
    public AtomicBoolean f2056b = new AtomicBoolean(false);

    public a(Context context, String str, File file) {
        if (context == null) {
            throw new RuntimeException("context == null");
        }
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("access key empty");
        }
        if (file == null) {
            throw new RuntimeException("resRootDir == null");
        }
        this.f2055a = new b(context, str, file);
    }

    @Override // com.bykv.vk.openvk.preload.falconx.loader.ILoader
    public final InputStream getInputStream(String str) throws Exception {
        if (this.f2056b.get()) {
            throw new RuntimeException("released!");
        }
        com.bykv.vk.openvk.preload.geckox.h.b.a("WebOffline-falcon", "GeckoResLoader ready to load, file:", str);
        b bVar = this.f2055a;
        if (bVar.f2184b.get()) {
            throw new RuntimeException("released");
        }
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("relativePath empty");
        }
        com.bykv.vk.openvk.preload.geckox.f.a a2 = bVar.a(str.trim());
        return a2.a(a2.f2177b).a(com.bykv.vk.openvk.preload.geckox.f.a.a(a2.f2177b, str));
    }

    @Override // com.bykv.vk.openvk.preload.falconx.loader.ILoader
    public final boolean exist(String str) throws Exception {
        if (this.f2056b.get()) {
            throw new RuntimeException("released!");
        }
        b bVar = this.f2055a;
        if (bVar.f2184b.get()) {
            throw new RuntimeException("released");
        }
        if (TextUtils.isEmpty(str)) {
            throw new RuntimeException("relativePath empty");
        }
        com.bykv.vk.openvk.preload.geckox.f.a a2 = bVar.a(str.trim());
        return a2.a(a2.f2177b).b(com.bykv.vk.openvk.preload.geckox.f.a.a(a2.f2177b, str));
    }

    @Override // com.bykv.vk.openvk.preload.falconx.loader.ILoader
    public final String getResRootDir() {
        return this.f2055a.f2185c;
    }

    @Override // com.bykv.vk.openvk.preload.falconx.loader.ILoader
    public final Map<String, Long> getChannelVersion() {
        return this.f2055a.a();
    }

    @Override // com.bykv.vk.openvk.preload.falconx.loader.ILoader
    public final void release() throws Exception {
        if (this.f2056b.getAndSet(true)) {
            return;
        }
        b bVar = this.f2055a;
        if (bVar.f2184b.getAndSet(true)) {
            return;
        }
        com.bykv.vk.openvk.preload.geckox.h.b.a("Loader", "release version res loader");
        synchronized (bVar.f2183a) {
            for (com.bykv.vk.openvk.preload.geckox.f.a aVar : bVar.f2183a.values()) {
                if (!aVar.f2180e.getAndSet(true)) {
                    com.bykv.vk.openvk.preload.geckox.g.b a2 = com.bykv.vk.openvk.preload.geckox.g.b.a(aVar.f2176a + File.separator + aVar.f2177b + File.separator + "select.lock");
                    com.bykv.vk.openvk.preload.geckox.h.b.a("gecko-file-lock", "channel version loader clean");
                    try {
                        if (aVar.f2178c != null) {
                            c.b(aVar.f2178c.getAbsolutePath() + File.separator + "using.lock");
                            a2.a();
                            com.bykv.vk.openvk.preload.geckox.a.c.a(aVar.f2176a + File.separator + aVar.f2177b);
                        }
                    } finally {
                        a2.a();
                    }
                }
            }
            bVar.f2183a.clear();
        }
    }
}
