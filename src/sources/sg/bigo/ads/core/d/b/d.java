package sg.bigo.ads.core.d.b;

import com.ironsource.sdk.constants.a;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import sg.bigo.ads.common.utils.q;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Map<String, String> f19499a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public final String f19500b;

    public d(String str) {
        this.f19500b = str;
    }

    public final void a(String str, int i2) {
        this.f19499a.put(str, String.valueOf(i2));
    }

    public final void a(String str, long j2) {
        this.f19499a.put(str, String.valueOf(j2));
    }

    public final void a(String str, String str2) {
        if (q.a((CharSequence) str) || q.a((CharSequence) str2)) {
            return;
        }
        this.f19499a.put(str, str2);
    }

    public final void a(Map<String, String> map) {
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                this.f19499a.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("eventId = ");
        sb.append(this.f19500b);
        sb.append(":");
        for (Map.Entry<String, String> entry : this.f19499a.entrySet()) {
            sb.append(entry.getKey());
            sb.append(a.i.f11173b);
            sb.append(entry.getValue());
            sb.append(",");
        }
        return sb.toString();
    }
}
