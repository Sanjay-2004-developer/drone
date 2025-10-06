package sg.bigo.ads.controller.a.a;

import android.os.Parcel;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import sg.bigo.ads.common.i;

/* loaded from: classes4.dex */
public final class c extends b {

    /* renamed from: d, reason: collision with root package name */
    public static final long f18801d = TimeUnit.HOURS.toMillis(1);

    /* renamed from: e, reason: collision with root package name */
    public static final long f18802e = TimeUnit.MINUTES.toMillis(5);

    /* renamed from: f, reason: collision with root package name */
    public static final long f18803f = TimeUnit.SECONDS.toMillis(30);

    /* renamed from: g, reason: collision with root package name */
    public long f18804g;

    /* renamed from: h, reason: collision with root package name */
    public long f18805h;

    /* renamed from: i, reason: collision with root package name */
    private long f18806i;

    public c(String str) {
        super(str, "");
        this.f18806i = f18801d;
    }

    @Override // sg.bigo.ads.controller.a.a.b, sg.bigo.ads.common.d
    public final void a(Parcel parcel) {
        super.a(parcel);
        parcel.writeLong(this.f18806i);
        parcel.writeLong(this.f18804g);
        parcel.writeLong(this.f18805h);
    }

    @Override // sg.bigo.ads.controller.a.a.b
    public final void a(JSONObject jSONObject) {
        super.a(jSONObject);
        this.f18806i = Math.max(jSONObject.optLong("interval", f18801d / 1000) * 1000, f18803f);
    }

    public final boolean a() {
        long j2 = this.f18804g;
        long j3 = this.f18805h;
        if (j2 == j3) {
            return true;
        }
        long currentTimeMillis = System.currentTimeMillis();
        return j2 > j3 ? Math.abs(currentTimeMillis - this.f18804g) > f18802e : Math.abs(currentTimeMillis - this.f18805h) > this.f18806i;
    }

    @Override // sg.bigo.ads.controller.a.a.b, sg.bigo.ads.common.d
    public final void b(Parcel parcel) {
        super.b(parcel);
        this.f18806i = i.a(parcel, f18801d);
        this.f18804g = i.a(parcel, 0L);
        this.f18805h = i.a(parcel, 0L);
    }
}
