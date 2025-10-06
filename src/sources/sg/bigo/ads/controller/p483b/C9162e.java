package sg.bigo.ads.controller.p483b;

import android.os.Parcel;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import sg.bigo.ads.api.p454a.InterfaceC8998h;
import sg.bigo.ads.common.C9075i;
import sg.bigo.ads.common.InterfaceC9038d;

/* renamed from: sg.bigo.ads.controller.b.e */
/* loaded from: classes4.dex */
public final class C9162e implements InterfaceC8998h, InterfaceC9038d {

    /* renamed from: a */
    boolean f26738a = true;

    /* renamed from: b */
    boolean f26739b = false;

    /* renamed from: c */
    int f26740c = 0;

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: a */
    public final void mo29440a(Parcel parcel) {
        C9075i.m30507a(parcel, this.f26738a);
        C9075i.m30507a(parcel, this.f26739b);
        parcel.writeInt(this.f26740c);
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8998h
    /* renamed from: a */
    public final boolean mo30002a() {
        return this.f26738a;
    }

    @Override // sg.bigo.ads.common.InterfaceC9038d
    /* renamed from: b */
    public final void mo29442b(Parcel parcel) {
        this.f26738a = C9075i.m30512b(parcel, true);
        this.f26738a = C9075i.m30512b(parcel, false);
        this.f26740c = C9075i.m30498a(parcel, 0);
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8998h
    /* renamed from: b */
    public final boolean mo30003b() {
        return this.f26739b;
    }

    @Override // sg.bigo.ads.api.p454a.InterfaceC8998h
    /* renamed from: c */
    public final int mo30004c() {
        return this.f26740c;
    }

    public final String toString() {
        return "{isNativeVideoClickable=" + this.f26738a + ", isNativeVideoClickable=" + this.f26738a + ", clickTriggerType=" + this.f26740c + AbstractJsonLexerKt.END_OBJ;
    }
}
