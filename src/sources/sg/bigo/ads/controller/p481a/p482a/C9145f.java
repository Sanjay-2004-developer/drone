package sg.bigo.ads.controller.p481a.p482a;

import android.os.Parcel;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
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
import sg.bigo.ads.controller.p481a.C9154h;
import sg.bigo.ads.controller.p481a.C9156j;

/* renamed from: sg.bigo.ads.controller.a.a.f */
/* loaded from: classes4.dex */
public final class C9145f extends AbstractC9146g implements InterfaceC9038d {

    /* renamed from: a */
    public static final long f26595a = TimeUnit.HOURS.toMillis(2);

    /* renamed from: e */
    private long f26598e;

    /* renamed from: d */
    private List<a> f26597d = m30844c();

    /* renamed from: b */
    private long f26596b = f26595a;

    /* renamed from: sg.bigo.ads.controller.a.a.f$a */
    static class a extends C9140a {

        /* renamed from: e */
        private static final InterfaceC9038d.a<a> f26605e = new InterfaceC9038d.a<a>() { // from class: sg.bigo.ads.controller.a.a.f.a.1
            @Override // sg.bigo.ads.common.InterfaceC9038d.a
            /* renamed from: a */
            public final /* synthetic */ a mo29980a() {
                return new a();
            }
        };

        /* renamed from: f */
        private String f26606f;

        public a() {
        }

        public a(String str, String str2, boolean z, String str3) {
            super(str, str2, z);
            this.f26606f = str3;
        }

        @Override // sg.bigo.ads.controller.p481a.C9156j, sg.bigo.ads.common.InterfaceC9038d
        /* renamed from: a */
        public final void mo29440a(Parcel parcel) {
            super.mo29440a(parcel);
            parcel.writeString(this.f26606f);
        }

        @Override // sg.bigo.ads.controller.p481a.C9156j, sg.bigo.ads.common.InterfaceC9038d
        /* renamed from: b */
        public final void mo29442b(Parcel parcel) {
            super.mo29442b(parcel);
            this.f26606f = C9075i.m30500a(parcel, "");
        }
    }

    /* renamed from: b */
    private C9156j m30843b(final String str) {
        synchronized (this) {
            if (C9126k.m30750a((Collection) this.f26597d)) {
                return null;
            }
            a aVar = (a) m30850a(C9126k.m30749a(this.f26597d, new Comparable<a>() { // from class: sg.bigo.ads.controller.a.a.f.1
                @Override // java.lang.Comparable
                public final /* synthetic */ int compareTo(a aVar2) {
                    a aVar3 = aVar2;
                    return (aVar3 == null || !aVar3.f26556d || aVar3.f26679b || !TextUtils.equals(aVar3.f26606f, str)) ? 0 : 1;
                }
            }));
            if (aVar != null) {
                return aVar;
            }
            List m30749a = C9126k.m30749a(this.f26597d, new Comparable<a>() { // from class: sg.bigo.ads.controller.a.a.f.2
                @Override // java.lang.Comparable
                public final /* synthetic */ int compareTo(a aVar2) {
                    a aVar3 = aVar2;
                    return (aVar3 != null && aVar3.f26556d && aVar3.f26679b && TextUtils.equals(aVar3.f26606f, str)) ? 1 : 0;
                }
            });
            if (!C9126k.m30750a((Collection) m30749a)) {
                return m30850a(m30749a);
            }
            List m30749a2 = C9126k.m30749a(this.f26597d, new Comparable<a>() { // from class: sg.bigo.ads.controller.a.a.f.3
                @Override // java.lang.Comparable
                public final /* bridge */ /* synthetic */ int compareTo(a aVar2) {
                    a aVar3 = aVar2;
                    return (aVar3 == null || !aVar3.f26556d || aVar3.f26679b) ? 0 : 1;
                }
            });
            if (!C9126k.m30750a((Collection) m30749a2)) {
                return m30850a(m30749a2);
            }
            a aVar2 = (a) m30850a(C9126k.m30749a(this.f26597d, new Comparable<a>() { // from class: sg.bigo.ads.controller.a.a.f.4
                @Override // java.lang.Comparable
                public final /* bridge */ /* synthetic */ int compareTo(a aVar3) {
                    a aVar4 = aVar3;
                    return (aVar4 != null && aVar4.f26556d && aVar4.f26679b) ? 1 : 0;
                }
            }));
            if (aVar2 != null) {
                return aVar2;
            }
            return null;
        }
    }

    /* renamed from: c */
    private static List<a> m30844c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a("AWS", "https://ad-host-backup-asia.s3.ap-southeast-1.amazonaws.com/uni/v2/au.pj", true, "asia"));
        arrayList.add(new a("AWS", "https://ad-host-backup-europe.s3.eu-central-1.amazonaws.com/uni/v2/au.pj", true, "europe"));
        arrayList.add(new a("AWS", "https://ad-host-backup-america.s3.us-west-1.amazonaws.com/uni/v2/au.pj", true, "america"));
        return arrayList;
    }

    @Override // sg.bigo.ads.controller.p481a.p482a.AbstractC9146g
    /* renamed from: a */
    public final C9156j mo30838a(String str) {
        if (C9126k.m30750a((Collection) this.f26597d)) {
            return null;
        }
        return m30843b(C9154h.m30866a(str));
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        synchronized (this) {
            parcel.writeLong(this.f26596b);
            C9075i.m30504a(parcel, this.f26597d);
            parcel.writeLong(this.f26598e);
        }
    }

    /* renamed from: a */
    public final void m30845a(JSONObject jSONObject) {
        synchronized (this) {
            long max = Math.max(jSONObject.optLong("interval", f26595a / 1000) * 1000, f26607c);
            List<a> m30844c = m30844c();
            JSONArray optJSONArray = jSONObject.optJSONArray("urls");
            if (optJSONArray != null) {
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                    String optString = optJSONObject.optString("name", "");
                    String optString2 = optJSONObject.optString("url", "");
                    String optString3 = optJSONObject.optString(TtmlNode.TAG_REGION, "");
                    if (URLUtil.isNetworkUrl(optString2)) {
                        m30844c.add(new a(optString, optString2, false, optString3));
                    }
                }
            }
            this.f26596b = max;
            this.f26597d = m30844c;
        }
    }

    /* renamed from: a */
    public final boolean m30846a() {
        return Math.abs(System.currentTimeMillis() - this.f26598e) > this.f26596b;
    }

    /* renamed from: b */
    public final void m30847b() {
        this.f26598e = System.currentTimeMillis();
        synchronized (this) {
            if (C9126k.m30750a((Collection) this.f26597d)) {
                return;
            }
            Iterator<a> it = this.f26597d.iterator();
            while (it.hasNext()) {
                it.next().f26556d = true;
            }
        }
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public final void mo29442b(Parcel parcel) {
        synchronized (this) {
            this.f26596b = C9075i.m30499a(parcel, f26595a);
            List<a> m30501a = C9075i.m30501a(parcel, a.f26605e);
            this.f26597d = m30501a;
            if (C9126k.m30750a((Collection) m30501a)) {
                this.f26597d = m30844c();
            }
            this.f26598e = C9075i.m30499a(parcel, 0L);
        }
    }
}
