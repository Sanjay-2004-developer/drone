package sg.bigo.ads.controller.a.a;

import android.os.Parcel;
import android.text.TextUtils;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.common.d;
import sg.bigo.ads.common.i;
import sg.bigo.ads.common.utils.k;

/* loaded from: classes4.dex */
public class b implements sg.bigo.ads.common.d {

    /* renamed from: a, reason: collision with root package name */
    public C0354b f18785a;

    /* renamed from: b, reason: collision with root package name */
    public C0354b f18786b;

    /* renamed from: c, reason: collision with root package name */
    public int f18787c;

    /* renamed from: d, reason: collision with root package name */
    private final String f18788d;

    /* renamed from: e, reason: collision with root package name */
    private final String f18789e;

    /* renamed from: f, reason: collision with root package name */
    private Map<a, C0354b> f18790f;

    /* renamed from: g, reason: collision with root package name */
    private Map<a, List<C0354b>> f18791g;

    /* renamed from: h, reason: collision with root package name */
    private int f18792h = 3;

    /* renamed from: i, reason: collision with root package name */
    private Map<a, C0354b> f18793i = a();

    /* renamed from: j, reason: collision with root package name */
    private Map<a, List<C0354b>> f18794j;

    static class a implements sg.bigo.ads.common.d {

        /* renamed from: c, reason: collision with root package name */
        private static final d.a<a> f18796c = new d.a<a>() { // from class: sg.bigo.ads.controller.a.a.b.a.1
            @Override // sg.bigo.ads.common.d.a
            public final /* synthetic */ a a() {
                return new a("", 0);
            }
        };

        /* renamed from: a, reason: collision with root package name */
        public String f18797a;

        /* renamed from: b, reason: collision with root package name */
        public int f18798b;

        protected a(String str, int i2) {
            this.f18797a = TextUtils.isEmpty(str) ? "all" : str.toLowerCase();
            this.f18798b = i2;
        }

        @Override // sg.bigo.ads.common.d
        public final void a(Parcel parcel) {
            parcel.writeString(this.f18797a);
            parcel.writeInt(this.f18798b);
        }

        @Override // sg.bigo.ads.common.d
        public final void b(Parcel parcel) {
            this.f18797a = i.a(parcel, "");
            this.f18798b = i.a(parcel, 0);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (TextUtils.equals(this.f18797a, aVar.f18797a) && this.f18798b == aVar.f18798b) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return (this.f18797a + "_" + this.f18798b).hashCode();
        }

        public final String toString() {
            return super.toString();
        }
    }

    /* renamed from: sg.bigo.ads.controller.a.a.b$b, reason: collision with other inner class name */
    public static class C0354b extends sg.bigo.ads.controller.a.i implements sg.bigo.ads.common.d {

        /* renamed from: d, reason: collision with root package name */
        private static final d.a<C0354b> f18799d = new d.a<C0354b>() { // from class: sg.bigo.ads.controller.a.a.b.b.1
            @Override // sg.bigo.ads.common.d.a
            public final /* synthetic */ C0354b a() {
                return new C0354b("", 0);
            }
        };

        /* renamed from: c, reason: collision with root package name */
        boolean f18800c;

        protected C0354b(String str, int i2) {
            super(str, i2);
            this.f18800c = true;
        }

        @Override // sg.bigo.ads.common.d
        public final void a(Parcel parcel) {
            parcel.writeString(this.f18904a);
            parcel.writeInt(this.f18905b);
            i.a(parcel, this.f18800c);
        }

