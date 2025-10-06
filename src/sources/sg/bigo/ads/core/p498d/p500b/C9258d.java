package sg.bigo.ads.core.p498d.p500b;

import com.ironsource.sdk.constants.C7198a;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.core.d.b.d */
/* loaded from: classes4.dex */
public final class C9258d {

    /* renamed from: a */
    public final Map<String, String> f27363a = new ConcurrentHashMap();

    /* renamed from: b */
    public final String f27364b;

    public C9258d(String str) {
        this.f27364b = str;
    }

    /* renamed from: a */
    public final void m31191a(String str, int i2) {
        this.f27363a.put(str, String.valueOf(i2));
    }

    /* renamed from: a */
    public final void m31192a(String str, long j2) {
        this.f27363a.put(str, String.valueOf(j2));
    }

    /* renamed from: a */
    public final void m31193a(String str, String str2) {
        if (C9132q.m30789a((CharSequence) str) || C9132q.m30789a((CharSequence) str2)) {
            return;
        }
        this.f27363a.put(str, str2);
    }

    /* renamed from: a */
    public final void m31194a(Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                this.f27363a.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("eventId = ");
        sb.append(this.f27364b);
        sb.append(":");
        for (Map.Entry<String, String> entry : this.f27363a.entrySet()) {
            sb.append(entry.getKey());
            sb.append(C7198a.i.f17663b);
            sb.append(entry.getValue());
            sb.append(",");
        }
        return sb.toString();
    }
}
