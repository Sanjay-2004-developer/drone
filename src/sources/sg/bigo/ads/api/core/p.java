package sg.bigo.ads.api.core;

import android.os.Parcel;
import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class p implements sg.bigo.ads.api.a.k {

    /* renamed from: a, reason: collision with root package name */
    private int f18319a = 0;

    /* renamed from: b, reason: collision with root package name */
    private long f18320b = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;

    /* renamed from: c, reason: collision with root package name */
    private long f18321c = 21600000;

    @Override // sg.bigo.ads.common.d
    public final void a(Parcel parcel) {
        parcel.writeString(this.f18319a + "," + this.f18320b + "," + this.f18321c);
    }

    @Override // sg.bigo.ads.api.a.k
    public final void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f18319a = jSONObject.optInt("duration_on", 0);
            this.f18320b = jSONObject.optLong("duration_valid_interval", DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            this.f18321c = jSONObject.optLong("suspend_limit", 21600000L);
        }
    }

    @Override // sg.bigo.ads.api.a.k
    public final boolean a() {
        return this.f18319a == 1;
    }

    @Override // sg.bigo.ads.api.a.k
    public final long b() {
        return this.f18320b;
    }

    @Override // sg.bigo.ads.common.d
    public final void b(Parcel parcel) {
        if (parcel.dataAvail() > 0) {
            String readString = parcel.readString();
            if (TextUtils.isEmpty(readString)) {
                return;
            }
            String[] split = readString.split(",");
            if (split.length >= 3) {
                this.f18319a = sg.bigo.ads.common.utils.q.a(split[0], 0);
                this.f18320b = sg.bigo.ads.common.utils.q.a(split[1], DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                this.f18321c = sg.bigo.ads.common.utils.q.a(split[2], 21600000L);
            }
        }
    }

    @Override // sg.bigo.ads.api.a.k
    public final long c() {
        return this.f18321c;
    }
}
