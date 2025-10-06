package sg.bigo.ads.controller.p481a.p482a;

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
import sg.bigo.ads.common.C9075i;
import sg.bigo.ads.common.InterfaceC9038d;
import sg.bigo.ads.common.utils.C9126k;
import sg.bigo.ads.controller.p481a.C9149c;
import sg.bigo.ads.controller.p481a.C9150d;
import sg.bigo.ads.controller.p481a.C9155i;

/* renamed from: sg.bigo.ads.controller.a.a.b */
/* loaded from: classes4.dex */
public class C9141b implements InterfaceC9038d {

    /* renamed from: a */
    public b f26557a;

    /* renamed from: b */
    public b f26558b;

    /* renamed from: c */
    public int f26559c;

    /* renamed from: d */
    private final String f26560d;

    /* renamed from: e */
    private final String f26561e;

    /* renamed from: f */
    private Map<a, b> f26562f;

    /* renamed from: g */
    private Map<a, List<b>> f26563g;

    /* renamed from: h */
    private int f26564h = 3;

    /* renamed from: i */
    private Map<a, b> f26565i = m30824a();

    /* renamed from: j */
    private Map<a, List<b>> f26566j;

    /* renamed from: sg.bigo.ads.controller.a.a.b$a */
    static class a implements InterfaceC9038d {

        /* renamed from: c */
        private static final InterfaceC9038d.a<a> f26568c = new InterfaceC9038d.a<a>() { // from class: sg.bigo.ads.controller.a.a.b.a.1
            @Override // sg.bigo.ads.common.InterfaceC9038d.a
            /* renamed from: a */
            public final /* synthetic */ a mo29980a() {
                return new a("", 0);
            }
        };

        /* renamed from: a */
        public String f26569a;

        /* renamed from: b */
        public int f26570b;

        protected a(String str, int i2) {
            this.f26569a = TextUtils.isEmpty(str) ? "all" : str.toLowerCase();
            this.f26570b = i2;
        }

        @Override // sg.bigo.ads.common.InterfaceC9038d
        /* renamed from: a */
        public final void mo29440a(Parcel parcel) {
            parcel.writeString(this.f26569a);
            parcel.writeInt(this.f26570b);
        }

        @Override // sg.bigo.ads.common.InterfaceC9038d
        /* renamed from: b */
        public final void mo29442b(Parcel parcel) {
            this.f26569a = C9075i.m30500a(parcel, "");
            this.f26570b = C9075i.m30498a(parcel, 0);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (TextUtils.equals(this.f26569a, aVar.f26569a) && this.f26570b == aVar.f26570b) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return (this.f26569a + "_" + this.f26570b).hashCode();
        }

        public final String toString() {
            return super.toString();
        }
    }

    /* renamed from: sg.bigo.ads.controller.a.a.b$b */
    public static class b extends C9155i implements InterfaceC9038d {

        /* renamed from: d */
        private static final InterfaceC9038d.a<b> f26571d = new InterfaceC9038d.a<b>() { // from class: sg.bigo.ads.controller.a.a.b.b.1
            @Override // sg.bigo.ads.common.InterfaceC9038d.a
            /* renamed from: a */
            public final /* synthetic */ b mo29980a() {
                return new b("", 0);
            }
        };

        /* renamed from: c */
        boolean f26572c;

        protected b(String str, int i2) {
            super(str, i2);
            this.f26572c = true;
        }

        @Override // sg.bigo.ads.common.InterfaceC9038d
        /* renamed from: a */
        public final void mo29440a(Parcel parcel) {
            parcel.writeString(this.f26676a);
            parcel.writeInt(this.f26677b);
            C9075i.m30507a(parcel, this.f26572c);
        }

        @Override // sg.bigo.ads.common.InterfaceC9038d
        /* renamed from: b */
        public final void mo29442b(Parcel parcel) {
            this.f26676a = C9075i.m30500a(parcel, "");
            this.f26677b = C9075i.m30498a(parcel, 1);
            this.f26572c = C9075i.m30512b(parcel, true);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj instanceof C9155i) {
                return TextUtils.equals(this.f26676a, ((C9155i) obj).m30867a());
            }
            return false;
        }

