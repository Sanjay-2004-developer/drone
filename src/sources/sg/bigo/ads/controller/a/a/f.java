package sg.bigo.ads.controller.a.a;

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
import sg.bigo.ads.common.d;
import sg.bigo.ads.common.i;
import sg.bigo.ads.common.utils.k;
import sg.bigo.ads.controller.a.j;

/* loaded from: classes4.dex */
public final class f extends g implements sg.bigo.ads.common.d {

    /* renamed from: a, reason: collision with root package name */
    public static final long f18823a = TimeUnit.HOURS.toMillis(2);

    /* renamed from: e, reason: collision with root package name */
    private long f18826e;

    /* renamed from: d, reason: collision with root package name */
    private List<a> f18825d = c();

    /* renamed from: b, reason: collision with root package name */
    private long f18824b = f18823a;

    static class a extends sg.bigo.ads.controller.a.a.a {

        /* renamed from: e, reason: collision with root package name */
        private static final d.a<a> f18833e = new d.a<a>() { // from class: sg.bigo.ads.controller.a.a.f.a.1
            @Override // sg.bigo.ads.common.d.a
            public final /* synthetic */ a a() {
                return new a();
            }
        };

        /* renamed from: f, reason: collision with root package name */
        private String f18834f;

        public a() {
        }

        public a(String str, String str2, boolean z, String str3) {
            super(str, str2, z);
            this.f18834f = str3;
        }

        @Override // sg.bigo.ads.controller.a.j, sg.bigo.ads.common.d
        public final void a(Parcel parcel) {
            super.a(parcel);
            parcel.writeString(this.f18834f);
        }

        @Override // sg.bigo.ads.controller.a.j, sg.bigo.ads.common.d
        public final void b(Parcel parcel) {
            super.b(parcel);
            this.f18834f = i.a(parcel, "");
        }
    }

    private j b(final String str) {
        synchronized (this) {
            if (k.a((Collection) this.f18825d)) {
                return null;
            }
            a aVar = (a) a(k.a(this.f18825d, new Comparable<a>() { // from class: sg.bigo.ads.controller.a.a.f.1
                @Override // java.lang.Comparable
                public final /* synthetic */ int compareTo(a aVar2) {
                    a aVar3 = aVar2;
                    return (aVar3 == null || !aVar3.f18784d || aVar3.f18907b || !TextUtils.equals(aVar3.f18834f, str)) ? 0 : 1;
                }
            }));
            if (aVar != null) {
                return aVar;
            }
            List a2 = k.a(this.f18825d, new Comparable<a>() { // from class: sg.bigo.ads.controller.a.a.f.2
                @Override // java.lang.Comparable
                public final /* synthetic */ int compareTo(a aVar2) {
                    a aVar3 = aVar2;
                    return (aVar3 != null && aVar3.f18784d && aVar3.f18907b && TextUtils.equals(aVar3.f18834f, str)) ? 1 : 0;
                }
            });
            if (!k.a((Collection) a2)) {
                return a(a2);
            }
            List a3 = k.a(this.f18825d, new Comparable<a>() { // from class: sg.bigo.ads.controller.a.a.f.3
                @Override // java.lang.Comparable
                public final /* bridge */ /* synthetic */ int compareTo(a aVar2) {
                    a aVar3 = aVar2;
                    return (aVar3 == null || !aVar3.f18784d || aVar3.f18907b) ? 0 : 1;
                }
            });
            if (!k.a((Collection) a3)) {
                return a(a3);
            }
            a aVar2 = (a) a(k.a(this.f18825d, new Comparable<a>() { // from class: sg.bigo.ads.controller.a.a.f.4
                @Override // java.lang.Comparable
                public final /* bridge */ /* synthetic */ int compareTo(a aVar3) {
                    a aVar4 = aVar3;
                    return (aVar4 != null && aVar4.f18784d && aVar4.f18907b) ? 1 : 0;
                }
            }));
            if (aVar2 != null) {
                return aVar2;
            }
            return null;
        }
    }

    private static List<a> c() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new a("AWS", "https://ad-host-backup-asia.s3.ap-southeast-1.amazonaws.com/uni/v2/au.pj", true, "asia"));
        arrayList.add(new a("AWS", "https://ad-host-backup-europe.s3.eu-central-1.amazonaws.com/uni/v2/au.pj", true, "europe"));
        arrayList.add(new a("AWS", "https://ad-host-backup-america.s3.us-west-1.amazonaws.com/uni/v2/au.pj", true, "america"));
        return arrayList;
    }

    @Override // sg.bigo.ads.controller.a.a.g
    public final j a(String str) {
        if (k.a((Collection) this.f18825d)) {
            return null;
        }
        return b(sg.bigo.ads.controller.a.h.a(str));
    }

    @Override // sg.bigo.ads.common.d
    public final void a(Parcel parcel) {
        synchronized (this) {
            parcel.writeLong(this.f18824b);
            i.a(parcel, this.f18825d);
            parcel.writeLong(this.f18826e);
        }
    }

    public final void a(JSONObject jSONObject) {
        synchronized (this) {
            long max = Math.max(jSONObject.optLong("interval", f18823a / 1000) * 1000, f18835c);
            List<a> c2 = c();
            JSONArray optJSONArray = jSONObject.optJSONArray("urls");
            if (optJSONArray != null) {
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                    String optString = optJSONObject.optString("name", "");
                    String optString2 = optJSONObject.optString("url", "");
                    String optString3 = optJSONObject.optString(TtmlNode.TAG_REGION, "");
                    if (URLUtil.isNetworkUrl(optString2)) {
                        c2.add(new a(optString, optString2, false, optString3));
                    }
                }
            }
            this.f18824b = max;
            this.f18825d = c2;
        }
    }

    public final boolean a() {
        return Math.abs(System.currentTimeMillis() - this.f18826e) > this.f18824b;
    }

    public final void b() {
        this.f18826e = System.currentTimeMillis();
        synchronized (this) {
            if (k.a((Collection) this.f18825d)) {
                return;
            }
            Iterator<a> it = this.f18825d.iterator();
            while (it.hasNext()) {
                it.next().f18784d = true;
            }
        }
    }

    @Override // sg.bigo.ads.common.d
    public final void b(Parcel parcel) {
        synchronized (this) {
            this.f18824b = i.a(parcel, f18823a);
            List<a> a2 = i.a(parcel, a.f18833e);
            this.f18825d = a2;
            if (k.a((Collection) a2)) {
                this.f18825d = c();
            }
            this.f18826e = i.a(parcel, 0L);
        }
    }
}
