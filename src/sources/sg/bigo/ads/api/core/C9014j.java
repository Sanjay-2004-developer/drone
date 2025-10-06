package sg.bigo.ads.api.core;

import android.os.Parcel;
import android.text.TextUtils;
import org.json.JSONObject;
import sg.bigo.ads.api.p454a.InterfaceC8994d;
import sg.bigo.ads.common.utils.C9132q;

/* renamed from: sg.bigo.ads.api.core.j */
/* loaded from: classes4.dex */
public final class C9014j implements InterfaceC8994d {

    /* renamed from: a */
    private int f26078a = 2;

    /* renamed from: b */
    private int f26079b = 3;

    /* renamed from: c */
    private int f26080c = 5;

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        parcel.writeString(this.f26078a + "," + this.f26079b + "," + this.f26080c);
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8994d
    /* renamed from: a */
    public final void mo29984a(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f26078a = jSONObject.optInt("id_show_loading", 2);
            this.f26079b = jSONObject.optInt("loading_timeout", 3);
            this.f26080c = jSONObject.optInt("material_show_close_button", 5);
        }
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8994d
    /* renamed from: a */
    public final boolean mo29985a() {
        return this.f26078a == 2;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8994d
    /* renamed from: b */
    public final int mo29986b() {
        return this.f26079b;
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public final void mo29442b(Parcel parcel) {
        String[] split;
        if (parcel.dataAvail() > 0) {
            String readString = parcel.readString();
            if (TextUtils.isEmpty(readString) || (split = readString.split(",")) == null || split.length != 3) {
                return;
            }
            this.f26078a = C9132q.m30782a(split[0], 2);
            this.f26079b = C9132q.m30782a(split[1], 3);
            this.f26080c = C9132q.m30782a(split[2], 5);
        }
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8994d
    /* renamed from: c */
    public final int mo29987c() {
        return this.f26080c;
    }
}
