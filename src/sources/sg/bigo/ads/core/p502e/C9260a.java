package sg.bigo.ads.core.p502e;

import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p471l.AbstractC9087b;
import sg.bigo.ads.common.p471l.C9100g;
import sg.bigo.ads.common.p471l.C9101h;
import sg.bigo.ads.common.p471l.p472a.RunnableC9086e;
import sg.bigo.ads.common.p471l.p473b.C9088a;
import sg.bigo.ads.common.p471l.p473b.C9091d;
import sg.bigo.ads.common.p471l.p474c.C9093a;
import sg.bigo.ads.common.p477o.C9108a;
import sg.bigo.ads.core.p498d.C9252a;

/* renamed from: sg.bigo.ads.core.e.a */
/* loaded from: classes4.dex */
public final class C9260a {

    /* renamed from: sg.bigo.ads.core.e.a$a */
    public interface a {
        /* renamed from: a */
        void mo31205a();

        /* renamed from: a */
        boolean mo31206a(int i2);

        /* renamed from: b */
        void mo31207b();
    }

    /* renamed from: a */
    public static void m31201a(String str, String str2, String str3, Map<String, String> map, a aVar) {
        m31203a(str, str2, str3, false, 0, map, aVar);
    }

    /* renamed from: a */
    private static void m31202a(String str, String str2, String str3, boolean z, int i2, Map<String, String> map) {
        m31204b(str, "start", str2, str3, z, i2, map, 0, "");
    }

    /* renamed from: a */
    public static void m31203a(final String str, final String str2, final String str3, final boolean z, final int i2, final Map<String, String> map, final a aVar) {
        if (C9108a.m30652p()) {
            return;
        }
        C9080a.m30531a(0, 3, "TrackerRequestHelper", "track url = ".concat(String.valueOf(str2)));
        m31202a(str, str2, str3, z, i2, map);
        C9088a c9088a = new C9088a(new C9091d(str2));
        c9088a.f26403g = RunnableC9086e.m30566g();
        C9100g.m30590a(c9088a, new AbstractC9087b<C9088a, C9093a>() { // from class: sg.bigo.ads.core.e.a.1

            /* renamed from: i */
            private final List<Integer> f27378i = new ArrayList();

            /* renamed from: j */
            private int f27379j = -1;

            /* renamed from: k */
            private boolean f27380k = false;

            @Override // sg.bigo.ads.common.p471l.AbstractC9087b
            /* renamed from: a */
            public final /* bridge */ /* synthetic */ C9093a mo30373a(C9093a c9093a) {
                return c9093a;
            }

            @Override // sg.bigo.ads.common.p471l.AbstractC9087b
            /* renamed from: a */
            public final /* synthetic */ void mo30571a(C9088a c9088a2, String str4, int i3) {
                super.mo30571a(c9088a2, str4, i3);
                this.f27378i.add(Integer.valueOf(i3));
            }

            @Override // sg.bigo.ads.common.p471l.AbstractC9087b
            /* renamed from: a */
            public final /* synthetic */ void mo30374a(C9088a c9088a2, C9093a c9093a) {
                C9093a c9093a2 = c9093a;
                a aVar2 = a.this;
                if (aVar2 != null) {
                    aVar2.mo31207b();
                }
                C9260a.m31204b(str, "success", str2, str3, z, i2, map, c9093a2.f26410a, "success");
            }

            @Override // sg.bigo.ads.common.p471l.AbstractC9087b
            /* renamed from: a */
            public final /* synthetic */ void mo30375a(C9088a c9088a2, C9101h c9101h) {
                String str4;
                String str5;
                String str6;
                String str7;
                boolean z2;
                int i3;
                Map map2;
                int i4;
                String message;
                if (this.f27380k) {
                    a aVar2 = a.this;
                    if (aVar2 != null) {
                        aVar2.mo31207b();
                    }
                    str4 = str;
                    str5 = "success";
                    str6 = str2;
                    str7 = str3;
                    z2 = z;
                    i3 = i2;
                    map2 = map;
                    i4 = this.f27379j;
                    message = "Something wrong occurs when handling the request, but it is still successful";
                } else {
                    C9080a.m30531a(0, 3, "TrackerRequestHelper", "track onError e=" + c9101h.getMessage());
                    a aVar3 = a.this;
                    if (aVar3 != null) {
                        aVar3.mo31205a();
                    }
                    str4 = str;
                    str5 = "failure";
                    str6 = str2;
                    str7 = str3;
                    z2 = z;
                    i3 = i2;
                    map2 = map;
                    i4 = c9101h.f26427a;
                    message = c9101h.getMessage();
                }
                C9260a.m31204b(str4, str5, str6, str7, z2, i3, map2, i4, message);
            }

            @Override // sg.bigo.ads.common.p471l.AbstractC9087b
            /* renamed from: a */
            public final /* synthetic */ boolean mo30572a(C9088a c9088a2, int i3) {
                C9088a c9088a3 = c9088a2;
                this.f27378i.add(Integer.valueOf(i3));
                Iterator<Integer> it = this.f27378i.iterator();
                while (it.hasNext()) {
                    int intValue = it.next().intValue();
                    a aVar2 = a.this;
                    if ((aVar2 != null && aVar2.mo31206a(intValue)) || super.mo30572a((AnonymousClass1) c9088a3, intValue)) {
                        this.f27379j = intValue;
                        this.f27380k = true;
                        return true;
                    }
                }
                return false;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m31204b(String str, String str2, String str3, String str4, boolean z, int i2, Map<String, String> map, int i3, String str5) {
        HashMap hashMap;
        if (map == null) {
            map = new HashMap<>();
        }
        if (TextUtils.isEmpty(str)) {
            str = "unknown";
        }
        hashMap = new HashMap(map);
        hashMap.put(C7198a.h.f17597h, str);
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
                C9252a.m31161b(hashMap);
                break;
            case "va_cpn_imp":
            case "impl_track":
            case "va_show":
                C9252a.m31126a(hashMap);
                break;
            default:
                C9080a.m30531a(0, 3, "TrackerRequestHelper", "reportTrack dont report action =".concat(String.valueOf(str)));
                break;
        }
    }
}
