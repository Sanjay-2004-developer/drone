package sg.bigo.ads.controller.p484c;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.MimeTypeMap;
import com.ironsource.sdk.constants.C7198a;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.ads.api.core.C9017m;
import sg.bigo.ads.api.core.InterfaceC9007c;
import sg.bigo.ads.api.core.InterfaceC9012h;
import sg.bigo.ads.api.core.InterfaceC9018n;
import sg.bigo.ads.api.p454a.InterfaceC8999i;
import sg.bigo.ads.api.p454a.InterfaceC9000j;
import sg.bigo.ads.common.C9077j;
import sg.bigo.ads.common.utils.C9126k;
import sg.bigo.ads.common.utils.C9132q;
import sg.bigo.ads.core.p504f.p505a.C9269a;
import sg.bigo.ads.core.p504f.p505a.C9285b;
import sg.bigo.ads.core.p504f.p505a.C9299p;
import sg.bigo.ads.core.player.C9330a;
import sg.bigo.ads.core.player.p511a.C9335d;

/* renamed from: sg.bigo.ads.controller.c.l */
/* loaded from: classes4.dex */
public final class C9178l extends C9168b implements InterfaceC9018n {

    /* renamed from: K */
    private static final AtomicInteger f26851K = new AtomicInteger();

    /* renamed from: B */
    protected String f26852B;

    /* renamed from: C */
    protected InterfaceC9018n.a f26853C;

    /* renamed from: D */
    protected InterfaceC9018n.a[] f26854D;

    /* renamed from: E */
    protected InterfaceC9018n.c f26855E;

    /* renamed from: F */
    protected int f26856F;

    /* renamed from: G */
    protected int f26857G;

    /* renamed from: H */
    protected InterfaceC9018n.b f26858H;

    /* renamed from: I */
    protected InterfaceC9018n.d f26859I;

    /* renamed from: J */
    public int f26860J;

    /* renamed from: L */
    private C9299p f26861L;

    /* renamed from: M */
    private C9017m f26862M;

    /* renamed from: N */
    private boolean f26863N;

    /* renamed from: O */
    private String f26864O;

    /* renamed from: P */
    private int f26865P;

    /* renamed from: Q */
    private int f26866Q;

    /* renamed from: R */
    private long f26867R;

    /* renamed from: S */
    private C9269a.a f26868S;

    /* renamed from: T */
    private C9269a.a f26869T;

    /* renamed from: U */
    private boolean f26870U;

    /* renamed from: V */
    private Pair<Bitmap, Integer> f26871V;

    /* renamed from: W */
    private int f26872W;

    /* renamed from: X */
    private int f26873X;

    /* renamed from: Y */
    private int f26874Y;

    /* renamed from: Z */
    private int f26875Z;

    /* renamed from: aa */
    private boolean f26876aa;

    /* renamed from: ab */
    private final String f26877ab;

    /* renamed from: ac */
    private String f26878ac;

