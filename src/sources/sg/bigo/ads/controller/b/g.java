package sg.bigo.ads.controller.b;

import android.os.Parcel;
import android.text.TextUtils;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.a.i;
import sg.bigo.ads.api.a.j;
import sg.bigo.ads.common.d;

/* loaded from: classes4.dex */
final class g implements i, sg.bigo.ads.common.d {

    /* renamed from: a, reason: collision with root package name */
    String f18949a;

    /* renamed from: b, reason: collision with root package name */
    private String f18950b;

    /* renamed from: c, reason: collision with root package name */
    private int f18951c;

    /* renamed from: d, reason: collision with root package name */
    private int f18952d;

    /* renamed from: e, reason: collision with root package name */
    private int f18953e;

    /* renamed from: f, reason: collision with root package name */
    private int f18954f;

    /* renamed from: g, reason: collision with root package name */
    private int f18955g;

    /* renamed from: h, reason: collision with root package name */
    private int f18956h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f18957i;

    /* renamed from: j, reason: collision with root package name */
    private boolean f18958j;

    /* renamed from: k, reason: collision with root package name */
    private boolean f18959k;

    /* renamed from: l, reason: collision with root package name */
    private int f18960l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f18961m;

    /* renamed from: n, reason: collision with root package name */
    private String f18962n;

    /* renamed from: o, reason: collision with root package name */
    private List<sg.bigo.ads.api.a.a> f18963o;

    /* renamed from: p, reason: collision with root package name */
    private String f18964p;

    /* renamed from: q, reason: collision with root package name */
    private String f18965q;

    /* renamed from: r, reason: collision with root package name */
    private j f18966r;

    /* renamed from: s, reason: collision with root package name */
    private int f18967s;
    private int t;
    private boolean u;
    private int v;
    private final e w = new e();

    g() {
    }

