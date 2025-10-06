package sg.bigo.ads.core.p502e.p503a;

import java.util.Arrays;
import java.util.Map;
import sg.bigo.ads.api.core.C9019o;

/* renamed from: sg.bigo.ads.core.e.a.a */
/* loaded from: classes4.dex */
public final class C9261a extends AbstractC9262b {
    public C9261a(C9019o c9019o, C9264d[] c9264dArr, C9264d[] c9264dArr2, C9264d[] c9264dArr3, C9264d[] c9264dArr4, Map<String, String> map) {
        super(c9019o);
        this.f27389a.addAll(Arrays.asList(c9264dArr));
        this.f27390b.addAll(Arrays.asList(c9264dArr2));
        this.f27391c.addAll(Arrays.asList(c9264dArr3));
        this.f27392d.addAll(Arrays.asList(c9264dArr4));
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null && value != null) {
                this.f27395g.put(key, value);
            }
        }
    }
}
