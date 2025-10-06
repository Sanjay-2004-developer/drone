package sg.bigo.ads.api.core;

import android.os.Parcel;
import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import org.json.JSONObject;
import sg.bigo.ads.api.p454a.InterfaceC9001k;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.api.core.p */
/* loaded from: classes4.dex */
public final class C9020p implements InterfaceC9001k {

    /* renamed from: a */
    private int f26091a = 0;

    /* renamed from: b */
    private long f26092b = DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS;

    /* renamed from: c */
    private long f26093c = 21600000;

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        parcel.writeString(this.f26091a + "," + this.f26092b + "," + this.f26093c);
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC9001k
    /* renamed from: a */
    public final void mo30031a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f26091a = jSONObject.optInt("duration_on", 0);
            this.f26092b = jSONObject.optLong("duration_valid_interval", DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
            this.f26093c = jSONObject.optLong("suspend_limit", 21600000L);
        }
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC9001k
    /* renamed from: a */
    public final boolean mo30032a() {
        return this.f26091a == 1;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC9001k
    /* renamed from: b */
    public final long mo30033b() {
        return this.f26092b;
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public final void mo29442b(Parcel parcel) {
        if (parcel.dataAvail() > 0) {
            String readString = parcel.readString();
            if (TextUtils.isEmpty(readString)) {
                return;
            }
            String[] split = readString.split(",");
            if (split.length >= 3) {
                this.f26091a = C9132q.m30782a(split[0], 0);
                this.f26092b = C9132q.m30783a(split[1], DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                this.f26093c = C9132q.m30783a(split[2], 21600000L);
            }
        }
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC9001k
    /* renamed from: c */
    public final long mo30034c() {
        return this.f26093c;
    }
}