    private void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (this.f18951c == 4 && !jSONObject.has("interstitial_video_style")) {
                jSONObject = new JSONObject().put("interstitial_video_style", jSONObject);
            }
            this.f18966r = new h(jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // sg.bigo.ads.api.a.i
    public final String a() {
        return this.f18950b;
    }

    @Override // sg.bigo.ads.common.d
    public final void a(Parcel parcel) {
        parcel.writeString(this.f18950b);
        parcel.writeInt(this.f18951c);
        parcel.writeInt(this.f18952d);
        parcel.writeInt(this.f18953e);
        parcel.writeInt(this.f18954f);
        parcel.writeInt(this.f18955g);
        parcel.writeInt(this.f18956h);
        parcel.writeInt(this.f18957i ? 1 : 0);
        parcel.writeInt(this.f18958j ? 1 : 0);
        parcel.writeInt(this.f18959k ? 1 : 0);
        parcel.writeInt(this.f18960l);
        parcel.writeString(this.f18949a);
        parcel.writeInt(this.f18961m ? 1 : 0);
        parcel.writeString(this.f18962n);
        sg.bigo.ads.common.i.a(parcel, this.f18963o);
        parcel.writeInt(this.f18967s);
        parcel.writeString(this.f18965q);
        j jVar = this.f18966r;
        parcel.writeString(jVar == null ? null : jVar.toString());
        parcel.writeInt(this.u ? 1 : 0);
        parcel.writeInt(this.t);
        parcel.writeInt(this.v);
        sg.bigo.ads.common.i.a(parcel, this.w);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0145 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(org.json.JSONObject r14) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.controller.b.g.a(org.json.JSONObject):boolean");
    }

    @Override // sg.bigo.ads.api.a.i
    public final int b() {
        return this.f18951c;
    }

    @Override // sg.bigo.ads.common.d
    public final void b(Parcel parcel) {
        this.f18950b = parcel.readString();
        this.f18951c = parcel.readInt();
        this.f18952d = parcel.readInt();
        this.f18953e = parcel.readInt();
        this.f18954f = parcel.readInt();
        this.f18955g = parcel.readInt();
        this.f18956h = parcel.readInt();
        this.f18957i = parcel.readInt() != 0;
        this.f18958j = parcel.readInt() != 0;
        this.f18959k = parcel.readInt() != 0;
        this.f18960l = parcel.readInt();
        this.f18949a = parcel.readString();
        this.f18961m = parcel.readInt() != 0;
        this.f18962n = parcel.readString();
        this.f18963o = sg.bigo.ads.common.i.a(parcel, new d.a<sg.bigo.ads.api.a.a>() { // from class: sg.bigo.ads.controller.b.g.1
            @Override // sg.bigo.ads.common.d.a
            public final /* synthetic */ sg.bigo.ads.api.a.a a() {
                return new a();
            }
        });
        this.f18967s = sg.bigo.ads.common.i.a(parcel, 0);
        this.f18965q = sg.bigo.ads.common.i.a(parcel, "");
        a(sg.bigo.ads.common.i.a(parcel, ""));
        this.u = sg.bigo.ads.common.i.b(parcel, true);
        this.t = sg.bigo.ads.common.i.a(parcel, 0);
        this.v = sg.bigo.ads.common.i.a(parcel, 0);
        sg.bigo.ads.common.i.b(parcel, this.w);
    }

    @Override // sg.bigo.ads.api.a.i
    public final int c() {
        return this.f18953e;
    }

    @Override // sg.bigo.ads.api.a.i
    public final int d() {
        return this.f18954f;
    }

    @Override // sg.bigo.ads.api.a.i
    public final int e() {
        return this.f18955g;
    }

    @Override // sg.bigo.ads.api.a.i
    public final int f() {
        return this.f18956h;
    }

    @Override // sg.bigo.ads.api.a.i
    public final boolean g() {
        return this.f18957i;
    }

    @Override // sg.bigo.ads.api.a.i
    public final boolean h() {
        return this.f18958j;
    }

    @Override // sg.bigo.ads.api.a.i
    public final boolean i() {
        return this.f18959k;
    }

    @Override // sg.bigo.ads.api.a.i
    public final int j() {
        return this.f18960l;
    }

    @Override // sg.bigo.ads.api.a.i
    public final String k() {
        return this.f18949a;
    }

    @Override // sg.bigo.ads.api.a.i
    public final boolean l() {
        return this.f18961m;
    }

    @Override // sg.bigo.ads.api.a.i
    public final String m() {
        return this.f18962n;
    }

    @Override // sg.bigo.ads.api.a.i
    public final String n() {
        return this.f18964p;
    }

    @Override // sg.bigo.ads.api.a.i
    public final String o() {
        return this.f18965q;
    }

    @Override // sg.bigo.ads.api.a.i
    public final j p() {
        if (this.f18966r == null) {
            this.f18966r = new h(new JSONObject());
        }
        return this.f18966r;
    }

    @Override // sg.bigo.ads.api.a.i
    public final int q() {
        return this.f18967s;
    }

    @Override // sg.bigo.ads.api.a.i
    public final boolean r() {
        return this.f18967s == 1;
    }

    @Override // sg.bigo.ads.api.a.i
    public final boolean s() {
        return this.t == 1;
    }

    @Override // sg.bigo.ads.api.a.i
    public final boolean t() {
        return this.u;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        List<sg.bigo.ads.api.a.a> list = this.f18963o;
        if (list != null) {
            for (sg.bigo.ads.api.a.a aVar : list) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(aVar);
            }
        }
        return "{strategyId=" + this.f18950b + ", adType=" + this.f18951c + ", countdown=" + this.f18952d + ", reqTimeout=" + this.f18953e + ", mediaStrategy=" + this.f18954f + ", webViewEnforceDuration=" + this.f18955g + ", videoDirection=" + this.f18956h + ", videoReplay=" + this.f18957i + ", videoMute=" + this.f18958j + ", bannerAutoRefresh=" + this.f18959k + ", bannerRefreshInterval=" + this.f18960l + ", slotId='" + this.f18949a + "', state=" + this.f18961m + ", placementId='" + this.f18962n + "', express=[" + sb.toString() + "], styleId=" + this.f18965q + ", playable=" + this.f18967s + ", isCompanionRenderSupport=" + this.t + ", aucMode=" + this.v + ", nativeAdClickConfig=" + this.w + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // sg.bigo.ads.api.a.i
    public final int u() {
        return this.v;
    }

    @Override // sg.bigo.ads.api.a.i
    public final boolean v() {
        return this.v == 3;
    }

    @Override // sg.bigo.ads.api.a.i
    public final sg.bigo.ads.api.a.h w() {
        return this.w;
    }
}