        public final int hashCode() {
            if (this.f26676a != null) {
                return this.f26676a.hashCode();
            }
            return 0;
        }
    }

    public C9141b(String str, String str2) {
        this.f26560d = str;
        this.f26561e = str2;
    }

    /* renamed from: a */
    private static List<a> m30823a(a aVar) {
        ArrayList arrayList = new ArrayList();
        a aVar2 = new a("all", 0);
        if (aVar2.equals(aVar)) {
            arrayList.add(0, aVar);
            return arrayList;
        }
        arrayList.add(0, aVar2);
        a aVar3 = new a("all", aVar.f26570b);
        if (aVar3.equals(aVar)) {
            arrayList.add(0, aVar);
            return arrayList;
        }
        arrayList.add(0, aVar3);
        a aVar4 = new a(aVar.f26569a, 0);
        if (aVar4.equals(aVar)) {
            arrayList.add(0, aVar);
            return arrayList;
        }
        arrayList.add(0, aVar4);
        arrayList.add(0, aVar);
        return arrayList;
    }

    /* renamed from: a */
    private Map<a, b> m30824a() {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(this.f26560d)) {
            hashMap.put(new a("all", 0), new b(this.f26560d, 0));
        }
        if (!TextUtils.isEmpty(this.f26561e)) {
            hashMap.put(new a("ru", 0), new b(this.f26561e, 0));
        }
        return hashMap;
    }

    /* renamed from: a */
    private static b m30825a(Map<a, b> map, a aVar) {
        if (!C9126k.m30751a(map) && aVar != null) {
            Iterator<a> it = m30823a(aVar).iterator();
            while (it.hasNext()) {
                b bVar = map.get(it.next());
                if (m30827a(bVar)) {
                    return bVar;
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private sg.bigo.ads.controller.p481a.p482a.C9141b.b m30826a(sg.bigo.ads.controller.p481a.p482a.C9141b.a r6, boolean r7) {
        /*
            r5 = this;
            java.util.Map<sg.bigo.ads.controller.a.a.b$a, sg.bigo.ads.controller.a.a.b$b> r0 = r5.f26562f
            sg.bigo.ads.controller.a.a.b$b r0 = m30825a(r0, r6)
            boolean r1 = m30827a(r0)
            r2 = 0
            if (r1 != 0) goto L34
            java.util.Map<sg.bigo.ads.controller.a.a.b$a, java.util.List<sg.bigo.ads.controller.a.a.b$b>> r0 = r5.f26563g
            sg.bigo.ads.controller.a.a.b$b r0 = r5.m30828b(r0, r6)
            boolean r1 = m30827a(r0)
            if (r1 != 0) goto L34
            java.util.Map<sg.bigo.ads.controller.a.a.b$a, sg.bigo.ads.controller.a.a.b$b> r0 = r5.f26565i
            sg.bigo.ads.controller.a.a.b$b r0 = m30825a(r0, r6)
            boolean r1 = m30827a(r0)
            if (r1 != 0) goto L34
            java.util.Map<sg.bigo.ads.controller.a.a.b$a, java.util.List<sg.bigo.ads.controller.a.a.b$b>> r0 = r5.f26566j
            sg.bigo.ads.controller.a.a.b$b r0 = r5.m30828b(r0, r6)
            boolean r1 = m30827a(r0)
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
            sg.bigo.ads.controller.a.a.b$b r6 = r5.f26558b
            r3.append(r6)
            java.lang.String r6 = r3.toString()
            r7 = 3
            java.lang.String r1 = "AntiBanHost"
            sg.bigo.ads.common.p470k.C9080a.m30531a(r2, r7, r1, r6)
            boolean r6 = m30827a(r0)
            if (r6 == 0) goto L73
            return r0
        L73:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.controller.p481a.p482a.C9141b.m30826a(sg.bigo.ads.controller.a.a.b$a, boolean):sg.bigo.ads.controller.a.a.b$b");
    }

    /* renamed from: a */
    private static boolean m30827a(b bVar) {
        return bVar != null && bVar.f26572c;
    }

    /* renamed from: b */
    private b m30828b(Map<a, List<b>> map, a aVar) {
        if (!C9126k.m30751a(map) && aVar != null) {
            Iterator<a> it = m30823a(aVar).iterator();
            while (it.hasNext()) {
                b bVar = (b) C9126k.m30748a(C9126k.m30749a(map.get(it.next()), new Comparable<b>() { // from class: sg.bigo.ads.controller.a.a.b.1
                    @Override // java.lang.Comparable
                    public final /* bridge */ /* synthetic */ int compareTo(b bVar2) {
                        b bVar3 = bVar2;
                        return (bVar3 == null || !bVar3.f26572c) ? 0 : 1;
                    }
                }));
                if (m30827a(bVar)) {
                    return bVar;
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    public final C9150d m30829a(String str, int i2) {
        boolean z;
        synchronized (this) {
            b bVar = this.f26558b;
            if (bVar != null && this.f26559c < this.f26564h) {
                return new C9150d(bVar, false, false);
            }
            a aVar = new a(str, i2);
            b m30826a = m30826a(aVar, false);
            if (m30827a(m30826a)) {
                z = false;
            } else {
                Map<a, b> map = this.f26562f;
                if (map != null) {
                    Iterator<Map.Entry<a, b>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        b value = it.next().getValue();
                        if (value != null) {
                            value.f26572c = true;
                        }
                    }
                }
                Map<a, List<b>> map2 = this.f26563g;
                if (map2 != null) {
                    Iterator<Map.Entry<a, List<b>>> it2 = map2.entrySet().iterator();
                    while (it2.hasNext()) {
                        List<b> value2 = it2.next().getValue();
                        if (!C9126k.m30750a((Collection) value2)) {
                            Iterator<b> it3 = value2.iterator();
                            while (it3.hasNext()) {
                                it3.next().f26572c = true;
                            }
                        }
                    }
                }
                Map<a, List<b>> map3 = this.f26566j;
                if (map3 != null) {
                    Iterator<Map.Entry<a, List<b>>> it4 = map3.entrySet().iterator();
                    while (it4.hasNext()) {
                        List<b> value3 = it4.next().getValue();
                        if (!C9126k.m30750a((Collection) value3)) {
                            Iterator<b> it5 = value3.iterator();
                            while (it5.hasNext()) {
                                it5.next().f26572c = true;
                            }
                        }
                    }
                }
                Map<a, b> map4 = this.f26565i;
                if (map4 != null) {
                    Iterator<Map.Entry<a, b>> it6 = map4.entrySet().iterator();
                    while (it6.hasNext()) {
                        b value4 = it6.next().getValue();
                        if (value4 != null) {
                            value4.f26572c = true;
                        }
                    }
                }
                this.f26557a = this.f26558b;
                this.f26558b = null;
                this.f26559c = 0;
                m30826a = m30826a(aVar, true);
                z = true;
            }
            if (m30827a(m30826a)) {
                m30826a.f26572c = false;
                this.f26557a = this.f26558b;
                this.f26558b = new b(m30826a.m30867a(), m30826a.m30868b());
                this.f26559c = 0;
            }
            if (this.f26558b == null) {
                this.f26558b = new b(this.f26560d, 0);
            }
            return new C9150d(this.f26558b, z, true);
        }
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public void mo29440a(Parcel parcel) {
        synchronized (this) {
            C9075i.m30505a(parcel, this.f26562f);
            C9075i.m30510b(parcel, this.f26563g);
            parcel.writeInt(this.f26564h);
            C9075i.m30505a(parcel, this.f26565i);
            C9075i.m30510b(parcel, this.f26566j);
            C9075i.m30506a(parcel, this.f26557a);
            C9075i.m30506a(parcel, this.f26558b);
            parcel.writeInt(this.f26559c);
        }
    }

    /* renamed from: a */
    public void mo30830a(JSONObject jSONObject) {
        synchronized (this) {
            HashMap hashMap = new HashMap();
            JSONArray optJSONArray = jSONObject.optJSONArray("country_hosts");
            if (optJSONArray != null) {
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                    if (optJSONObject != null) {
                        String optString = optJSONObject.optString("host", "");
                        if (C9149c.m30863a(optString)) {
                            hashMap.put(new a(optJSONObject.optString(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, "all"), optJSONObject.optInt("app_flag", 0)), new b(optString, 1));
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
                                if (C9149c.m30863a(optString2)) {
                                    b bVar = new b(optString2, 2);
                                    if (!list.contains(bVar)) {
                                        list.add(bVar);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            int optInt = jSONObject.optInt("threshold", 3);
            this.f26562f = hashMap;
            this.f26563g = hashMap2;
            this.f26564h = optInt;
            this.f26566j = new HashMap();
            this.f26565i = m30824a();
            this.f26557a = this.f26558b;
            this.f26558b = null;
            this.f26559c = 0;
        }
    }

    /* renamed from: a */
    public final boolean m30831a(String str, String str2) {
        synchronized (this) {
            if (!C9149c.m30863a(str2)) {
                return false;
            }
            a aVar = new a(str, 0);
            if (this.f26566j == null) {
                this.f26566j = new HashMap();
            }
            List<b> list = this.f26566j.get(aVar);
            if (list == null) {
                list = new ArrayList<>();
                this.f26566j.put(aVar, list);
            }
            b bVar = new b(str2, 3);
            if (list.contains(bVar)) {
                return false;
            }
            list.add(bVar);
            return true;
        }
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public void mo29442b(Parcel parcel) {
        synchronized (this) {
            this.f26562f = C9075i.m30503a(parcel, a.f26568c, b.f26571d);
            this.f26563g = C9075i.m30508b(parcel, a.f26568c, b.f26571d);
            this.f26564h = C9075i.m30498a(parcel, 3);
            Map m30503a = C9075i.m30503a(parcel, a.f26568c, b.f26571d);
            this.f26566j = C9075i.m30508b(parcel, a.f26568c, b.f26571d);
            this.f26557a = (b) C9075i.m30509b(parcel, b.f26571d);
            this.f26558b = (b) C9075i.m30509b(parcel, b.f26571d);
            this.f26559c = C9075i.m30498a(parcel, 0);
            this.f26565i = m30824a();
            HashSet hashSet = new HashSet();
            for (b bVar : this.f26565i.values()) {
                hashSet.add(bVar.m30867a());
                if (!C9126k.m30751a(m30503a)) {
                    for (b bVar2 : m30503a.values()) {
                        if (TextUtils.equals(bVar.m30867a(), bVar2.m30867a())) {
                            bVar.f26572c = bVar2.f26572c;
                        }
                    }
                }
            }
            b bVar3 = this.f26558b;
            if (bVar3 != null && bVar3.m30868b() == 0 && !hashSet.contains(this.f26558b.m30867a())) {
                this.f26557a = this.f26558b;
                this.f26558b = null;
                this.f26559c = 0;
            }
        }
    }

    public String toString() {
        return super.toString();
    }
}
