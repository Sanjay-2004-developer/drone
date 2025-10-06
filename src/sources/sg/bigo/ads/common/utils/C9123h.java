package sg.bigo.ads.common.utils;

import java.util.HashMap;
import java.util.Map;

/* renamed from: sg.bigo.ads.common.utils.h */
/* loaded from: classes4.dex */
public final class C9123h<V> {

    /* renamed from: a */
    private final HashMap<String, V> f26494a = new HashMap<>();

    /* renamed from: a */
    public final V m30742a(String str) {
        if (str == null) {
            return null;
        }
        return this.f26494a.get(str.toLowerCase());
    }

    /* renamed from: a */
    public final void m30743a(Map<? extends String, ? extends V> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        for (Map.Entry<? extends String, ? extends V> entry : map.entrySet()) {
            String key = entry.getKey();
            V value = entry.getValue();
            if (key != null && value != null) {
                this.f26494a.put(key.toLowerCase(), value);
            }
        }
    }

    /* renamed from: b */
    public final V m30744b(String str) {
        return this.f26494a.remove(str.toLowerCase());
    }
}
