package sg.bigo.ads.common.p467h;

import android.util.LruCache;
import sg.bigo.ads.common.C9024b;
import sg.bigo.ads.common.p456b.C9025a;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9131p;

/* renamed from: sg.bigo.ads.common.h.b */
/* loaded from: classes4.dex */
public final class C9070b {

    /* renamed from: a */
    public final LruCache<String, C9024b> f26304a;

    /* renamed from: b */
    private final int f26305b;

    /* renamed from: sg.bigo.ads.common.h.b$a */
    public static class a {

        /* renamed from: a */
        private static final C9070b f26307a = new C9070b(0);
    }

    private C9070b() {
        int m30775c = C9131p.m30775c(C9025a.f26104a);
        this.f26305b = m30775c;
        C9080a.m30531a(0, 3, "BitmapCacheManager", "Total cache size: " + m30775c);
        this.f26304a = new LruCache<String, C9024b>(m30775c) { // from class: sg.bigo.ads.common.h.b.1
            @Override // android.util.LruCache
            protected final /* synthetic */ int sizeOf(String str, C9024b c9024b) {
                return c9024b.f26101a.getByteCount();
            }
        };
    }

    /* synthetic */ C9070b(byte b2) {
        this();
    }

    /* renamed from: a */
    final C9024b m30481a(String str) {
        return this.f26304a.get(str);
    }

    /* renamed from: a */
    final void m30482a(String str, C9024b c9024b) {
        if (c9024b.f26101a.isRecycled()) {
            return;
        }
        this.f26304a.put(str, c9024b);
        C9080a.m30531a(0, 3, "BitmapCacheManager", "The left cache size: " + (this.f26305b - this.f26304a.size()));
    }

    /* renamed from: b */
    final void m30483b(String str) {
        this.f26304a.remove(str);
    }
}
