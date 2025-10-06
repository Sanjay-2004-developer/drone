package sg.bigo.ads.core.e.a;

import java.util.Arrays;
import java.util.Map;
import sg.bigo.ads.api.core.o;

/* loaded from: classes4.dex */
public final class a extends b {
    public a(o oVar, d[] dVarArr, d[] dVarArr2, d[] dVarArr3, d[] dVarArr4, Map<String, String> map) {
        super(oVar);
        this.f19525a.addAll(Arrays.asList(dVarArr));
        this.f19526b.addAll(Arrays.asList(dVarArr2));
        this.f19527c.addAll(Arrays.asList(dVarArr3));
        this.f19528d.addAll(Arrays.asList(dVarArr4));
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (key != null && value != null) {
                this.f19531g.put(key, value);
            }
        }
    }
}
