package sg.bigo.ads.core.e.a;

import android.text.TextUtils;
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
import sg.bigo.ads.common.utils.r;

/* loaded from: classes4.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    int f19566a;

    /* renamed from: b, reason: collision with root package name */
    String f19567b;

    /* renamed from: c, reason: collision with root package name */
    JSONObject f19568c;

    /* renamed from: d, reason: collision with root package name */
    private String f19569d;

    /* renamed from: e, reason: collision with root package name */
    private String f19570e;

    /* renamed from: f, reason: collision with root package name */
    private String[] f19571f;

    /* renamed from: g, reason: collision with root package name */
    private String[] f19572g;

    /* renamed from: h, reason: collision with root package name */
    private String f19573h;

    /* renamed from: i, reason: collision with root package name */
    private int f19574i;

    /* renamed from: j, reason: collision with root package name */
    private final Map<String, String> f19575j;

    /* renamed from: k, reason: collision with root package name */
    private sg.bigo.ads.common.e f19576k;

    d(JSONObject jSONObject) {
        this(jSONObject, null);
    }

    public d(JSONObject jSONObject, sg.bigo.ads.common.e eVar) {
        this.f19576k = eVar;
        this.f19568c = jSONObject;
        this.f19575j = new HashMap();
        this.f19566a = jSONObject.optInt("type", 0);
        this.f19569d = jSONObject.optString("value", "");
        this.f19567b = jSONObject.optString("name", "");
        this.f19570e = jSONObject.optString("uuid", "");
        this.f19574i = jSONObject.optInt("expired");
        JSONArray optJSONArray = jSONObject.optJSONArray("reg");
        if (optJSONArray != null) {
            this.f19571f = new String[optJSONArray.length()];
            this.f19572g = new String[optJSONArray.length()];
            a(optJSONArray);
        }
        this.f19573h = jSONObject.optString("real_url");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private String a(String str) {
        char c2;
        long a2;
        int d2;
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
                if (str.equals(com.ironsource.environment.globaldata.a.f8921p)) {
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
                if (str.equals(com.ironsource.environment.globaldata.a.v0)) {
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
                a2 = r.a();
                return String.valueOf(a2);
            case 1:
                a2 = System.currentTimeMillis();
                return String.valueOf(a2);
            case 2:
                return this.f19576k.E();
            case 3:
            case 4:
            case 5:
                return this.f19576k.C();
            case 6:
                return this.f19576k.a();
            case 7:
                return this.f19576k.b();
            case '\b':
                return String.valueOf(this.f19576k.c());
            case '\t':
                d2 = this.f19576k.d();
                break;
            case '\n':
                return this.f19576k.e();
            case 11:
                return this.f19576k.i();
            case '\f':
                return this.f19576k.j();
            case '\r':
            case 19:
                return this.f19576k.k();
            case 14:
                return this.f19576k.l();
            case 15:
                return this.f19576k.m();
            case 16:
                return this.f19576k.n();
            case 17:
                return this.f19576k.o();
            case 18:
                d2 = this.f19576k.p();
                break;
            case 20:
                return this.f19576k.q();
            case 21:
                return this.f19576k.r();
            case 22:
                return this.f19576k.A();
            case 23:
                return "40102";
            case 24:
                return this.f19576k.v();
            case 25:
                return this.f19576k.y();
            case 26:
                return this.f19576k.z();
            case 27:
                d2 = this.f19576k.t();
                break;
            case 28:
                d2 = this.f19576k.u();
                break;
            case 29:
                return this.f19576k.D();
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
                return this.f19575j.containsKey(str) ? this.f19575j.get(str) : "";
            default:
                return "";
        }
        return String.valueOf(d2);
    }

    private void a(JSONArray jSONArray) {
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            if (jSONArray.optJSONObject(i2) != null) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i2);
                this.f19571f[i2] = optJSONObject.optString("token", "");
                this.f19572g[i2] = optJSONObject.optString("value", "");
            }
        }
    }

    private String f() {
        if (TextUtils.isEmpty(this.f19569d) || TextUtils.isEmpty(this.f19567b)) {
            return "";
        }
        String trim = this.f19569d.trim();
        if (this.f19571f != null && this.f19572g != null && this.f19576k != null) {
            for (int i2 = 0; i2 < this.f19571f.length; i2++) {
                String a2 = a(this.f19572g[i2]);
                String str = this.f19571f[i2];
                if (a2 == null) {
                    a2 = "";
                }
                trim = trim.replace(str, a2);
            }
        }
        return trim;
    }

    public final void a(String str, String str2) {
        this.f19575j.put(str, str2);
    }

    public final boolean a() {
        return "bigo_tracker".equals(this.f19570e);
    }

    public final boolean b() {
        return this.f19574i != 0 && r.a() / 1000 > ((long) this.f19574i);
    }

    public final boolean c() {
        return this.f19566a == 0;
    }

    public final String d() {
        if (TextUtils.isEmpty(this.f19573h)) {
            e();
            sg.bigo.ads.common.k.a.a(0, 3, "ThirdTrack", "getRealUrl url = " + this.f19573h);
        }
        return this.f19573h;
    }

    public final void e() {
        this.f19573h = f();
        sg.bigo.ads.common.k.a.a(0, 3, "ThirdTrack", "updateRealUrl url = " + this.f19573h);
        JSONObject jSONObject = this.f19568c;
        if (jSONObject != null) {
            try {
                jSONObject.putOpt("real_url", this.f19573h);
            } catch (JSONException unused) {
            }
        }
    }

    public final String toString() {
        return "type=" + this.f19566a + ",name=" + this.f19567b + ",url=" + this.f19573h;
    }
}
