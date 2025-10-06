package sg.bigo.ads.core.e;

import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sg.bigo.ads.common.l.a.e;
import sg.bigo.ads.common.l.b;
import sg.bigo.ads.common.l.b.d;
import sg.bigo.ads.common.l.g;
import sg.bigo.ads.common.l.h;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: sg.bigo.ads.core.e.a$a, reason: collision with other inner class name */
    public interface InterfaceC0365a {
        void a();

        boolean a(int i2);

        void b();
    }

    public static void a(String str, String str2, String str3, Map<String, String> map, InterfaceC0365a interfaceC0365a) {
        a(str, str2, str3, false, 0, map, interfaceC0365a);
    }

    private static void a(String str, String str2, String str3, boolean z, int i2, Map<String, String> map) {
        b(str, "start", str2, str3, z, i2, map, 0, "");
    }

    public static void a(final String str, final String str2, final String str3, final boolean z, final int i2, final Map<String, String> map, final InterfaceC0365a interfaceC0365a) {
        if (sg.bigo.ads.common.o.a.p()) {
            return;
        }
        sg.bigo.ads.common.k.a.a(0, 3, "TrackerRequestHelper", "track url = ".concat(String.valueOf(str2)));
        a(str, str2, str3, z, i2, map);
        sg.bigo.ads.common.l.b.a aVar = new sg.bigo.ads.common.l.b.a(new d(str2));
        aVar.f18631g = e.g();
        g.a(aVar, new b<sg.bigo.ads.common.l.b.a, sg.bigo.ads.common.l.c.a>() { // from class: sg.bigo.ads.core.e.a.1

            /* renamed from: i, reason: collision with root package name */
            private final List<Integer> f19514i = new ArrayList();

            /* renamed from: j, reason: collision with root package name */
            private int f19515j = -1;

            /* renamed from: k, reason: collision with root package name */
            private boolean f19516k = false;

            @Override // sg.bigo.ads.common.l.b
            public final /* bridge */ /* synthetic */ sg.bigo.ads.common.l.c.a a(sg.bigo.ads.common.l.c.a aVar2) {
                return aVar2;
            }

            @Override // sg.bigo.ads.common.l.b
            public final /* synthetic */ void a(sg.bigo.ads.common.l.b.a aVar2, String str4, int i3) {
                super.a(aVar2, str4, i3);
                this.f19514i.add(Integer.valueOf(i3));
            }

            @Override // sg.bigo.ads.common.l.b
            public final /* synthetic */ void a(sg.bigo.ads.common.l.b.a aVar2, sg.bigo.ads.common.l.c.a aVar3) {
                sg.bigo.ads.common.l.c.a aVar4 = aVar3;
                InterfaceC0365a interfaceC0365a2 = InterfaceC0365a.this;
                if (interfaceC0365a2 != null) {
                    interfaceC0365a2.b();
                }
                a.b(str, "success", str2, str3, z, i2, map, aVar4.f18638a, "success");
            }

            @Override // sg.bigo.ads.common.l.b
            public final /* synthetic */ void a(sg.bigo.ads.common.l.b.a aVar2, h hVar) {
                String str4;
                String str5;
                String str6;
                String str7;
                boolean z2;
                int i3;
                Map map2;
                int i4;
                String message;
                if (this.f19516k) {
                    InterfaceC0365a interfaceC0365a2 = InterfaceC0365a.this;
                    if (interfaceC0365a2 != null) {
                        interfaceC0365a2.b();
                    }
                    str4 = str;
                    str5 = "success";
                    str6 = str2;
                    str7 = str3;
                    z2 = z;
                    i3 = i2;
                    map2 = map;
                    i4 = this.f19515j;
                    message = "Something wrong occurs when handling the request, but it is still successful";
                } else {
                    sg.bigo.ads.common.k.a.a(0, 3, "TrackerRequestHelper", "track onError e=" + hVar.getMessage());
                    InterfaceC0365a interfaceC0365a3 = InterfaceC0365a.this;
                    if (interfaceC0365a3 != null) {
                        interfaceC0365a3.a();
                    }
                    str4 = str;
                    str5 = "failure";
                    str6 = str2;
                    str7 = str3;
                    z2 = z;
                    i3 = i2;
                    map2 = map;
                    i4 = hVar.f18655a;
                    message = hVar.getMessage();
                }
                a.b(str4, str5, str6, str7, z2, i3, map2, i4, message);
            }

            @Override // sg.bigo.ads.common.l.b
            public final /* synthetic */ boolean a(sg.bigo.ads.common.l.b.a aVar2, int i3) {
                sg.bigo.ads.common.l.b.a aVar3 = aVar2;
                this.f19514i.add(Integer.valueOf(i3));
                Iterator<Integer> it = this.f19514i.iterator();
                while (it.hasNext()) {
                    int intValue = it.next().intValue();
                    InterfaceC0365a interfaceC0365a2 = InterfaceC0365a.this;
                    if ((interfaceC0365a2 != null && interfaceC0365a2.a(intValue)) || super.a((AnonymousClass1) aVar3, intValue)) {
                        this.f19515j = intValue;
                        this.f19516k = true;
                        return true;
                    }
                }
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str, String str2, String str3, String str4, boolean z, int i2, Map<String, String> map, int i3, String str5) {
        HashMap hashMap;
        if (map == null) {
            map = new HashMap<>();
        }
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        hashMap = new HashMap(map);
        hashMap.put(a.h.f11160h, str);
        hashMap.put("track_url", str3);
        hashMap.put("track_name", str4);
        hashMap.put("states", str2);
        hashMap.put("src", z ? "1" : "0");
        hashMap.put("res_code", String.valueOf(i3));
        if (str5 == null) {
            str5 = "";
        }
        hashMap.put("res_msg", str5);
        hashMap.put("retry", String.valueOf(i2));
        str.hashCode();
        switch (str) {
            case "va_cpn_cli":
            case "va_cli":
            case "click_track":
                sg.bigo.ads.core.d.a.b(hashMap);
                break;
            case "va_cpn_imp":
            case "impl_track":
            case "va_show":
                sg.bigo.ads.core.d.a.a(hashMap);
                break;
            default:
                sg.bigo.ads.common.k.a.a(0, 3, "TrackerRequestHelper", "reportTrack dont report action =".concat(String.valueOf(str)));
                break;
        }
    }
}
