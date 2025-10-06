package sg.bigo.ads.controller.p483b;

import android.content.Context;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.api.p454a.InterfaceC8999i;
import sg.bigo.ads.common.AbstractC9028c;
import sg.bigo.ads.common.C9075i;
import sg.bigo.ads.common.InterfaceC9038d;

/* renamed from: sg.bigo.ads.controller.b.f */
/* loaded from: classes4.dex */
public final class C9163f extends AbstractC9028c {

    /* renamed from: a */
    private Map<String, C9164g> f26741a;

    public C9163f(Context context) {
        super(context);
    }

    @Override // sg.bigo.ads.common.AbstractC9028c
    /* renamed from: a */
    public final String mo29439a() {
        return "bigoad_slots.dat";
    }

    /* renamed from: a */
    public final InterfaceC8999i m30889a(String str) {
        Map<String, C9164g> map = this.f26741a;
        if (map == null || str == null) {
            return null;
        }
        return map.get(str);
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        ArrayList arrayList = new ArrayList();
        Map<String, C9164g> map = this.f26741a;
        if (map != null) {
            arrayList.addAll(map.values());
        }
        C9075i.m30504a(parcel, arrayList);
    }

    /* renamed from: a */
    public final void m30890a(JSONArray jSONArray) {
        HashMap hashMap = new HashMap();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            JSONObject optJSONObject = jSONArray.optJSONObject(i2);
            C9164g c9164g = new C9164g();
            if (c9164g.m30892a(optJSONObject)) {
                hashMap.put(c9164g.f26743a, c9164g);
            }
        }
        this.f26741a = hashMap;
    }

    @Override // sg.bigo.ads.common.AbstractC9028c
    /* renamed from: b */
    public final String mo29441b() {
        return "SlotData";
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public final void mo29442b(Parcel parcel) {
        List<C9164g> m30501a = C9075i.m30501a(parcel, new InterfaceC9038d.a<C9164g>() { // from class: sg.bigo.ads.controller.b.f.1
            @Override // sg.bigo.ads.common.InterfaceC9038d.a
            /* renamed from: a */
            public final /* synthetic */ C9164g mo29980a() {
                return new C9164g();
            }
        });
        HashMap hashMap = new HashMap();
        for (C9164g c9164g : m30501a) {
            hashMap.put(c9164g.f26743a, c9164g);
        }
        this.f26741a = hashMap;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        Map<String, C9164g> map = this.f26741a;
        if (map != null) {
            for (C9164g c9164g : map.values()) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(c9164g);
            }
        }
        return "SlotData[" + sb.toString() + AbstractJsonLexerKt.END_LIST;
    }
}
