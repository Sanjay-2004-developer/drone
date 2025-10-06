package sg.bigo.ads.controller.a;

import android.content.Context;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.ValueCallback;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.utils.k;
import sg.bigo.ads.common.utils.t;

/* loaded from: classes4.dex */
public final class a extends sg.bigo.ads.common.c {

    /* renamed from: a, reason: collision with root package name */
    boolean f18770a;

    /* renamed from: e, reason: collision with root package name */
    boolean f18771e;

    /* renamed from: f, reason: collision with root package name */
    String f18772f;

    /* renamed from: g, reason: collision with root package name */
    final sg.bigo.ads.controller.a.a.c f18773g;

    /* renamed from: h, reason: collision with root package name */
    final sg.bigo.ads.controller.a.a.b f18774h;

    /* renamed from: i, reason: collision with root package name */
    final sg.bigo.ads.controller.a.a.b f18775i;

    /* renamed from: j, reason: collision with root package name */
    final sg.bigo.ads.controller.a.a.f f18776j;

    /* renamed from: k, reason: collision with root package name */
    final sg.bigo.ads.controller.a.a.e f18777k;

    /* renamed from: l, reason: collision with root package name */
    public final sg.bigo.ads.controller.a.a.h f18778l;

    /* renamed from: m, reason: collision with root package name */
    public final sg.bigo.ads.controller.a.a.d f18779m;

    /* renamed from: n, reason: collision with root package name */
    private int f18780n;

    public a(Context context) {
        super(context);
        t.a();
        this.f18773g = new sg.bigo.ads.controller.a.a.c("api.inmense.site");
        t.a();
        this.f18774h = new sg.bigo.ads.controller.a.a.b("api.kickoffo.site", "");
        t.a();
        t.a();
        this.f18775i = new sg.bigo.ads.controller.a.a.b("api.dollphoin.site", "api.zmqdez.ru");
        this.f18776j = new sg.bigo.ads.controller.a.a.f();
        this.f18777k = new sg.bigo.ads.controller.a.a.e();
        this.f18778l = new sg.bigo.ads.controller.a.a.h();
        this.f18779m = new sg.bigo.ads.controller.a.a.d();
        this.f18772f = "SDK";
    }

    private static JSONObject a(JSONObject jSONObject) {
        return jSONObject != null ? jSONObject : new JSONObject();
    }

    @Override // sg.bigo.ads.common.c
    public final String a() {
        return "bigoad_antiban_config.dat";
    }

