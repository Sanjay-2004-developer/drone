package sg.bigo.ads.core.p502e.p503a;

import android.text.TextUtils;
import com.ironsource.environment.globaldata.C6894a;
import com.ironsource.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.HashMap;
import java.util.Map;
import kotlin.text.Typography;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.objectweb.asm.signature.SignatureVisitor;
import sg.bigo.ads.common.InterfaceC9053e;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9133r;

/* renamed from: sg.bigo.ads.core.e.a.d */
/* loaded from: classes4.dex */
public final class C9264d {

    /* renamed from: a */
    int f27430a;

    /* renamed from: b */
    String f27431b;

    /* renamed from: c */
    JSONObject f27432c;

    /* renamed from: d */
    private String f27433d;

    /* renamed from: e */
    private String f27434e;

    /* renamed from: f */
    private String[] f27435f;

    /* renamed from: g */
    private String[] f27436g;

    /* renamed from: h */
    private String f27437h;

    /* renamed from: i */
    private int f27438i;

    /* renamed from: j */
    private final Map<String, String> f27439j;

    /* renamed from: k */
    private InterfaceC9053e f27440k;

    C9264d(JSONObject jSONObject) {
        this(jSONObject, null);
    }

    public C9264d(JSONObject jSONObject, InterfaceC9053e interfaceC9053e) {
        this.f27440k = interfaceC9053e;
        this.f27432c = jSONObject;
        this.f27439j = new HashMap();
        this.f27430a = jSONObject.optInt("type", 0);
        this.f27433d = jSONObject.optString("value", "");
        this.f27431b = jSONObject.optString("name", "");
        this.f27434e = jSONObject.optString("uuid", "");
        this.f27438i = jSONObject.optInt("expired");
        JSONArray optJSONArray = jSONObject.optJSONArray("reg");
        if (optJSONArray != null) {
            this.f27435f = new String[optJSONArray.length()];
            this.f27436g = new String[optJSONArray.length()];
            m31228a(optJSONArray);
        }
        this.f27437h = jSONObject.optString("real_url");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    private String m31227a(String str) {
        char c2;
        long m30798a;
        int mo30408d;
        switch (str.hashCode()) {
            case -2138759690:
                if (str.equals("regist_time")) {
                    c2 = '/';
                    break;
                }
                c2 = 65535;
                break;
            case -2076227591:
                if (str.equals("timezone")) {
                    c2 = 21;
                    break;
                }
                c2 = 65535;
                break;
            case -1795462070:
                if (str.equals("express_id")) {
                    c2 = '!';
                    break;
                }
                c2 = 65535;
                break;
            case -1600030548:
                if (str.equals("resolution")) {
                    c2 = 17;
                    break;
                }
                c2 = 65535;
                break;
            case -1273393189:
                if (str.equals("sec_price")) {
                    c2 = Typography.dollar;
                    break;
                }
                c2 = 65535;
                break;
            case -1229750878:
                if (str.equals("sec_bidder")) {
                    c2 = '%';
                    break;
                }
                c2 = 65535;
                break;
            case -1182905495:
                if (str.equals("os_lang")) {
                    c2 = '\r';
                    break;
                }
                c2 = 65535;
                break;
            case -1174888717:
                if (str.equals("gps_adid")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case -1007979832:
                if (str.equals("os_ver")) {
                    c2 = '\f';
                    break;
                }
                c2 = 65535;
                break;
            case -986522696:
                if (str.equals("pkg_ch")) {
                    c2 = '\n';
                    break;
                }
                c2 = 65535;
                break;
            case -986522112:
                if (str.equals("pkg_vc")) {
                    c2 = '\t';
                    break;
                }
                c2 = 65535;
                break;
            case -934795532:
                if (str.equals(TtmlNode.TAG_REGION)) {
                    c2 = '.';
                    break;
                }
                c2 = 65535;
                break;
            case -906980142:
                if (str.equals("sdk_vc")) {
                    c2 = 23;
                    break;
                }
                c2 = 65535;
                break;
            case -820075192:
                if (str.equals("vendor")) {
                    c2 = 14;
                    break;
                }
                c2 = 65535;
                break;
            case -793620671:
                if (str.equals(MBridgeConstans.APP_KEY)) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            case -777008198:
                if (str.equals("click_prop")) {
                    c2 = ' ';
                    break;
                }
                c2 = 65535;
                break;
            case -693230854:
                if (str.equals("first_price")) {
                    c2 = Typography.amp;
                    break;
                }
                c2 = 65535;
                break;
            case -613897138:
                if (str.equals("support_om")) {
                    c2 = 30;
                    break;
                }
                c2 = 65535;
                break;
            case -517414224:
                if (str.equals("pkg_ver")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case -424587677:
                if (str.equals("first_bidder")) {
                    c2 = '\'';
                    break;
                }
                c2 = 65535;
                break;
            case 3556:
                if (str.equals("os")) {
                    c2 = 11;
                    break;
                }
                c2 = 65535;
                break;
            case 99677:
                if (str.equals("dpi")) {
                    c2 = 18;
                    break;
                }
                c2 = 65535;
                break;
            case 104582:
                if (str.equals("isp")) {
                    c2 = 16;
                    break;
                }
                c2 = 65535;
                break;
            case 106905:
                if (str.equals("lan")) {
                    c2 = 19;
                    break;
                }
                c2 = 65535;
                break;
            case 106911:
                if (str.equals(C6894a.f14679p)) {
                    c2 = 27;
                    break;
                }
                c2 = 65535;
                break;
            case 107301:
                if (str.equals("lng")) {
                    c2 = 28;
                    break;
                }
                c2 = 65535;
                break;
            case 107855:
                if (str.equals("mac")) {
                    c2 = AbstractJsonLexerKt.COMMA;
                    break;
                }
                c2 = 65535;
                break;
            case 108957:
                if (str.equals("net")) {
                    c2 = 20;
                    break;
                }
                c2 = 65535;
                break;
            case 115792:
                if (str.equals("uid")) {
                    c2 = '1';
                    break;
                }
                c2 = 65535;
                break;
            case 3053931:
                if (str.equals("city")) {
                    c2 = 26;
                    break;
                }
                c2 = 65535;
                break;
            case 3165045:
                if (str.equals(C6894a.f14692v0)) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 3184265:
                if (str.equals("guid")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 3197719:
                if (str.equals("hdid")) {
                    c2 = SignatureVisitor.SUPER;
                    break;
                }
                c2 = 65535;
                break;
            case 3236040:
                if (str.equals("imei")) {
                    c2 = '*';
                    break;
                }
                c2 = 65535;
                break;
            case 3236474:
                if (str.equals("imsi")) {
                    c2 = SignatureVisitor.EXTENDS;
                    break;
                }
                c2 = 65535;
                break;
            case 25209764:
                if (str.equals("device_id")) {
                    c2 = '2';
                    break;
                }
                c2 = 65535;
                break;
            case 55126294:
                if (str.equals("timestamp")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 92714869:
                if (str.equals("af_id")) {
                    c2 = 29;
                    break;
                }
                c2 = 65535;
                break;
            case 104069929:
                if (str.equals("model")) {
                    c2 = 15;
                    break;
                }
                c2 = 65535;
                break;
            case 109757585:
                if (str.equals("state")) {
                    c2 = 25;
                    break;
                }
                c2 = 65535;
                break;
            case 440309782:
                if (str.equals("advertising_id")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 530453763:
                if (str.equals("click_module")) {
                    c2 = '#';
                    break;
                }
                c2 = 65535;
                break;
            case 702731954:
                if (str.equals("click_source")) {
                    c2 = '\"';
                    break;
                }
                c2 = 65535;
                break;
            case 957831062:
                if (str.equals(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY)) {
                    c2 = 24;
                    break;
                }
                c2 = 65535;
                break;
            case 1139786014:
                if (str.equals("pkg_name")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case 1139954915:
                if (str.equals("pkg_sver")) {
                    c2 = ')';
                    break;
                }
                c2 = 65535;
                break;
            case 1505024451:
                if (str.equals("local_timestamp_ms")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 1583758243:
                if (str.equals("action_type")) {
                    c2 = 31;
                    break;
                }
                c2 = 65535;
                break;
            case 1793985248:
                if (str.equals("loss_reason")) {
                    c2 = '(';
                    break;
                }
                c2 = 65535;
                break;
            case 1845546289:
                if (str.equals("new_uid")) {
                    c2 = '0';
                    break;
                }
                c2 = 65535;
                break;
            case 1948386846:
                if (str.equals("sdk_ver")) {
                    c2 = 22;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
                m30798a = C9133r.m30798a();
                return String.valueOf(m30798a);
            case 1:
                m30798a = System.currentTimeMillis();
                return String.valueOf(m30798a);
            case 2:
                return this.f27440k.mo30380E();
            case 3:
            case 4:
            case 5:
                return this.f27440k.mo30378C();
            case 6:
                return this.f27440k.mo30402a();
            case 7:
                return this.f27440k.mo30406b();
            case '\b':
                return String.valueOf(this.f27440k.mo30407c());
            case '\t':
                mo30408d = this.f27440k.mo30408d();
                break;
            case '\n':
                return this.f27440k.mo30409e();
            case 11:
                return this.f27440k.mo30413i();
            case '\f':
                return this.f27440k.mo30414j();
            case '\r':
            case 19:
                return this.f27440k.mo30415k();
            case 14:
                return this.f27440k.mo30416l();
            case 15:
                return this.f27440k.mo30417m();
            case 16:
                return this.f27440k.mo30418n();
            case 17:
                return this.f27440k.mo30419o();
            case 18:
                mo30408d = this.f27440k.mo30420p();
                break;
            case 20:
                return this.f27440k.mo30421q();
            case 21:
                return this.f27440k.mo30422r();
            case 22:
                return this.f27440k.mo30376A();
            case 23:
                return "40102";
            case 24:
                return this.f27440k.mo30426v();
            case 25:
                return this.f27440k.mo30429y();
            case 26:
                return this.f27440k.mo30430z();
            case 27:
                mo30408d = this.f27440k.mo30424t();
                break;
            case 28:
                mo30408d = this.f27440k.mo30425u();
                break;
            case 29:
                return this.f27440k.mo30379D();
            case 30:
                return "1";
            case 31:
            case ' ':
            case '!':
            case '\"':
            case '#':
            case '$':
            case '%':
            case '&':
            case '\'':
            case '(':
                return this.f27439j.containsKey(str) ? this.f27439j.get(str) : "";
            default:
                return "";
        }
        return String.valueOf(mo30408d);
    }

    /* renamed from: a */
    private void m31228a(JSONArray jSONArray) {
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            if (jSONArray.optJSONObject(i2) != null) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                this.f27435f[i2] = optJSONObject.optString("token", "");
                this.f27436g[i2] = optJSONObject.optString("value", "");
            }
        }
    }

    /* renamed from: f */
    private String m31229f() {
        if (TextUtils.isEmpty(this.f27433d) || TextUtils.isEmpty(this.f27431b)) {
            return "";
        }
        String trim = this.f27433d.trim();
        if (this.f27435f != null && this.f27436g != null && this.f27440k != null) {
            for (int i2 = 0; i2 < this.f27435f.length; i2++) {
                String m31227a = m31227a(this.f27436g[i2]);
                String str = this.f27435f[i2];
                if (m31227a == null) {
                    m31227a = "";
                }
                trim = trim.replace(str, m31227a);
            }
        }
        return trim;
    }

    /* renamed from: a */
    public final void m31230a(String str, String str2) {
        this.f27439j.put(str, str2);
    }

    /* renamed from: a */
    public final boolean m31231a() {
        return "bigo_tracker".equals(this.f27434e);
    }

    /* renamed from: b */
    public final boolean m31232b() {
        return this.f27438i != 0 && C9133r.m30798a() / 1000 > ((long) this.f27438i);
    }

    /* renamed from: c */
    public final boolean m31233c() {
        return this.f27430a == 0;
    }

    /* renamed from: d */
    public final String m31234d() {
        if (TextUtils.isEmpty(this.f27437h)) {
            m31235e();
            C9080a.m30531a(0, 3, "ThirdTrack", "getRealUrl url = " + this.f27437h);
        }
        return this.f27437h;
    }

    /* renamed from: e */
    public final void m31235e() {
        this.f27437h = m31229f();
        C9080a.m30531a(0, 3, "ThirdTrack", "updateRealUrl url = " + this.f27437h);
        JSONObject jSONObject = this.f27432c;
        if (jSONObject != null) {
            try {
                jSONObject.putOpt("real_url", this.f27437h);
            } catch (JSONException unused) {
            }
        }
    }

    public final String toString() {
        return "type=" + this.f27430a + ",name=" + this.f27431b + ",url=" + this.f27437h;
    }
}