        @Override // sg.bigo.ads.common.d
        public final void b(Parcel parcel) {
            this.f18904a = i.a(parcel, "");
            this.f18905b = i.a(parcel, 1);
            this.f18800c = i.b(parcel, true);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof sg.bigo.ads.controller.a.i) {
                return TextUtils.equals(this.f18904a, ((sg.bigo.ads.controller.a.i) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            if (this.f18904a != null) {
                return this.f18904a.hashCode();
            }
            return 0;
        }
    }

    public b(String str, String str2) {
        this.f18788d = str;
        this.f18789e = str2;
    }

    private static List<a> a(a aVar) {
        ArrayList arrayList = new ArrayList();
        a aVar2 = new a("all", 0);
        if (aVar2.equals(aVar)) {
            arrayList.add(0, aVar);
            return arrayList;
        }
        arrayList.add(0, aVar2);
        a aVar3 = new a("all", aVar.f18798b);
        if (aVar3.equals(aVar)) {
            arrayList.add(0, aVar);
            return arrayList;
        }
        arrayList.add(0, aVar3);
        a aVar4 = new a(aVar.f18797a, 0);
        if (aVar4.equals(aVar)) {
            arrayList.add(0, aVar);
            return arrayList;
        }
        arrayList.add(0, aVar4);
        arrayList.add(0, aVar);
        return arrayList;
    }

    private Map<a, C0354b> a() {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(this.f18788d)) {
            hashMap.put(new a("all", 0), new C0354b(this.f18788d, 0));
        }
        if (!TextUtils.isEmpty(this.f18789e)) {
            hashMap.put(new a("ru", 0), new C0354b(this.f18789e, 0));
        }
        return hashMap;
    }

    private static C0354b a(Map<a, C0354b> map, a aVar) {
        if (!k.a(map) && aVar != null) {
            Iterator<a> it = a(aVar).iterator();
            while (it.hasNext()) {
                C0354b c0354b = map.get(it.next());
                if (a(c0354b)) {
                    return c0354b;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0072 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0073 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private sg.bigo.ads.controller.a.a.b.C0354b a(sg.bigo.ads.controller.a.a.b.a r6, boolean r7) {
        /*
            r5 = this;
            java.util.Map<sg.bigo.ads.controller.a.a.b$a, sg.bigo.ads.controller.a.a.b$b> r0 = r5.f18790f
            sg.bigo.ads.controller.a.a.b$b r0 = a(r0, r6)
            boolean r1 = a(r0)
            r2 = 0
            if (r1 != 0) goto L34
            java.util.Map<sg.bigo.ads.controller.a.a.b$a, java.util.List<sg.bigo.ads.controller.a.a.b$b>> r0 = r5.f18791g
            sg.bigo.ads.controller.a.a.b$b r0 = r5.b(r0, r6)
            boolean r1 = a(r0)
            if (r1 != 0) goto L34
            java.util.Map<sg.bigo.ads.controller.a.a.b$a, sg.bigo.ads.controller.a.a.b$b> r0 = r5.f18793i
            sg.bigo.ads.controller.a.a.b$b r0 = a(r0, r6)
            boolean r1 = a(r0)
            if (r1 != 0) goto L34
            java.util.Map<sg.bigo.ads.controller.a.a.b$a, java.util.List<sg.bigo.ads.controller.a.a.b$b>> r0 = r5.f18794j
            sg.bigo.ads.controller.a.a.b$b r0 = r5.b(r0, r6)
            boolean r1 = a(r0)
            if (r1 == 0) goto L32
            goto L34
        L32:
            r1 = 0
            goto L35
        L34:
            r1 = 1
        L35:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "getBestHost "
            r3.<init>(r4)
            if (r1 == 0) goto L41
            java.lang.String r1 = "success"
            goto L43
        L41:
            java.lang.String r1 = "fail"
        L43:
            r3.append(r1)
            if (r7 == 0) goto L4b
            java.lang.String r7 = " after reset"
            goto L4d
        L4b:
            java.lang.String r7 = ""
        L4d:
            r3.append(r7)
            java.lang.String r7 = ", countryKey="
            r3.append(r7)
            r3.append(r6)
            java.lang.String r6 = ", currentHost="
            r3.append(r6)
            sg.bigo.ads.controller.a.a.b$b r6 = r5.f18786b
            r3.append(r6)
            java.lang.String r6 = r3.toString()
            r7 = 3
            java.lang.String r1 = "AntiBanHost"
            sg.bigo.ads.common.k.a.a(r2, r7, r1, r6)
            boolean r6 = a(r0)
            if (r6 == 0) goto L73
            return r0
        L73:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.controller.a.a.b.a(sg.bigo.ads.controller.a.a.b$a, boolean):sg.bigo.ads.controller.a.a.b$b");
    }

    private static boolean a(C0354b c0354b) {
        return c0354b != null && c0354b.f18800c;
    }

    private C0354b b(Map<a, List<C0354b>> map, a aVar) {
        if (!k.a(map) && aVar != null) {
            Iterator<a> it = a(aVar).iterator();
            while (it.hasNext()) {
                C0354b c0354b = (C0354b) k.a(k.a(map.get(it.next()), new Comparable<C0354b>() { // from class: sg.bigo.ads.controller.a.a.b.1
                    @Override // java.lang.Comparable
                    public final /* bridge */ /* synthetic */ int compareTo(C0354b c0354b2) {
                        C0354b c0354b3 = c0354b2;
                        return (c0354b3 == null || !c0354b3.f18800c) ? 0 : 1;
                    }
                }));
                if (a(c0354b)) {
                    return c0354b;
                }
            }
        }
        return null;
    }

