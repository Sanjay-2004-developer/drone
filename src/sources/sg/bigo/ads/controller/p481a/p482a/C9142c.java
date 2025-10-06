package sg.bigo.ads.controller.p481a.p482a;

import android.os.Parcel;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import sg.bigo.ads.common.C9075i;

/* renamed from: sg.bigo.ads.controller.a.a.c */
/* loaded from: classes4.dex */
public final class C9142c extends C9141b {

    /* renamed from: d */
    public static final long f26573d = TimeUnit.HOURS.toMillis(1);

    /* renamed from: e */
    public static final long f26574e = TimeUnit.MINUTES.toMillis(5);

    /* renamed from: f */
    public static final long f26575f = TimeUnit.SECONDS.toMillis(30);

    /* renamed from: g */
    public long f26576g;

    /* renamed from: h */
    public long f26577h;

    /* renamed from: i */
    private long f26578i;

    public C9142c(String str) {
        super(str, "");
        this.f26578i = f26573d;
    }

    @Override // sg.bigo.ads.controller.p481a.p482a.C9141b, sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        super.mo29440a(parcel);
        parcel.writeLong(this.f26578i);
        parcel.writeLong(this.f26576g);
        parcel.writeLong(this.f26577h);
    }

    @Override // sg.bigo.ads.controller.p481a.p482a.C9141b
    /* renamed from: a */
    public final void mo30830a(JSONObject jSONObject) {
        super.mo30830a(jSONObject);
        this.f26578i = Math.max(jSONObject.optLong("interval", f26573d / 1000) * 1000, f26575f);
    }

    /* renamed from: a */
    public final boolean m30836a() {
        long j2 = this.f26576g;
        long j3 = this.f26577h;
        if (j2 == j3) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        return j2 > j3 ? Math.abs(currentTimeMillis - this.f26576g) > f26574e : Math.abs(currentTimeMillis - this.f26577h) > this.f26578i;
    }

    @Override // sg.bigo.ads.controller.p481a.p482a.C9141b, sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public final void mo29442b(Parcel parcel) {
        super.mo29442b(parcel);
        this.f26578i = C9075i.m30499a(parcel, f26573d);
        this.f26576g = C9075i.m30499a(parcel, 0L);
        this.f26577h = C9075i.m30499a(parcel, 0L);
    }
}
