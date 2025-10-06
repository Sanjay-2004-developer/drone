package sg.bigo.ads.controller.p481a.p482a;

import android.os.Parcel;
import android.webkit.URLUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.common.C9075i;
import sg.bigo.ads.common.InterfaceC9038d;
import sg.bigo.ads.common.utils.C9126k;
import sg.bigo.ads.controller.p481a.C9156j;

/* renamed from: sg.bigo.ads.controller.a.a.e */
/* loaded from: classes4.dex */
public final class C9144e extends AbstractC9146g implements InterfaceC9038d {

    /* renamed from: a */
    public static final long f26586a = TimeUnit.DAYS.toMillis(1);

    /* renamed from: b */
    public static final long f26587b = TimeUnit.MINUTES.toMillis(30);

    /* renamed from: g */
    private long f26591g;

    /* renamed from: h */
    private long f26592h;

    /* renamed from: f */
    private List<C9140a> f26590f = m30837c();

    /* renamed from: d */
    private long f26588d = f26586a;

    /* renamed from: e */
    private long f26589e = f26587b;

    /* renamed from: c */
    private static List<C9140a> m30837c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C9140a("google", "https://drive.google.com/uc?export=download&id=1ms4F7Cn_aInE9oFMMaZEiwMIuMKt1DZc", true));
        return arrayList;
    }

    @Override // sg.bigo.ads.controller.p481a.p482a.AbstractC9146g
    /* renamed from: a */
    public final C9156j mo30838a(String str) {
        synchronized (this) {
            if (C9126k.m30750a((Collection) this.f26590f)) {
                return null;
            }
            C9140a a2 = m30850a((List<C9140a>) C9126k.m30749a(this.f26590f, new Comparable<C9140a>() { // from class: sg.bigo.ads.controller.a.a.e.1
                @Override // java.lang.Comparable
                public final /* bridge */ /* synthetic */ int compareTo(C9140a c9140a) {
                    C9140a c9140a2 = c9140a;
                    return (c9140a2 == null || !c9140a2.f26556d || c9140a2.f26679b) ? 0 : 1;
                }
            }));
            if (a2 != null) {
                return a2;
            }
            C9140a a3 = m30850a((List<C9140a>) C9126k.m30749a(this.f26590f, new Comparable<C9140a>() { // from class: sg.bigo.ads.controller.a.a.e.2
                @Override // java.lang.Comparable
                public final /* bridge */ /* synthetic */ int compareTo(C9140a c9140a) {
                    C9140a c9140a2 = c9140a;
                    return (c9140a2 != null && c9140a2.f26556d && c9140a2.f26679b) ? 1 : 0;
                }
            }));
            if (a3 != null) {
                return a3;
            }
            return null;
        }
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        synchronized (this) {
            parcel.writeLong(this.f26588d);
            parcel.writeLong(this.f26589e);
            C9075i.m30504a(parcel, this.f26590f);
            parcel.writeLong(this.f26591g);
            parcel.writeLong(this.f26592h);
        }
    }

    /* renamed from: a */
    public final void m30839a(JSONObject jSONObject) {
        synchronized (this) {
            long max = Math.max(jSONObject.optLong("suc_interval", f26586a / 1000) * 1000, f26607c);
            long max2 = Math.max(jSONObject.optLong("fail_interval", f26587b / 1000) * 1000, f26607c);
            List<C9140a> m30837c = m30837c();
            JSONArray optJSONArray = jSONObject.optJSONArray("urls");
            if (optJSONArray != null) {
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                    String optString = optJSONObject.optString("name", "");
                    String optString2 = optJSONObject.optString("url", "");
                    if (URLUtil.isNetworkUrl(optString2)) {
                        m30837c.add(new C9140a(optString, optString2, false));
                    }
                }
            }
            this.f26588d = max;
            this.f26589e = max2;
            this.f26590f = m30837c;
        }
    }

    @Override // sg.bigo.ads.controller.p481a.p482a.AbstractC9146g
    /* renamed from: a */
    public final void mo30840a(boolean z) {
        super.mo30840a(z);
        if (z) {
            this.f26592h = System.currentTimeMillis();
        }
    }

    /* renamed from: a */
    public final boolean m30841a() {
        long j2 = this.f26591g;
        long j3 = this.f26592h;
        if (j2 == j3) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        return j2 > j3 ? Math.abs(currentTimeMillis - this.f26591g) > this.f26589e : Math.abs(currentTimeMillis - this.f26592h) > this.f26588d;
    }

    /* renamed from: b */
    public final void m30842b() {
        this.f26591g = System.currentTimeMillis();
        synchronized (this) {
            if (C9126k.m30750a((Collection) this.f26590f)) {
                return;
            }
            Iterator<C9140a> it = this.f26590f.iterator();
            while (it.hasNext()) {
                it.next().f26556d = true;
            }
        }
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public final void mo29442b(Parcel parcel) {
        synchronized (this) {
            this.f26588d = C9075i.m30499a(parcel, f26586a);
            this.f26589e = C9075i.m30499a(parcel, f26587b);
            List<C9140a> m30501a = C9075i.m30501a(parcel, C9140a.f26555c);
            this.f26590f = m30501a;
            if (C9126k.m30750a((Collection) m30501a)) {
                this.f26590f = m30837c();
            }
            this.f26591g = C9075i.m30499a(parcel, 0L);
            this.f26592h = C9075i.m30499a(parcel, 0L);
        }
    }
}
