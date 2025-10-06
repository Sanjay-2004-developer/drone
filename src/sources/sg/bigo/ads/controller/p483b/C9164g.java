package sg.bigo.ads.controller.p483b;

import android.os.Parcel;
import android.text.TextUtils;
import java.util.List;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.api.p454a.InterfaceC8991a;
import sg.bigo.ads.api.p454a.InterfaceC8998h;
import sg.bigo.ads.api.p454a.InterfaceC8999i;
import sg.bigo.ads.api.p454a.InterfaceC9000j;
import sg.bigo.ads.common.C9075i;
import sg.bigo.ads.common.InterfaceC9038d;

/* renamed from: sg.bigo.ads.controller.b.g */
/* loaded from: classes4.dex */
final class C9164g implements InterfaceC8999i, InterfaceC9038d {

    /* renamed from: a */
    String f26743a;

    /* renamed from: b */
    private String f26744b;

    /* renamed from: c */
    private int f26745c;

    /* renamed from: d */
    private int f26746d;

    /* renamed from: e */
    private int f26747e;

    /* renamed from: f */
    private int f26748f;

    /* renamed from: g */
    private int f26749g;

    /* renamed from: h */
    private int f26750h;

    /* renamed from: i */
    private boolean f26751i;

    /* renamed from: j */
    private boolean f26752j;

    /* renamed from: k */
    private boolean f26753k;

    /* renamed from: l */
    private int f26754l;

    /* renamed from: m */
    private boolean f26755m;

    /* renamed from: n */
    private String f26756n;

    /* renamed from: o */
    private List<InterfaceC8991a> f26757o;

    /* renamed from: p */
    private String f26758p;

    /* renamed from: q */
    private String f26759q;

    /* renamed from: r */
    private InterfaceC9000j f26760r;

    /* renamed from: s */
    private int f26761s;

    /* renamed from: t */
    private int f26762t;

    /* renamed from: u */
    private boolean f26763u;

    /* renamed from: v */
    private int f26764v;

    /* renamed from: w */
    private final C9162e f26765w = new C9162e();

    C9164g() {
    }

