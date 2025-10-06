package sg.bigo.ads.common.h;

import android.util.LruCache;
import sg.bigo.ads.common.utils.p;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final LruCache<String, sg.bigo.ads.common.b> f18532a;

    /* renamed from: b, reason: collision with root package name */
    private final int f18533b;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        private static final b f18535a = new b(0);
    }

    private b() {
        int c2 = p.c(sg.bigo.ads.common.b.a.f18332a);
        this.f18533b = c2;
        sg.bigo.ads.common.k.a.a(0, 3, "BitmapCacheManager", "Total cache size: " + c2);
        this.f18532a = new LruCache<String, sg.bigo.ads.common.b>(c2) { // from class: sg.bigo.ads.common.h.b.1
            @Override // android.util.LruCache
            protected final /* synthetic */ int sizeOf(String str, sg.bigo.ads.common.b bVar) {
                return bVar.f18329a.getByteCount();
            }
        };
    }

    /* synthetic */ b(byte b2) {
        this();
    }

    final sg.bigo.ads.common.b a(String str) {
        return this.f18532a.get(str);
    }

    final void a(String str, sg.bigo.ads.common.b bVar) {
        if (bVar.f18329a.isRecycled()) {
            return;
        }
        this.f18532a.put(str, bVar);
        sg.bigo.ads.common.k.a.a(0, 3, "BitmapCacheManager", "The left cache size: " + (this.f18533b - this.f18532a.size()));
    }

    final void b(String str) {
        this.f18532a.remove(str);
    }
}
