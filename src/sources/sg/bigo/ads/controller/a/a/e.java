package sg.bigo.ads.controller.a.a;

import android.os.Parcel;
import android.webkit.URLUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.common.i;
import sg.bigo.ads.common.utils.k;
import sg.bigo.ads.controller.a.j;

/* loaded from: classes4.dex */
public final class e extends g implements sg.bigo.ads.common.d {

    /* renamed from: a, reason: collision with root package name */
    public static final long f18814a = TimeUnit.DAYS.toMillis(1);

    /* renamed from: b, reason: collision with root package name */
    public static final long f18815b = TimeUnit.MINUTES.toMillis(30);

    /* renamed from: g, reason: collision with root package name */
    private long f18819g;

    /* renamed from: h, reason: collision with root package name */
    private long f18820h;

    /* renamed from: f, reason: collision with root package name */
    private List<a> f18818f = c();

    /* renamed from: d, reason: collision with root package name */
    private long f18816d = f18814a;

    /* renamed from: e, reason: collision with root package name */
    private long f18817e = f18815b;

    private static List<a> c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a("google", "https://drive.google.com/uc?export=download&id=1ms4F7Cn_aInE9oFMMaZEiwMIuMKt1DZc", true));
        return arrayList;
    }

    @Override // sg.bigo.ads.controller.a.a.g
    public final j a(String str) {
        synchronized (this) {
            if (k.a((Collection) this.f18818f)) {
                return null;
            }
            a a2 = a((List<a>) k.a(this.f18818f, new Comparable<a>() { // from class: sg.bigo.ads.controller.a.a.e.1
                @Override // java.lang.Comparable
                public final /* bridge */ /* synthetic */ int compareTo(a aVar) {
                    a aVar2 = aVar;
                    return (aVar2 == null || !aVar2.f18784d || aVar2.f18907b) ? 0 : 1;
                }
            }));
            if (a2 != null) {
                return a2;
            }
            a a3 = a((List<a>) k.a(this.f18818f, new Comparable<a>() { // from class: sg.bigo.ads.controller.a.a.e.2
                @Override // java.lang.Comparable
                public final /* bridge */ /* synthetic */ int compareTo(a aVar) {
                    a aVar2 = aVar;
                    return (aVar2 != null && aVar2.f18784d && aVar2.f18907b) ? 1 : 0;
                }
            }));
            if (a3 != null) {
                return a3;
            }
            return null;
        }
    }

    @Override // sg.bigo.ads.common.d
    public final void a(Parcel parcel) {
        synchronized (this) {
            parcel.writeLong(this.f18816d);
            parcel.writeLong(this.f18817e);
            i.a(parcel, this.f18818f);
            parcel.writeLong(this.f18819g);
            parcel.writeLong(this.f18820h);
        }
    }

    public final void a(JSONObject jSONObject) {
        synchronized (this) {
            long max = Math.max(jSONObject.optLong("suc_interval", f18814a / 1000) * 1000, f18835c);
            long max2 = Math.max(jSONObject.optLong("fail_interval", f18815b / 1000) * 1000, f18835c);
            List<a> c2 = c();
            JSONArray optJSONArray = jSONObject.optJSONArray("urls");
            if (optJSONArray != null) {
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                    String optString = optJSONObject.optString("name", "");
                    String optString2 = optJSONObject.optString("url", "");
                    if (URLUtil.isNetworkUrl(optString2)) {
                        c2.add(new a(optString, optString2, false));
                    }
                }
            }
            this.f18816d = max;
            this.f18817e = max2;
            this.f18818f = c2;
        }
    }

    @Override // sg.bigo.ads.controller.a.a.g
    public final void a(boolean z) {
        super.a(z);
        if (z) {
            this.f18820h = System.currentTimeMillis();
        }
    }

    public final boolean a() {
        long j2 = this.f18819g;
        long j3 = this.f18820h;
        if (j2 == j3) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        return j2 > j3 ? Math.abs(currentTimeMillis - this.f18819g) > this.f18817e : Math.abs(currentTimeMillis - this.f18820h) > this.f18816d;
    }

    public final void b() {
        this.f18819g = System.currentTimeMillis();
        synchronized (this) {
            if (k.a((Collection) this.f18818f)) {
                return;
            }
            Iterator<a> it = this.f18818f.iterator();
            while (it.hasNext()) {
                it.next().f18784d = true;
            }
        }
    }

    @Override // sg.bigo.ads.common.d
    public final void b(Parcel parcel) {
        synchronized (this) {
            this.f18816d = i.a(parcel, f18814a);
            this.f18817e = i.a(parcel, f18815b);
            List<a> a2 = i.a(parcel, a.f18783c);
            this.f18818f = a2;
            if (k.a((Collection) a2)) {
                this.f18818f = c();
            }
            this.f18819g = i.a(parcel, 0L);
            this.f18820h = i.a(parcel, 0L);
        }
    }
}
