package sg.bigo.ads.api.core;

import android.os.Parcel;
import android.text.TextUtils;
import org.json.JSONObject;
import sg.bigo.ads.api.p454a.InterfaceC9002l;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.api.core.q */
/* loaded from: classes4.dex */
public final class C9021q implements InterfaceC9002l {

    /* renamed from: a */
    private int f26094a = 0;

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        parcel.writeString(String.valueOf(this.f26094a));
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC9002l
    /* renamed from: a */
    public final void mo30035a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f26094a = jSONObject.optInt("ll_on", 0);
        }
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC9002l
    /* renamed from: a */
    public final boolean mo30036a() {
        return this.f26094a == 1;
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
            if (split.length > 0) {
                this.f26094a = C9132q.m30782a(split[0], 0);
            }
        }
    }
}