    public final sg.bigo.ads.controller.a.d a(String str, int i2) {
        boolean z;
        synchronized (this) {
            C0354b c0354b = this.f18786b;
            if (c0354b != null && this.f18787c < this.f18792h) {
                return new sg.bigo.ads.controller.a.d(c0354b, false, false);
            }
            a aVar = new a(str, i2);
            C0354b a2 = a(aVar, false);
            if (a(a2)) {
                z = false;
            } else {
                Map<a, C0354b> map = this.f18790f;
                if (map != null) {
                    Iterator<Map.Entry<a, C0354b>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        C0354b value = it.next().getValue();
                        if (value != null) {
                            value.f18800c = true;
                        }
                    }
                }
                Map<a, List<C0354b>> map2 = this.f18791g;
                if (map2 != null) {
                    Iterator<Map.Entry<a, List<C0354b>>> it2 = map2.entrySet().iterator();
                    while (it2.hasNext()) {
                        List<C0354b> value2 = it2.next().getValue();
                        if (!k.a((Collection) value2)) {
                            Iterator<C0354b> it3 = value2.iterator();
                            while (it3.hasNext()) {
                                it3.next().f18800c = true;
                            }
                        }
                    }
                }
                Map<a, List<C0354b>> map3 = this.f18794j;
                if (map3 != null) {
                    Iterator<Map.Entry<a, List<C0354b>>> it4 = map3.entrySet().iterator();
                    while (it4.hasNext()) {
                        List<C0354b> value3 = it4.next().getValue();
                        if (!k.a((Collection) value3)) {
                            Iterator<C0354b> it5 = value3.iterator();
                            while (it5.hasNext()) {
                                it5.next().f18800c = true;
                            }
                        }
                    }
                }
                Map<a, C0354b> map4 = this.f18793i;
                if (map4 != null) {
                    Iterator<Map.Entry<a, C0354b>> it6 = map4.entrySet().iterator();
                    while (it6.hasNext()) {
                        C0354b value4 = it6.next().getValue();
                        if (value4 != null) {
                            value4.f18800c = true;
                        }
                    }
                }
                this.f18785a = this.f18786b;
                this.f18786b = null;
                this.f18787c = 0;
                a2 = a(aVar, true);
                z = true;
            }
            if (a(a2)) {
                a2.f18800c = false;
                this.f18785a = this.f18786b;
                this.f18786b = new C0354b(a2.a(), a2.b());
                this.f18787c = 0;
            }
            if (this.f18786b == null) {
                this.f18786b = new C0354b(this.f18788d, 0);
            }
            return new sg.bigo.ads.controller.a.d(this.f18786b, z, true);
        }
    }

    @Override // sg.bigo.ads.common.d
    public void a(Parcel parcel) {
        synchronized (this) {
            i.a(parcel, this.f18790f);
            i.b(parcel, this.f18791g);
            parcel.writeInt(this.f18792h);
            i.a(parcel, this.f18793i);
            i.b(parcel, this.f18794j);
            i.a(parcel, this.f18785a);
            i.a(parcel, this.f18786b);
            parcel.writeInt(this.f18787c);
        }
    }

    public void a(JSONObject jSONObject) {
        synchronized (this) {
            HashMap hashMap = new HashMap();
            JSONArray optJSONArray = jSONObject.optJSONArray("country_hosts");
            if (optJSONArray != null) {
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                    if (optJSONObject != null) {
                        String optString = optJSONObject.optString("host", "");
                        if (sg.bigo.ads.controller.a.c.a(optString)) {
                            hashMap.put(new a(optJSONObject.optString(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, "all"), optJSONObject.optInt("app_flag", 0)), new C0354b(optString, 1));
                        }
                    }
                }
            }
            HashMap hashMap2 = new HashMap();
            JSONArray optJSONArray2 = jSONObject.optJSONArray("backup_hosts");
            if (optJSONArray2 != null) {
                for (int i3 = 0; i3 < optJSONArray2.length(); i3++) {
                    JSONObject optJSONObject2 = optJSONArray2.optJSONObject(i3);
                    if (optJSONObject2 != null) {
                        a aVar = new a(optJSONObject2.optString(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, "all"), optJSONObject2.optInt("app_flag", 0));
                        List list = (List) hashMap2.get(aVar);
                        if (list == null) {
                            list = new ArrayList();
                            hashMap2.put(aVar, list);
                        }
                        JSONArray optJSONArray3 = optJSONObject2.optJSONArray("hosts");
                        if (optJSONArray3 != null) {
                            for (int i4 = 0; i4 < optJSONArray3.length(); i4++) {
                                String optString2 = optJSONArray3.optString(i4, "");
                                if (sg.bigo.ads.controller.a.c.a(optString2)) {
                                    C0354b c0354b = new C0354b(optString2, 2);
                                    if (!list.contains(c0354b)) {
                                        list.add(c0354b);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            int optInt = jSONObject.optInt("threshold", 3);
            this.f18790f = hashMap;
            this.f18791g = hashMap2;
            this.f18792h = optInt;
            this.f18794j = new HashMap();
            this.f18793i = a();
            this.f18785a = this.f18786b;
            this.f18786b = null;
            this.f18787c = 0;
        }
    }

    public final boolean a(String str, String str2) {
        synchronized (this) {
            if (!sg.bigo.ads.controller.a.c.a(str2)) {
                return false;
            }
            a aVar = new a(str, 0);
            if (this.f18794j == null) {
                this.f18794j = new HashMap();
            }
            List<C0354b> list = this.f18794j.get(aVar);
            if (list == null) {
                list = new ArrayList<>();
                this.f18794j.put(aVar, list);
            }
            C0354b c0354b = new C0354b(str2, 3);
            if (list.contains(c0354b)) {
                return false;
            }
            list.add(c0354b);
            return true;
        }
    }

    @Override // sg.bigo.ads.common.d
    public void b(Parcel parcel) {
        synchronized (this) {
            this.f18790f = i.a(parcel, a.f18796c, C0354b.f18799d);
            this.f18791g = i.b(parcel, a.f18796c, C0354b.f18799d);
            this.f18792h = i.a(parcel, 3);
            Map a2 = i.a(parcel, a.f18796c, C0354b.f18799d);
            this.f18794j = i.b(parcel, a.f18796c, C0354b.f18799d);
            this.f18785a = (C0354b) i.b(parcel, C0354b.f18799d);
            this.f18786b = (C0354b) i.b(parcel, C0354b.f18799d);
            this.f18787c = i.a(parcel, 0);
            this.f18793i = a();
            HashSet hashSet = new HashSet();
            for (C0354b c0354b : this.f18793i.values()) {
                hashSet.add(c0354b.a());
                if (!k.a(a2)) {
                    for (C0354b c0354b2 : a2.values()) {
                        if (TextUtils.equals(c0354b.a(), c0354b2.a())) {
                            c0354b.f18800c = c0354b2.f18800c;
                        }
                    }
                }
            }
            C0354b c0354b3 = this.f18786b;
            if (c0354b3 != null && c0354b3.b() == 0 && !hashSet.contains(this.f18786b.a())) {
                this.f18785a = this.f18786b;
                this.f18786b = null;
                this.f18787c = 0;
            }
        }
    }

    public String toString() {
        return super.toString();
    }
}
