package sg.bigo.ads.controller.p481a;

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
import sg.bigo.ads.common.AbstractC9028c;
import sg.bigo.ads.common.C9075i;
import sg.bigo.ads.common.C9077j;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.utils.C9126k;
import sg.bigo.ads.common.utils.C9135t;
import sg.bigo.ads.controller.p481a.p482a.C9141b;
import sg.bigo.ads.controller.p481a.p482a.C9142c;
import sg.bigo.ads.controller.p481a.p482a.C9143d;
import sg.bigo.ads.controller.p481a.p482a.C9144e;
import sg.bigo.ads.controller.p481a.p482a.C9145f;
import sg.bigo.ads.controller.p481a.p482a.C9147h;
import sg.bigo.ads.controller.p486e.C9192a;

/* renamed from: sg.bigo.ads.controller.a.a */
/* loaded from: classes4.dex */
public final class C9139a extends AbstractC9028c {

    /* renamed from: a */
    boolean f26542a;

    /* renamed from: e */
    boolean f26543e;

    /* renamed from: f */
    String f26544f;

    /* renamed from: g */
    final C9142c f26545g;

    /* renamed from: h */
    final C9141b f26546h;

    /* renamed from: i */
    final C9141b f26547i;

    /* renamed from: j */
    final C9145f f26548j;

    /* renamed from: k */
    final C9144e f26549k;

    /* renamed from: l */
    public final C9147h f26550l;

    /* renamed from: m */
    public final C9143d f26551m;

    /* renamed from: n */
    private int f26552n;

    public C9139a(Context context) {
        super(context);
        C9135t.m30806a();
        this.f26545g = new C9142c("api.inmense.site");
        C9135t.m30806a();
        this.f26546h = new C9141b("api.kickoffo.site", "");
        C9135t.m30806a();
        C9135t.m30806a();
        this.f26547i = new C9141b("api.dollphoin.site", "api.zmqdez.ru");
        this.f26548j = new C9145f();
        this.f26549k = new C9144e();
        this.f26550l = new C9147h();
        this.f26551m = new C9143d();
        this.f26544f = "SDK";
    }

    /* renamed from: a */
    private static JSONObject m30820a(JSONObject jSONObject) {
        return jSONObject != null ? jSONObject : new JSONObject();
    }

    @Override // sg.bigo.ads.common.AbstractC9028c
    /* renamed from: a */
    public final String mo29439a() {
        return "bigoad_antiban_config.dat";
    }