    public final g a(String str, String str2, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return g.a("", false, 4003, "config content is empty");
        }
        String trim = str.trim();
        boolean startsWith = trim.startsWith("{");
        final ArrayList arrayList = new ArrayList();
        if (!startsWith) {
            String a2 = sg.bigo.ads.controller.e.a.a(trim, "FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F", new ValueCallback<Exception>() { // from class: sg.bigo.ads.controller.a.a.1
                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Exception exc) {
                    Exception exc2 = exc;
                    if (exc2 != null) {
                        arrayList.add(exc2);
                    }
                }
            });
            if (TextUtils.isEmpty(a2)) {
                sg.bigo.ads.common.k.a.a(0, "AntiBanUtils", "decrypt error, decrypted content is empty.");
                trim = null;
            } else {
                sg.bigo.ads.common.k.a.a(0, 3, "AntiBanUtils", "decrypt, cryptStr=" + trim + ", hexStringSecKey=FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F, decryptStr=" + a2);
                trim = a2;
            }
        }
        String str3 = trim;
        if (!k.a((Collection) arrayList)) {
            this.f18771e = true;
            return g.a(str3, startsWith, 4004, Log.getStackTraceString((Throwable) arrayList.get(0)));
        }
        try {
            JSONObject jSONObject = new JSONObject(str3);
            int optInt = jSONObject.optInt("version", 0);
            if (optInt <= this.f18780n) {
                return new g(str3, false, startsWith, 0, "local config version is " + this.f18780n + ", remote version is " + optInt);
            }
            this.f18780n = optInt;
            this.f18770a = startsWith;
            this.f18772f = str2;
            this.f18773g.a(a(jSONObject.optJSONObject("cfg_svr")));
            this.f18774h.a(a(jSONObject.optJSONObject("report_svr")));
            this.f18775i.a(a(jSONObject.optJSONObject("ad_svr")));
            this.f18776j.a(a(jSONObject.optJSONObject("third_pay_svr")));
            this.f18777k.a(a(jSONObject.optJSONObject("third_free_svr")));
            sg.bigo.ads.controller.a.a.h hVar = this.f18778l;
            JSONObject a3 = a(jSONObject.optJSONObject("uri_opt_timeout"));
            synchronized (hVar) {
                hVar.f18836a = a3.optLong("getsdkconfig", 0L) * 1000;
                hVar.f18837b = a3.optLong("getuniad", 0L) * 1000;
                hVar.f18838c = a3.optLong("unicallback", 0L) * 1000;
                hVar.f18839d = a3.optLong("getuniconfig", 0L) * 1000;
                hVar.f18840e = a3.optLong("reportunibaina", 0L) * 1000;
            }
            sg.bigo.ads.controller.a.a.d dVar = this.f18779m;
            JSONObject a4 = a(jSONObject.optJSONObject("req_pool_size"));
            synchronized (dVar) {
                dVar.f18807a = a4.optInt("sdk_config", 3);
                dVar.f18808b = a4.optInt("report", 2);
                dVar.f18809c = a4.optInt("config_ad", 12);
                dVar.f18810d = a4.optInt("callback", 3);
                dVar.f18811e = a4.optInt("vast_wrapper", 3);
                dVar.f18812f = a4.optInt("tracker", 10);
                dVar.f18813g = a4.optInt("creative", 5);
            }
            if (!k.a(map)) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    a(entry.getKey(), entry.getValue());
                }
            }
            return new g(str3, startsWith);
        } catch (JSONException e2) {
            return g.a(str3, startsWith, IronSourceConstants.NT_INSTANCE_LOAD_SUCCESS, Log.getStackTraceString(e2));
        }
    }

    @Override // sg.bigo.ads.common.d
    public final void a(Parcel parcel) {
        parcel.writeInt(4);
        parcel.writeInt(this.f18780n);
        sg.bigo.ads.common.i.a(parcel, this.f18770a);
        sg.bigo.ads.common.i.a(parcel, this.f18771e);
        parcel.writeString(this.f18772f);
        sg.bigo.ads.common.i.a(parcel, this.f18773g);
        sg.bigo.ads.common.i.a(parcel, this.f18774h);
        sg.bigo.ads.common.i.a(parcel, this.f18775i);
        sg.bigo.ads.common.i.a(parcel, this.f18776j);
        sg.bigo.ads.common.i.a(parcel, this.f18777k);
        sg.bigo.ads.common.i.a(parcel, this.f18778l);
        sg.bigo.ads.common.i.a(parcel, this.f18779m);
    }

    public final boolean a(String str, String str2) {
        return this.f18775i.a(str, str2) | this.f18773g.a(str, str2) | false | this.f18774h.a(str, str2);
    }

    @Override // sg.bigo.ads.common.c
    public final String b() {
        return "AntiBanConfig";
    }

    @Override // sg.bigo.ads.common.d
    public final void b(Parcel parcel) {
        if (sg.bigo.ads.common.i.a(parcel, 4) < 4) {
            return;
        }
        this.f18780n = sg.bigo.ads.common.i.a(parcel, 0);
        this.f18770a = sg.bigo.ads.common.i.b(parcel, false);
        this.f18771e = sg.bigo.ads.common.i.b(parcel, false);
        this.f18772f = sg.bigo.ads.common.i.a(parcel, "SDK");
        sg.bigo.ads.common.i.b(parcel, this.f18773g);
        sg.bigo.ads.common.i.b(parcel, this.f18774h);
        sg.bigo.ads.common.i.b(parcel, this.f18775i);
        sg.bigo.ads.common.i.b(parcel, this.f18776j);
        sg.bigo.ads.common.i.b(parcel, this.f18777k);
        sg.bigo.ads.common.i.b(parcel, this.f18778l);
        sg.bigo.ads.common.i.b(parcel, this.f18779m);
    }

    @Override // sg.bigo.ads.common.c
    public final void o() {
        super.o();
        if (this.f18357d) {
            try {
                new File(sg.bigo.ads.common.j.a(), "bigoad_antiban.dat").deleteOnExit();
                new File(sg.bigo.ads.common.j.a(), "bigoad_api_antiban.dat").deleteOnExit();
            } catch (Exception unused) {
            }
        }
    }

    public final String toString() {
        return super.toString();
    }
}