    /* renamed from: a */
    private void m30891a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (this.f26745c == 4 && !jSONObject.has("interstitial_video_style")) {
                jSONObject = new JSONObject().put("interstitial_video_style", jSONObject);
            }
            this.f26760r = new C9165h(jSONObject);
        } catch (JSONException unused) {
        }
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: a */
    public final String mo30005a() {
        return this.f26744b;
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        parcel.writeString(this.f26744b);
        parcel.writeInt(this.f26745c);
        parcel.writeInt(this.f26746d);
        parcel.writeInt(this.f26747e);
        parcel.writeInt(this.f26748f);
        parcel.writeInt(this.f26749g);
        parcel.writeInt(this.f26750h);
        parcel.writeInt(this.f26751i ? 1 : 0);
        parcel.writeInt(this.f26752j ? 1 : 0);
        parcel.writeInt(this.f26753k ? 1 : 0);
        parcel.writeInt(this.f26754l);
        parcel.writeString(this.f26743a);
        parcel.writeInt(this.f26755m ? 1 : 0);
        parcel.writeString(this.f26756n);
        C9075i.m30504a(parcel, this.f26757o);
        parcel.writeInt(this.f26761s);
        parcel.writeString(this.f26759q);
        InterfaceC9000j interfaceC9000j = this.f26760r;
        parcel.writeString(interfaceC9000j == null ? null : interfaceC9000j.toString());
        parcel.writeInt(this.f26763u ? 1 : 0);
        parcel.writeInt(this.f26762t);
        parcel.writeInt(this.f26764v);
        C9075i.m30506a(parcel, this.f26765w);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0145 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m30892a(org.json.JSONObject r14) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sg.bigo.ads.controller.p483b.C9164g.m30892a(org.json.JSONObject):boolean");
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: b */
    public final int mo30006b() {
        return this.f26745c;
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public final void mo29442b(Parcel parcel) {
        this.f26744b = parcel.readString();
        this.f26745c = parcel.readInt();
        this.f26746d = parcel.readInt();
        this.f26747e = parcel.readInt();
        this.f26748f = parcel.readInt();
        this.f26749g = parcel.readInt();
        this.f26750h = parcel.readInt();
        this.f26751i = parcel.readInt() != 0;
        this.f26752j = parcel.readInt() != 0;
        this.f26753k = parcel.readInt() != 0;
        this.f26754l = parcel.readInt();
        this.f26743a = parcel.readString();
        this.f26755m = parcel.readInt() != 0;
        this.f26756n = parcel.readString();
        this.f26757o = C9075i.m30501a(parcel, new InterfaceC9038d.a<InterfaceC8991a>() { // from class: sg.bigo.ads.controller.b.g.1
            @Override // sg.bigo.ads.common.InterfaceC9038d.a
            /* renamed from: a */
            public final /* synthetic */ InterfaceC8991a mo29980a() {
                return new C9158a();
            }
        });
        this.f26761s = C9075i.m30498a(parcel, 0);
        this.f26759q = C9075i.m30500a(parcel, "");
        m30891a(C9075i.m30500a(parcel, ""));
        this.f26763u = C9075i.m30512b(parcel, true);
        this.f26762t = C9075i.m30498a(parcel, 0);
        this.f26764v = C9075i.m30498a(parcel, 0);
        C9075i.m30511b(parcel, this.f26765w);
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: c */
    public final int mo30007c() {
        return this.f26747e;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: d */
    public final int mo30008d() {
        return this.f26748f;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: e */
    public final int mo30009e() {
        return this.f26749g;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: f */
    public final int mo30010f() {
        return this.f26750h;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: g */
    public final boolean mo30011g() {
        return this.f26751i;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: h */
    public final boolean mo30012h() {
        return this.f26752j;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: i */
    public final boolean mo30013i() {
        return this.f26753k;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: j */
    public final int mo30014j() {
        return this.f26754l;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: k */
    public final String mo30015k() {
        return this.f26743a;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: l */
    public final boolean mo30016l() {
        return this.f26755m;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: m */
    public final String mo30017m() {
        return this.f26756n;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: n */
    public final String mo30018n() {
        return this.f26758p;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: o */
    public final String mo30019o() {
        return this.f26759q;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: p */
    public final InterfaceC9000j mo30020p() {
        if (this.f26760r == null) {
            this.f26760r = new C9165h(new JSONObject());
        }
        return this.f26760r;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: q */
    public final int mo30021q() {
        return this.f26761s;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: r */
    public final boolean mo30022r() {
        return this.f26761s == 1;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: s */
    public final boolean mo30023s() {
        return this.f26762t == 1;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: t */
    public final boolean mo30024t() {
        return this.f26763u;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        List<InterfaceC8991a> list = this.f26757o;
        if (list != null) {
            for (InterfaceC8991a interfaceC8991a : list) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(interfaceC8991a);
            }
        }
        return "{strategyId=" + this.f26744b + ", adType=" + this.f26745c + ", countdown=" + this.f26746d + ", reqTimeout=" + this.f26747e + ", mediaStrategy=" + this.f26748f + ", webViewEnforceDuration=" + this.f26749g + ", videoDirection=" + this.f26750h + ", videoReplay=" + this.f26751i + ", videoMute=" + this.f26752j + ", bannerAutoRefresh=" + this.f26753k + ", bannerRefreshInterval=" + this.f26754l + ", slotId='" + this.f26743a + "', state=" + this.f26755m + ", placementId='" + this.f26756n + "', express=[" + sb.toString() + "], styleId=" + this.f26759q + ", playable=" + this.f26761s + ", isCompanionRenderSupport=" + this.f26762t + ", aucMode=" + this.f26764v + ", nativeAdClickConfig=" + this.f26765w + AbstractJsonLexerKt.END_OBJ;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: u */
    public final int mo30025u() {
        return this.f26764v;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: v */
    public final boolean mo30026v() {
        return this.f26764v == 3;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8999i
    /* renamed from: w */
    public final InterfaceC8998h mo30027w() {
        return this.f26765w;
    }
}