    /* renamed from: a */
    public final C9153g m30821a(String str, String str2, Map<String, String> map) {
        if (TextUtils.isEmpty(str)) {
            return C9153g.m30865a("", false, 4003, "config content is empty");
        }
        String trim = str.trim();
        boolean startsWith = trim.startsWith("{");
        final ArrayList arrayList = new ArrayList();
        if (!startsWith) {
            String m30903a = C9192a.m30903a(trim, "FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F", new ValueCallback<Exception>() { // from class: sg.bigo.ads.controller.a.a.1
                @Override // android.webkit.ValueCallback
                public final /* synthetic */ void onReceiveValue(Exception exc) {
                    Exception exc2 = exc;
                    if (exc2 != null) {
                        arrayList.add(exc2);
                    }
                }
            });
            if (TextUtils.isEmpty(m30903a)) {
                C9080a.m30532a(0, "AntiBanUtils", "decrypt error, decrypted content is empty.");
                trim = null;
            } else {
                C9080a.m30531a(0, 3, "AntiBanUtils", "decrypt, cryptStr=" + trim + ", hexStringSecKey=FEFFFFFFFFFAFFFDCBFFFFFFFFFFFF4F, decryptStr=" + m30903a);
                trim = m30903a;
            }
        }
        String str3 = trim;
        if (!C9126k.m30750a((Collection) arrayList)) {
            this.f26543e = true;
            return C9153g.m30865a(str3, startsWith, 4004, Log.getStackTraceString((Throwable) arrayList.get(0)));
        }
        try {
            JSONObject jSONObject = new JSONObject(str3);
            int optInt = jSONObject.optInt("version", 0);
            if (optInt <= this.f26552n) {
                return new C9153g(str3, false, startsWith, 0, "local config version is " + this.f26552n + ", remote version is " + optInt);
            }
            this.f26552n = optInt;
            this.f26542a = startsWith;
            this.f26544f = str2;
            this.f26545g.mo30830a(m30820a(jSONObject.optJSONObject("cfg_svr")));
            this.f26546h.mo30830a(m30820a(jSONObject.optJSONObject("report_svr")));
            this.f26547i.mo30830a(m30820a(jSONObject.optJSONObject("ad_svr")));
            this.f26548j.m30845a(m30820a(jSONObject.optJSONObject("third_pay_svr")));
            this.f26549k.m30839a(m30820a(jSONObject.optJSONObject("third_free_svr")));
            C9147h c9147h = this.f26550l;
            JSONObject m30820a = m30820a(jSONObject.optJSONObject("uri_opt_timeout"));
            synchronized (c9147h) {
                c9147h.f26608a = m30820a.optLong("getsdkconfig", 0L) * 1000;
                c9147h.f26609b = m30820a.optLong("getuniad", 0L) * 1000;
                c9147h.f26610c = m30820a.optLong("unicallback", 0L) * 1000;
                c9147h.f26611d = m30820a.optLong("getuniconfig", 0L) * 1000;
                c9147h.f26612e = m30820a.optLong("reportunibaina", 0L) * 1000;
            }
            C9143d c9143d = this.f26551m;
            JSONObject m30820a2 = m30820a(jSONObject.optJSONObject("req_pool_size"));
            synchronized (c9143d) {
                c9143d.f26579a = m30820a2.optInt("sdk_config", 3);
                c9143d.f26580b = m30820a2.optInt("report", 2);
                c9143d.f26581c = m30820a2.optInt("config_ad", 12);
                c9143d.f26582d = m30820a2.optInt("callback", 3);
                c9143d.f26583e = m30820a2.optInt("vast_wrapper", 3);
                c9143d.f26584f = m30820a2.optInt("tracker", 10);
                c9143d.f26585g = m30820a2.optInt("creative", 5);
            }
            if (!C9126k.m30751a(map)) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    m30822a(entry.getKey(), entry.getValue());
                }
            }
            return new C9153g(str3, startsWith);
        } catch (JSONException e2) {
            return C9153g.m30865a(str3, startsWith, IronSourceConstants.NT_INSTANCE_LOAD_SUCCESS, Log.getStackTraceString(e2));
        }
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        parcel.writeInt(4);
        parcel.writeInt(this.f26552n);
        C9075i.m30507a(parcel, this.f26542a);
        C9075i.m30507a(parcel, this.f26543e);
        parcel.writeString(this.f26544f);
        C9075i.m30506a(parcel, this.f26545g);
        C9075i.m30506a(parcel, this.f26546h);
        C9075i.m30506a(parcel, this.f26547i);
        C9075i.m30506a(parcel, this.f26548j);
        C9075i.m30506a(parcel, this.f26549k);
        C9075i.m30506a(parcel, this.f26550l);
        C9075i.m30506a(parcel, this.f26551m);
    }

    /* renamed from: a */
    public final boolean m30822a(String str, String str2) {
        return this.f26547i.m30831a(str, str2) | this.f26545g.m30831a(str, str2) | false | this.f26546h.m30831a(str, str2);
    }

    @Override // sg.bigo.ads.common.AbstractC9028c
    /* renamed from: b */
    public final String mo29441b() {
        return "AntiBanConfig";
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public final void mo29442b(Parcel parcel) {
        if (C9075i.m30498a(parcel, 4) < 4) {
            return;
        }
        this.f26552n = C9075i.m30498a(parcel, 0);
        this.f26542a = C9075i.m30512b(parcel, false);
        this.f26543e = C9075i.m30512b(parcel, false);
        this.f26544f = C9075i.m30500a(parcel, "SDK");
        C9075i.m30511b(parcel, this.f26545g);
        C9075i.m30511b(parcel, this.f26546h);
        C9075i.m30511b(parcel, this.f26547i);
        C9075i.m30511b(parcel, this.f26548j);
        C9075i.m30511b(parcel, this.f26549k);
        C9075i.m30511b(parcel, this.f26550l);
        C9075i.m30511b(parcel, this.f26551m);
    }

    @Override // sg.bigo.ads.common.AbstractC9028c
    /* renamed from: o */
    public final void mo30261o() {
        super.mo30261o();
        if (this.f26129d) {
            try {
                new File(C9077j.m30514a(), "bigoad_antiban.dat").deleteOnExit();
                new File(C9077j.m30514a(), "bigoad_api_antiban.dat").deleteOnExit();
            } catch (Exception unused) {
            }
        }
    }

    public final String toString() {
        return super.toString();
    }
}