    protected C9178l(long j2, InterfaceC9012h interfaceC9012h, InterfaceC8999i interfaceC8999i, JSONObject jSONObject) {
        super(j2, interfaceC9012h, interfaceC8999i, jSONObject);
        this.f26857G = 0;
        this.f26860J = 0;
        this.f26863N = false;
        this.f26865P = 0;
        this.f26866Q = 0;
        this.f26870U = false;
        this.f26872W = 4;
        this.f26873X = 6;
        this.f26874Y = 4;
        this.f26875Z = 4;
        this.f26876aa = false;
        this.f26852B = jSONObject.optString("iurl");
        JSONObject optJSONObject = jSONObject.optJSONObject("icon");
        if (optJSONObject != null) {
            this.f26853C = new C9175i(optJSONObject);
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("images");
        if (optJSONArray != null) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i2);
                if (optJSONObject2 != null) {
                    arrayList.add(new C9175i(optJSONObject2));
                }
            }
            C9175i[] c9175iArr = new C9175i[arrayList.size()];
            this.f26854D = c9175iArr;
            this.f26854D = (InterfaceC9018n.a[]) arrayList.toArray(c9175iArr);
        }
        JSONObject optJSONObject3 = jSONObject.optJSONObject("video");
        if (optJSONObject3 != null) {
            this.f26855E = new C9183q(optJSONObject3);
        }
        this.f26858H = new C9176j(jSONObject);
        JSONObject optJSONObject4 = jSONObject.optJSONObject("ad_play_cfg");
        if (optJSONObject4 != null) {
            this.f26859I = new C9184r(optJSONObject4);
        }
        this.f26856F = jSONObject.optInt("immersive_ad_type", 0);
        try {
            if (1 == this.f26768A) {
                List<InterfaceC9007c> list = this.f26793a;
                if (!C9126k.m30750a((Collection) list)) {
                    InterfaceC9000j interfaceC9000j = this.f26817y;
                    if (interfaceC9000j == null || interfaceC9000j.mo30028a("multi_ads.multi_ads_type") != 1) {
                        this.f26857G = 1;
                    } else {
                        this.f26857G = 2;
                    }
                    for (InterfaceC9007c interfaceC9007c : list) {
                        if (interfaceC9007c instanceof C9178l) {
                            ((C9178l) interfaceC9007c).f26857G = this.f26857G;
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        this.f26877ab = this.f26804l + "_" + this.f26795c + "_" + f26851K.addAndGet(1);
    }

    /* renamed from: aR */
    private C9285b m30901aR() {
        C9299p c9299p = this.f26861L;
        if (c9299p != null) {
            return c9299p.f27557n;
        }
        return null;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: a */
    public final void mo30170a(Pair<Bitmap, Integer> pair) {
        this.f26871V = pair;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: a */
    public final void mo30171a(String str) {
        if (this.f26857G == 2) {
            this.f26857G = 3;
            List<InterfaceC9007c> list = this.f26793a;
            if (!C9126k.m30750a((Collection) list)) {
                for (InterfaceC9007c interfaceC9007c : list) {
                    if (interfaceC9007c instanceof C9178l) {
                        ((C9178l) interfaceC9007c).f26857G = this.f26857G;
                    }
                }
            }
        }
        if (this.f26878ac == null) {
            this.f26878ac = str;
            return;
        }
        this.f26878ac += "," + str;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: a */
    public final void mo30172a(C9017m c9017m) {
        this.f26862M = c9017m;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: a */
    public final void mo30173a(C9269a.a aVar) {
        this.f26868S = aVar;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: a */
    public final void mo30174a(C9299p c9299p) {
        this.f26861L = c9299p;
        if (c9299p != null && C9132q.m30792b(c9299p.f27556m)) {
            mo30080K().mo30132a(this.f26861L.f27556m);
        }
        this.f26859I.mo30233a(mo30178aD());
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: aA */
    public final boolean mo30175aA() {
        return this.f26800h == 2;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: aB */
    public final String mo30176aB() {
        InterfaceC9018n.a aVar;
        InterfaceC9018n.a[] aVarArr = this.f26854D;
        if (aVarArr == null || aVarArr.length <= 0 || (aVar = aVarArr[0]) == null) {
            return null;
        }
        return aVar.mo30226a();
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: aC */
    public final String mo30177aC() {
        Pair pair;
        if (!mo30211av()) {
            this.f26860J = 0;
            return mo30215az();
        }
        C9335d m31521b = C9330a.m31513a().m31521b();
        String mo30207ar = mo30207ar();
        String m30516b = C9077j.m30516b();
        String mo30213ax = mo30213ax();
        File file = new File(m30516b, mo30213ax);
        if (file.exists()) {
            pair = new Pair(Uri.fromFile(file).toString(), 1);
        } else if (m31521b.f27813d.m31541a()) {
            StringBuilder sb = new StringBuilder(mo30207ar);
            if (mo30207ar.contains("?")) {
                sb.append(C7198a.i.f17665c);
            } else {
                sb.append("?");
            }
            sb.append("path=");
            sb.append(m30516b);
            sb.append("&name=");
            sb.append(mo30213ax);
            pair = new Pair(String.format(Locale.US, "http://%s:%d/%s", "127.0.0.1", Integer.valueOf(m31521b.f27812c), C9132q.m30796f(sb.toString())), 2);
        } else {
            pair = new Pair(mo30207ar, 3);
        }
        this.f26860J = ((Integer) pair.second).intValue();
        return (String) pair.first;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: aD */
    public final long mo30178aD() {
        C9299p c9299p = this.f26861L;
        if (c9299p != null) {
            return c9299p.f27562s;
        }
        return 0L;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: aE */
    public final C9017m mo30179aE() {
        return this.f26862M;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: aF */
    public final boolean mo30180aF() {
        return this.f26863N;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: aG */
    public final void mo30181aG() {
        this.f26863N = true;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: aH */
    public final String mo30182aH() {
        String mo30176aB;
        if (!C9132q.m30789a((CharSequence) this.f26864O)) {
            return this.f26864O;
        }
        if (mo30175aA()) {
            C9285b m30901aR = m30901aR();
            if (m30901aR != null) {
                this.f26864O = m30901aR.f27498d;
            }
            if (!C9132q.m30789a((CharSequence) this.f26864O)) {
                return this.f26864O;
            }
            mo30176aB = mo30207ar();
        } else {
            mo30176aB = mo30176aB();
        }
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(MimeTypeMap.getFileExtensionFromUrl(mo30176aB));
        this.f26864O = mimeTypeFromExtension;
        return mimeTypeFromExtension;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: aI */
    public final boolean mo30183aI() {
        return this.f26876aa;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: aJ */
    public final void mo30184aJ() {
        this.f26876aa = true;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: aK */
    public final boolean mo30185aK() {
        return this.f26870U;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: aL */
    public final void mo30186aL() {
        this.f26870U = true;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: aM */
    public final Pair<Bitmap, Integer> mo30187aM() {
        return this.f26871V;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: aN */
    public final int mo30188aN() {
        return this.f26872W;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: aO */
    public final int mo30189aO() {
        return this.f26873X;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: aP */
    public final int mo30190aP() {
        return this.f26874Y;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: aQ */
    public final int mo30191aQ() {
        return this.f26875Z;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: ac */
    public final InterfaceC9018n.a mo30192ac() {
        return this.f26853C;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: ad */
    public final InterfaceC9018n.c mo30193ad() {
        return this.f26855E;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: ae */
    public final String mo30194ae() {
        return this.f26852B;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: af */
    public final InterfaceC9018n.b mo30195af() {
        return this.f26858H;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: ag */
    public final InterfaceC9018n.d mo30196ag() {
        return this.f26859I;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: ah */
    public final int mo30197ah() {
        return this.f26865P;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: ai */
    public final int mo30198ai() {
        return this.f26866Q;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: aj */
    public final long mo30199aj() {
        return this.f26867R;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: ak */
    public final C9269a.a mo30200ak() {
        return this.f26868S;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: al */
    public final C9269a.a mo30201al() {
        return this.f26869T;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: am */
    public final boolean mo30202am() {
        C9269a.a aVar = this.f26869T;
        return aVar != null && aVar.m31273a();
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: an */
    public final boolean mo30203an() {
        C9269a.a aVar = this.f26868S;
        return aVar != null && aVar.m31273a();
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: ao */
    public final int mo30204ao() {
        return this.f26857G;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: ap */
    public final String mo30205ap() {
        return this.f26878ac;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: aq */
    public final String mo30206aq() {
        return !TextUtils.isEmpty(this.f26877ab) ? this.f26877ab : String.valueOf(this.f26802j);
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: ar */
    public final String mo30207ar() {
        C9285b m30901aR = m30901aR();
        if (m30901aR != null) {
            return m30901aR.f27497c;
        }
        return null;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: as */
    public final long mo30208as() {
        InterfaceC9018n.d dVar = this.f26859I;
        if (dVar != null) {
            return dVar.mo30232a();
        }
        return 0L;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: at */
    public final int mo30209at() {
        return this.f26860J;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: au */
    public final String mo30210au() {
        C9285b m30901aR = m30901aR();
        String str = m30901aR != null ? m30901aR.f27499e : null;
        if (C9132q.m30792b(str)) {
            return str;
        }
        C9299p c9299p = this.f26861L;
        if (c9299p != null) {
            return c9299p.f27558o;
        }
        return null;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: av */
    public final boolean mo30211av() {
        InterfaceC9018n.d dVar = this.f26859I;
        if (dVar != null && dVar.mo30235b() && dVar.mo30236c() < 100) {
            C9285b m30901aR = m30901aR();
            if (m30901aR != null ? MimeTypes.VIDEO_MP4.equals(m30901aR.f27498d) : false) {
                return true;
            }
        }
        return false;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: aw */
    public final String mo30212aw() {
        return mo30207ar();
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: ax */
    public final String mo30213ax() {
        String mo30210au = mo30210au();
        if (!C9132q.m30789a((CharSequence) mo30210au)) {
            return mo30210au;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(hashCode());
        return sb.toString();
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: ay */
    public final String mo30214ay() {
        return C9077j.m30516b();
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: az */
    public final String mo30215az() {
        return C9077j.m30516b() + File.separator + mo30213ax();
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: b */
    public final void mo30216b(long j2) {
        this.f26867R = j2;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: b */
    public final void mo30217b(String str) {
        if (C9132q.m30789a((CharSequence) str)) {
            return;
        }
        this.f26864O = str;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: b */
    public final void mo30218b(C9269a.a aVar) {
        this.f26869T = aVar;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: c */
    public final boolean mo30219c(long j2) {
        InterfaceC9018n.d dVar = this.f26859I;
        return j2 >= ((long) (dVar != null ? dVar.mo30236c() : 50));
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: d */
    public final void mo30220d(int i2) {
        this.f26865P = i2;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: e */
    public final void mo30221e(int i2) {
        this.f26866Q = i2;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: f */
    public final void mo30222f(int i2) {
        this.f26872W = i2;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: g */
    public final void mo30223g(int i2) {
        this.f26873X = i2;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: h */
    public final void mo30224h(int i2) {
        this.f26874Y = i2;
    }

    @Override // sg.bigo.ads.api.core.InterfaceC9018n
    /* renamed from: i */
    public final void mo30225i(int i2) {
        this.f26875Z = i2;
    }

    @Override // sg.bigo.ads.controller.p484c.C9168b, sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: p */
    public final String mo30118p() {
        C9299p c9299p = this.f26861L;
        return (c9299p == null || !C9132q.m30792b(c9299p.f27559p)) ? super.mo30118p() : this.f26861L.f27559p;
    }

    @Override // sg.bigo.ads.controller.p484c.C9168b, sg.bigo.ads.api.core.InterfaceC9007c
    /* renamed from: q */
    public final String mo30119q() {
        C9299p c9299p = this.f26861L;
        return (c9299p == null || !C9132q.m30792b(c9299p.f27560q)) ? super.mo30119q() : this.f26861L.f27560q;
    }
}
