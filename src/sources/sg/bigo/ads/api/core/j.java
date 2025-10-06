package sg.bigo.ads.api.core;

import android.os.Parcel;
import android.text.TextUtils;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class j implements sg.bigo.ads.api.a.d {

    /* renamed from: a, reason: collision with root package name */
    private int f18306a = 2;

    /* renamed from: b, reason: collision with root package name */
    private int f18307b = 3;

    /* renamed from: c, reason: collision with root package name */
    private int f18308c = 5;

    @Override // sg.bigo.ads.common.d
    public final void a(Parcel parcel) {
        parcel.writeString(this.f18306a + "," + this.f18307b + "," + this.f18308c);
    }

    @Override // sg.bigo.ads.api.a.d
    public final void a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f18306a = jSONObject.optInt("id_show_loading", 2);
            this.f18307b = jSONObject.optInt("loading_timeout", 3);
            this.f18308c = jSONObject.optInt("material_show_close_button", 5);
        }
    }

    @Override // sg.bigo.ads.api.a.d
    public final boolean a() {
        return this.f18306a == 2;
    }

    @Override // sg.bigo.ads.api.a.d
    public final int b() {
        return this.f18307b;
    }

    @Override // sg.bigo.ads.common.d
    public final void b(Parcel parcel) {
        String[] split;
        if (parcel.dataAvail() > 0) {
            String readString = parcel.readString();
            if (TextUtils.isEmpty(readString) || (split = readString.split(",")) == null || split.length != 3) {
                return;
            }
            this.f18306a = sg.bigo.ads.common.utils.q.a(split[0], 2);
            this.f18307b = sg.bigo.ads.common.utils.q.a(split[1], 3);
            this.f18308c = sg.bigo.ads.common.utils.q.a(split[2], 5);
        }
    }

    @Override // sg.bigo.ads.api.a.d
    public final int c() {
        return this.f18308c;
    }
}
